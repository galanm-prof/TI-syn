// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Parser/Gemini-2.5-pro/TI/src/Analex2.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class Analex2 extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		PROGRAM=1, TYPES=2, INDIVIDUALS=3, INSTRUCTIONS=4, BELONGS=5, UNION=6, 
		INTERSECTION=7, NEGATION=8, TYPE_ID=9, ID=10, ASSIGN=11, SEMI=12, COLON=13, 
		L_BRACE=14, R_BRACE=15, L_PAREN=16, R_PAREN=17, COMMA=18, WS=19, COMMENT=20;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"PROGRAM", "TYPES", "INDIVIDUALS", "INSTRUCTIONS", "BELONGS", "UNION", 
			"INTERSECTION", "NEGATION", "TYPE_ID", "ID", "ASSIGN", "SEMI", "COLON", 
			"L_BRACE", "R_BRACE", "L_PAREN", "R_PAREN", "COMMA", "WS", "COMMENT"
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


	public Analex2(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "Analex2.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u0014\u00a4\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011"+
		"\u0002\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\b\u0001\b\u0005\bw\b\b\n\b\f\bz\t\b\u0001\t\u0001\t"+
		"\u0005\t~\b\t\n\t\f\t\u0081\t\t\u0001\n\u0001\n\u0001\u000b\u0001\u000b"+
		"\u0001\f\u0001\f\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000f\u0001"+
		"\u000f\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0012\u0004"+
		"\u0012\u0094\b\u0012\u000b\u0012\f\u0012\u0095\u0001\u0012\u0001\u0012"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0005\u0013\u009e\b\u0013"+
		"\n\u0013\f\u0013\u00a1\t\u0013\u0001\u0013\u0001\u0013\u0000\u0000\u0014"+
		"\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r"+
		"\u0007\u000f\b\u0011\t\u0013\n\u0015\u000b\u0017\f\u0019\r\u001b\u000e"+
		"\u001d\u000f\u001f\u0010!\u0011#\u0012%\u0013\'\u0014\u0001\u0000\u0005"+
		"\u0001\u0000AZ\u0003\u000009AZaz\u0001\u0000az\u0003\u0000\t\n\r\r  \u0002"+
		"\u0000\n\n\r\r\u00a7\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001"+
		"\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007\u0001"+
		"\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b\u0001\u0000"+
		"\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001\u0000\u0000"+
		"\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013\u0001\u0000\u0000"+
		"\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017\u0001\u0000\u0000"+
		"\u0000\u0000\u0019\u0001\u0000\u0000\u0000\u0000\u001b\u0001\u0000\u0000"+
		"\u0000\u0000\u001d\u0001\u0000\u0000\u0000\u0000\u001f\u0001\u0000\u0000"+
		"\u0000\u0000!\u0001\u0000\u0000\u0000\u0000#\u0001\u0000\u0000\u0000\u0000"+
		"%\u0001\u0000\u0000\u0000\u0000\'\u0001\u0000\u0000\u0000\u0001)\u0001"+
		"\u0000\u0000\u0000\u00031\u0001\u0000\u0000\u0000\u00057\u0001\u0000\u0000"+
		"\u0000\u0007C\u0001\u0000\u0000\u0000\tP\u0001\u0000\u0000\u0000\u000b"+
		"X\u0001\u0000\u0000\u0000\r^\u0001\u0000\u0000\u0000\u000fk\u0001\u0000"+
		"\u0000\u0000\u0011t\u0001\u0000\u0000\u0000\u0013{\u0001\u0000\u0000\u0000"+
		"\u0015\u0082\u0001\u0000\u0000\u0000\u0017\u0084\u0001\u0000\u0000\u0000"+
		"\u0019\u0086\u0001\u0000\u0000\u0000\u001b\u0088\u0001\u0000\u0000\u0000"+
		"\u001d\u008a\u0001\u0000\u0000\u0000\u001f\u008c\u0001\u0000\u0000\u0000"+
		"!\u008e\u0001\u0000\u0000\u0000#\u0090\u0001\u0000\u0000\u0000%\u0093"+
		"\u0001\u0000\u0000\u0000\'\u0099\u0001\u0000\u0000\u0000)*\u0005P\u0000"+
		"\u0000*+\u0005R\u0000\u0000+,\u0005O\u0000\u0000,-\u0005G\u0000\u0000"+
		"-.\u0005R\u0000\u0000./\u0005A\u0000\u0000/0\u0005M\u0000\u00000\u0002"+
		"\u0001\u0000\u0000\u000012\u0005T\u0000\u000023\u0005Y\u0000\u000034\u0005"+
		"P\u0000\u000045\u0005E\u0000\u000056\u0005S\u0000\u00006\u0004\u0001\u0000"+
		"\u0000\u000078\u0005I\u0000\u000089\u0005N\u0000\u00009:\u0005D\u0000"+
		"\u0000:;\u0005I\u0000\u0000;<\u0005V\u0000\u0000<=\u0005I\u0000\u0000"+
		"=>\u0005D\u0000\u0000>?\u0005U\u0000\u0000?@\u0005A\u0000\u0000@A\u0005"+
		"L\u0000\u0000AB\u0005S\u0000\u0000B\u0006\u0001\u0000\u0000\u0000CD\u0005"+
		"I\u0000\u0000DE\u0005N\u0000\u0000EF\u0005S\u0000\u0000FG\u0005T\u0000"+
		"\u0000GH\u0005R\u0000\u0000HI\u0005U\u0000\u0000IJ\u0005C\u0000\u0000"+
		"JK\u0005T\u0000\u0000KL\u0005I\u0000\u0000LM\u0005O\u0000\u0000MN\u0005"+
		"N\u0000\u0000NO\u0005S\u0000\u0000O\b\u0001\u0000\u0000\u0000PQ\u0005"+
		"b\u0000\u0000QR\u0005e\u0000\u0000RS\u0005l\u0000\u0000ST\u0005o\u0000"+
		"\u0000TU\u0005n\u0000\u0000UV\u0005g\u0000\u0000VW\u0005s\u0000\u0000"+
		"W\n\u0001\u0000\u0000\u0000XY\u0005u\u0000\u0000YZ\u0005n\u0000\u0000"+
		"Z[\u0005i\u0000\u0000[\\\u0005o\u0000\u0000\\]\u0005n\u0000\u0000]\f\u0001"+
		"\u0000\u0000\u0000^_\u0005i\u0000\u0000_`\u0005n\u0000\u0000`a\u0005t"+
		"\u0000\u0000ab\u0005e\u0000\u0000bc\u0005r\u0000\u0000cd\u0005s\u0000"+
		"\u0000de\u0005e\u0000\u0000ef\u0005c\u0000\u0000fg\u0005t\u0000\u0000"+
		"gh\u0005i\u0000\u0000hi\u0005o\u0000\u0000ij\u0005n\u0000\u0000j\u000e"+
		"\u0001\u0000\u0000\u0000kl\u0005n\u0000\u0000lm\u0005e\u0000\u0000mn\u0005"+
		"g\u0000\u0000no\u0005a\u0000\u0000op\u0005t\u0000\u0000pq\u0005i\u0000"+
		"\u0000qr\u0005o\u0000\u0000rs\u0005n\u0000\u0000s\u0010\u0001\u0000\u0000"+
		"\u0000tx\u0007\u0000\u0000\u0000uw\u0007\u0001\u0000\u0000vu\u0001\u0000"+
		"\u0000\u0000wz\u0001\u0000\u0000\u0000xv\u0001\u0000\u0000\u0000xy\u0001"+
		"\u0000\u0000\u0000y\u0012\u0001\u0000\u0000\u0000zx\u0001\u0000\u0000"+
		"\u0000{\u007f\u0007\u0002\u0000\u0000|~\u0007\u0001\u0000\u0000}|\u0001"+
		"\u0000\u0000\u0000~\u0081\u0001\u0000\u0000\u0000\u007f}\u0001\u0000\u0000"+
		"\u0000\u007f\u0080\u0001\u0000\u0000\u0000\u0080\u0014\u0001\u0000\u0000"+
		"\u0000\u0081\u007f\u0001\u0000\u0000\u0000\u0082\u0083\u0005=\u0000\u0000"+
		"\u0083\u0016\u0001\u0000\u0000\u0000\u0084\u0085\u0005;\u0000\u0000\u0085"+
		"\u0018\u0001\u0000\u0000\u0000\u0086\u0087\u0005:\u0000\u0000\u0087\u001a"+
		"\u0001\u0000\u0000\u0000\u0088\u0089\u0005{\u0000\u0000\u0089\u001c\u0001"+
		"\u0000\u0000\u0000\u008a\u008b\u0005}\u0000\u0000\u008b\u001e\u0001\u0000"+
		"\u0000\u0000\u008c\u008d\u0005(\u0000\u0000\u008d \u0001\u0000\u0000\u0000"+
		"\u008e\u008f\u0005)\u0000\u0000\u008f\"\u0001\u0000\u0000\u0000\u0090"+
		"\u0091\u0005,\u0000\u0000\u0091$\u0001\u0000\u0000\u0000\u0092\u0094\u0007"+
		"\u0003\u0000\u0000\u0093\u0092\u0001\u0000\u0000\u0000\u0094\u0095\u0001"+
		"\u0000\u0000\u0000\u0095\u0093\u0001\u0000\u0000\u0000\u0095\u0096\u0001"+
		"\u0000\u0000\u0000\u0096\u0097\u0001\u0000\u0000\u0000\u0097\u0098\u0006"+
		"\u0012\u0000\u0000\u0098&\u0001\u0000\u0000\u0000\u0099\u009a\u0005/\u0000"+
		"\u0000\u009a\u009b\u0005/\u0000\u0000\u009b\u009f\u0001\u0000\u0000\u0000"+
		"\u009c\u009e\b\u0004\u0000\u0000\u009d\u009c\u0001\u0000\u0000\u0000\u009e"+
		"\u00a1\u0001\u0000\u0000\u0000\u009f\u009d\u0001\u0000\u0000\u0000\u009f"+
		"\u00a0\u0001\u0000\u0000\u0000\u00a0\u00a2\u0001\u0000\u0000\u0000\u00a1"+
		"\u009f\u0001\u0000\u0000\u0000\u00a2\u00a3\u0006\u0013\u0000\u0000\u00a3"+
		"(\u0001\u0000\u0000\u0000\u0005\u0000x\u007f\u0095\u009f\u0001\u0006\u0000"+
		"\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}