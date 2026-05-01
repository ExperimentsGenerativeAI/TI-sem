import java.util.*;
import org.antlr.v4.runtime.Token;

/**
 * Semantic visitor for TI (type/individuals language).
 *
 * Assumes generated parser classes: Anasint.and TIBaseVisitor<Void>.
 * Adapt the class names if your grammar file name differs.
 */
public class Anasem2 extends AnasintBaseVisitor<Void> {

    // Declared named types (TYPE tokens, capitalized names)
    private final Set<String> declaredTypes = new HashSet<>();

    // Declared individual names (IDENT tokens listed in INDIVIDUALS)
    private final Set<String> declaredIndividuals = new HashSet<>();

    // Variable state map: variableName -> ValueKind
    private final Map<String, ValueKind> variables = new HashMap<>();

    // Collect errors
    private final List<String> errors = new ArrayList<>();

    private enum ValueKind {
        UNINITIALIZED, // declared but no value assigned yet (or not seen yet)
        INDIVIDUAL,    // a single individual
        SET            // a set of individuals (i.e., a type or anonymous set)
    }

    // -- Helpers to report errors --
    private void error(Token token, String msg) {
        int line = (token != null) ? token.getLine() : -1;
        if (line >= 0) {
            errors.add("Line " + line + ": " + msg);
        } else {
            errors.add("Line ?: " + msg);
        }
    }

    private void error(int line, String msg) {
        errors.add("Line " + line + ": " + msg);
    }

    public List<String> getErrors() {
        return errors;
    }

    // -- Entry point: program --
    @Override
    public Void visitProgram(Anasint.ProgramContext ctx) {
        // Visit declarations (types, individuals) first
        if (ctx.types() != null) visit(ctx.types());
        if (ctx.individuals() != null) visit(ctx.individuals());

        // Initialize variables map as empty; variables will be added when first assigned/referenced.
        // Visit instructions
        if (ctx.instructions() != null) visit(ctx.instructions());

        return null;
    }

    // -- Types declaration --
    @Override
    public Void visitTypes(Anasint.TypesContext ctx) {
        // type_list: TYPE (COMMA type_list)?;
        Anasint.Type_listContext list = ctx.type_list();
        collectTypes(list);
        return null;
    }

    private void collectTypes(Anasint.Type_listContext ctx) {
        if (ctx == null) return;
        // TYPE token text retrieval:
        // type_list : TYPE (COMMA type_list)?;
        Token t = ctx.TYPE().getSymbol();
        declaredTypes.add(t.getText());
        if (ctx.type_list() != null) collectTypes(ctx.type_list());
    }

    // -- Individuals declaration --
    @Override
    public Void visitIndividuals(Anasint.IndividualsContext ctx) {
        Anasint.Individual_listContext il = ctx.individual_list();
        collectIndividuals(il);
        return null;
    }

    private void collectIndividuals(Anasint.Individual_listContext ctx) {
        if (ctx == null) return;
        Token t = ctx.IDENT().getSymbol();
        declaredIndividuals.add(t.getText());
        if (ctx.individual_list() != null) collectIndividuals(ctx.individual_list());
    }

    // -- Instructions --
    @Override
    public Void visitInstructions(Anasint.InstructionsContext ctx) {
        if (ctx.instr_list() != null) visit(ctx.instr_list());
        return null;
    }

    @Override
    public Void visitInstr_list(Anasint.Instr_listContext ctx) {
        // instr_list: (instruction)*;
        for (Anasint.InstructionContext ic : ctx.instruction()) {
            visit(ic);
        }
        return null;
    }

    // -- Instruction dispatch --
    @Override
    public Void visitInstruction(Anasint.InstructionContext ctx) {
        if (ctx.var_assignment() != null) visit(ctx.var_assignment());
        else if (ctx.type_assignment() != null) visit(ctx.type_assignment());
        else if (ctx.type_membership() != null) visit(ctx.type_membership());
        return null;
    }

