// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Parser/Gemini-2.5-pro/TI/src/Anasint.g4 by ANTLR 4.13.2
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
	 * Visit a parse tree produced by {@link Anasint#type_declaration_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_declaration_list(Anasint.Type_declaration_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#individual_declaration_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIndividual_declaration_list(Anasint.Individual_declaration_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(Anasint.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#addition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddition(Anasint.AdditionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code negationExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNegationExpr(Anasint.NegationExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code intersectionExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntersectionExpr(Anasint.IntersectionExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code unionExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnionExpr(Anasint.UnionExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code enumerationExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumerationExpr(Anasint.EnumerationExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code namedTypeExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNamedTypeExpr(Anasint.NamedTypeExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code variableExpr}
	 * labeled alternative in {@link Anasint#type_expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableExpr(Anasint.VariableExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#id_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitId_list(Anasint.Id_listContext ctx);
}