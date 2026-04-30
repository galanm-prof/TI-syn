// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Parser/Gemini-2.5-pro/TI/src/Anasint2.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint2}.
 */
public interface Anasint2Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint2#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(Anasint2.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(Anasint2.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#type_declaration}.
	 * @param ctx the parse tree
	 */
	void enterType_declaration(Anasint2.Type_declarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#type_declaration}.
	 * @param ctx the parse tree
	 */
	void exitType_declaration(Anasint2.Type_declarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#individual_declaration}.
	 * @param ctx the parse tree
	 */
	void enterIndividual_declaration(Anasint2.Individual_declarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#individual_declaration}.
	 * @param ctx the parse tree
	 */
	void exitIndividual_declaration(Anasint2.Individual_declarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#instructions_section}.
	 * @param ctx the parse tree
	 */
	void enterInstructions_section(Anasint2.Instructions_sectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#instructions_section}.
	 * @param ctx the parse tree
	 */
	void exitInstructions_section(Anasint2.Instructions_sectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#type_id_list}.
	 * @param ctx the parse tree
	 */
	void enterType_id_list(Anasint2.Type_id_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#type_id_list}.
	 * @param ctx the parse tree
	 */
	void exitType_id_list(Anasint2.Type_id_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#id_list}.
	 * @param ctx the parse tree
	 */
	void enterId_list(Anasint2.Id_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#id_list}.
	 * @param ctx the parse tree
	 */
	void exitId_list(Anasint2.Id_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(Anasint2.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(Anasint2.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(Anasint2.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(Anasint2.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#type_expression}.
	 * @param ctx the parse tree
	 */
	void enterType_expression(Anasint2.Type_expressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#type_expression}.
	 * @param ctx the parse tree
	 */
	void exitType_expression(Anasint2.Type_expressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#element_list}.
	 * @param ctx the parse tree
	 */
	void enterElement_list(Anasint2.Element_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#element_list}.
	 * @param ctx the parse tree
	 */
	void exitElement_list(Anasint2.Element_listContext ctx);
}