    // -- Variable assignment --
    // var_assignment: IDENT ASSIGN IDENT SEMICOLON | IDENT ASSIGN type SEMICOLON;
    @Override
    public Void visitVar_assignment(Anasint.Var_assignmentContext ctx) {
        Token leftTok = ctx.IDENT(0).getSymbol();
        String left = leftTok.getText();

        // Error4: Using "individual" when a variable was expected.
        // If left is a declared individual name, that's an attempt to assign to an individual token like 'ind4 = ...'
        if (declaredIndividuals.contains(left)) {
            error(leftTok, "Error4: using declared individual '" + left + "' as a variable (a variable was expected on the left-hand side).");
            // Still continue processing RHS to surface other errors
        }

        // Determine RHS form
        if (ctx.IDENT().size() == 2) {
            // form: IDENT ASSIGN IDENT
            Token rightTok = ctx.IDENT(1).getSymbol();
            String right = rightTok.getText();

            // If right is a declared individual name => RHS is an individual value
            if (declaredIndividuals.contains(right)) {
                // assign left variable as INDIVIDUAL (unless left was declared individual)
                if (!declaredIndividuals.contains(left)) {
                    variables.put(left, ValueKind.INDIVIDUAL);
                }
            } else {
                // right refers to a variable
                ValueKind rv = variables.getOrDefault(right, ValueKind.UNINITIALIZED);
                if (rv == ValueKind.UNINITIALIZED) {
                    // Error3: Using a variable with no value.
                    error(rightTok, "Error3: using variable '" + right + "' with no value.");
                    // assign left as UNINITIALIZED (to avoid cascading misreports), but we could leave unassigned.
                    variables.putIfAbsent(left, ValueKind.UNINITIALIZED);
                } else {
                    // propagate kind
                    variables.put(left, rv);
                }
            }
        } else {
            // form: IDENT ASSIGN type
            Anasint.TypeContext tctx = ctx.type();
            // Evaluate the type expression — it yields a SET
            evaluateTypeAsSet(tctx);
            // assign left variable as SET (unless left is declared individual)
            if (!declaredIndividuals.contains(left)) {
                variables.put(left, ValueKind.SET);
            }
        }

        return null;
    }

    // -- Type assignment: named_type ASSIGN type SEMICOLON
    @Override
    public Void visitType_assignment(Anasint.Type_assignmentContext ctx) {
        // left named_type is TYPE token
        Token leftTypeTok = ctx.named_type().getStart(); // TYPE token
        String leftTypeName = leftTypeTok.getText();

        // right is a type (expression that must evaluate as SET)
        evaluateTypeAsSet(ctx.type());
        // No type mismatch possible for assignment to named type beyond checking inner usages; we don't need to store extensions here.
        return null;
    }

    // -- Type membership: type BELONGS named_type SEMICOLON
    @Override
    public Void visitType_membership(Anasint.Type_membershipContext ctx) {
        Anasint.TypeContext leftType = ctx.type();
        // Evaluate the left type expression — ensure valid usage of variables/individuals inside.
        // For membership, the left type may be:
        //  - an enumeration { ... } -> each element must be an individual or a variable holding an individual (Error2 if var is SET; Error3 if uninitialized)
        //  - an IDENT (variable) -> must be a SET; if variable is INDIVIDUAL -> Error1; if uninitialized -> Error3
        //  - union/intersection/negation -> evaluate operands: they must be SETs. If they use variables that are INDIVIDUAL -> Error1.
        evaluateTypeForMembership(leftType);
        return null;
    }

    // -- Evaluate type used in assignment context; we only need to detect whether inner variable usages are valid for "type-as-set" use.
    // Returns ValueKind.SET if valid; records errors otherwise.
    private ValueKind evaluateTypeAsSet(Anasint.TypeContext tctx) {
        if (tctx == null) return ValueKind.UNINITIALIZED;

        // anonymous_type alternatives: OPENBRACKET (individual_list)? CLOSEBRACKET
        // | IDENT
        // | NEGATION OPENPAR type CLOSEDPAR
        // | (UNION | INTERSECTION) OPENPAR type COMMA type CLOSEDPAR

        if (tctx.named_type() != null) {
            // named_type (TYPE token) -> it's a set by definition
            return ValueKind.SET;
        }

        // If anonymous_type is an enumeration
        Anasint.Anonymous_typeContext a = tctx.anonymous_type();
        if (a == null) return ValueKind.UNINITIALIZED;

        if (a.OPENBRACKET() != null) {
            // enumeration { individual_list? }
            Anasint.Individual_listContext il = a.individual_list();
            if (il != null) checkEnumerationElementsAsSet(il);
            // enumeration is a set
            return ValueKind.SET;
        } else if (a.IDENT() != null && a.getChildCount() == 1) {
            // anonymous_type: IDENT -> a variable that should denote a set (because we're using it where a type is expected)
            Token vtok = a.IDENT().getSymbol();
            String vname = vtok.getText();
            if (declaredIndividuals.contains(vname)) {
                // using a declared individual name in a "type" position => this is using individual when a variable or set expected
                // This is an error: Error4? Actually Error4 is using "individual" when a variable was expected on LHS.
                // For our error list: Using individual where a set is expected => Error1 (Using a variable with value "individual" when a set expected) if it's a variable with individual value.
                // But here it's a literal declared individual name used as a type expression (that's semantically wrong).
                error(vtok, "Error1: using individual literal '" + vname + "' where a set/type is expected.");
                return ValueKind.UNINITIALIZED;
            } else {
                // it's a variable name
                ValueKind vk = variables.getOrDefault(vname, ValueKind.UNINITIALIZED);
                if (vk == ValueKind.UNINITIALIZED) {
                    error(vtok, "Error3: using variable '" + vname + "' with no value where a set/type is expected.");
                    return ValueKind.UNINITIALIZED;
                } else if (vk == ValueKind.INDIVIDUAL) {
                    // Error1: using a variable with value "individual" when a set was expected.
                    error(vtok, "Error1: using variable '" + vname + "' with value INDIVIDUAL where a set/type is expected.");
                    return ValueKind.UNINITIALIZED;
                } else {
                    return ValueKind.SET;
                }
            }
        } else if (a.NEGATION() != null) {
            // negation( type )
            Anasint.TypeContext inner = (Anasint.TypeContext) a.getChild(2); // negation ( type )
            ValueKind innerVK = evaluateTypeAsSet(inner);
            if (innerVK != ValueKind.SET) {
                // if inner used variable that was individual/uninitialized -> errors already recorded inside evaluateTypeAsSet
                // We don't add new error here beyond what inner evaluation produced.
            }
            return ValueKind.SET;
        } else {
            // union or intersection
            // child structure: (UNION | INTERSECTION) OPENPAR type COMMA type CLOSEDPAR
            Anasint.TypeContext left = (Anasint.TypeContext) a.getChild(2);
            Anasint.TypeContext right = (Anasint.TypeContext) a.getChild(4);
            ValueKind lv = evaluateTypeAsSet(left);
            ValueKind rv = evaluateTypeAsSet(right);
            // both should be SET; if either is INDIVIDUAL, evaluateTypeAsSet already recorded Error1
            return ValueKind.SET;
        }
    }

