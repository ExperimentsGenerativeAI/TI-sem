// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/Gemini-2.5-pro/TI/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface AnasintVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(Anasint.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#types}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypes(Anasint.TypesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#type_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_list(Anasint.Type_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#individuals}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIndividuals(Anasint.IndividualsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#individual_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIndividual_list(Anasint.Individual_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#instructions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstructions(Anasint.InstructionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#instr_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstr_list(Anasint.Instr_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(Anasint.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#named_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNamed_type(Anasint.Named_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#anonymous_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnonymous_type(Anasint.Anonymous_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#instruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstruction(Anasint.InstructionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#var_assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVar_assignment(Anasint.Var_assignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#type_assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_assignment(Anasint.Type_assignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#type_membership}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_membership(Anasint.Type_membershipContext ctx);
}