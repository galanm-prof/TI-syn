// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Parser/Gemini-2.5-pro/TI/src/Anasint2.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class Anasint2 extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		PROGRAM=1, TYPES=2, INDIVIDUALS=3, INSTRUCTIONS=4, BELONGS=5, UNION=6, 
		INTERSECTION=7, NEGATION=8, TYPE_ID=9, ID=10, ASSIGN=11, SEMI=12, COLON=13, 
		L_BRACE=14, R_BRACE=15, L_PAREN=16, R_PAREN=17, COMMA=18, WS=19, COMMENT=20;
	public static final int
		RULE_program = 0, RULE_type_declaration = 1, RULE_individual_declaration = 2, 
		RULE_instructions_section = 3, RULE_type_id_list = 4, RULE_id_list = 5, 
		RULE_statement = 6, RULE_expression = 7, RULE_type_expression = 8, RULE_element_list = 9;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "type_declaration", "individual_declaration", "instructions_section", 
			"type_id_list", "id_list", "statement", "expression", "type_expression", 
			"element_list"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'PROGRAM'", "'TYPES'", "'INDIVIDUALS'", "'INSTRUCTIONS'", "'belongs'", 
			"'union'", "'intersection'", "'negation'", null, null, "'='", "';'", 
			"':'", "'{'", "'}'", "'('", "')'", "','"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "PROGRAM", "TYPES", "INDIVIDUALS", "INSTRUCTIONS", "BELONGS", "UNION", 
			"INTERSECTION", "NEGATION", "TYPE_ID", "ID", "ASSIGN", "SEMI", "COLON", 
			"L_BRACE", "R_BRACE", "L_PAREN", "R_PAREN", "COMMA", "WS", "COMMENT"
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
	public String getGrammarFileName() { return "Anasint2.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public Anasint2(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode PROGRAM() { return getToken(Anasint2.PROGRAM, 0); }
		public Type_declarationContext type_declaration() {
			return getRuleContext(Type_declarationContext.class,0);
		}
		public List<TerminalNode> SEMI() { return getTokens(Anasint2.SEMI); }
		public TerminalNode SEMI(int i) {
			return getToken(Anasint2.SEMI, i);
		}
		public Individual_declarationContext individual_declaration() {
			return getRuleContext(Individual_declarationContext.class,0);
		}
		public Instructions_sectionContext instructions_section() {
			return getRuleContext(Instructions_sectionContext.class,0);
		}
		public TerminalNode EOF() { return getToken(Anasint2.EOF, 0); }
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(20);
			match(PROGRAM);
			setState(21);
			type_declaration();
			setState(22);
			match(SEMI);
			setState(23);
			individual_declaration();
			setState(24);
			match(SEMI);
			setState(25);
			instructions_section();
			setState(26);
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
	public static class Type_declarationContext extends ParserRuleContext {
		public TerminalNode TYPES() { return getToken(Anasint2.TYPES, 0); }
		public TerminalNode COLON() { return getToken(Anasint2.COLON, 0); }
		public Type_id_listContext type_id_list() {
			return getRuleContext(Type_id_listContext.class,0);
		}
		public Type_declarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_declaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterType_declaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitType_declaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitType_declaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_declarationContext type_declaration() throws RecognitionException {
		Type_declarationContext _localctx = new Type_declarationContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_type_declaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(28);
			match(TYPES);
			setState(29);
			match(COLON);
			setState(30);
			type_id_list();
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
	public static class Individual_declarationContext extends ParserRuleContext {
		public TerminalNode INDIVIDUALS() { return getToken(Anasint2.INDIVIDUALS, 0); }
		public TerminalNode COLON() { return getToken(Anasint2.COLON, 0); }
		public Id_listContext id_list() {
			return getRuleContext(Id_listContext.class,0);
		}
		public Individual_declarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_individual_declaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterIndividual_declaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitIndividual_declaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitIndividual_declaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Individual_declarationContext individual_declaration() throws RecognitionException {
		Individual_declarationContext _localctx = new Individual_declarationContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_individual_declaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(32);
			match(INDIVIDUALS);
			setState(33);
			match(COLON);
			setState(34);
			id_list();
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
	public static class Instructions_sectionContext extends ParserRuleContext {
		public TerminalNode INSTRUCTIONS() { return getToken(Anasint2.INSTRUCTIONS, 0); }
		public TerminalNode COLON() { return getToken(Anasint2.COLON, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public Instructions_sectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instructions_section; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterInstructions_section(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitInstructions_section(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitInstructions_section(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Instructions_sectionContext instructions_section() throws RecognitionException {
		Instructions_sectionContext _localctx = new Instructions_sectionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_instructions_section);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(36);
			match(INSTRUCTIONS);
			setState(37);
			match(COLON);
			setState(41);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 18368L) != 0)) {
				{
				{
				setState(38);
				statement();
				}
				}
				setState(43);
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
	public static class Type_id_listContext extends ParserRuleContext {
		public List<TerminalNode> TYPE_ID() { return getTokens(Anasint2.TYPE_ID); }
		public TerminalNode TYPE_ID(int i) {
			return getToken(Anasint2.TYPE_ID, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Anasint2.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Anasint2.COMMA, i);
		}
		public Type_id_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_id_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterType_id_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitType_id_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitType_id_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_id_listContext type_id_list() throws RecognitionException {
		Type_id_listContext _localctx = new Type_id_listContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_type_id_list);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(44);
			match(TYPE_ID);
			setState(49);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(45);
				match(COMMA);
				setState(46);
				match(TYPE_ID);
				}
				}
				setState(51);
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
	public static class Id_listContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(Anasint2.ID); }
		public TerminalNode ID(int i) {
			return getToken(Anasint2.ID, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Anasint2.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Anasint2.COMMA, i);
		}
		public Id_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_id_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterId_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitId_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitId_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Id_listContext id_list() throws RecognitionException {
		Id_listContext _localctx = new Id_listContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_id_list);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(52);
			match(ID);
			setState(57);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(53);
				match(COMMA);
				setState(54);
				match(ID);
				}
				}
				setState(59);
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
		public TerminalNode ID() { return getToken(Anasint2.ID, 0); }
		public TerminalNode ASSIGN() { return getToken(Anasint2.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(Anasint2.SEMI, 0); }
		public Type_expressionContext type_expression() {
			return getRuleContext(Type_expressionContext.class,0);
		}
		public TerminalNode BELONGS() { return getToken(Anasint2.BELONGS, 0); }
		public TerminalNode TYPE_ID() { return getToken(Anasint2.TYPE_ID, 0); }
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_statement);
		try {
			setState(75);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(60);
				match(ID);
				setState(61);
				match(ASSIGN);
				setState(62);
				expression();
				setState(63);
				match(SEMI);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(65);
				type_expression();
				setState(66);
				match(BELONGS);
				setState(67);
				match(TYPE_ID);
				setState(68);
				match(SEMI);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(70);
				match(TYPE_ID);
				setState(71);
				match(ASSIGN);
				setState(72);
				type_expression();
				setState(73);
				match(SEMI);
				}
				break;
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
	public static class ExpressionContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(Anasint2.ID, 0); }
		public Type_expressionContext type_expression() {
			return getRuleContext(Type_expressionContext.class,0);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_expression);
		try {
			setState(79);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(77);
				match(ID);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(78);
				type_expression();
				}
				break;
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
		public TerminalNode TYPE_ID() { return getToken(Anasint2.TYPE_ID, 0); }
		public TerminalNode ID() { return getToken(Anasint2.ID, 0); }
		public TerminalNode L_BRACE() { return getToken(Anasint2.L_BRACE, 0); }
		public TerminalNode R_BRACE() { return getToken(Anasint2.R_BRACE, 0); }
		public Element_listContext element_list() {
			return getRuleContext(Element_listContext.class,0);
		}
		public TerminalNode UNION() { return getToken(Anasint2.UNION, 0); }
		public TerminalNode L_PAREN() { return getToken(Anasint2.L_PAREN, 0); }
		public List<Type_expressionContext> type_expression() {
			return getRuleContexts(Type_expressionContext.class);
		}
		public Type_expressionContext type_expression(int i) {
			return getRuleContext(Type_expressionContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(Anasint2.COMMA, 0); }
		public TerminalNode R_PAREN() { return getToken(Anasint2.R_PAREN, 0); }
		public TerminalNode INTERSECTION() { return getToken(Anasint2.INTERSECTION, 0); }
		public TerminalNode NEGATION() { return getToken(Anasint2.NEGATION, 0); }
		public Type_expressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterType_expression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitType_expression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitType_expression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_expressionContext type_expression() throws RecognitionException {
		Type_expressionContext _localctx = new Type_expressionContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_type_expression);
		int _la;
		try {
			setState(107);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TYPE_ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(81);
				match(TYPE_ID);
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(82);
				match(ID);
				}
				break;
			case L_BRACE:
				enterOuterAlt(_localctx, 3);
				{
				setState(83);
				match(L_BRACE);
				setState(85);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ID) {
					{
					setState(84);
					element_list();
					}
				}

				setState(87);
				match(R_BRACE);
				}
				break;
			case UNION:
				enterOuterAlt(_localctx, 4);
				{
				setState(88);
				match(UNION);
				setState(89);
				match(L_PAREN);
				setState(90);
				type_expression();
				setState(91);
				match(COMMA);
				setState(92);
				type_expression();
				setState(93);
				match(R_PAREN);
				}
				break;
			case INTERSECTION:
				enterOuterAlt(_localctx, 5);
				{
				setState(95);
				match(INTERSECTION);
				setState(96);
				match(L_PAREN);
				setState(97);
				type_expression();
				setState(98);
				match(COMMA);
				setState(99);
				type_expression();
				setState(100);
				match(R_PAREN);
				}
				break;
			case NEGATION:
				enterOuterAlt(_localctx, 6);
				{
				setState(102);
				match(NEGATION);
				setState(103);
				match(L_PAREN);
				setState(104);
				type_expression();
				setState(105);
				match(R_PAREN);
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
	public static class Element_listContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(Anasint2.ID); }
		public TerminalNode ID(int i) {
			return getToken(Anasint2.ID, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Anasint2.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Anasint2.COMMA, i);
		}
		public Element_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_element_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterElement_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitElement_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitElement_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Element_listContext element_list() throws RecognitionException {
		Element_listContext _localctx = new Element_listContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_element_list);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(109);
			match(ID);
			setState(114);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(110);
				match(COMMA);
				setState(111);
				match(ID);
				}
				}
				setState(116);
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
		"\u0004\u0001\u0014v\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003(\b\u0003\n\u0003\f\u0003"+
		"+\t\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0005\u00040\b\u0004\n\u0004"+
		"\f\u00043\t\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0005\u00058\b\u0005"+
		"\n\u0005\f\u0005;\t\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006"+
		"L\b\u0006\u0001\u0007\u0001\u0007\u0003\u0007P\b\u0007\u0001\b\u0001\b"+
		"\u0001\b\u0001\b\u0003\bV\b\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b"+
		"\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003\bl\b\b\u0001"+
		"\t\u0001\t\u0001\t\u0005\tq\b\t\n\t\f\tt\t\t\u0001\t\u0000\u0000\n\u0000"+
		"\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0000\u0000x\u0000\u0014\u0001"+
		"\u0000\u0000\u0000\u0002\u001c\u0001\u0000\u0000\u0000\u0004 \u0001\u0000"+
		"\u0000\u0000\u0006$\u0001\u0000\u0000\u0000\b,\u0001\u0000\u0000\u0000"+
		"\n4\u0001\u0000\u0000\u0000\fK\u0001\u0000\u0000\u0000\u000eO\u0001\u0000"+
		"\u0000\u0000\u0010k\u0001\u0000\u0000\u0000\u0012m\u0001\u0000\u0000\u0000"+
		"\u0014\u0015\u0005\u0001\u0000\u0000\u0015\u0016\u0003\u0002\u0001\u0000"+
		"\u0016\u0017\u0005\f\u0000\u0000\u0017\u0018\u0003\u0004\u0002\u0000\u0018"+
		"\u0019\u0005\f\u0000\u0000\u0019\u001a\u0003\u0006\u0003\u0000\u001a\u001b"+
		"\u0005\u0000\u0000\u0001\u001b\u0001\u0001\u0000\u0000\u0000\u001c\u001d"+
		"\u0005\u0002\u0000\u0000\u001d\u001e\u0005\r\u0000\u0000\u001e\u001f\u0003"+
		"\b\u0004\u0000\u001f\u0003\u0001\u0000\u0000\u0000 !\u0005\u0003\u0000"+
		"\u0000!\"\u0005\r\u0000\u0000\"#\u0003\n\u0005\u0000#\u0005\u0001\u0000"+
		"\u0000\u0000$%\u0005\u0004\u0000\u0000%)\u0005\r\u0000\u0000&(\u0003\f"+
		"\u0006\u0000\'&\u0001\u0000\u0000\u0000(+\u0001\u0000\u0000\u0000)\'\u0001"+
		"\u0000\u0000\u0000)*\u0001\u0000\u0000\u0000*\u0007\u0001\u0000\u0000"+
		"\u0000+)\u0001\u0000\u0000\u0000,1\u0005\t\u0000\u0000-.\u0005\u0012\u0000"+
		"\u0000.0\u0005\t\u0000\u0000/-\u0001\u0000\u0000\u000003\u0001\u0000\u0000"+
		"\u00001/\u0001\u0000\u0000\u000012\u0001\u0000\u0000\u00002\t\u0001\u0000"+
		"\u0000\u000031\u0001\u0000\u0000\u000049\u0005\n\u0000\u000056\u0005\u0012"+
		"\u0000\u000068\u0005\n\u0000\u000075\u0001\u0000\u0000\u00008;\u0001\u0000"+
		"\u0000\u000097\u0001\u0000\u0000\u00009:\u0001\u0000\u0000\u0000:\u000b"+
		"\u0001\u0000\u0000\u0000;9\u0001\u0000\u0000\u0000<=\u0005\n\u0000\u0000"+
		"=>\u0005\u000b\u0000\u0000>?\u0003\u000e\u0007\u0000?@\u0005\f\u0000\u0000"+
		"@L\u0001\u0000\u0000\u0000AB\u0003\u0010\b\u0000BC\u0005\u0005\u0000\u0000"+
		"CD\u0005\t\u0000\u0000DE\u0005\f\u0000\u0000EL\u0001\u0000\u0000\u0000"+
		"FG\u0005\t\u0000\u0000GH\u0005\u000b\u0000\u0000HI\u0003\u0010\b\u0000"+
		"IJ\u0005\f\u0000\u0000JL\u0001\u0000\u0000\u0000K<\u0001\u0000\u0000\u0000"+
		"KA\u0001\u0000\u0000\u0000KF\u0001\u0000\u0000\u0000L\r\u0001\u0000\u0000"+
		"\u0000MP\u0005\n\u0000\u0000NP\u0003\u0010\b\u0000OM\u0001\u0000\u0000"+
		"\u0000ON\u0001\u0000\u0000\u0000P\u000f\u0001\u0000\u0000\u0000Ql\u0005"+
		"\t\u0000\u0000Rl\u0005\n\u0000\u0000SU\u0005\u000e\u0000\u0000TV\u0003"+
		"\u0012\t\u0000UT\u0001\u0000\u0000\u0000UV\u0001\u0000\u0000\u0000VW\u0001"+
		"\u0000\u0000\u0000Wl\u0005\u000f\u0000\u0000XY\u0005\u0006\u0000\u0000"+
		"YZ\u0005\u0010\u0000\u0000Z[\u0003\u0010\b\u0000[\\\u0005\u0012\u0000"+
		"\u0000\\]\u0003\u0010\b\u0000]^\u0005\u0011\u0000\u0000^l\u0001\u0000"+
		"\u0000\u0000_`\u0005\u0007\u0000\u0000`a\u0005\u0010\u0000\u0000ab\u0003"+
		"\u0010\b\u0000bc\u0005\u0012\u0000\u0000cd\u0003\u0010\b\u0000de\u0005"+
		"\u0011\u0000\u0000el\u0001\u0000\u0000\u0000fg\u0005\b\u0000\u0000gh\u0005"+
		"\u0010\u0000\u0000hi\u0003\u0010\b\u0000ij\u0005\u0011\u0000\u0000jl\u0001"+
		"\u0000\u0000\u0000kQ\u0001\u0000\u0000\u0000kR\u0001\u0000\u0000\u0000"+
		"kS\u0001\u0000\u0000\u0000kX\u0001\u0000\u0000\u0000k_\u0001\u0000\u0000"+
		"\u0000kf\u0001\u0000\u0000\u0000l\u0011\u0001\u0000\u0000\u0000mr\u0005"+
		"\n\u0000\u0000no\u0005\u0012\u0000\u0000oq\u0005\n\u0000\u0000pn\u0001"+
		"\u0000\u0000\u0000qt\u0001\u0000\u0000\u0000rp\u0001\u0000\u0000\u0000"+
		"rs\u0001\u0000\u0000\u0000s\u0013\u0001\u0000\u0000\u0000tr\u0001\u0000"+
		"\u0000\u0000\b)19KOUkr";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}