    // When left side of membership is arbitrary type, treat carefully: enumerations require elements to be individuals.
    private void evaluateTypeForMembership(Anasint.TypeContext tctx) {
        if (tctx == null) return;
        Anasint.Anonymous_typeContext a = tctx.anonymous_type();
        if (a == null) {
            // named_type -> OK
            return;
        }

        if (a.OPENBRACKET() != null) {
            // enumeration { individual_list? }
            Anasint.Individual_listContext il = a.individual_list();
            if (il != null) checkEnumerationElementsAsIndividuals(il);
            return;
        }

        if (a.IDENT() != null && a.getChildCount() == 1) {
            // single IDENT used as type expression (variable)
            Token vtok = a.IDENT().getSymbol();
            String vname = vtok.getText();
            if (declaredIndividuals.contains(vname)) {
                // Using an individual literal where a type is expected -> Error1
                error(vtok, "Error1: using individual literal '" + vname + "' where a set/type is expected for membership.");
                return;
            } else {
                ValueKind vk = variables.getOrDefault(vname, ValueKind.UNINITIALIZED);
                if (vk == ValueKind.UNINITIALIZED) {
                    error(vtok, "Error3: using variable '" + vname + "' with no value in membership.");
                } else if (vk == ValueKind.INDIVIDUAL) {
                    error(vtok, "Error1: using variable '" + vname + "' with value INDIVIDUAL where a set/type is expected in membership.");
                }
                return;
            }
        }

        if (a.NEGATION() != null) {
            Anasint.TypeContext inner = (Anasint.TypeContext) a.getChild(2);
            evaluateTypeForMembership(inner);
            return;
        }

        // union/intersection: both args must be types (sets)
        Anasint.TypeContext left = (Anasint.TypeContext) a.getChild(2);
        Anasint.TypeContext right = (Anasint.TypeContext) a.getChild(4);
        evaluateTypeForMembership(left);
        evaluateTypeForMembership(right);
    }

    // Check each element of enumeration when used as a type (i.e., enumeration produces a set) => elements may be individuals or variables with INDIVIDUAL kind.
    // If variable element is SET -> Error2. If variable element is UNINIT -> Error3.
    private void checkEnumerationElementsAsSet(Anasint.Individual_listContext il) {
        if (il == null) return;
        Token t = il.IDENT().getSymbol();
        String name = t.getText();
        if (declaredIndividuals.contains(name)) {
            // fine: a declared individual literal
        } else {
            // an identifier that must be a variable containing an individual (because enumerations consist of individuals)
            ValueKind vk = variables.getOrDefault(name, ValueKind.UNINITIALIZED);
            if (vk == ValueKind.UNINITIALIZED) {
                error(t, "Error3: using variable '" + name + "' with no value inside enumeration.");
            } else if (vk == ValueKind.SET) {
                // Error2: Using a variable with value "set of individuals" when a single individual was expected.
                error(t, "Error2: using variable '" + name + "' with value SET where an individual is expected in enumeration.");
            }
        }
        if (il.individual_list() != null) checkEnumerationElementsAsSet(il.individual_list());
    }

    // Enumeration used for membership: elements must be individuals (same check but message tailored)
    private void checkEnumerationElementsAsIndividuals(Anasint.Individual_listContext il) {
        checkEnumerationElementsAsSet(il); // same checks and errors (Error2 / Error3)
    }

    // -- Fallback visit: when encountering anonymous_type used alone somewhere else, ensure usage correctness --
    @Override
    public Void visitChildren(org.antlr.v4.runtime.tree.RuleNode node) {
        return super.visitChildren(node);
    }

    // -- Utility for debugging: print errors to stdout --
    public void reportErrors() {
        if (errors.isEmpty()) {
            System.out.println("No semantic errors detected.");
        } else {
            System.out.println("Semantic errors:");
            errors.forEach(System.out::println);
        }
    }
}