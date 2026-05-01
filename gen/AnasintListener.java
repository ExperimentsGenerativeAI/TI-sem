// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/Gemini-2.5-pro/TI/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint}.
 */
public interface AnasintListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(Anasint.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(Anasint.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#types}.
	 * @param ctx the parse tree
	 */
	void enterTypes(Anasint.TypesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#types}.
	 * @param ctx the parse tree
	 */
	void exitTypes(Anasint.TypesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#type_list}.
	 * @param ctx the parse tree
	 */
	void enterType_list(Anasint.Type_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#type_list}.
	 * @param ctx the parse tree
	 */
	void exitType_list(Anasint.Type_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#individuals}.
	 * @param ctx the parse tree
	 */
	void enterIndividuals(Anasint.IndividualsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#individuals}.
	 * @param ctx the parse tree
	 */
	void exitIndividuals(Anasint.IndividualsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#individual_list}.
	 * @param ctx the parse tree
	 */
	void enterIndividual_list(Anasint.Individual_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#individual_list}.
	 * @param ctx the parse tree
	 */
	void exitIndividual_list(Anasint.Individual_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#instructions}.
	 * @param ctx the parse tree
	 */
	void enterInstructions(Anasint.InstructionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#instructions}.
	 * @param ctx the parse tree
	 */
	void exitInstructions(Anasint.InstructionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#instr_list}.
	 * @param ctx the parse tree
	 */
	void enterInstr_list(Anasint.Instr_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#instr_list}.
	 * @param ctx the parse tree
	 */
	void exitInstr_list(Anasint.Instr_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#type}.
	 * @param ctx the parse tree
	 */
	void enterType(Anasint.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#type}.
	 * @param ctx the parse tree
	 */
	void exitType(Anasint.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#named_type}.
	 * @param ctx the parse tree
	 */
	void enterNamed_type(Anasint.Named_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#named_type}.
	 * @param ctx the parse tree
	 */
	void exitNamed_type(Anasint.Named_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#anonymous_type}.
	 * @param ctx the parse tree
	 */
	void enterAnonymous_type(Anasint.Anonymous_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#anonymous_type}.
	 * @param ctx the parse tree
	 */
	void exitAnonymous_type(Anasint.Anonymous_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#instruction}.
	 * @param ctx the parse tree
	 */
	void enterInstruction(Anasint.InstructionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#instruction}.
	 * @param ctx the parse tree
	 */
	void exitInstruction(Anasint.InstructionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#var_assignment}.
	 * @param ctx the parse tree
	 */
	void enterVar_assignment(Anasint.Var_assignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#var_assignment}.
	 * @param ctx the parse tree
	 */
	void exitVar_assignment(Anasint.Var_assignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#type_assignment}.
	 * @param ctx the parse tree
	 */
	void enterType_assignment(Anasint.Type_assignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#type_assignment}.
	 * @param ctx the parse tree
	 */
	void exitType_assignment(Anasint.Type_assignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#type_membership}.
	 * @param ctx the parse tree
	 */
	void enterType_membership(Anasint.Type_membershipContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#type_membership}.
	 * @param ctx the parse tree
	 */
	void exitType_membership(Anasint.Type_membershipContext ctx);
}