// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Parser/Gemini-2.5-pro/TI/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class Anasint extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		PROGRAM=1, TYPES=2, INDIVIDUALS=3, INSTRUCTIONS=4, BELONGS=5, UNION=6, 
		INTERSECTION=7, NEGATION=8, SEMI=9, COLON=10, COMMA=11, EQ=12, LPAREN=13, 
		RPAREN=14, LBRACE=15, RBRACE=16, TYPE_ID=17, ID=18, WS=19, COMMENT=20;
	public static final int
		RULE_program = 0, RULE_type_declaration_list = 1, RULE_individual_declaration_list = 2, 
		RULE_statement = 3, RULE_assignment = 4, RULE_addition = 5, RULE_type_expression = 6, 
		RULE_id_list = 7;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "type_declaration_list", "individual_declaration_list", "statement", 
			"assignment", "addition", "type_expression", "id_list"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'PROGRAM'", "'TYPES'", "'INDIVIDUALS'", "'INSTRUCTIONS'", "'belongs'", 
			"'union'", "'intersection'", "'negation'", "';'", "':'", "','", "'='", 
			"'('", "')'", "'{'", "'}'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "PROGRAM", "TYPES", "INDIVIDUALS", "INSTRUCTIONS", "BELONGS", "UNION", 
			"INTERSECTION", "NEGATION", "SEMI", "COLON", "COMMA", "EQ", "LPAREN", 
			"RPAREN", "LBRACE", "RBRACE", "TYPE_ID", "ID", "WS", "COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Anasint.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public Anasint(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode PROGRAM() { return getToken(Anasint.PROGRAM, 0); }
		public TerminalNode TYPES() { return getToken(Anasint.TYPES, 0); }
		public List<TerminalNode> COLON() { return getTokens(Anasint.COLON); }
		public TerminalNode COLON(int i) {
			return getToken(Anasint.COLON, i);
		}
		public Type_declaration_listContext type_declaration_list() {
			return getRuleContext(Type_declaration_listContext.class,0);
		}
		public List<TerminalNode> SEMI() { return getTokens(Anasint.SEMI); }
		public TerminalNode SEMI(int i) {
			return getToken(Anasint.SEMI, i);
		}
		public TerminalNode INDIVIDUALS() { return getToken(Anasint.INDIVIDUALS, 0); }
		public Individual_declaration_listContext individual_declaration_list() {
			return getRuleContext(Individual_declaration_listContext.class,0);
		}
		public TerminalNode INSTRUCTIONS() { return getToken(Anasint.INSTRUCTIONS, 0); }
		public TerminalNode EOF() { return getToken(Anasint.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(16);
			match(PROGRAM);
			setState(17);
			match(TYPES);
			setState(18);
			match(COLON);
			setState(19);
			type_declaration_list();
			setState(20);
			match(SEMI);
			setState(21);
			match(INDIVIDUALS);
			setState(22);
			match(COLON);
			setState(23);
			individual_declaration_list();
			setState(24);
			match(SEMI);
			setState(25);
			match(INSTRUCTIONS);
			setState(26);
			match(COLON);
			setState(28); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(27);
				statement();
				}
				}
				setState(30); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 426432L) != 0) );
			setState(32);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Type_declaration_listContext extends ParserRuleContext {
		public List<TerminalNode> TYPE_ID() { return getTokens(Anasint.TYPE_ID); }
		public TerminalNode TYPE_ID(int i) {
			return getToken(Anasint.TYPE_ID, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Anasint.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Anasint.COMMA, i);
		}
		public Type_declaration_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_declaration_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterType_declaration_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitType_declaration_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitType_declaration_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_declaration_listContext type_declaration_list() throws RecognitionException {
		Type_declaration_listContext _localctx = new Type_declaration_listContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_type_declaration_list);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(34);
			match(TYPE_ID);
			setState(39);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(35);
				match(COMMA);
				setState(36);
				match(TYPE_ID);
				}
				}
				setState(41);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Individual_declaration_listContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(Anasint.ID); }
		public TerminalNode ID(int i) {
			return getToken(Anasint.ID, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Anasint.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Anasint.COMMA, i);
		}
		public Individual_declaration_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_individual_declaration_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterIndividual_declaration_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitIndividual_declaration_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitIndividual_declaration_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Individual_declaration_listContext individual_declaration_list() throws RecognitionException {
		Individual_declaration_listContext _localctx = new Individual_declaration_listContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_individual_declaration_list);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(42);
			match(ID);
			setState(47);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(43);
				match(COMMA);
				setState(44);
				match(ID);
				}
				}
				setState(49);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public TerminalNode SEMI() { return getToken(Anasint.SEMI, 0); }
		public AssignmentContext assignment() {
			return getRuleContext(AssignmentContext.class,0);
		}
		public AdditionContext addition() {
			return getRuleContext(AdditionContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_statement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(52);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				{
				setState(50);
				assignment();
				}
				break;
			case 2:
				{
				setState(51);
				addition();
				}
				break;
			}
			setState(54);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentContext extends ParserRuleContext {
		public TerminalNode EQ() { return getToken(Anasint.EQ, 0); }
		public Type_expressionContext type_expression() {
			return getRuleContext(Type_expressionContext.class,0);
		}
		public TerminalNode TYPE_ID() { return getToken(Anasint.TYPE_ID, 0); }
		public TerminalNode ID() { return getToken(Anasint.ID, 0); }
		public AssignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterAssignment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitAssignment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitAssignment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentContext assignment() throws RecognitionException {
		AssignmentContext _localctx = new AssignmentContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_assignment);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(56);
			_la = _input.LA(1);
			if ( !(_la==TYPE_ID || _la==ID) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(57);
			match(EQ);
			setState(58);
			type_expression();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AdditionContext extends ParserRuleContext {
		public Type_expressionContext type_expression() {
			return getRuleContext(Type_expressionContext.class,0);
		}
		public TerminalNode BELONGS() { return getToken(Anasint.BELONGS, 0); }
		public TerminalNode TYPE_ID() { return getToken(Anasint.TYPE_ID, 0); }
		public AdditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_addition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterAddition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitAddition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitAddition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AdditionContext addition() throws RecognitionException {
		AdditionContext _localctx = new AdditionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_addition);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(60);
			type_expression();
			setState(61);
			match(BELONGS);
			setState(62);
			match(TYPE_ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Type_expressionContext extends ParserRuleContext {
		public Type_expressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_expression; }
	 
		public Type_expressionContext() { }
		public void copyFrom(Type_expressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VariableExprContext extends Type_expressionContext {
		public TerminalNode ID() { return getToken(Anasint.ID, 0); }
		public VariableExprContext(Type_expressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterVariableExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitVariableExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitVariableExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NegationExprContext extends Type_expressionContext {
		public TerminalNode NEGATION() { return getToken(Anasint.NEGATION, 0); }
		public TerminalNode LPAREN() { return getToken(Anasint.LPAREN, 0); }
		public Type_expressionContext type_expression() {
			return getRuleContext(Type_expressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(Anasint.RPAREN, 0); }
		public NegationExprContext(Type_expressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterNegationExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitNegationExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitNegationExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EnumerationExprContext extends Type_expressionContext {
		public TerminalNode LBRACE() { return getToken(Anasint.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(Anasint.RBRACE, 0); }
		public Id_listContext id_list() {
			return getRuleContext(Id_listContext.class,0);
		}
		public EnumerationExprContext(Type_expressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterEnumerationExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitEnumerationExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitEnumerationExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IntersectionExprContext extends Type_expressionContext {
		public TerminalNode INTERSECTION() { return getToken(Anasint.INTERSECTION, 0); }
		public TerminalNode LPAREN() { return getToken(Anasint.LPAREN, 0); }
		public List<Type_expressionContext> type_expression() {
			return getRuleContexts(Type_expressionContext.class);
		}
		public Type_expressionContext type_expression(int i) {
			return getRuleContext(Type_expressionContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(Anasint.COMMA, 0); }
		public TerminalNode RPAREN() { return getToken(Anasint.RPAREN, 0); }
		public IntersectionExprContext(Type_expressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterIntersectionExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitIntersectionExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitIntersectionExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UnionExprContext extends Type_expressionContext {
		public TerminalNode UNION() { return getToken(Anasint.UNION, 0); }
		public TerminalNode LPAREN() { return getToken(Anasint.LPAREN, 0); }
		public List<Type_expressionContext> type_expression() {
			return getRuleContexts(Type_expressionContext.class);
		}
		public Type_expressionContext type_expression(int i) {
			return getRuleContext(Type_expressionContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(Anasint.COMMA, 0); }
		public TerminalNode RPAREN() { return getToken(Anasint.RPAREN, 0); }
		public UnionExprContext(Type_expressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterUnionExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitUnionExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitUnionExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NamedTypeExprContext extends Type_expressionContext {
		public TerminalNode TYPE_ID() { return getToken(Anasint.TYPE_ID, 0); }
		public NamedTypeExprContext(Type_expressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterNamedTypeExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitNamedTypeExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitNamedTypeExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_expressionContext type_expression() throws RecognitionException {
		Type_expressionContext _localctx = new Type_expressionContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_type_expression);
		int _la;
		try {
			setState(90);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NEGATION:
				_localctx = new NegationExprContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(64);
				match(NEGATION);
				setState(65);
				match(LPAREN);
				setState(66);
				type_expression();
				setState(67);
				match(RPAREN);
				}
				break;
			case INTERSECTION:
				_localctx = new IntersectionExprContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(69);
				match(INTERSECTION);
				setState(70);
				match(LPAREN);
				setState(71);
				type_expression();
				setState(72);
				match(COMMA);
				setState(73);
				type_expression();
				setState(74);
				match(RPAREN);
				}
				break;
			case UNION:
				_localctx = new UnionExprContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(76);
				match(UNION);
				setState(77);
				match(LPAREN);
				setState(78);
				type_expression();
				setState(79);
				match(COMMA);
				setState(80);
				type_expression();
				setState(81);
				match(RPAREN);
				}
				break;
			case LBRACE:
				_localctx = new EnumerationExprContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(83);
				match(LBRACE);
				setState(85);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ID) {
					{
					setState(84);
					id_list();
					}
				}

				setState(87);
				match(RBRACE);
				}
				break;
			case TYPE_ID:
				_localctx = new NamedTypeExprContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(88);
				match(TYPE_ID);
				}
				break;
			case ID:
				_localctx = new VariableExprContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(89);
				match(ID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Id_listContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(Anasint.ID); }
		public TerminalNode ID(int i) {
			return getToken(Anasint.ID, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Anasint.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Anasint.COMMA, i);
		}
		public Id_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_id_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterId_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitId_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitId_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Id_listContext id_list() throws RecognitionException {
		Id_listContext _localctx = new Id_listContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_id_list);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(92);
			match(ID);
			setState(97);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(93);
				match(COMMA);
				setState(94);
				match(ID);
				}
				}
				setState(99);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0014e\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0004"+
		"\u0000\u001d\b\u0000\u000b\u0000\f\u0000\u001e\u0001\u0000\u0001\u0000"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001&\b\u0001\n\u0001\f\u0001"+
		")\t\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002.\b\u0002\n\u0002"+
		"\f\u00021\t\u0002\u0001\u0003\u0001\u0003\u0003\u00035\b\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0003\u0006V\b\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006"+
		"[\b\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0005\u0007`\b\u0007\n\u0007"+
		"\f\u0007c\t\u0007\u0001\u0007\u0000\u0000\b\u0000\u0002\u0004\u0006\b"+
		"\n\f\u000e\u0000\u0001\u0001\u0000\u0011\u0012g\u0000\u0010\u0001\u0000"+
		"\u0000\u0000\u0002\"\u0001\u0000\u0000\u0000\u0004*\u0001\u0000\u0000"+
		"\u0000\u00064\u0001\u0000\u0000\u0000\b8\u0001\u0000\u0000\u0000\n<\u0001"+
		"\u0000\u0000\u0000\fZ\u0001\u0000\u0000\u0000\u000e\\\u0001\u0000\u0000"+
		"\u0000\u0010\u0011\u0005\u0001\u0000\u0000\u0011\u0012\u0005\u0002\u0000"+
		"\u0000\u0012\u0013\u0005\n\u0000\u0000\u0013\u0014\u0003\u0002\u0001\u0000"+
		"\u0014\u0015\u0005\t\u0000\u0000\u0015\u0016\u0005\u0003\u0000\u0000\u0016"+
		"\u0017\u0005\n\u0000\u0000\u0017\u0018\u0003\u0004\u0002\u0000\u0018\u0019"+
		"\u0005\t\u0000\u0000\u0019\u001a\u0005\u0004\u0000\u0000\u001a\u001c\u0005"+
		"\n\u0000\u0000\u001b\u001d\u0003\u0006\u0003\u0000\u001c\u001b\u0001\u0000"+
		"\u0000\u0000\u001d\u001e\u0001\u0000\u0000\u0000\u001e\u001c\u0001\u0000"+
		"\u0000\u0000\u001e\u001f\u0001\u0000\u0000\u0000\u001f \u0001\u0000\u0000"+
		"\u0000 !\u0005\u0000\u0000\u0001!\u0001\u0001\u0000\u0000\u0000\"\'\u0005"+
		"\u0011\u0000\u0000#$\u0005\u000b\u0000\u0000$&\u0005\u0011\u0000\u0000"+
		"%#\u0001\u0000\u0000\u0000&)\u0001\u0000\u0000\u0000\'%\u0001\u0000\u0000"+
		"\u0000\'(\u0001\u0000\u0000\u0000(\u0003\u0001\u0000\u0000\u0000)\'\u0001"+
		"\u0000\u0000\u0000*/\u0005\u0012\u0000\u0000+,\u0005\u000b\u0000\u0000"+
		",.\u0005\u0012\u0000\u0000-+\u0001\u0000\u0000\u0000.1\u0001\u0000\u0000"+
		"\u0000/-\u0001\u0000\u0000\u0000/0\u0001\u0000\u0000\u00000\u0005\u0001"+
		"\u0000\u0000\u00001/\u0001\u0000\u0000\u000025\u0003\b\u0004\u000035\u0003"+
		"\n\u0005\u000042\u0001\u0000\u0000\u000043\u0001\u0000\u0000\u000056\u0001"+
		"\u0000\u0000\u000067\u0005\t\u0000\u00007\u0007\u0001\u0000\u0000\u0000"+
		"89\u0007\u0000\u0000\u00009:\u0005\f\u0000\u0000:;\u0003\f\u0006\u0000"+
		";\t\u0001\u0000\u0000\u0000<=\u0003\f\u0006\u0000=>\u0005\u0005\u0000"+
		"\u0000>?\u0005\u0011\u0000\u0000?\u000b\u0001\u0000\u0000\u0000@A\u0005"+
		"\b\u0000\u0000AB\u0005\r\u0000\u0000BC\u0003\f\u0006\u0000CD\u0005\u000e"+
		"\u0000\u0000D[\u0001\u0000\u0000\u0000EF\u0005\u0007\u0000\u0000FG\u0005"+
		"\r\u0000\u0000GH\u0003\f\u0006\u0000HI\u0005\u000b\u0000\u0000IJ\u0003"+
		"\f\u0006\u0000JK\u0005\u000e\u0000\u0000K[\u0001\u0000\u0000\u0000LM\u0005"+
		"\u0006\u0000\u0000MN\u0005\r\u0000\u0000NO\u0003\f\u0006\u0000OP\u0005"+
		"\u000b\u0000\u0000PQ\u0003\f\u0006\u0000QR\u0005\u000e\u0000\u0000R[\u0001"+
		"\u0000\u0000\u0000SU\u0005\u000f\u0000\u0000TV\u0003\u000e\u0007\u0000"+
		"UT\u0001\u0000\u0000\u0000UV\u0001\u0000\u0000\u0000VW\u0001\u0000\u0000"+
		"\u0000W[\u0005\u0010\u0000\u0000X[\u0005\u0011\u0000\u0000Y[\u0005\u0012"+
		"\u0000\u0000Z@\u0001\u0000\u0000\u0000ZE\u0001\u0000\u0000\u0000ZL\u0001"+
		"\u0000\u0000\u0000ZS\u0001\u0000\u0000\u0000ZX\u0001\u0000\u0000\u0000"+
		"ZY\u0001\u0000\u0000\u0000[\r\u0001\u0000\u0000\u0000\\a\u0005\u0012\u0000"+
		"\u0000]^\u0005\u000b\u0000\u0000^`\u0005\u0012\u0000\u0000_]\u0001\u0000"+
		"\u0000\u0000`c\u0001\u0000\u0000\u0000a_\u0001\u0000\u0000\u0000ab\u0001"+
		"\u0000\u0000\u0000b\u000f\u0001\u0000\u0000\u0000ca\u0001\u0000\u0000"+
		"\u0000\u0007\u001e\'/4UZa";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}