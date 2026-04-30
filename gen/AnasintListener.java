// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Parser/Gemini-2.5-pro/TI/src/Anasint.g4 by ANTLR 4.13.2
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
	 * Enter a parse tree produced by {@link Anasint#type_declaration_list}.
	 * @param ctx the parse tree
	 */
	void enterType_declaration_list(Anasint.Type_declaration_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#type_declaration_list}.
	 * @param ctx the parse tree
	 */
	void exitType_declaration_list(Anasint.Type_declaration_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#individual_declaration_list}.
	 * @param ctx the parse tree
	 */
	void enterIndividual_declaration_list(Anasint.Individual_declaration_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#individual_declaration_list}.
	 * @param ctx the parse tree
	 */
	void exitIndividual_declaration_list(Anasint.Individual_declaration_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(Anasint.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(Anasint.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#addition}.
	 * @param ctx the parse tree
	 */
	void enterAddition(Anasint.AdditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#addition}.
	 * @param ctx the parse tree
	 */
	void exitAddition(Anasint.AdditionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code negationExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 */
	void enterNegationExpr(Anasint.NegationExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code negationExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 */
	void exitNegationExpr(Anasint.NegationExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code intersectionExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 */
	void enterIntersectionExpr(Anasint.IntersectionExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code intersectionExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 */
	void exitIntersectionExpr(Anasint.IntersectionExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code unionExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 */
	void enterUnionExpr(Anasint.UnionExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code unionExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 */
	void exitUnionExpr(Anasint.UnionExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code enumerationExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 */
	void enterEnumerationExpr(Anasint.EnumerationExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code enumerationExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 */
	void exitEnumerationExpr(Anasint.EnumerationExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code namedTypeExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 */
	void enterNamedTypeExpr(Anasint.NamedTypeExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code namedTypeExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 */
	void exitNamedTypeExpr(Anasint.NamedTypeExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code variableExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 */
	void enterVariableExpr(Anasint.VariableExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code variableExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 */
	void exitVariableExpr(Anasint.VariableExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#id_list}.
	 * @param ctx the parse tree
	 */
	void enterId_list(Anasint.Id_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#id_list}.
	 * @param ctx the parse tree
	 */
	void exitId_list(Anasint.Id_listContext ctx);
}