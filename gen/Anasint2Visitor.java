// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Parser/Gemini-2.5-pro/TI/src/Anasint2.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint2}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface Anasint2Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint2#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(Anasint2.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#type_declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_declaration(Anasint2.Type_declarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#individual_declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIndividual_declaration(Anasint2.Individual_declarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#instructions_section}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstructions_section(Anasint2.Instructions_sectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#type_id_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_id_list(Anasint2.Type_id_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#id_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitId_list(Anasint2.Id_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(Anasint2.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(Anasint2.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#type_expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_expression(Anasint2.Type_expressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#element_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElement_list(Anasint2.Element_listContext ctx);
}