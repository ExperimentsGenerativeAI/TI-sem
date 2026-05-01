// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/Gemini-2.5-pro/TI/src/Anasint.g4 by ANTLR 4.13.2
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
		BLANK=1, TAB=2, EOL=3, PROGRAM=4, TYPES=5, INDIVIDUALS=6, INSTRUCTIONS=7, 
		BELONGS=8, INTERSECTION=9, UNION=10, NEGATION=11, TYPE=12, IDENT=13, OPENPAR=14, 
		CLOSEDPAR=15, OPENBRACKET=16, CLOSEDBRACKET=17, SEMICOLON=18, COLON=19, 
		COMMA=20, ASSIGN=21, BLOCK_COMMENT=22, LINE_COMMENT=23;
	public static final int
		RULE_program = 0, RULE_types = 1, RULE_type_list = 2, RULE_individuals = 3, 
		RULE_individual_list = 4, RULE_instructions = 5, RULE_instr_list = 6, 
		RULE_type = 7, RULE_named_type = 8, RULE_anonymous_type = 9, RULE_instruction = 10, 
		RULE_var_assignment = 11, RULE_type_assignment = 12, RULE_type_membership = 13;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "types", "type_list", "individuals", "individual_list", "instructions", 
			"instr_list", "type", "named_type", "anonymous_type", "instruction", 
			"var_assignment", "type_assignment", "type_membership"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "' '", "'\\t'", null, "'PROGRAM'", "'TYPES'", "'INDIVIDUALS'", 
			"'INSTRUCTIONS'", "'belongs'", "'intersection'", "'union'", "'negation'", 
			null, null, "'('", "')'", "'{'", "'}'", "';'", "':'", "','", "'='"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "BLANK", "TAB", "EOL", "PROGRAM", "TYPES", "INDIVIDUALS", "INSTRUCTIONS", 
			"BELONGS", "INTERSECTION", "UNION", "NEGATION", "TYPE", "IDENT", "OPENPAR", 
			"CLOSEDPAR", "OPENBRACKET", "CLOSEDBRACKET", "SEMICOLON", "COLON", "COMMA", 
			"ASSIGN", "BLOCK_COMMENT", "LINE_COMMENT"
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
		public TypesContext types() {
			return getRuleContext(TypesContext.class,0);
		}
		public IndividualsContext individuals() {
			return getRuleContext(IndividualsContext.class,0);
		}
		public InstructionsContext instructions() {
			return getRuleContext(InstructionsContext.class,0);
		}
		public TerminalNode EOF() { return getToken(Anasint.EOF, 0); }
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
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(28);
			match(PROGRAM);
			setState(29);
			types();
			setState(30);
			individuals();
			setState(31);
			instructions();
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
	public static class TypesContext extends ParserRuleContext {
		public TerminalNode TYPES() { return getToken(Anasint.TYPES, 0); }
		public TerminalNode COLON() { return getToken(Anasint.COLON, 0); }
		public Type_listContext type_list() {
			return getRuleContext(Type_listContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Anasint.SEMICOLON, 0); }
		public TypesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_types; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterTypes(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitTypes(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitTypes(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypesContext types() throws RecognitionException {
		TypesContext _localctx = new TypesContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_types);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(34);
			match(TYPES);
			setState(35);
			match(COLON);
			setState(36);
			type_list();
			setState(37);
			match(SEMICOLON);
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
	public static class Type_listContext extends ParserRuleContext {
		public TerminalNode TYPE() { return getToken(Anasint.TYPE, 0); }
		public TerminalNode COMMA() { return getToken(Anasint.COMMA, 0); }
		public Type_listContext type_list() {
			return getRuleContext(Type_listContext.class,0);
		}
		public Type_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterType_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitType_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitType_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_listContext type_list() throws RecognitionException {
		Type_listContext _localctx = new Type_listContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_type_list);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(39);
			match(TYPE);
			setState(42);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(40);
				match(COMMA);
				setState(41);
				type_list();
				}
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
	public static class IndividualsContext extends ParserRuleContext {
		public TerminalNode INDIVIDUALS() { return getToken(Anasint.INDIVIDUALS, 0); }
		public TerminalNode COLON() { return getToken(Anasint.COLON, 0); }
		public Individual_listContext individual_list() {
			return getRuleContext(Individual_listContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Anasint.SEMICOLON, 0); }
		public IndividualsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_individuals; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterIndividuals(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitIndividuals(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitIndividuals(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IndividualsContext individuals() throws RecognitionException {
		IndividualsContext _localctx = new IndividualsContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_individuals);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(44);
			match(INDIVIDUALS);
			setState(45);
			match(COLON);
			setState(46);
			individual_list();
			setState(47);
			match(SEMICOLON);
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
	public static class Individual_listContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(Anasint.IDENT, 0); }
		public TerminalNode COMMA() { return getToken(Anasint.COMMA, 0); }
		public Individual_listContext individual_list() {
			return getRuleContext(Individual_listContext.class,0);
		}
		public Individual_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_individual_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterIndividual_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitIndividual_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitIndividual_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Individual_listContext individual_list() throws RecognitionException {
		Individual_listContext _localctx = new Individual_listContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_individual_list);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(49);
			match(IDENT);
			setState(52);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(50);
				match(COMMA);
				setState(51);
				individual_list();
				}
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
	public static class InstructionsContext extends ParserRuleContext {
		public TerminalNode INSTRUCTIONS() { return getToken(Anasint.INSTRUCTIONS, 0); }
		public TerminalNode COLON() { return getToken(Anasint.COLON, 0); }
		public Instr_listContext instr_list() {
			return getRuleContext(Instr_listContext.class,0);
		}
		public InstructionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instructions; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterInstructions(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitInstructions(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitInstructions(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstructionsContext instructions() throws RecognitionException {
		InstructionsContext _localctx = new InstructionsContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_instructions);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(54);
			match(INSTRUCTIONS);
			setState(55);
			match(COLON);
			setState(56);
			instr_list();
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
	public static class Instr_listContext extends ParserRuleContext {
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public Instr_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instr_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterInstr_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitInstr_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitInstr_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Instr_listContext instr_list() throws RecognitionException {
		Instr_listContext _localctx = new Instr_listContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_instr_list);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(61);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 81408L) != 0)) {
				{
				{
				setState(58);
				instruction();
				}
				}
				setState(63);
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
	public static class TypeContext extends ParserRuleContext {
		public Named_typeContext named_type() {
			return getRuleContext(Named_typeContext.class,0);
		}
		public Anonymous_typeContext anonymous_type() {
			return getRuleContext(Anonymous_typeContext.class,0);
		}
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_type);
		try {
			setState(66);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TYPE:
				enterOuterAlt(_localctx, 1);
				{
				setState(64);
				named_type();
				}
				break;
			case INTERSECTION:
			case UNION:
			case NEGATION:
			case IDENT:
			case OPENBRACKET:
				enterOuterAlt(_localctx, 2);
				{
				setState(65);
				anonymous_type();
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
	public static class Named_typeContext extends ParserRuleContext {
		public TerminalNode TYPE() { return getToken(Anasint.TYPE, 0); }
		public Named_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_named_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterNamed_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitNamed_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitNamed_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Named_typeContext named_type() throws RecognitionException {
		Named_typeContext _localctx = new Named_typeContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_named_type);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(68);
			match(TYPE);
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
	public static class Anonymous_typeContext extends ParserRuleContext {
		public TerminalNode OPENBRACKET() { return getToken(Anasint.OPENBRACKET, 0); }
		public TerminalNode CLOSEDBRACKET() { return getToken(Anasint.CLOSEDBRACKET, 0); }
		public Individual_listContext individual_list() {
			return getRuleContext(Individual_listContext.class,0);
		}
		public TerminalNode IDENT() { return getToken(Anasint.IDENT, 0); }
		public TerminalNode NEGATION() { return getToken(Anasint.NEGATION, 0); }
		public TerminalNode OPENPAR() { return getToken(Anasint.OPENPAR, 0); }
		public List<TypeContext> type() {
			return getRuleContexts(TypeContext.class);
		}
		public TypeContext type(int i) {
			return getRuleContext(TypeContext.class,i);
		}
		public TerminalNode CLOSEDPAR() { return getToken(Anasint.CLOSEDPAR, 0); }
		public TerminalNode COMMA() { return getToken(Anasint.COMMA, 0); }
		public TerminalNode UNION() { return getToken(Anasint.UNION, 0); }
		public TerminalNode INTERSECTION() { return getToken(Anasint.INTERSECTION, 0); }
		public Anonymous_typeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_anonymous_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterAnonymous_type(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitAnonymous_type(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitAnonymous_type(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Anonymous_typeContext anonymous_type() throws RecognitionException {
		Anonymous_typeContext _localctx = new Anonymous_typeContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_anonymous_type);
		int _la;
		try {
			setState(88);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case OPENBRACKET:
				enterOuterAlt(_localctx, 1);
				{
				setState(70);
				match(OPENBRACKET);
				setState(72);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==IDENT) {
					{
					setState(71);
					individual_list();
					}
				}

				setState(74);
				match(CLOSEDBRACKET);
				}
				break;
			case IDENT:
				enterOuterAlt(_localctx, 2);
				{
				setState(75);
				match(IDENT);
				}
				break;
			case NEGATION:
				enterOuterAlt(_localctx, 3);
				{
				setState(76);
				match(NEGATION);
				setState(77);
				match(OPENPAR);
				setState(78);
				type();
				setState(79);
				match(CLOSEDPAR);
				}
				break;
			case INTERSECTION:
			case UNION:
				enterOuterAlt(_localctx, 4);
				{
				setState(81);
				_la = _input.LA(1);
				if ( !(_la==INTERSECTION || _la==UNION) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(82);
				match(OPENPAR);
				setState(83);
				type();
				setState(84);
				match(COMMA);
				setState(85);
				type();
				setState(86);
				match(CLOSEDPAR);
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
	public static class InstructionContext extends ParserRuleContext {
		public Var_assignmentContext var_assignment() {
			return getRuleContext(Var_assignmentContext.class,0);
		}
		public Type_assignmentContext type_assignment() {
			return getRuleContext(Type_assignmentContext.class,0);
		}
		public Type_membershipContext type_membership() {
			return getRuleContext(Type_membershipContext.class,0);
		}
		public InstructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instruction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterInstruction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitInstruction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitInstruction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstructionContext instruction() throws RecognitionException {
		InstructionContext _localctx = new InstructionContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_instruction);
		try {
			setState(93);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,6,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(90);
				var_assignment();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(91);
				type_assignment();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(92);
				type_membership();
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
	public static class Var_assignmentContext extends ParserRuleContext {
		public List<TerminalNode> IDENT() { return getTokens(Anasint.IDENT); }
		public TerminalNode IDENT(int i) {
			return getToken(Anasint.IDENT, i);
		}
		public TerminalNode ASSIGN() { return getToken(Anasint.ASSIGN, 0); }
		public TerminalNode SEMICOLON() { return getToken(Anasint.SEMICOLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public Var_assignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_var_assignment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterVar_assignment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitVar_assignment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitVar_assignment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Var_assignmentContext var_assignment() throws RecognitionException {
		Var_assignmentContext _localctx = new Var_assignmentContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_var_assignment);
		try {
			setState(104);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(95);
				match(IDENT);
				setState(96);
				match(ASSIGN);
				setState(97);
				match(IDENT);
				setState(98);
				match(SEMICOLON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(99);
				match(IDENT);
				setState(100);
				match(ASSIGN);
				setState(101);
				type();
				setState(102);
				match(SEMICOLON);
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
	public static class Type_assignmentContext extends ParserRuleContext {
		public Named_typeContext named_type() {
			return getRuleContext(Named_typeContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(Anasint.ASSIGN, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Anasint.SEMICOLON, 0); }
		public Type_assignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_assignment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterType_assignment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitType_assignment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitType_assignment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_assignmentContext type_assignment() throws RecognitionException {
		Type_assignmentContext _localctx = new Type_assignmentContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_type_assignment);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(106);
			named_type();
			setState(107);
			match(ASSIGN);
			setState(108);
			type();
			setState(109);
			match(SEMICOLON);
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
	public static class Type_membershipContext extends ParserRuleContext {
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode BELONGS() { return getToken(Anasint.BELONGS, 0); }
		public Named_typeContext named_type() {
			return getRuleContext(Named_typeContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Anasint.SEMICOLON, 0); }
		public Type_membershipContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_membership; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).enterType_membership(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AnasintListener ) ((AnasintListener)listener).exitType_membership(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AnasintVisitor ) return ((AnasintVisitor<? extends T>)visitor).visitType_membership(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_membershipContext type_membership() throws RecognitionException {
		Type_membershipContext _localctx = new Type_membershipContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_type_membership);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(111);
			type();
			setState(112);
			match(BELONGS);
			setState(113);
			named_type();
			setState(114);
			match(SEMICOLON);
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
		"\u0004\u0001\u0017u\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002+\b\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0003\u00045\b\u0004\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0006\u0005\u0006<\b\u0006\n\u0006\f\u0006"+
		"?\t\u0006\u0001\u0007\u0001\u0007\u0003\u0007C\b\u0007\u0001\b\u0001\b"+
		"\u0001\t\u0001\t\u0003\tI\b\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t"+
		"\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0003\tY\b\t\u0001\n\u0001\n\u0001\n\u0003\n^\b\n\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0003\u000bi\b\u000b\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0000\u0000"+
		"\u000e\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018"+
		"\u001a\u0000\u0001\u0001\u0000\t\nq\u0000\u001c\u0001\u0000\u0000\u0000"+
		"\u0002\"\u0001\u0000\u0000\u0000\u0004\'\u0001\u0000\u0000\u0000\u0006"+
		",\u0001\u0000\u0000\u0000\b1\u0001\u0000\u0000\u0000\n6\u0001\u0000\u0000"+
		"\u0000\f=\u0001\u0000\u0000\u0000\u000eB\u0001\u0000\u0000\u0000\u0010"+
		"D\u0001\u0000\u0000\u0000\u0012X\u0001\u0000\u0000\u0000\u0014]\u0001"+
		"\u0000\u0000\u0000\u0016h\u0001\u0000\u0000\u0000\u0018j\u0001\u0000\u0000"+
		"\u0000\u001ao\u0001\u0000\u0000\u0000\u001c\u001d\u0005\u0004\u0000\u0000"+
		"\u001d\u001e\u0003\u0002\u0001\u0000\u001e\u001f\u0003\u0006\u0003\u0000"+
		"\u001f \u0003\n\u0005\u0000 !\u0005\u0000\u0000\u0001!\u0001\u0001\u0000"+
		"\u0000\u0000\"#\u0005\u0005\u0000\u0000#$\u0005\u0013\u0000\u0000$%\u0003"+
		"\u0004\u0002\u0000%&\u0005\u0012\u0000\u0000&\u0003\u0001\u0000\u0000"+
		"\u0000\'*\u0005\f\u0000\u0000()\u0005\u0014\u0000\u0000)+\u0003\u0004"+
		"\u0002\u0000*(\u0001\u0000\u0000\u0000*+\u0001\u0000\u0000\u0000+\u0005"+
		"\u0001\u0000\u0000\u0000,-\u0005\u0006\u0000\u0000-.\u0005\u0013\u0000"+
		"\u0000./\u0003\b\u0004\u0000/0\u0005\u0012\u0000\u00000\u0007\u0001\u0000"+
		"\u0000\u000014\u0005\r\u0000\u000023\u0005\u0014\u0000\u000035\u0003\b"+
		"\u0004\u000042\u0001\u0000\u0000\u000045\u0001\u0000\u0000\u00005\t\u0001"+
		"\u0000\u0000\u000067\u0005\u0007\u0000\u000078\u0005\u0013\u0000\u0000"+
		"89\u0003\f\u0006\u00009\u000b\u0001\u0000\u0000\u0000:<\u0003\u0014\n"+
		"\u0000;:\u0001\u0000\u0000\u0000<?\u0001\u0000\u0000\u0000=;\u0001\u0000"+
		"\u0000\u0000=>\u0001\u0000\u0000\u0000>\r\u0001\u0000\u0000\u0000?=\u0001"+
		"\u0000\u0000\u0000@C\u0003\u0010\b\u0000AC\u0003\u0012\t\u0000B@\u0001"+
		"\u0000\u0000\u0000BA\u0001\u0000\u0000\u0000C\u000f\u0001\u0000\u0000"+
		"\u0000DE\u0005\f\u0000\u0000E\u0011\u0001\u0000\u0000\u0000FH\u0005\u0010"+
		"\u0000\u0000GI\u0003\b\u0004\u0000HG\u0001\u0000\u0000\u0000HI\u0001\u0000"+
		"\u0000\u0000IJ\u0001\u0000\u0000\u0000JY\u0005\u0011\u0000\u0000KY\u0005"+
		"\r\u0000\u0000LM\u0005\u000b\u0000\u0000MN\u0005\u000e\u0000\u0000NO\u0003"+
		"\u000e\u0007\u0000OP\u0005\u000f\u0000\u0000PY\u0001\u0000\u0000\u0000"+
		"QR\u0007\u0000\u0000\u0000RS\u0005\u000e\u0000\u0000ST\u0003\u000e\u0007"+
		"\u0000TU\u0005\u0014\u0000\u0000UV\u0003\u000e\u0007\u0000VW\u0005\u000f"+
		"\u0000\u0000WY\u0001\u0000\u0000\u0000XF\u0001\u0000\u0000\u0000XK\u0001"+
		"\u0000\u0000\u0000XL\u0001\u0000\u0000\u0000XQ\u0001\u0000\u0000\u0000"+
		"Y\u0013\u0001\u0000\u0000\u0000Z^\u0003\u0016\u000b\u0000[^\u0003\u0018"+
		"\f\u0000\\^\u0003\u001a\r\u0000]Z\u0001\u0000\u0000\u0000][\u0001\u0000"+
		"\u0000\u0000]\\\u0001\u0000\u0000\u0000^\u0015\u0001\u0000\u0000\u0000"+
		"_`\u0005\r\u0000\u0000`a\u0005\u0015\u0000\u0000ab\u0005\r\u0000\u0000"+
		"bi\u0005\u0012\u0000\u0000cd\u0005\r\u0000\u0000de\u0005\u0015\u0000\u0000"+
		"ef\u0003\u000e\u0007\u0000fg\u0005\u0012\u0000\u0000gi\u0001\u0000\u0000"+
		"\u0000h_\u0001\u0000\u0000\u0000hc\u0001\u0000\u0000\u0000i\u0017\u0001"+
		"\u0000\u0000\u0000jk\u0003\u0010\b\u0000kl\u0005\u0015\u0000\u0000lm\u0003"+
		"\u000e\u0007\u0000mn\u0005\u0012\u0000\u0000n\u0019\u0001\u0000\u0000"+
		"\u0000op\u0003\u000e\u0007\u0000pq\u0005\b\u0000\u0000qr\u0003\u0010\b"+
		"\u0000rs\u0005\u0012\u0000\u0000s\u001b\u0001\u0000\u0000\u0000\b*4=B"+
		"HX]h";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}