// Generated from /media/prachurja/New Volume/3-1_E/CSE 310/Github/Offline_4/2105150/2105150_CSE_310_Offline_4/C8086Parser.g4 by ANTLR 4.13.1

    #include <iostream>
    #include <fstream>
    #include <string>
    #include <cstdlib>
    #include "C8086Lexer.h"
	#include "str_list.cpp"
	#include "2105150_scope_table.hpp"
	
    extern std::ofstream parserLogFile;
    extern std::ofstream errorFile;
	extern SymbolTable st;
    extern int syntaxErrorCount;
	extern std::vector<std::pair<std::string,std::string>> variables;
	extern std::vector<std::pair<std::string,std::string>> variables2;
	extern std::vector<std::vector<std::string>> var_dl;
	extern std::ofstream asmFIle;

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class C8086Parser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		LINE_COMMENT=1, BLOCK_COMMENT=2, STRING=3, WS=4, IF=5, ELSE=6, FOR=7, 
		FORIN=8, FOREACH=9, WHILE=10, PRINTLN=11, RETURN=12, INT=13, FLOAT=14, 
		VOID=15, LPAREN=16, RPAREN=17, LCURL=18, RCURL=19, LTHIRD=20, RTHIRD=21, 
		SEMICOLON=22, COMMA=23, ADDOP=24, SUBOP=25, MULOP=26, INCOP=27, DECOP=28, 
		NOT=29, RELOP=30, LOGICOP=31, ASSIGNOP=32, IN=33, TO=34, ID=35, CONST_INT=36, 
		CONST_FLOAT=37;
	public static final int
		RULE_start = 0, RULE_program = 1, RULE_unit = 2, RULE_func_declaration = 3, 
		RULE_func_definition = 4, RULE_parameter_list = 5, RULE_compound_statement = 6, 
		RULE_var_declaration = 7, RULE_declaration_list_err = 8, RULE_type_specifier = 9, 
		RULE_declaration_list = 10, RULE_statements = 11, RULE_statement = 12, 
		RULE_expression_statement = 13, RULE_variable = 14, RULE_expression = 15, 
		RULE_logic_expression = 16, RULE_rel_expression = 17, RULE_simple_expression = 18, 
		RULE_term = 19, RULE_unary_expression = 20, RULE_factor = 21, RULE_argument_list = 22, 
		RULE_arguments = 23;
	private static String[] makeRuleNames() {
		return new String[] {
			"start", "program", "unit", "func_declaration", "func_definition", "parameter_list", 
			"compound_statement", "var_declaration", "declaration_list_err", "type_specifier", 
			"declaration_list", "statements", "statement", "expression_statement", 
			"variable", "expression", "logic_expression", "rel_expression", "simple_expression", 
			"term", "unary_expression", "factor", "argument_list", "arguments"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, null, null, "'if'", "'else'", "'for'", "'forin'", "'foreach'", 
			"'while'", "'println'", "'return'", "'int'", "'float'", "'void'", "'('", 
			"')'", "'{'", "'}'", "'['", "']'", "';'", "','", null, null, null, "'++'", 
			"'--'", "'!'", null, null, "'='", "'in'", "'to'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "LINE_COMMENT", "BLOCK_COMMENT", "STRING", "WS", "IF", "ELSE", 
			"FOR", "FORIN", "FOREACH", "WHILE", "PRINTLN", "RETURN", "INT", "FLOAT", 
			"VOID", "LPAREN", "RPAREN", "LCURL", "RCURL", "LTHIRD", "RTHIRD", "SEMICOLON", 
			"COMMA", "ADDOP", "SUBOP", "MULOP", "INCOP", "DECOP", "NOT", "RELOP", 
			"LOGICOP", "ASSIGNOP", "IN", "TO", "ID", "CONST_INT", "CONST_FLOAT"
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
	public String getGrammarFileName() { return "C8086Parser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }


		int is_main_function = 0;
		int code_print = 0;
		int is_return = 0;
		int PRINT_BP_PLUS = 1;
		int stack_offset = 0;
		int label_count = 0;
		std::string const_part = "";
		std::string const_part_2nd = "";
		int just_in = 0;
		int parameter_count = 0;
		bool is_print_function = false;
		std::vector<std::string> else_labels;
		std::vector<std::string> exit_labels;
		std::vector<std::string> loop_count_labels;
		std::vector<std::string> loop_exit_labels;
		std::vector<std::string> loop_statement_labels;
		std::vector<std::string> loop_condition_labels;
		std::string print_functions = "new_line proc\n\tpush ax\n\tpush dx\n\tmov ah,2\n\tmov dl,cr\n\tint 21h\n\tmov ah,2\n\tmov dl,lf\n\tint 21h\n\tpop dx\n\tpop ax\n\tret\nnew_line endp\nprint_output proc  ;print what is in ax\n\tpush ax\n\tpush bx\n\tpush cx\n\tpush dx\n\tpush si\n\tlea si,number\n\tmov bx,10\n\tadd si,4\n\tcmp ax,0\n\tjnge negate\n\tprint:\n\txor dx,dx\n\tdiv bx\n\tmov [si],dl\n\tadd [si],'0'\n\tdec si\n\tcmp ax,0\n\tjne print\n\tinc si\n\tlea dx,si\n\tmov ah,9\n\tint 21h\n\tpop si\n\tpop dx\n\tpop cx\n\tpop bx\n\tpop ax\n\tret\n\tnegate:\n\tpush ax\n\tmov ah,2\n\tmov dl,'-'\n\tint 21h\n\tpop ax\n\tneg ax\n\tjmp print\nprint_output endp";
	    void writeIntoparserLogFile(const std::string message) {
	        if (!parserLogFile) {
	            std::cout << "Error opening parserLogFile.txt" << std::endl;
	            return;
	        }

	        parserLogFile << message << std::endl;
	        parserLogFile.flush();
	    }

	    void writeIntoErrorFile(const std::string message) {
	        if (!errorFile) {
	            std::cout << "Error opening errorFile.txt" << std::endl;
	            return;
	        }
	        errorFile << message << std::endl;
	        errorFile.flush();
	    }
		void writeIntoAsm(const std::string message) {
	        if (!asmFIle) {
	            std::cout << "Error opening code.asm" << std::endl;
	            return;
	        }

	        asmFIle << message << std::endl;
	        asmFIle.flush();
	    }
		void writeFuncEntry(std:: string func_name)
		{
			if(func_name == "main")
			{
				writeIntoAsm("\tMOV AX, @DATA");
		        writeIntoAsm("\tMOV DS, AX");
			}
			writeIntoAsm("\tPUSH BP");
			writeIntoAsm("\tMOV BP, SP");
		}
		void writeLabel()
		{
			label_count++;
			writeIntoAsm("L" + std::to_string(label_count) + ":");
		}
		std::string getNewLabel()
		{
			label_count++;
			return "L" + std::to_string(label_count);
		}
		void printLabel(std::string label)
		{
			writeIntoAsm(label + ":");
		}

	public C8086Parser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StartContext extends ParserRuleContext {
		public ProgramContext p;
		public ProgramContext program() {
			return getRuleContext(ProgramContext.class,0);
		}
		public StartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_start; }
	}

	public final StartContext start() throws RecognitionException {
		StartContext _localctx = new StartContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_start);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(48);
			((StartContext)_localctx).p = program(0);

					std:: string line_no = std::to_string(_localctx->start->getLine());
					line_no = std::to_string(((StartContext)_localctx).p->stop->getLine());
					writeIntoparserLogFile("Line " + line_no + ": start : program");
					st.printAll();
			        writeIntoparserLogFile("Parsing completed successfully with " + std::to_string(syntaxErrorCount) + " syntax errors.");
					if(is_print_function )
						writeIntoAsm(print_functions);
					writeIntoAsm("END main");
				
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
	public static class ProgramContext extends ParserRuleContext {
		public std:: string str;
		public ProgramContext p;
		public UnitContext u;
		public UnitContext unit() {
			return getRuleContext(UnitContext.class,0);
		}
		public ProgramContext program() {
			return getRuleContext(ProgramContext.class,0);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
	}

	public final ProgramContext program() throws RecognitionException {
		return program(0);
	}

	private ProgramContext program(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ProgramContext _localctx = new ProgramContext(_ctx, _parentState);
		ProgramContext _prevctx = _localctx;
		int _startState = 2;
		enterRecursionRule(_localctx, 2, RULE_program, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(52);
			((ProgramContext)_localctx).u = unit();

						((ProgramContext)_localctx).str =  ((ProgramContext)_localctx).u.str;
						std:: string line_no = std::to_string(_localctx->start->getLine());
						line_no = std::to_string(((ProgramContext)_localctx).u->stop->getLine());
						std::string text = _localctx->getText();
						text = ((ProgramContext)_localctx).u.str;
						writeIntoparserLogFile("Line " + line_no + ": program : unit");
						writeIntoparserLogFile("");
						writeIntoparserLogFile(text);
						writeIntoparserLogFile("");
					  
			}
			_ctx.stop = _input.LT(-1);
			setState(61);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new ProgramContext(_parentctx, _parentState);
					_localctx.p = _prevctx;
					pushNewRecursionContext(_localctx, _startState, RULE_program);
					setState(55);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(56);
					((ProgramContext)_localctx).u = unit();

					          			std:: string line_no = std::to_string(_localctx->start->getLine());
					          			line_no = std::to_string(((ProgramContext)_localctx).u->stop->getLine());
					          			std::string text = _localctx->getText();
					          			text = ((ProgramContext)_localctx).p.str + "\n" + ((ProgramContext)_localctx).u.str;
					          			((ProgramContext)_localctx).str =  text;
					          			writeIntoparserLogFile("Line " + line_no + ": program : program unit ");
					          			writeIntoparserLogFile("");
					          			writeIntoparserLogFile(text);
					          			writeIntoparserLogFile("");
					          		  
					}
					} 
				}
				setState(63);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UnitContext extends ParserRuleContext {
		public std:: string str;
		public Var_declarationContext v;
		public Func_declarationContext func_declaration;
		public Func_definitionContext f;
		public Var_declarationContext var_declaration() {
			return getRuleContext(Var_declarationContext.class,0);
		}
		public Func_declarationContext func_declaration() {
			return getRuleContext(Func_declarationContext.class,0);
		}
		public Func_definitionContext func_definition() {
			return getRuleContext(Func_definitionContext.class,0);
		}
		public UnitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unit; }
	}

	public final UnitContext unit() throws RecognitionException {
		UnitContext _localctx = new UnitContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_unit);
		try {
			setState(73);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(64);
				((UnitContext)_localctx).v = var_declaration();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							((UnitContext)_localctx).str =  ((UnitContext)_localctx).v.str;
							text = _localctx.str;
							writeIntoparserLogFile("Line " + line_no + ": unit : var_declaration");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
						  
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(67);
				((UnitContext)_localctx).func_declaration = func_declaration();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							text = ((UnitContext)_localctx).func_declaration.str;
							((UnitContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": unit : func_declaration");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
						  
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(70);
				((UnitContext)_localctx).f = func_definition();

									std:: string line_no = std::to_string(_localctx->start->getLine());
									line_no = std::to_string(((UnitContext)_localctx).f->stop->getLine());
									std::string text = _localctx->getText();
									text = ((UnitContext)_localctx).f.str;
									((UnitContext)_localctx).str =  text;
									writeIntoparserLogFile("Line " + line_no + ": unit : func_definition");
									writeIntoparserLogFile("");
									writeIntoparserLogFile(text);
									writeIntoparserLogFile("");
						  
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
	public static class Func_declarationContext extends ParserRuleContext {
		public std:: string str;
		public Type_specifierContext t;
		public Type_specifierContext type_specifier;
		public Token ID;
		public Parameter_listContext parameter_list;
		public Token sm;
		public TerminalNode ID() { return getToken(C8086Parser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(C8086Parser.LPAREN, 0); }
		public Parameter_listContext parameter_list() {
			return getRuleContext(Parameter_listContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(C8086Parser.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(C8086Parser.SEMICOLON, 0); }
		public Type_specifierContext type_specifier() {
			return getRuleContext(Type_specifierContext.class,0);
		}
		public Func_declarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_func_declaration; }
	}

	public final Func_declarationContext func_declaration() throws RecognitionException {
		Func_declarationContext _localctx = new Func_declarationContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_func_declaration);
		try {
			setState(92);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(75);
				((Func_declarationContext)_localctx).t = ((Func_declarationContext)_localctx).type_specifier = type_specifier();
				setState(76);
				((Func_declarationContext)_localctx).ID = match(ID);
				SymbolInfo* si1 = new SymbolInfo(((Func_declarationContext)_localctx).ID->getText(), "ID");
				si1->setVarType(((Func_declarationContext)_localctx).t.str);
				std :: string line_no1  = ((Func_declarationContext)_localctx).t.var_list.getVar(0);
									bool success1 = st.insert(si1);

									if (!success1) {
										cout <<((Func_declarationContext)_localctx).ID->getText() << " id already exisits "  << " at line " << line_no1 << endl;
									}
				setState(78);
				match(LPAREN);
				setState(79);
				((Func_declarationContext)_localctx).parameter_list = parameter_list(0);
				setState(80);
				match(RPAREN);
				setState(81);
				match(SEMICOLON);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							text = ((Func_declarationContext)_localctx).type_specifier.str + " " + ((Func_declarationContext)_localctx).ID->getText() + "(" + ((Func_declarationContext)_localctx).parameter_list.str + ");";
							((Func_declarationContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": func_declaration : type_specifier ID LPAREN parameter_list RPAREN SEMICOLON");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							// st.exitScope();
						  
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(84);
				((Func_declarationContext)_localctx).t = type_specifier();
				setState(85);
				((Func_declarationContext)_localctx).ID = match(ID);
				SymbolInfo* si1 = new SymbolInfo(((Func_declarationContext)_localctx).ID->getText(), "ID");
				std :: string line_no1  = ((Func_declarationContext)_localctx).t.var_list.getVar(0);
				si1->setVarType(((Func_declarationContext)_localctx).t.str);
									bool success1 = st.insert(si1);
									if (!success1) {
										cout <<((Func_declarationContext)_localctx).ID->getText() << " id already exisits "  << " at line " << line_no1 << endl;
									}
				setState(87);
				match(LPAREN);
				setState(88);
				match(RPAREN);
				setState(89);
				((Func_declarationContext)_localctx).sm = match(SEMICOLON);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							text = ((Func_declarationContext)_localctx).t.str + " " + ((Func_declarationContext)_localctx).ID->getText() + "();";
							((Func_declarationContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": func_declaration : type_specifier ID LPAREN  RPAREN SEMICOLON");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							
						  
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
	public static class Func_definitionContext extends ParserRuleContext {
		public std::string str;
		public Type_specifierContext t;
		public Token ID;
		public Parameter_listContext p;
		public Compound_statementContext c;
		public TerminalNode ID() { return getToken(C8086Parser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(C8086Parser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(C8086Parser.RPAREN, 0); }
		public Type_specifierContext type_specifier() {
			return getRuleContext(Type_specifierContext.class,0);
		}
		public Parameter_listContext parameter_list() {
			return getRuleContext(Parameter_listContext.class,0);
		}
		public Compound_statementContext compound_statement() {
			return getRuleContext(Compound_statementContext.class,0);
		}
		public Func_definitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_func_definition; }
	}

	public final Func_definitionContext func_definition() throws RecognitionException {
		Func_definitionContext _localctx = new Func_definitionContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_func_definition);
		try {
			setState(112);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(94);
				((Func_definitionContext)_localctx).t = type_specifier();
				setState(95);
				((Func_definitionContext)_localctx).ID = match(ID);
				SymbolInfo* si1 = new SymbolInfo(((Func_definitionContext)_localctx).ID->getText(), "ID");

				stack_offset = 0;
				si1->setVarType(((Func_definitionContext)_localctx).t.str);
				std :: string line_no1  = ((Func_definitionContext)_localctx).t.var_list.getVar(0);
									bool success1 = st.insert(si1);
									if (!success1) {
										cout <<((Func_definitionContext)_localctx).ID->getText() << " id already exisits "  << " at line " << line_no1 << endl;
									}
									if(code_print == 0)
									{
										writeIntoAsm(".CODE");
										code_print = 1;
									}
									writeIntoAsm(((Func_definitionContext)_localctx).ID->getText() + " PROC");
									writeFuncEntry(((Func_definitionContext)_localctx).ID->getText());
									
				setState(97);
				match(LPAREN);
				setState(98);
				((Func_definitionContext)_localctx).p = parameter_list(0);
				setState(99);
				match(RPAREN);

										st.enterScope();
										just_in = 1;
										int parameter_offset = 4;
										parameter_count = variables.size();
										// variables2 = variables;
										while(!variables.empty())
										{
											std::pair<std::string, std::string> var = variables.back();
											variables.pop_back();
											SymbolInfo* si = new SymbolInfo(var.first, "ID");
											si->setVarType(var.second);
											si->stack_offset = parameter_offset;
											// si->parameter_offset = parameter_offset;
											si->var_name = "\[BP+" + std::to_string(si->stack_offset) + "\]";
											if(PRINT_BP_PLUS == 1)
												writeIntoparserLogFile("Here we set the var " + var.first + " to BP + " + std::to_string(si->stack_offset));
											parameter_offset += 2;
											si->is_parameter = true;
											bool success = st.insert(si);
											if (!success) {
												cout << var.first << " id already exists "  << " at line " << line_no1 << endl;
											}
											if(success)
												cout << var.first << " id inserted at line " << line_no1 << endl;
										}

									
				setState(101);
				((Func_definitionContext)_localctx).c = compound_statement();

									std:: string line_no = std::to_string(_localctx->start->getLine());
									line_no = std::to_string(((Func_definitionContext)_localctx).c->stop->getLine());
									std::string text = _localctx->getText();
									text = ((Func_definitionContext)_localctx).t.str + " " + ((Func_definitionContext)_localctx).ID->getText() + "(" + ((Func_definitionContext)_localctx).p.str + ")" + ((Func_definitionContext)_localctx).c.str;
									((Func_definitionContext)_localctx).str =  text;
									writeIntoparserLogFile("Line " + line_no + ": func_definition : type_specifier ID LPAREN parameter_list RPAREN compound_statement");
									writeIntoparserLogFile("");
									writeIntoparserLogFile(text);
									writeIntoparserLogFile("");
									// writeIntoAsm("\tADD SP, " + std::to_string(stack_offset));
									if(is_return == 0)
									{
										writeIntoAsm("\tPOP BP");
									std::string type = ((Func_definitionContext)_localctx).t.str;
									std::transform(type.begin(), type.end(), type.begin(),
				               		[](unsigned char c){ return std::tolower(c); });
									if(parameter_count == 0)
									{
										writeIntoAsm("\tRET");
									}
									else
									{
										writeIntoAsm("\tRET " + std::to_string(parameter_count * 2));
									}
									}
									
									writeIntoAsm(((Func_definitionContext)_localctx).ID->getText() + " ENDP");
									is_return = 0;
									// restore the offset for main function...................................
									// while(!variables2.empty())
									// 	{
									// 		std::pair<std::string, std::string> var = variables2.back();
									// 		variables2.pop_back();
									// 		SymbolInfo* si = st.lookUp(var.first);
									// 		// si->setVarType(var.second);
									// 		// si->stack_offset = parameter_offset
									// 		// si->parameter_offset = parameter_offset;
									// 		if(si->is_global)
									// 		{
									// 			si->var_name = si->global_name;
									// 		}
									// 		else
									// 			si->var_name = "\[BP-" + std::to_string(si->stack_offset) + "\]";
									// 		// parameter_offset += 2;
									// 		// si->is_parameter = true;
											
											
									// 	}
									// variables.clear();
									parameter_count = 0;
							
						  
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(104);
				((Func_definitionContext)_localctx).t = type_specifier();
				setState(105);
				((Func_definitionContext)_localctx).ID = match(ID);
				SymbolInfo* si1 = new SymbolInfo(((Func_definitionContext)_localctx).ID->getText(), "ID");
						if(((Func_definitionContext)_localctx).ID->getText() == "main")
					{
						is_main_function = 1;
					}
						si1->setVarType(((Func_definitionContext)_localctx).t.str);
				std :: string line_no1  = ((Func_definitionContext)_localctx).t.var_list.getVar(0);
									writeIntoparserLogFile("Line " + line_no1 + ": func_definition : type_specifier ID LPAREN RPAREN compound_statement");
									st.printAll();
									bool success1 = st.insert(si1);
									st.printAll();
									if (!success1) {
										cout <<((Func_definitionContext)_localctx).ID->getText() << " id already exisits "  << " at line " << line_no1 << endl;
									}
									stack_offset = 0;
									if(code_print == 0)
									{
										writeIntoAsm(".CODE");
										code_print = 1;
									}
									writeIntoAsm(((Func_definitionContext)_localctx).ID->getText() + " PROC");
									writeFuncEntry(((Func_definitionContext)_localctx).ID->getText());
									
				setState(107);
				match(LPAREN);
				setState(108);
				match(RPAREN);
				setState(109);
				((Func_definitionContext)_localctx).c = compound_statement();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							line_no = std::to_string(((Func_definitionContext)_localctx).c->stop->getLine());
							std::string text = _localctx->getText();
							text = ((Func_definitionContext)_localctx).t.str + " " + ((Func_definitionContext)_localctx).ID->getText() + "()" + ((Func_definitionContext)_localctx).c.str;
							((Func_definitionContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": func_definition : type_specifier ID LPAREN RPAREN compound_statement");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							// if(stack_offset != 0)
								// writeIntoAsm("\tADD SP, " + std::to_string(stack_offset));
							if(is_return == 0)
							{
								writeIntoAsm("\tPOP BP");
							if(((Func_definitionContext)_localctx).ID->getText() == "main")
							{
								writeIntoAsm("\tMOV AX, 4CH");
								writeIntoAsm("\tINT 21H");
							}
							else
							{
									writeIntoAsm("\tRET");
							}
							}
							
							writeIntoAsm(((Func_definitionContext)_localctx).ID->getText() + " ENDP");
							is_return = 0;
						  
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
	public static class Parameter_listContext extends ParserRuleContext {
		public std:: string str;
		public Parameter_listContext p;
		public Type_specifierContext t;
		public Type_specifierContext type_specifier;
		public Token ID;
		public TerminalNode ID() { return getToken(C8086Parser.ID, 0); }
		public Type_specifierContext type_specifier() {
			return getRuleContext(Type_specifierContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(C8086Parser.COMMA, 0); }
		public Parameter_listContext parameter_list() {
			return getRuleContext(Parameter_listContext.class,0);
		}
		public Parameter_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameter_list; }
	}

	public final Parameter_listContext parameter_list() throws RecognitionException {
		return parameter_list(0);
	}

	private Parameter_listContext parameter_list(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		Parameter_listContext _localctx = new Parameter_listContext(_ctx, _parentState);
		Parameter_listContext _prevctx = _localctx;
		int _startState = 10;
		enterRecursionRule(_localctx, 10, RULE_parameter_list, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(122);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				{
				setState(115);
				((Parameter_listContext)_localctx).t = ((Parameter_listContext)_localctx).type_specifier = type_specifier();
				setState(116);
				((Parameter_listContext)_localctx).ID = match(ID);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							text = ((Parameter_listContext)_localctx).t.str + " " + ((Parameter_listContext)_localctx).ID->getText();
							((Parameter_listContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": parameter_list : type_specifier ID");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							variables.push_back({((Parameter_listContext)_localctx).ID->getText(), ((Parameter_listContext)_localctx).t.str});
						  
				}
				break;
			case 2:
				{
				setState(119);
				((Parameter_listContext)_localctx).type_specifier = type_specifier();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							((Parameter_listContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": parameter_list : type_specifier");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
						  
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(137);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(135);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
					case 1:
						{
						_localctx = new Parameter_listContext(_parentctx, _parentState);
						_localctx.p = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_parameter_list);
						setState(124);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(125);
						match(COMMA);
						setState(126);
						((Parameter_listContext)_localctx).t = ((Parameter_listContext)_localctx).type_specifier = type_specifier();
						setState(127);
						((Parameter_listContext)_localctx).ID = match(ID);

						          			std:: string line_no = std::to_string(_localctx->start->getLine());
						          			std::string text = _localctx->getText();
						          			text = ((Parameter_listContext)_localctx).p.str + ", " + ((Parameter_listContext)_localctx).t.str + " " + ((Parameter_listContext)_localctx).ID->getText();
						          			((Parameter_listContext)_localctx).str =  text;
						          			writeIntoparserLogFile("Line " + line_no + ": parameter_list : parameter_list COMMA type_specifier ID");
						          			writeIntoparserLogFile("");
						          			writeIntoparserLogFile(text);
						          			writeIntoparserLogFile("");
						          			variables.push_back({((Parameter_listContext)_localctx).ID->getText(), ((Parameter_listContext)_localctx).t.str});
						          			
						          		  
						}
						break;
					case 2:
						{
						_localctx = new Parameter_listContext(_parentctx, _parentState);
						_localctx.p = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_parameter_list);
						setState(130);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(131);
						match(COMMA);
						setState(132);
						((Parameter_listContext)_localctx).type_specifier = type_specifier();

						          			std:: string line_no = std::to_string(_localctx->start->getLine());
						          			std::string text = _localctx->getText();
						          			text = ((Parameter_listContext)_localctx).p.str + ", " + ((Parameter_listContext)_localctx).type_specifier.str;
						          			((Parameter_listContext)_localctx).str =  text;
						          			writeIntoparserLogFile("Line " + line_no + ": parameter_list : parameter_list COMMA type_specifier");
						          			writeIntoparserLogFile("");
						          			writeIntoparserLogFile(text);
						          			writeIntoparserLogFile("");
						          			
						          		  
						}
						break;
					}
					} 
				}
				setState(139);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Compound_statementContext extends ParserRuleContext {
		public std:: string str;
		public Token LCURL;
		public StatementsContext s;
		public Token RCURL;
		public TerminalNode LCURL() { return getToken(C8086Parser.LCURL, 0); }
		public TerminalNode RCURL() { return getToken(C8086Parser.RCURL, 0); }
		public StatementsContext statements() {
			return getRuleContext(StatementsContext.class,0);
		}
		public Compound_statementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_compound_statement; }
	}

	public final Compound_statementContext compound_statement() throws RecognitionException {
		Compound_statementContext _localctx = new Compound_statementContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_compound_statement);
		try {
			setState(149);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(140);
				((Compound_statementContext)_localctx).LCURL = match(LCURL);

					if(just_in == 0)	
						st.enterScope();
					else
						just_in = 0;
					st.setPrevStackOffset(stack_offset);
					writeIntoparserLogFile("after entering a new scope prev stack offset is set to " + std::to_string(st.prev_stack_offset));
					
				setState(142);
				((Compound_statementContext)_localctx).s = statements(0);
				setState(143);
				((Compound_statementContext)_localctx).RCURL = match(RCURL);

									std:: string line_no = std::to_string(_localctx->start->getLine());
									line_no = std::to_string(((Compound_statementContext)_localctx).RCURL->getLine());
									std::string text = _localctx->getText();
									text = ((Compound_statementContext)_localctx).LCURL->getText() + "\n" + ((Compound_statementContext)_localctx).s.str + "\n" + ((Compound_statementContext)_localctx).RCURL->getText();
									((Compound_statementContext)_localctx).str =  text;
									writeIntoparserLogFile("Line " + line_no + ": compound_statement : LCURL statements RCURL");
									writeIntoparserLogFile("");
									writeIntoparserLogFile(text);
									writeIntoparserLogFile("");
									// for(int i = 0; i < variables.size(); i++) {
									// 	SymbolInfo* si = new SymbolInfo(variables[i].first, "ID");
									// 	si->setVarType(variables[i].second);
										

									// 	bool success = st.insert(si);
									// 	if (!success) {
									// 		cout <<variables[i].first << " id already exisits "  << " at line " << line_no << endl;
									// 	}
									// 	if(success)
									// 	cout << variables[i].first << " id inserted at line " << variables[i].second << endl;
									// }
									writeLabel();
									st.printAll();
									// writeIntoparserLogFile("Scope exited");
									// st.printAll();
									if(is_return == 0)
									{
										int additional_stack_offset = stack_offset - st.getPrevStackOffset();
									writeIntoAsm("\tADD SP, " + std::to_string(additional_stack_offset));
									stack_offset = st.getPrevStackOffset();

									}
									
									// writeIntoparserLogFile("After exiting scope stack offset is set to " + std::to_string(stack_offset));
									// writeIntoparserLogFile("previous stack offset was " + std::to_string(st.prev_stack_offset));
									st.exitScope();
							        // if(is_return == 0)
									// {
									// 	writeIntoAsm("\tPOP BP");
									// 	if(parameter_count > 0)
									// 	{
									// 		writeIntoAsm("\tRET " + std::to_string(parameter_count * 2));
									// 	}
									// 	else
									// 	{
									// 		if(is_main_function == 1)
									// 		{
									// 			writeIntoAsm("\tMOV AX, 4CH");
									// 			writeIntoAsm("\tINT 21H");
									// 			is_main_function = 0;
									// 		}
									// 		else
									// 			writeIntoAsm("\tRET");
									// 	}
									// 	is_return = 0;
									// }
						         
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(146);
				match(LCURL);
				setState(147);
				((Compound_statementContext)_localctx).RCURL = match(RCURL);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							line_no = std::to_string(((Compound_statementContext)_localctx).RCURL->getLine());
							std::string text = _localctx->getText();
							writeIntoparserLogFile("Line " + line_no + ": compound_statement : LCURL RCURL");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							
						  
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
	public static class Var_declarationContext extends ParserRuleContext {
		public std::string str;
		public Type_specifierContext t;
		public Declaration_listContext dl;
		public Token sm;
		public Declaration_list_errContext de;
		public Type_specifierContext type_specifier() {
			return getRuleContext(Type_specifierContext.class,0);
		}
		public Declaration_listContext declaration_list() {
			return getRuleContext(Declaration_listContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(C8086Parser.SEMICOLON, 0); }
		public Declaration_list_errContext declaration_list_err() {
			return getRuleContext(Declaration_list_errContext.class,0);
		}
		public Var_declarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_var_declaration; }
	}

	public final Var_declarationContext var_declaration() throws RecognitionException {
		Var_declarationContext _localctx = new Var_declarationContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_var_declaration);
		try {
			setState(161);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,8,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(151);
				((Var_declarationContext)_localctx).t = type_specifier();
				setState(152);
				((Var_declarationContext)_localctx).dl = declaration_list(0);
				setState(153);
				((Var_declarationContext)_localctx).sm = match(SEMICOLON);

							std::string global_credential = "DW 1 DUP (0000H)";
							std:: string line_no = std::to_string
							(_localctx->start->getLine());
							std::string text = _localctx->getText();
							text = ((Var_declarationContext)_localctx).t.str + " " + ((Var_declarationContext)_localctx).dl.str+ ";";
							((Var_declarationContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": var_declaration : type_specifier declaration_list SEMICOLON");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							bool is_global = false;
							if(st.getCurrScopeTableId() == "1") {
								is_global = true;
							}
							for(int i = 0; i < var_dl.size(); i++)
							{
								SymbolInfo* si = new SymbolInfo(var_dl[i][0], "ID");
								si->setVarType(((Var_declarationContext)_localctx).t.str);
								if(var_dl[i][2] == "Yes")
								{
									si->is_array = true;
									si->array_size = std::stoi(var_dl[i][3]);
								}
									
								si->is_global = is_global;
								bool success = st.insert(si);
								if (!success) {
									cout << var_dl[i][0] << " id already exisits "  << " at line " << line_no << endl;
								}
								if(is_global == true)
								{
									if(var_dl[i][2] == "Yes")
									{
										writeIntoAsm("\t" + var_dl[i][0] + " DW " + var_dl[i][3] + " DUP (0000H)");
									}
									else {
										writeIntoAsm("\t" + var_dl[i][0] + " " + global_credential);
										
									}
									si->var_name = var_dl[i][0];
									si->global_name = var_dl[i][0];
								}
								//if not global.....................
								else
								{
									stack_offset += 2;
									writeIntoparserLogFile("Here we set the stack offset by adding 2 to " + std::to_string(stack_offset) + "for "+ var_dl[i][0]);
									si->stack_offset = stack_offset;
									si->var_name = "\[BP-" + std::to_string(si->stack_offset)+ "\]";
									if(var_dl[i][2] == "Yes")
									{
										stack_offset += (si->array_size -1) * 2;
										std::string print_size = std::to_string(si->array_size * 2);
										writeIntoAsm("\tSUB SP, "+ print_size);
										si->stack_offset = stack_offset;
									}
									else
									{
										writeIntoAsm("\tSUB SP, 2");
									}
									
								}
							}
							var_dl.clear();
							
						  
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(156);
				((Var_declarationContext)_localctx).t = type_specifier();
				setState(157);
				((Var_declarationContext)_localctx).de = declaration_list_err();
				setState(158);
				((Var_declarationContext)_localctx).sm = match(SEMICOLON);

				        writeIntoErrorFile(
				            std::string("Line# ") + std::to_string(((Var_declarationContext)_localctx).sm->getLine()) +
				            " with error name: " + ((Var_declarationContext)_localctx).de.error_name +
				            " - Syntax error at declaration list of variable declaration"
				        );
				        syntaxErrorCount++;
				      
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
	public static class Declaration_list_errContext extends ParserRuleContext {
		public std::string error_name;
		public Declaration_list_errContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration_list_err; }
	}

	public final Declaration_list_errContext declaration_list_err() throws RecognitionException {
		Declaration_list_errContext _localctx = new Declaration_list_errContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_declaration_list_err);
		try {
			enterOuterAlt(_localctx, 1);
			{

			        ((Declaration_list_errContext)_localctx).error_name =  "Error in declaration list";
			    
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
	public static class Type_specifierContext extends ParserRuleContext {
		public str_list var_list;
		public std::string str;
		public Token INT;
		public Token FLOAT;
		public Token VOID;
		public TerminalNode INT() { return getToken(C8086Parser.INT, 0); }
		public TerminalNode FLOAT() { return getToken(C8086Parser.FLOAT, 0); }
		public TerminalNode VOID() { return getToken(C8086Parser.VOID, 0); }
		public Type_specifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_specifier; }
	}

	public final Type_specifierContext type_specifier() throws RecognitionException {
		Type_specifierContext _localctx = new Type_specifierContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_type_specifier);
		try {
			setState(171);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT:
				enterOuterAlt(_localctx, 1);
				{
				setState(165);
				((Type_specifierContext)_localctx).INT = match(INT);

				            
							
							std::string type = ((Type_specifierContext)_localctx).INT->getText();
							((Type_specifierContext)_localctx).str =  type;
							std::string line_no = std::to_string(((Type_specifierContext)_localctx).INT->getLine());
							_localctx.var_list.add(line_no);
							_localctx.var_list.add(type);
							
							writeIntoparserLogFile("Line " + line_no + ": type_specifier: " + "INT");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(_localctx.var_list.getVar(1));
							writeIntoparserLogFile("");

				        
				}
				break;
			case FLOAT:
				enterOuterAlt(_localctx, 2);
				{
				setState(167);
				((Type_specifierContext)_localctx).FLOAT = match(FLOAT);

				            std::string type = ((Type_specifierContext)_localctx).FLOAT->getText();
							((Type_specifierContext)_localctx).str =  type;
							std::string line_no = std::to_string(((Type_specifierContext)_localctx).FLOAT->getLine());
							_localctx.var_list.add(line_no);
							_localctx.var_list.add(type);
							
							writeIntoparserLogFile("Line " + line_no + ": type_specifier: " + "FLOAT");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(_localctx.var_list.getVar(1));
							writeIntoparserLogFile("");
				        
				}
				break;
			case VOID:
				enterOuterAlt(_localctx, 3);
				{
				setState(169);
				((Type_specifierContext)_localctx).VOID = match(VOID);

				            std::string type = ((Type_specifierContext)_localctx).VOID->getText();
							((Type_specifierContext)_localctx).str =  type;
							std::string line_no = std::to_string(((Type_specifierContext)_localctx).VOID->getLine());
							_localctx.var_list.add(line_no);
							_localctx.var_list.add(type);
							
							writeIntoparserLogFile("Line " + line_no + ": type_specifier: " + "VOID");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(_localctx.var_list.getVar(1));
							writeIntoparserLogFile("");
				        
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
	public static class Declaration_listContext extends ParserRuleContext {
		public std::string str;
		public Declaration_listContext dl;
		public Token ID;
		public Token CONST_INT;
		public TerminalNode ID() { return getToken(C8086Parser.ID, 0); }
		public TerminalNode LTHIRD() { return getToken(C8086Parser.LTHIRD, 0); }
		public TerminalNode CONST_INT() { return getToken(C8086Parser.CONST_INT, 0); }
		public TerminalNode RTHIRD() { return getToken(C8086Parser.RTHIRD, 0); }
		public TerminalNode COMMA() { return getToken(C8086Parser.COMMA, 0); }
		public Declaration_listContext declaration_list() {
			return getRuleContext(Declaration_listContext.class,0);
		}
		public Declaration_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration_list; }
	}

	public final Declaration_listContext declaration_list() throws RecognitionException {
		return declaration_list(0);
	}

	private Declaration_listContext declaration_list(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		Declaration_listContext _localctx = new Declaration_listContext(_ctx, _parentState);
		Declaration_listContext _prevctx = _localctx;
		int _startState = 20;
		enterRecursionRule(_localctx, 20, RULE_declaration_list, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(181);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				{
				setState(174);
				((Declaration_listContext)_localctx).ID = match(ID);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							((Declaration_listContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": declaration_list : ID");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							var_dl.push_back({((Declaration_listContext)_localctx).ID->getText(), "ID","No","1"});

							

						  
				}
				break;
			case 2:
				{
				setState(176);
				((Declaration_listContext)_localctx).ID = match(ID);
				setState(177);
				match(LTHIRD);
				setState(178);
				((Declaration_listContext)_localctx).CONST_INT = match(CONST_INT);
				setState(179);
				match(RTHIRD);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							((Declaration_listContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": declaration_list : ID LTHIRD CONST_INT RTHIRD");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							std::string array_size = ((Declaration_listContext)_localctx).CONST_INT->getText();
							var_dl.push_back({((Declaration_listContext)_localctx).ID->getText(), "ID","Yes",array_size});

							
						  
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(196);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(194);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
					case 1:
						{
						_localctx = new Declaration_listContext(_parentctx, _parentState);
						_localctx.dl = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_declaration_list);
						setState(183);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(184);
						match(COMMA);
						setState(185);
						((Declaration_listContext)_localctx).ID = match(ID);

						          			std:: string line_no = std::to_string(_localctx->start->getLine());
						          			std::string text = _localctx->getText();
						          			((Declaration_listContext)_localctx).str =  text;
						          			writeIntoparserLogFile("Line " + line_no + ": declaration_list : declaration_list COMMA ID");
						          			writeIntoparserLogFile("");
						          			writeIntoparserLogFile(text);
						          			writeIntoparserLogFile("");
						          			var_dl.push_back({((Declaration_listContext)_localctx).ID->getText(), "ID","No","1"});
						          		  
						}
						break;
					case 2:
						{
						_localctx = new Declaration_listContext(_parentctx, _parentState);
						_localctx.dl = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_declaration_list);
						setState(187);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(188);
						match(COMMA);
						setState(189);
						((Declaration_listContext)_localctx).ID = match(ID);
						setState(190);
						match(LTHIRD);
						setState(191);
						((Declaration_listContext)_localctx).CONST_INT = match(CONST_INT);
						setState(192);
						match(RTHIRD);

						          			std:: string line_no = std::to_string(_localctx->start->getLine());
						          			std::string text = _localctx->getText();
						          			((Declaration_listContext)_localctx).str =  text;
						          			writeIntoparserLogFile("Line " + line_no + ": declaration_list : declaration_list COMMA ID LTHIRD CONST_INT RTHIRD");
						          			writeIntoparserLogFile("");
						          			writeIntoparserLogFile(text);
						          			writeIntoparserLogFile("");
						          			std::string array_size = ((Declaration_listContext)_localctx).CONST_INT->getText();
						          			var_dl.push_back({((Declaration_listContext)_localctx).ID->getText(), "ID","Yes",array_size});

						          			
						          		  
						}
						break;
					}
					} 
				}
				setState(198);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementsContext extends ParserRuleContext {
		public std::string str;
		public StatementsContext ss;
		public StatementContext s;
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public StatementsContext statements() {
			return getRuleContext(StatementsContext.class,0);
		}
		public StatementsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statements; }
	}

	public final StatementsContext statements() throws RecognitionException {
		return statements(0);
	}

	private StatementsContext statements(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		StatementsContext _localctx = new StatementsContext(_ctx, _parentState);
		StatementsContext _prevctx = _localctx;
		int _startState = 22;
		enterRecursionRule(_localctx, 22, RULE_statements, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(200);
			((StatementsContext)_localctx).s = statement();

								std:: string line_no = std::to_string(_localctx->start->getLine());
								std::string text = _localctx->getText();
								text = ((StatementsContext)_localctx).s.str;
								((StatementsContext)_localctx).str =  text;
								writeIntoparserLogFile("Line " + line_no + ": statements : statement");
								writeIntoparserLogFile("");
								writeIntoparserLogFile(text);
								writeIntoparserLogFile("");
					  
			}
			_ctx.stop = _input.LT(-1);
			setState(209);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new StatementsContext(_parentctx, _parentState);
					_localctx.ss = _prevctx;
					pushNewRecursionContext(_localctx, _startState, RULE_statements);
					setState(203);
					if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
					setState(204);
					((StatementsContext)_localctx).s = statement();

					          			std:: string line_no = std::to_string(_localctx->start->getLine());
					          			std::string text = _localctx->getText();
					          			text = ((StatementsContext)_localctx).ss.str + "\n" + ((StatementsContext)_localctx).s.str;
					          			((StatementsContext)_localctx).str =  text;
					          			writeIntoparserLogFile("Line " + line_no + ": statements : statements statement");
					          			writeIntoparserLogFile("");
					          			writeIntoparserLogFile(text);
					          			writeIntoparserLogFile("");
					          		  
					}
					} 
				}
				setState(211);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public std::string str;
		public Var_declarationContext var_declaration;
		public Compound_statementContext compound_statement;
		public Token loopVar;
		public Token end;
		public Token array;
		public Token ID;
		public ExpressionContext e;
		public Var_declarationContext var_declaration() {
			return getRuleContext(Var_declarationContext.class,0);
		}
		public List<Expression_statementContext> expression_statement() {
			return getRuleContexts(Expression_statementContext.class);
		}
		public Expression_statementContext expression_statement(int i) {
			return getRuleContext(Expression_statementContext.class,i);
		}
		public Compound_statementContext compound_statement() {
			return getRuleContext(Compound_statementContext.class,0);
		}
		public TerminalNode FOR() { return getToken(C8086Parser.FOR, 0); }
		public TerminalNode LPAREN() { return getToken(C8086Parser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(C8086Parser.RPAREN, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public TerminalNode FORIN() { return getToken(C8086Parser.FORIN, 0); }
		public TerminalNode IN() { return getToken(C8086Parser.IN, 0); }
		public List<TerminalNode> CONST_INT() { return getTokens(C8086Parser.CONST_INT); }
		public TerminalNode CONST_INT(int i) {
			return getToken(C8086Parser.CONST_INT, i);
		}
		public TerminalNode TO() { return getToken(C8086Parser.TO, 0); }
		public List<TerminalNode> ID() { return getTokens(C8086Parser.ID); }
		public TerminalNode ID(int i) {
			return getToken(C8086Parser.ID, i);
		}
		public TerminalNode FOREACH() { return getToken(C8086Parser.FOREACH, 0); }
		public TerminalNode IF() { return getToken(C8086Parser.IF, 0); }
		public TerminalNode ELSE() { return getToken(C8086Parser.ELSE, 0); }
		public TerminalNode WHILE() { return getToken(C8086Parser.WHILE, 0); }
		public TerminalNode PRINTLN() { return getToken(C8086Parser.PRINTLN, 0); }
		public TerminalNode SEMICOLON() { return getToken(C8086Parser.SEMICOLON, 0); }
		public TerminalNode RETURN() { return getToken(C8086Parser.RETURN, 0); }
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_statement);
		try {
			setState(294);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(212);
				((StatementContext)_localctx).var_declaration = var_declaration();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							text = ((StatementContext)_localctx).var_declaration.str;
							((StatementContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": statement : var_declaration");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							writeLabel();
						  
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(215);
				expression_statement();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							((StatementContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": statement : expression_statement");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							writeLabel();
						  
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(218);
				((StatementContext)_localctx).compound_statement = compound_statement();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							((StatementContext)_localctx).str =  ((StatementContext)_localctx).compound_statement.str;
							text = ((StatementContext)_localctx).compound_statement.str;
							writeIntoparserLogFile("Line " + line_no + ": statement : compound_statement");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							writeLabel();
						  
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(221);
				match(FOR);
				setState(222);
				match(LPAREN);
				setState(223);
				expression_statement();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							writeIntoAsm("\t; Line " + line_no + " For loop");
							std::string loop_condition_label = getNewLabel();
							loop_condition_labels.push_back(loop_condition_label);
							printLabel(loop_condition_label);
					  
				setState(225);
				expression_statement();
					
							std::string statement_label = getNewLabel();
							loop_statement_labels.push_back(statement_label);
							std:: string exit_label = getNewLabel();
							exit_labels.push_back(exit_label);
							std::string loop_count_label = getNewLabel();
							loop_count_labels.push_back(loop_count_label);
							writeIntoAsm("\t; Line " + line_no + " For loop");
							writeIntoAsm("\tCMP AX, 0");
							writeIntoAsm("\tJNE " + statement_label);
							writeIntoAsm("\tJMP " + exit_label);
							printLabel(loop_count_label);
					  
				setState(227);
				expression();

							writeIntoAsm("\tPOP AX");
							writeIntoAsm("\t; Line " + line_no + " For loop");
							writeIntoAsm("\tJMP "+ loop_condition_labels.back());

					   
				setState(229);
				match(RPAREN);

							writeIntoAsm("\t; Line " + line_no + " For loop");
							printLabel(loop_statement_labels.back());
						
				setState(231);
				statement();

							// std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							((StatementContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": statement : FOR LPAREN expression_statement expression_statement expression RPAREN statement");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							writeIntoAsm("\tJMP " + loop_count_labels.back());
							printLabel(exit_labels.back());
							exit_labels.pop_back();
							loop_statement_labels.pop_back();
							loop_condition_labels.pop_back();
							loop_count_labels.pop_back();
						  
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(234);
				match(FORIN);
				setState(235);
				match(LPAREN);
				setState(236);
				((StatementContext)_localctx).loopVar = match(ID);
				setState(237);
				match(IN);
				setState(238);
				match(CONST_INT);
				setState(239);
				match(TO);
				setState(240);
				((StatementContext)_localctx).end = match(CONST_INT);
				setState(241);
				match(RPAREN);
				setState(242);
				compound_statement();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							
							std::string text = _localctx->getText();
							((StatementContext)_localctx).str =  text;
							SymbolInfo *si = st.lookUp(((StatementContext)_localctx).loopVar->getText());
							
							if(!si || si->getVarType() != "int")
							{
								writeIntoErrorFile("Line No. " + line_no + " Loop variable " + ((StatementContext)_localctx).loopVar->getText() + " is not integer\n");
								syntaxErrorCount++;
							}

							writeIntoparserLogFile("Line " + line_no + ": statement :  FORIN LPAREN ID IN CONST_INT TO CONST_INT RPAREN compound_statement");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							writeLabel();
					  
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(245);
				match(FOREACH);
				setState(246);
				match(LPAREN);
				setState(247);
				match(ID);
				setState(248);
				match(IN);
				setState(249);
				((StatementContext)_localctx).array = match(ID);
				setState(250);
				match(RPAREN);
				setState(251);
				compound_statement();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							((StatementContext)_localctx).str =  text;
							SymbolInfo *si_arr = st.lookUp(((StatementContext)_localctx).array->getText());
							if(!si_arr || si_arr->is_array != true)
							{
								writeIntoErrorFile("Line No. " + line_no  + ((StatementContext)_localctx).array->getText() + " is not array\n");
								syntaxErrorCount++;
							}
							writeIntoparserLogFile("Line " + line_no + ": statement : FOREACH LPAREN ID IN array = ID LPAREN compound_statement");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
					  
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(254);
				match(IF);
				setState(255);
				match(LPAREN);
				setState(256);
				expression();

							std:: string else_label = getNewLabel();
							else_labels.push_back(else_label);
							std:: string line_no = std::to_string(_localctx->start->getLine());
							writeIntoAsm("\t; Line " + line_no);
							writeIntoAsm("\tPOP AX");
							writeIntoAsm("\tCMP AX, 0");
							writeIntoAsm("\tJE " + else_label);
					  
				setState(258);
				match(RPAREN);
				setState(259);
				statement();

							std::string exit_label = getNewLabel();
							exit_labels.push_back(exit_label);
							writeIntoAsm("\tJMP " + exit_label);
							writeIntoAsm("; else label "+ line_no);
							writeIntoAsm(else_labels.back() + ":");
							else_labels.pop_back();
					   
				setState(261);
				match(ELSE);
				setState(262);
				statement();

							// std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							((StatementContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": statement : IF LPAREN expression RPAREN statement ELSE statement");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							writeIntoAsm("; exit label " + line_no);
							writeIntoAsm(exit_labels.back() + ":");
							exit_labels.pop_back();
						  
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(265);
				match(IF);
				setState(266);
				match(LPAREN);
				setState(267);
				expression();

						    std:: string exit_label = getNewLabel();
							exit_labels.push_back(exit_label);
							std:: string line_no = std::to_string(_localctx->start->getLine());
							writeIntoAsm("\t; Line " + line_no);
							writeIntoAsm("\tPOP AX");
							writeIntoAsm("\tCMP AX, 0");
							writeIntoAsm("\tJE " + exit_label);
					  
				setState(269);
				match(RPAREN);
				setState(270);
				statement();


							// std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							((StatementContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": statement : IF LPAREN expression RPAREN statement");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							writeIntoAsm("; exit label " + line_no);
							writeIntoAsm(exit_labels.back() + ":");
							exit_labels.pop_back();
						  
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(273);
				match(WHILE);
				setState(274);
				match(LPAREN);

						std:: string line_no = std::to_string(_localctx->start->getLine());
						writeIntoAsm("\t; Line " + line_no + " while loop");
						std::string loop_condition_label = getNewLabel();
						loop_condition_labels.push_back(loop_condition_label);
						printLabel(loop_condition_label);

					  
				setState(276);
				expression();

						std::string statement_label = getNewLabel();
						loop_statement_labels.push_back(statement_label);
						std:: string exit_label = getNewLabel();
						exit_labels.push_back(exit_label);
						writeIntoAsm("\t; Line " + line_no + " while loop");
						writeIntoAsm("\tPOP AX");
						writeIntoAsm("\tCMP AX, 0");
						writeIntoAsm("\tJNE " + statement_label);
						writeIntoAsm("\tJMP " + exit_label);


					
				setState(278);
				match(RPAREN);

							writeIntoAsm("\t; Line " + line_no + " while loop");
							printLabel(loop_statement_labels.back());
					   
				setState(280);
				statement();

							
							std::string text = _localctx->getText();
							((StatementContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": statement : WHILE LPAREN expression RPAREN statement");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							writeLabel();
							writeIntoAsm("\tJMP " + loop_condition_labels.back());
							printLabel(exit_labels.back());
							exit_labels.pop_back();
							loop_statement_labels.pop_back();
							loop_condition_labels.pop_back();
						  
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(283);
				match(PRINTLN);
				setState(284);
				match(LPAREN);
				setState(285);
				((StatementContext)_localctx).ID = match(ID);
				setState(286);
				match(RPAREN);
				setState(287);
				match(SEMICOLON);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							((StatementContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": statement : PRINTLN LPAREN ID RPAREN SEMICOLON");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							st.printAll();
							SymbolInfo *si = st.lookUp(((StatementContext)_localctx).ID->getText());
							if(!si)
							{
								writeIntoErrorFile("Line No. " + line_no + " Variable " + ((StatementContext)_localctx).ID->getText() + " not declared\n");
								syntaxErrorCount++;
							}
							else
							{
								
								writeIntoAsm("\t; Line "+line_no);
								writeIntoAsm("\tMOV AX, " + si->var_name);
								writeIntoAsm("\tCALL print_output");
								writeIntoAsm("\tCALL new_line");
								is_print_function = true;
								writeLabel();
							}
							
						  
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(289);
				match(RETURN);
				setState(290);
				((StatementContext)_localctx).e = expression();
				setState(291);
				match(SEMICOLON);

									std:: string line_no = std::to_string(_localctx->start->getLine());
									std::string text = _localctx->getText();
									text = "return " + ((StatementContext)_localctx).e.str + ";";
									((StatementContext)_localctx).str =  text;
									writeIntoparserLogFile("Line " + line_no + ": statement : RETURN expression SEMICOLON");
									writeIntoparserLogFile("");
									writeIntoparserLogFile(text);
									writeIntoparserLogFile("");
									writeIntoAsm("\tPOP AX");
									is_return = 1;

									// writeIntoAsm("\tJMP L" + std::to_string(label_count + 2));
									// int additional_stack_offset = stack_offset - st.getPrevStackOffset();
									writeIntoAsm("\tADD SP, " + std::to_string(stack_offset));
									
									{
										writeIntoAsm("\tPOP BP");
										if(parameter_count > 0)
										{
											writeIntoAsm("\tRET " + std::to_string(parameter_count * 2));
										}
										else
										{
											if(is_main_function == 1)
											{
												writeIntoAsm("\tMOV AX, 4CH");
												writeIntoAsm("\tINT 21H");
												is_main_function = 0;
											}
											else
												writeIntoAsm("\tRET");
										}
										
									}
									writeLabel();
						  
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
	public static class Expression_statementContext extends ParserRuleContext {
		public TerminalNode SEMICOLON() { return getToken(C8086Parser.SEMICOLON, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public Expression_statementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression_statement; }
	}

	public final Expression_statementContext expression_statement() throws RecognitionException {
		Expression_statementContext _localctx = new Expression_statementContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_expression_statement);
		try {
			setState(302);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SEMICOLON:
				enterOuterAlt(_localctx, 1);
				{
				setState(296);
				match(SEMICOLON);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							writeIntoparserLogFile("Line " + line_no + ": expression_statement : SEMICOLON");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							
				}
				break;
			case LPAREN:
			case ADDOP:
			case NOT:
			case ID:
			case CONST_INT:
			case CONST_FLOAT:
				enterOuterAlt(_localctx, 2);
				{
				setState(298);
				expression();
				setState(299);
				match(SEMICOLON);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							writeIntoparserLogFile("Line " + line_no + ": expression_statement : expression SEMICOLON");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							writeIntoAsm("\tPop AX");
						  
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
	public static class VariableContext extends ParserRuleContext {
		public str_list var_list;
		public std::string str;
		public std::string var_name;
		public Token ID;
		public TerminalNode ID() { return getToken(C8086Parser.ID, 0); }
		public TerminalNode LTHIRD() { return getToken(C8086Parser.LTHIRD, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RTHIRD() { return getToken(C8086Parser.RTHIRD, 0); }
		public VariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variable; }
	}

	public final VariableContext variable() throws RecognitionException {
		VariableContext _localctx = new VariableContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_variable);
		try {
			setState(312);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(304);
				((VariableContext)_localctx).ID = match(ID);

							std ::string line_no = std::to_string(((VariableContext)_localctx).ID->getLine());
							std::string id = ((VariableContext)_localctx).ID->getText();
							_localctx.var_list.add(line_no);
							_localctx.var_list.add(id);
							writeIntoparserLogFile("Line " + std::to_string(((VariableContext)_localctx).ID->getLine()) + ": variable: ID");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(((VariableContext)_localctx).ID->getText());
							((VariableContext)_localctx).str =  ((VariableContext)_localctx).ID->getText();
							writeIntoparserLogFile("");
							SymbolInfo *si = st.lookUp(((VariableContext)_localctx).ID->getText());
							if(!si)
							{
								writeIntoErrorFile("Line No. " + line_no + " Variable " + ((VariableContext)_localctx).ID->getText() + " not declared\n");
								syntaxErrorCount++;
							
							}
							else if(si->is_global == true)
							{
								
							    	((VariableContext)_localctx).var_name =  ((VariableContext)_localctx).ID->getText();
								

							}
							else
							{
								if(si->is_parameter == true)
								{
									((VariableContext)_localctx).var_name =  "\[BP+" + std::to_string(si->stack_offset) + "\]";
									if(PRINT_BP_PLUS == 1)
										writeIntoparserLogFile("Here we set the var " + ((VariableContext)_localctx).ID->getText() + " to BP + " + std::to_string(si->stack_offset));
									// ((VariableContext)_localctx).var_name =  "\[BP+" + std::to_string(si->parameter_offset) + "\]";
								}
								else 
									((VariableContext)_localctx).var_name =  "\[BP-" + std::to_string(si->stack_offset)+ "\]";
							}

						
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(306);
				((VariableContext)_localctx).ID = match(ID);
				setState(307);
				match(LTHIRD);
				setState(308);
				expression();
				setState(309);
				match(RTHIRD);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							((VariableContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": variable: ID LTHIRD expression RTHIRD");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							SymbolInfo *si = st.lookUp(((VariableContext)_localctx).ID->getText());
							std::string arr_var_name = ((VariableContext)_localctx).ID->getText();
							writeIntoAsm("\tPOP BX");
							writeIntoAsm("\tPUSH AX");
							writeIntoAsm("\tMOV AX,2");
							writeIntoAsm("\tMUL BX");
							writeIntoAsm("\tMOV BX, AX");
							if(si->is_global == true)
							{
								
								writeIntoAsm("\tPOP AX");
								((VariableContext)_localctx).var_name =  arr_var_name + "[BX]";
							}
							else
							{
								writeIntoAsm("\tMOV BX,AX");
								int stack_offset = si->stack_offset;
								writeIntoAsm("\tMOV AX, " + std::to_string(stack_offset));
								writeIntoAsm("\tSUB AX, BX");
								writeIntoAsm("\tMOV BX, AX");
								writeIntoAsm("\tPOP AX");
								writeIntoAsm("\tMOV SI,BX");
								writeIntoAsm("\tNEG SI");
								((VariableContext)_localctx).var_name =  "[BP+SI]";
							}
						  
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
		public std::string str;
		public VariableContext v;
		public Logic_expressionContext logic_expression() {
			return getRuleContext(Logic_expressionContext.class,0);
		}
		public TerminalNode ASSIGNOP() { return getToken(C8086Parser.ASSIGNOP, 0); }
		public VariableContext variable() {
			return getRuleContext(VariableContext.class,0);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_expression);
		try {
			setState(322);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(314);
				logic_expression();

									std:: string line_no = std::to_string(_localctx->start->getLine());
									std::string text = _localctx->getText();
									((ExpressionContext)_localctx).str =  text;
									writeIntoparserLogFile("Line " + line_no + ": expression : logic_expression");
									writeIntoparserLogFile("");
									writeIntoparserLogFile(text);
									writeIntoparserLogFile("");
						  
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(317);
				((ExpressionContext)_localctx).v = variable();
				setState(318);
				match(ASSIGNOP);
				setState(319);
				logic_expression();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							((ExpressionContext)_localctx).str =  text;
							writeIntoparserLogFile("Line " + line_no + ": expression : variable ASSIGNOP logic_expression");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							writeIntoAsm("\tPOP AX");
							writeIntoAsm("\tMOV " + ((ExpressionContext)_localctx).v.var_name + ", AX");
							const_part = "";
							writeIntoAsm("\tPUSH AX");
						  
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
	public static class Logic_expressionContext extends ParserRuleContext {
		public Token LOGICOP;
		public List<Rel_expressionContext> rel_expression() {
			return getRuleContexts(Rel_expressionContext.class);
		}
		public Rel_expressionContext rel_expression(int i) {
			return getRuleContext(Rel_expressionContext.class,i);
		}
		public TerminalNode LOGICOP() { return getToken(C8086Parser.LOGICOP, 0); }
		public Logic_expressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_logic_expression; }
	}

	public final Logic_expressionContext logic_expression() throws RecognitionException {
		Logic_expressionContext _localctx = new Logic_expressionContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_logic_expression);
		try {
			setState(332);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,18,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(324);
				rel_expression();

									std:: string line_no = std::to_string(_localctx->start->getLine());
									std::string text = _localctx->getText();
									writeIntoparserLogFile("Line " + line_no + ": logic_expression : rel_expression");
									writeIntoparserLogFile("");
									writeIntoparserLogFile(text);
									writeIntoparserLogFile("");
						  
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(327);
				rel_expression();
				setState(328);
				((Logic_expressionContext)_localctx).LOGICOP = match(LOGICOP);
				setState(329);
				rel_expression();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							writeIntoparserLogFile("Line " + line_no + ": logic_expression : rel_expression LOGICOP rel_expression");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							std::string logicop = ((Logic_expressionContext)_localctx).LOGICOP->getText();
							writeIntoAsm("; Line " + line_no + " Logicop ");
							writeIntoAsm("\tPOP DX");
							writeIntoAsm("\tPOP AX");
							if(logicop == "||")
							{
								writeIntoAsm("\tCMP AX, 0");
								std::string true_label_final = getNewLabel();
								std::string false_label = getNewLabel();
								writeIntoAsm("\tJNE " + true_label_final);
								std::string exit_label = getNewLabel();
								writeIntoAsm("\tCMP DX, 0");
								writeIntoAsm("\tJNE " + true_label_final);
								writeIntoAsm("\tJMP " + false_label);
								printLabel(true_label_final);
								writeIntoAsm("\tPUSH 1");
								writeIntoAsm("\tJMP " + exit_label);
								printLabel(false_label);
								writeIntoAsm("\tPUSH 0");
								printLabel(exit_label);
							}
							else
							{
								std::string true_label_first = getNewLabel();
								std::string true_label_final = getNewLabel();
								std::string false_label = getNewLabel();
								std::string exit_label = getNewLabel();
								writeIntoAsm("\tCMP AX, 0");
								writeIntoAsm("\tJNE " + true_label_first);
								writeIntoAsm("\tJMP " + false_label);
								printLabel(true_label_first);
								writeIntoAsm("\tCMP DX, 0");
								writeIntoAsm("\tJNE " + true_label_final);
								writeIntoAsm("\tJMP " + false_label);
								printLabel(true_label_final);
								writeIntoAsm("\tPUSH 1");
								writeIntoAsm("\tJMP " + exit_label);
								printLabel(false_label);
								writeIntoAsm("\tPUSH 0");
								printLabel(exit_label);

							}
						  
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
	public static class Rel_expressionContext extends ParserRuleContext {
		public Token RELOP;
		public List<Simple_expressionContext> simple_expression() {
			return getRuleContexts(Simple_expressionContext.class);
		}
		public Simple_expressionContext simple_expression(int i) {
			return getRuleContext(Simple_expressionContext.class,i);
		}
		public TerminalNode RELOP() { return getToken(C8086Parser.RELOP, 0); }
		public Rel_expressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rel_expression; }
	}

	public final Rel_expressionContext rel_expression() throws RecognitionException {
		Rel_expressionContext _localctx = new Rel_expressionContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_rel_expression);
		try {
			setState(342);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(334);
				simple_expression(0);

									std:: string line_no = std::to_string(_localctx->start->getLine());
									std::string text = _localctx->getText();
									writeIntoparserLogFile("Line " + line_no + ": rel_expression	: simple_expression");
									writeIntoparserLogFile("");
									writeIntoparserLogFile(text);
									writeIntoparserLogFile("");
						  		
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(337);
				simple_expression(0);
				setState(338);
				((Rel_expressionContext)_localctx).RELOP = match(RELOP);
				setState(339);
				simple_expression(0);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							writeIntoparserLogFile("Line " + line_no + ": rel_expression	: simple_expression RELOP simple_expression");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							std::string relop = ((Rel_expressionContext)_localctx).RELOP->getText();
							writeIntoAsm("; Line " + line_no + "Relop ");
							writeIntoAsm("\tPOP DX");
							writeIntoAsm("\tPOP AX");
							writeIntoAsm("\tCMP AX, DX");
							std::string true_label= getNewLabel();
							std::string false_label = getNewLabel();
							if(relop == "<=")
					           writeIntoAsm("\tJLE "+ true_label);
							else if(relop == ">=")
					           writeIntoAsm("\tJGE "+ true_label);
							else if(relop == "<")
					           writeIntoAsm("\tJL "+ true_label);
							else if(relop == ">")
					           writeIntoAsm("\tJG "+ true_label);
							else if(relop == "==")
					           writeIntoAsm("\tJE "+ true_label);
							else if(relop == "!=")
					           writeIntoAsm("\tJNE "+ true_label);	
							writeIntoAsm("\tPUSH 0");
							writeIntoAsm("\tJMP "+ false_label);
							writeIntoAsm(true_label + ":");
							writeIntoAsm("\tPUSH 1");
							writeIntoAsm(false_label + ":");		
						  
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
	public static class Simple_expressionContext extends ParserRuleContext {
		public str_list var_list;
		public std::string line_no;
		public std::string const_value;
		public Simple_expressionContext s;
		public TermContext t;
		public Token ADDOP;
		public TermContext term() {
			return getRuleContext(TermContext.class,0);
		}
		public TerminalNode ADDOP() { return getToken(C8086Parser.ADDOP, 0); }
		public Simple_expressionContext simple_expression() {
			return getRuleContext(Simple_expressionContext.class,0);
		}
		public Simple_expressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_simple_expression; }
	}

	public final Simple_expressionContext simple_expression() throws RecognitionException {
		return simple_expression(0);
	}

	private Simple_expressionContext simple_expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		Simple_expressionContext _localctx = new Simple_expressionContext(_ctx, _parentState);
		Simple_expressionContext _prevctx = _localctx;
		int _startState = 36;
		enterRecursionRule(_localctx, 36, RULE_simple_expression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(345);
			((Simple_expressionContext)_localctx).t = term(0);

						std:: string line_no = std::to_string(_localctx->start->getLine());
						std::string text = _localctx->getText();
						writeIntoparserLogFile("Line " + line_no + ": simple_expression: term");
						writeIntoparserLogFile("");
						writeIntoparserLogFile(text);
						writeIntoparserLogFile("");
						((Simple_expressionContext)_localctx).const_value =  ((Simple_expressionContext)_localctx).t.const_value;
					  
			}
			_ctx.stop = _input.LT(-1);
			setState(355);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new Simple_expressionContext(_parentctx, _parentState);
					_localctx.s = _prevctx;
					pushNewRecursionContext(_localctx, _startState, RULE_simple_expression);
					setState(348);
					if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
					setState(349);
					((Simple_expressionContext)_localctx).ADDOP = match(ADDOP);
					setState(350);
					((Simple_expressionContext)_localctx).t = term(0);

					          			std:: string line_no = std::to_string(_localctx->start->getLine());
					          			std::string text = _localctx->getText();
					          			writeIntoparserLogFile("Line " + line_no + ": simple_expression: simple_expression ADDOP term");
					          			writeIntoparserLogFile("");
					          			writeIntoparserLogFile(text);
					          			writeIntoparserLogFile("");
					          			const_part_2nd = ((Simple_expressionContext)_localctx).s.const_value;
					          			writeIntoAsm("\tPOP DX");
					          			writeIntoAsm("\tPOP AX");
					          			if(((Simple_expressionContext)_localctx).ADDOP->getText() == "+")
					          			{
					          				writeIntoAsm("\tADD AX, DX");
					          			}
					          			else
					          			{
					          				writeIntoAsm("\tSUB AX, DX");
					          			}
					          			writeIntoAsm("\tPUSH AX");
					          		  
					}
					} 
				}
				setState(357);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TermContext extends ParserRuleContext {
		public str_list var_list;
		public std::string line_no;
		public std:: string str;
		public std::string const_value;
		public Unary_expressionContext u;
		public Token MULOP;
		public Unary_expressionContext unary_expression() {
			return getRuleContext(Unary_expressionContext.class,0);
		}
		public TermContext term() {
			return getRuleContext(TermContext.class,0);
		}
		public TerminalNode MULOP() { return getToken(C8086Parser.MULOP, 0); }
		public TermContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_term; }
	}

	public final TermContext term() throws RecognitionException {
		return term(0);
	}

	private TermContext term(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		TermContext _localctx = new TermContext(_ctx, _parentState);
		TermContext _prevctx = _localctx;
		int _startState = 38;
		enterRecursionRule(_localctx, 38, RULE_term, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(359);
			((TermContext)_localctx).u = unary_expression();

						std:: string line_no = std::to_string(_localctx->start->getLine());
						std::string text = _localctx->getText();
						((TermContext)_localctx).str =  text;
						writeIntoparserLogFile("Line " + line_no + ": term: unary_expression");
						writeIntoparserLogFile("");
						writeIntoparserLogFile(text);
						writeIntoparserLogFile("");
						((TermContext)_localctx).const_value =  ((TermContext)_localctx).u.const_value;
					  
			}
			_ctx.stop = _input.LT(-1);
			setState(369);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,21,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new TermContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_term);
					setState(362);
					if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
					setState(363);
					((TermContext)_localctx).MULOP = match(MULOP);
					setState(364);
					unary_expression();

					          			std:: string line_no = std::to_string(_localctx->start->getLine());
					          			std::string text = _localctx->getText();
					          			((TermContext)_localctx).str =  text;
					          			writeIntoparserLogFile("Line " + line_no + ": term: term MULOP unary_expression");
					          			writeIntoparserLogFile("");
					          			writeIntoparserLogFile(text);
					          			writeIntoparserLogFile("");
					          			if(((TermContext)_localctx).MULOP->getText() == "*")
					          			{
					          				writeIntoAsm("\tPOP CX");
					          				writeIntoAsm("\tPOP AX");
					          				writeIntoAsm("\tCWD");
					          				writeIntoAsm("\tMUL CX");
					          				writeIntoAsm("\tPUSH AX");
					          			}
					          			else
					          			{
					          				writeIntoAsm("\tPOP CX");
					          				writeIntoAsm("\tPOP AX");
					          				writeIntoAsm("\tCWD");
					          				writeIntoAsm("\tDIV CX");
					          				if(((TermContext)_localctx).MULOP->getText() == "/")
					          				{
					          					writeIntoAsm("\tPUSH AX");
					          				}
					          				else 
					          					writeIntoAsm("\tPUSH DX");
					          			}
					          			
					          			
					          		  
					}
					} 
				}
				setState(371);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,21,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Unary_expressionContext extends ParserRuleContext {
		public str_list var_list;
		public std::string line_no;
		public std:: string const_value;
		public Token ADDOP;
		public FactorContext f;
		public TerminalNode ADDOP() { return getToken(C8086Parser.ADDOP, 0); }
		public Unary_expressionContext unary_expression() {
			return getRuleContext(Unary_expressionContext.class,0);
		}
		public TerminalNode NOT() { return getToken(C8086Parser.NOT, 0); }
		public FactorContext factor() {
			return getRuleContext(FactorContext.class,0);
		}
		public Unary_expressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unary_expression; }
	}

	public final Unary_expressionContext unary_expression() throws RecognitionException {
		Unary_expressionContext _localctx = new Unary_expressionContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_unary_expression);
		try {
			setState(383);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ADDOP:
				enterOuterAlt(_localctx, 1);
				{
				setState(372);
				((Unary_expressionContext)_localctx).ADDOP = match(ADDOP);
				setState(373);
				unary_expression();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							writeIntoparserLogFile("Line " + line_no + ": unary_expression: ADDOP unary_expression");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							if(((Unary_expressionContext)_localctx).ADDOP->getText() == "-")
							{
								writeIntoAsm("\tPOP AX");
								writeIntoAsm("\tNEG AX");
								writeIntoAsm("\tPUSH AX");
							}
							else 
							{
								writeIntoAsm("\tPOP AX");
								writeIntoAsm("\tPUSH AX");
							}
						  
				}
				break;
			case NOT:
				enterOuterAlt(_localctx, 2);
				{
				setState(376);
				match(NOT);
				setState(377);
				unary_expression();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							writeIntoparserLogFile("Line " + line_no + ": unary_expression: NOT unary_expression");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
						  
				}
				break;
			case LPAREN:
			case ID:
			case CONST_INT:
			case CONST_FLOAT:
				enterOuterAlt(_localctx, 3);
				{
				setState(380);
				((Unary_expressionContext)_localctx).f = factor();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							writeIntoparserLogFile("Line " + line_no + ": unary_expression: factor");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							((Unary_expressionContext)_localctx).const_value =  ((Unary_expressionContext)_localctx).f.str;
						  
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
	public static class FactorContext extends ParserRuleContext {
		public std::string str;
		public VariableContext v;
		public Token ID;
		public VariableContext variable() {
			return getRuleContext(VariableContext.class,0);
		}
		public TerminalNode ID() { return getToken(C8086Parser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(C8086Parser.LPAREN, 0); }
		public Argument_listContext argument_list() {
			return getRuleContext(Argument_listContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(C8086Parser.RPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CONST_INT() { return getToken(C8086Parser.CONST_INT, 0); }
		public TerminalNode CONST_FLOAT() { return getToken(C8086Parser.CONST_FLOAT, 0); }
		public TerminalNode INCOP() { return getToken(C8086Parser.INCOP, 0); }
		public TerminalNode DECOP() { return getToken(C8086Parser.DECOP, 0); }
		public FactorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_factor; }
	}

	public final FactorContext factor() throws RecognitionException {
		FactorContext _localctx = new FactorContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_factor);
		try {
			setState(411);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,23,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(385);
				((FactorContext)_localctx).v = variable();

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							text = ((FactorContext)_localctx).v.str;
							writeIntoparserLogFile("Line " + line_no + ": factor: variable");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							// std:: string loop_label = getNewLabel();
							// loop_labels.push_back(loop_label);
							// printLabel(loop_label);
							writeIntoAsm("\t; Line "+line_no);
							writeIntoAsm("\tPUSH " + ((FactorContext)_localctx).v.var_name);
						  
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(388);
				((FactorContext)_localctx).ID = match(ID);
				setState(389);
				match(LPAREN);
				setState(390);
				argument_list();
				setState(391);
				match(RPAREN);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							writeIntoparserLogFile("Line " + line_no + ": factor: ID LPAREN argument_list RPAREN");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							writeIntoAsm("\t; Line "+line_no + " Function Call");
							std::string function_name = ((FactorContext)_localctx).ID->getText();
							SymbolInfo *si = st.lookUp(function_name);
							if(!si)
							{
								writeIntoErrorFile("Line No. " + line_no + " Function " + function_name + " not declared\n");
								syntaxErrorCount++;
							}
							else {
								writeIntoAsm("\t;line no : " +  line_no);
								writeIntoAsm("\tCALL " + function_name);
								writeIntoAsm("\tPUSH AX");
							}
						  
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(394);
				match(LPAREN);
				setState(395);
				expression();
				setState(396);
				match(RPAREN);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							writeIntoparserLogFile("Line " + line_no + ": factor: LPAREN expression RPAREN");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
						  
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(399);
				match(CONST_INT);

							
							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							((FactorContext)_localctx).str =  text;
							const_part = text;
							writeIntoparserLogFile("Line " + line_no + ": factor: CONST_INT");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							writeIntoAsm("\t; Line "+line_no);
							writeIntoAsm("\tPush " + text);
						  
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(401);
				match(CONST_FLOAT);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							const_part = text;
							writeIntoparserLogFile("Line " + line_no + ": factor: CONST_FLOAT");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
						  
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(403);
				((FactorContext)_localctx).v = variable();
				setState(404);
				match(INCOP);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							writeIntoparserLogFile("Line " + line_no + ": factor: variable INCOP");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							writeIntoAsm("\tMOV AX, " + ((FactorContext)_localctx).v.var_name);
							writeIntoAsm("\tPUSH AX");
							writeIntoAsm("\tINC AX");
							writeIntoAsm("\tMOV " + ((FactorContext)_localctx).v.var_name + ", AX");
						  
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(407);
				((FactorContext)_localctx).v = variable();
				setState(408);
				match(DECOP);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							writeIntoparserLogFile("Line " + line_no + ": factor: variable DECOP");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
							writeIntoAsm("\tMOV AX, " + ((FactorContext)_localctx).v.var_name);
							writeIntoAsm("\tPUSH AX");
							writeIntoAsm("\tDEC AX");
							writeIntoAsm("\tMOV " + ((FactorContext)_localctx).v.var_name + ", AX");
						  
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
	public static class Argument_listContext extends ParserRuleContext {
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public Argument_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argument_list; }
	}

	public final Argument_listContext argument_list() throws RecognitionException {
		Argument_listContext _localctx = new Argument_listContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_argument_list);
		try {
			setState(417);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LPAREN:
			case ADDOP:
			case NOT:
			case ID:
			case CONST_INT:
			case CONST_FLOAT:
				enterOuterAlt(_localctx, 1);
				{
				setState(413);
				arguments(0);

							std:: string line_no = std::to_string(_localctx->start->getLine());
							std::string text = _localctx->getText();
							writeIntoparserLogFile("Line " + line_no + ": argument_list : arguments");
							writeIntoparserLogFile("");
							writeIntoparserLogFile(text);
							writeIntoparserLogFile("");
						  
				}
				break;
			case RPAREN:
				enterOuterAlt(_localctx, 2);
				{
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
	public static class ArgumentsContext extends ParserRuleContext {
		public Logic_expressionContext logic_expression() {
			return getRuleContext(Logic_expressionContext.class,0);
		}
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(C8086Parser.COMMA, 0); }
		public ArgumentsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arguments; }
	}

	public final ArgumentsContext arguments() throws RecognitionException {
		return arguments(0);
	}

	private ArgumentsContext arguments(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ArgumentsContext _localctx = new ArgumentsContext(_ctx, _parentState);
		ArgumentsContext _prevctx = _localctx;
		int _startState = 46;
		enterRecursionRule(_localctx, 46, RULE_arguments, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(420);
			logic_expression();

						std:: string line_no = std::to_string(_localctx->start->getLine());
						std::string text = _localctx->getText();
						writeIntoparserLogFile("Line " + line_no + ": arguments : logic_expression");
						writeIntoparserLogFile("");
						writeIntoparserLogFile(text);
						writeIntoparserLogFile("");
					  
			}
			_ctx.stop = _input.LT(-1);
			setState(430);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,25,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new ArgumentsContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_arguments);
					setState(423);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(424);
					match(COMMA);
					setState(425);
					logic_expression();

					          			std:: string line_no = std::to_string(_localctx->start->getLine());
					          			std::string text = _localctx->getText();
					          			writeIntoparserLogFile("Line " + line_no + ": arguments : arguments COMMA logic_expression");
					          			writeIntoparserLogFile("");
					          			writeIntoparserLogFile(text);
					          			writeIntoparserLogFile("");
					          		  
					}
					} 
				}
				setState(432);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,25,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 1:
			return program_sempred((ProgramContext)_localctx, predIndex);
		case 5:
			return parameter_list_sempred((Parameter_listContext)_localctx, predIndex);
		case 10:
			return declaration_list_sempred((Declaration_listContext)_localctx, predIndex);
		case 11:
			return statements_sempred((StatementsContext)_localctx, predIndex);
		case 18:
			return simple_expression_sempred((Simple_expressionContext)_localctx, predIndex);
		case 19:
			return term_sempred((TermContext)_localctx, predIndex);
		case 23:
			return arguments_sempred((ArgumentsContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean program_sempred(ProgramContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean parameter_list_sempred(Parameter_listContext _localctx, int predIndex) {
		switch (predIndex) {
		case 1:
			return precpred(_ctx, 4);
		case 2:
			return precpred(_ctx, 3);
		}
		return true;
	}
	private boolean declaration_list_sempred(Declaration_listContext _localctx, int predIndex) {
		switch (predIndex) {
		case 3:
			return precpred(_ctx, 4);
		case 4:
			return precpred(_ctx, 3);
		}
		return true;
	}
	private boolean statements_sempred(StatementsContext _localctx, int predIndex) {
		switch (predIndex) {
		case 5:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean simple_expression_sempred(Simple_expressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 6:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean term_sempred(TermContext _localctx, int predIndex) {
		switch (predIndex) {
		case 7:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean arguments_sempred(ArgumentsContext _localctx, int predIndex) {
		switch (predIndex) {
		case 8:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001%\u01b2\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001<\b\u0001\n\u0001\f\u0001"+
		"?\t\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002J\b\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003"+
		"]\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0003\u0004q\b\u0004\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005"+
		"{\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0005\u0005\u0088\b\u0005\n\u0005\f\u0005\u008b\t\u0005\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0003\u0006\u0096\b\u0006\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0003\u0007\u00a2\b\u0007\u0001\b\u0001\b\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u00ac\b\t\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003\n\u00b6\b\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0005\n\u00c3\b\n\n\n\f\n\u00c6\t\n\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b"+
		"\u00d0\b\u000b\n\u000b\f\u000b\u00d3\t\u000b\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0003\f\u0127\b\f\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0003\r\u012f\b\r\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0003\u000e\u0139\b\u000e\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0003\u000f"+
		"\u0143\b\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u014d\b\u0010\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0003\u0011\u0157\b\u0011\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0005\u0012\u0162\b\u0012\n\u0012\f\u0012\u0165\t\u0012\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0005\u0013\u0170\b\u0013\n\u0013\f\u0013\u0173\t\u0013"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0003\u0014"+
		"\u0180\b\u0014\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u019c\b\u0015\u0001\u0016"+
		"\u0001\u0016\u0001\u0016\u0001\u0016\u0003\u0016\u01a2\b\u0016\u0001\u0017"+
		"\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017"+
		"\u0001\u0017\u0001\u0017\u0005\u0017\u01ad\b\u0017\n\u0017\f\u0017\u01b0"+
		"\t\u0017\u0001\u0017\u0000\u0007\u0002\n\u0014\u0016$&.\u0018\u0000\u0002"+
		"\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e"+
		" \"$&(*,.\u0000\u0000\u01c4\u00000\u0001\u0000\u0000\u0000\u00023\u0001"+
		"\u0000\u0000\u0000\u0004I\u0001\u0000\u0000\u0000\u0006\\\u0001\u0000"+
		"\u0000\u0000\bp\u0001\u0000\u0000\u0000\nz\u0001\u0000\u0000\u0000\f\u0095"+
		"\u0001\u0000\u0000\u0000\u000e\u00a1\u0001\u0000\u0000\u0000\u0010\u00a3"+
		"\u0001\u0000\u0000\u0000\u0012\u00ab\u0001\u0000\u0000\u0000\u0014\u00b5"+
		"\u0001\u0000\u0000\u0000\u0016\u00c7\u0001\u0000\u0000\u0000\u0018\u0126"+
		"\u0001\u0000\u0000\u0000\u001a\u012e\u0001\u0000\u0000\u0000\u001c\u0138"+
		"\u0001\u0000\u0000\u0000\u001e\u0142\u0001\u0000\u0000\u0000 \u014c\u0001"+
		"\u0000\u0000\u0000\"\u0156\u0001\u0000\u0000\u0000$\u0158\u0001\u0000"+
		"\u0000\u0000&\u0166\u0001\u0000\u0000\u0000(\u017f\u0001\u0000\u0000\u0000"+
		"*\u019b\u0001\u0000\u0000\u0000,\u01a1\u0001\u0000\u0000\u0000.\u01a3"+
		"\u0001\u0000\u0000\u000001\u0003\u0002\u0001\u000012\u0006\u0000\uffff"+
		"\uffff\u00002\u0001\u0001\u0000\u0000\u000034\u0006\u0001\uffff\uffff"+
		"\u000045\u0003\u0004\u0002\u000056\u0006\u0001\uffff\uffff\u00006=\u0001"+
		"\u0000\u0000\u000078\n\u0002\u0000\u000089\u0003\u0004\u0002\u00009:\u0006"+
		"\u0001\uffff\uffff\u0000:<\u0001\u0000\u0000\u0000;7\u0001\u0000\u0000"+
		"\u0000<?\u0001\u0000\u0000\u0000=;\u0001\u0000\u0000\u0000=>\u0001\u0000"+
		"\u0000\u0000>\u0003\u0001\u0000\u0000\u0000?=\u0001\u0000\u0000\u0000"+
		"@A\u0003\u000e\u0007\u0000AB\u0006\u0002\uffff\uffff\u0000BJ\u0001\u0000"+
		"\u0000\u0000CD\u0003\u0006\u0003\u0000DE\u0006\u0002\uffff\uffff\u0000"+
		"EJ\u0001\u0000\u0000\u0000FG\u0003\b\u0004\u0000GH\u0006\u0002\uffff\uffff"+
		"\u0000HJ\u0001\u0000\u0000\u0000I@\u0001\u0000\u0000\u0000IC\u0001\u0000"+
		"\u0000\u0000IF\u0001\u0000\u0000\u0000J\u0005\u0001\u0000\u0000\u0000"+
		"KL\u0003\u0012\t\u0000LM\u0005#\u0000\u0000MN\u0006\u0003\uffff\uffff"+
		"\u0000NO\u0005\u0010\u0000\u0000OP\u0003\n\u0005\u0000PQ\u0005\u0011\u0000"+
		"\u0000QR\u0005\u0016\u0000\u0000RS\u0006\u0003\uffff\uffff\u0000S]\u0001"+
		"\u0000\u0000\u0000TU\u0003\u0012\t\u0000UV\u0005#\u0000\u0000VW\u0006"+
		"\u0003\uffff\uffff\u0000WX\u0005\u0010\u0000\u0000XY\u0005\u0011\u0000"+
		"\u0000YZ\u0005\u0016\u0000\u0000Z[\u0006\u0003\uffff\uffff\u0000[]\u0001"+
		"\u0000\u0000\u0000\\K\u0001\u0000\u0000\u0000\\T\u0001\u0000\u0000\u0000"+
		"]\u0007\u0001\u0000\u0000\u0000^_\u0003\u0012\t\u0000_`\u0005#\u0000\u0000"+
		"`a\u0006\u0004\uffff\uffff\u0000ab\u0005\u0010\u0000\u0000bc\u0003\n\u0005"+
		"\u0000cd\u0005\u0011\u0000\u0000de\u0006\u0004\uffff\uffff\u0000ef\u0003"+
		"\f\u0006\u0000fg\u0006\u0004\uffff\uffff\u0000gq\u0001\u0000\u0000\u0000"+
		"hi\u0003\u0012\t\u0000ij\u0005#\u0000\u0000jk\u0006\u0004\uffff\uffff"+
		"\u0000kl\u0005\u0010\u0000\u0000lm\u0005\u0011\u0000\u0000mn\u0003\f\u0006"+
		"\u0000no\u0006\u0004\uffff\uffff\u0000oq\u0001\u0000\u0000\u0000p^\u0001"+
		"\u0000\u0000\u0000ph\u0001\u0000\u0000\u0000q\t\u0001\u0000\u0000\u0000"+
		"rs\u0006\u0005\uffff\uffff\u0000st\u0003\u0012\t\u0000tu\u0005#\u0000"+
		"\u0000uv\u0006\u0005\uffff\uffff\u0000v{\u0001\u0000\u0000\u0000wx\u0003"+
		"\u0012\t\u0000xy\u0006\u0005\uffff\uffff\u0000y{\u0001\u0000\u0000\u0000"+
		"zr\u0001\u0000\u0000\u0000zw\u0001\u0000\u0000\u0000{\u0089\u0001\u0000"+
		"\u0000\u0000|}\n\u0004\u0000\u0000}~\u0005\u0017\u0000\u0000~\u007f\u0003"+
		"\u0012\t\u0000\u007f\u0080\u0005#\u0000\u0000\u0080\u0081\u0006\u0005"+
		"\uffff\uffff\u0000\u0081\u0088\u0001\u0000\u0000\u0000\u0082\u0083\n\u0003"+
		"\u0000\u0000\u0083\u0084\u0005\u0017\u0000\u0000\u0084\u0085\u0003\u0012"+
		"\t\u0000\u0085\u0086\u0006\u0005\uffff\uffff\u0000\u0086\u0088\u0001\u0000"+
		"\u0000\u0000\u0087|\u0001\u0000\u0000\u0000\u0087\u0082\u0001\u0000\u0000"+
		"\u0000\u0088\u008b\u0001\u0000\u0000\u0000\u0089\u0087\u0001\u0000\u0000"+
		"\u0000\u0089\u008a\u0001\u0000\u0000\u0000\u008a\u000b\u0001\u0000\u0000"+
		"\u0000\u008b\u0089\u0001\u0000\u0000\u0000\u008c\u008d\u0005\u0012\u0000"+
		"\u0000\u008d\u008e\u0006\u0006\uffff\uffff\u0000\u008e\u008f\u0003\u0016"+
		"\u000b\u0000\u008f\u0090\u0005\u0013\u0000\u0000\u0090\u0091\u0006\u0006"+
		"\uffff\uffff\u0000\u0091\u0096\u0001\u0000\u0000\u0000\u0092\u0093\u0005"+
		"\u0012\u0000\u0000\u0093\u0094\u0005\u0013\u0000\u0000\u0094\u0096\u0006"+
		"\u0006\uffff\uffff\u0000\u0095\u008c\u0001\u0000\u0000\u0000\u0095\u0092"+
		"\u0001\u0000\u0000\u0000\u0096\r\u0001\u0000\u0000\u0000\u0097\u0098\u0003"+
		"\u0012\t\u0000\u0098\u0099\u0003\u0014\n\u0000\u0099\u009a\u0005\u0016"+
		"\u0000\u0000\u009a\u009b\u0006\u0007\uffff\uffff\u0000\u009b\u00a2\u0001"+
		"\u0000\u0000\u0000\u009c\u009d\u0003\u0012\t\u0000\u009d\u009e\u0003\u0010"+
		"\b\u0000\u009e\u009f\u0005\u0016\u0000\u0000\u009f\u00a0\u0006\u0007\uffff"+
		"\uffff\u0000\u00a0\u00a2\u0001\u0000\u0000\u0000\u00a1\u0097\u0001\u0000"+
		"\u0000\u0000\u00a1\u009c\u0001\u0000\u0000\u0000\u00a2\u000f\u0001\u0000"+
		"\u0000\u0000\u00a3\u00a4\u0006\b\uffff\uffff\u0000\u00a4\u0011\u0001\u0000"+
		"\u0000\u0000\u00a5\u00a6\u0005\r\u0000\u0000\u00a6\u00ac\u0006\t\uffff"+
		"\uffff\u0000\u00a7\u00a8\u0005\u000e\u0000\u0000\u00a8\u00ac\u0006\t\uffff"+
		"\uffff\u0000\u00a9\u00aa\u0005\u000f\u0000\u0000\u00aa\u00ac\u0006\t\uffff"+
		"\uffff\u0000\u00ab\u00a5\u0001\u0000\u0000\u0000\u00ab\u00a7\u0001\u0000"+
		"\u0000\u0000\u00ab\u00a9\u0001\u0000\u0000\u0000\u00ac\u0013\u0001\u0000"+
		"\u0000\u0000\u00ad\u00ae\u0006\n\uffff\uffff\u0000\u00ae\u00af\u0005#"+
		"\u0000\u0000\u00af\u00b6\u0006\n\uffff\uffff\u0000\u00b0\u00b1\u0005#"+
		"\u0000\u0000\u00b1\u00b2\u0005\u0014\u0000\u0000\u00b2\u00b3\u0005$\u0000"+
		"\u0000\u00b3\u00b4\u0005\u0015\u0000\u0000\u00b4\u00b6\u0006\n\uffff\uffff"+
		"\u0000\u00b5\u00ad\u0001\u0000\u0000\u0000\u00b5\u00b0\u0001\u0000\u0000"+
		"\u0000\u00b6\u00c4\u0001\u0000\u0000\u0000\u00b7\u00b8\n\u0004\u0000\u0000"+
		"\u00b8\u00b9\u0005\u0017\u0000\u0000\u00b9\u00ba\u0005#\u0000\u0000\u00ba"+
		"\u00c3\u0006\n\uffff\uffff\u0000\u00bb\u00bc\n\u0003\u0000\u0000\u00bc"+
		"\u00bd\u0005\u0017\u0000\u0000\u00bd\u00be\u0005#\u0000\u0000\u00be\u00bf"+
		"\u0005\u0014\u0000\u0000\u00bf\u00c0\u0005$\u0000\u0000\u00c0\u00c1\u0005"+
		"\u0015\u0000\u0000\u00c1\u00c3\u0006\n\uffff\uffff\u0000\u00c2\u00b7\u0001"+
		"\u0000\u0000\u0000\u00c2\u00bb\u0001\u0000\u0000\u0000\u00c3\u00c6\u0001"+
		"\u0000\u0000\u0000\u00c4\u00c2\u0001\u0000\u0000\u0000\u00c4\u00c5\u0001"+
		"\u0000\u0000\u0000\u00c5\u0015\u0001\u0000\u0000\u0000\u00c6\u00c4\u0001"+
		"\u0000\u0000\u0000\u00c7\u00c8\u0006\u000b\uffff\uffff\u0000\u00c8\u00c9"+
		"\u0003\u0018\f\u0000\u00c9\u00ca\u0006\u000b\uffff\uffff\u0000\u00ca\u00d1"+
		"\u0001\u0000\u0000\u0000\u00cb\u00cc\n\u0001\u0000\u0000\u00cc\u00cd\u0003"+
		"\u0018\f\u0000\u00cd\u00ce\u0006\u000b\uffff\uffff\u0000\u00ce\u00d0\u0001"+
		"\u0000\u0000\u0000\u00cf\u00cb\u0001\u0000\u0000\u0000\u00d0\u00d3\u0001"+
		"\u0000\u0000\u0000\u00d1\u00cf\u0001\u0000\u0000\u0000\u00d1\u00d2\u0001"+
		"\u0000\u0000\u0000\u00d2\u0017\u0001\u0000\u0000\u0000\u00d3\u00d1\u0001"+
		"\u0000\u0000\u0000\u00d4\u00d5\u0003\u000e\u0007\u0000\u00d5\u00d6\u0006"+
		"\f\uffff\uffff\u0000\u00d6\u0127\u0001\u0000\u0000\u0000\u00d7\u00d8\u0003"+
		"\u001a\r\u0000\u00d8\u00d9\u0006\f\uffff\uffff\u0000\u00d9\u0127\u0001"+
		"\u0000\u0000\u0000\u00da\u00db\u0003\f\u0006\u0000\u00db\u00dc\u0006\f"+
		"\uffff\uffff\u0000\u00dc\u0127\u0001\u0000\u0000\u0000\u00dd\u00de\u0005"+
		"\u0007\u0000\u0000\u00de\u00df\u0005\u0010\u0000\u0000\u00df\u00e0\u0003"+
		"\u001a\r\u0000\u00e0\u00e1\u0006\f\uffff\uffff\u0000\u00e1\u00e2\u0003"+
		"\u001a\r\u0000\u00e2\u00e3\u0006\f\uffff\uffff\u0000\u00e3\u00e4\u0003"+
		"\u001e\u000f\u0000\u00e4\u00e5\u0006\f\uffff\uffff\u0000\u00e5\u00e6\u0005"+
		"\u0011\u0000\u0000\u00e6\u00e7\u0006\f\uffff\uffff\u0000\u00e7\u00e8\u0003"+
		"\u0018\f\u0000\u00e8\u00e9\u0006\f\uffff\uffff\u0000\u00e9\u0127\u0001"+
		"\u0000\u0000\u0000\u00ea\u00eb\u0005\b\u0000\u0000\u00eb\u00ec\u0005\u0010"+
		"\u0000\u0000\u00ec\u00ed\u0005#\u0000\u0000\u00ed\u00ee\u0005!\u0000\u0000"+
		"\u00ee\u00ef\u0005$\u0000\u0000\u00ef\u00f0\u0005\"\u0000\u0000\u00f0"+
		"\u00f1\u0005$\u0000\u0000\u00f1\u00f2\u0005\u0011\u0000\u0000\u00f2\u00f3"+
		"\u0003\f\u0006\u0000\u00f3\u00f4\u0006\f\uffff\uffff\u0000\u00f4\u0127"+
		"\u0001\u0000\u0000\u0000\u00f5\u00f6\u0005\t\u0000\u0000\u00f6\u00f7\u0005"+
		"\u0010\u0000\u0000\u00f7\u00f8\u0005#\u0000\u0000\u00f8\u00f9\u0005!\u0000"+
		"\u0000\u00f9\u00fa\u0005#\u0000\u0000\u00fa\u00fb\u0005\u0011\u0000\u0000"+
		"\u00fb\u00fc\u0003\f\u0006\u0000\u00fc\u00fd\u0006\f\uffff\uffff\u0000"+
		"\u00fd\u0127\u0001\u0000\u0000\u0000\u00fe\u00ff\u0005\u0005\u0000\u0000"+
		"\u00ff\u0100\u0005\u0010\u0000\u0000\u0100\u0101\u0003\u001e\u000f\u0000"+
		"\u0101\u0102\u0006\f\uffff\uffff\u0000\u0102\u0103\u0005\u0011\u0000\u0000"+
		"\u0103\u0104\u0003\u0018\f\u0000\u0104\u0105\u0006\f\uffff\uffff\u0000"+
		"\u0105\u0106\u0005\u0006\u0000\u0000\u0106\u0107\u0003\u0018\f\u0000\u0107"+
		"\u0108\u0006\f\uffff\uffff\u0000\u0108\u0127\u0001\u0000\u0000\u0000\u0109"+
		"\u010a\u0005\u0005\u0000\u0000\u010a\u010b\u0005\u0010\u0000\u0000\u010b"+
		"\u010c\u0003\u001e\u000f\u0000\u010c\u010d\u0006\f\uffff\uffff\u0000\u010d"+
		"\u010e\u0005\u0011\u0000\u0000\u010e\u010f\u0003\u0018\f\u0000\u010f\u0110"+
		"\u0006\f\uffff\uffff\u0000\u0110\u0127\u0001\u0000\u0000\u0000\u0111\u0112"+
		"\u0005\n\u0000\u0000\u0112\u0113\u0005\u0010\u0000\u0000\u0113\u0114\u0006"+
		"\f\uffff\uffff\u0000\u0114\u0115\u0003\u001e\u000f\u0000\u0115\u0116\u0006"+
		"\f\uffff\uffff\u0000\u0116\u0117\u0005\u0011\u0000\u0000\u0117\u0118\u0006"+
		"\f\uffff\uffff\u0000\u0118\u0119\u0003\u0018\f\u0000\u0119\u011a\u0006"+
		"\f\uffff\uffff\u0000\u011a\u0127\u0001\u0000\u0000\u0000\u011b\u011c\u0005"+
		"\u000b\u0000\u0000\u011c\u011d\u0005\u0010\u0000\u0000\u011d\u011e\u0005"+
		"#\u0000\u0000\u011e\u011f\u0005\u0011\u0000\u0000\u011f\u0120\u0005\u0016"+
		"\u0000\u0000\u0120\u0127\u0006\f\uffff\uffff\u0000\u0121\u0122\u0005\f"+
		"\u0000\u0000\u0122\u0123\u0003\u001e\u000f\u0000\u0123\u0124\u0005\u0016"+
		"\u0000\u0000\u0124\u0125\u0006\f\uffff\uffff\u0000\u0125\u0127\u0001\u0000"+
		"\u0000\u0000\u0126\u00d4\u0001\u0000\u0000\u0000\u0126\u00d7\u0001\u0000"+
		"\u0000\u0000\u0126\u00da\u0001\u0000\u0000\u0000\u0126\u00dd\u0001\u0000"+
		"\u0000\u0000\u0126\u00ea\u0001\u0000\u0000\u0000\u0126\u00f5\u0001\u0000"+
		"\u0000\u0000\u0126\u00fe\u0001\u0000\u0000\u0000\u0126\u0109\u0001\u0000"+
		"\u0000\u0000\u0126\u0111\u0001\u0000\u0000\u0000\u0126\u011b\u0001\u0000"+
		"\u0000\u0000\u0126\u0121\u0001\u0000\u0000\u0000\u0127\u0019\u0001\u0000"+
		"\u0000\u0000\u0128\u0129\u0005\u0016\u0000\u0000\u0129\u012f\u0006\r\uffff"+
		"\uffff\u0000\u012a\u012b\u0003\u001e\u000f\u0000\u012b\u012c\u0005\u0016"+
		"\u0000\u0000\u012c\u012d\u0006\r\uffff\uffff\u0000\u012d\u012f\u0001\u0000"+
		"\u0000\u0000\u012e\u0128\u0001\u0000\u0000\u0000\u012e\u012a\u0001\u0000"+
		"\u0000\u0000\u012f\u001b\u0001\u0000\u0000\u0000\u0130\u0131\u0005#\u0000"+
		"\u0000\u0131\u0139\u0006\u000e\uffff\uffff\u0000\u0132\u0133\u0005#\u0000"+
		"\u0000\u0133\u0134\u0005\u0014\u0000\u0000\u0134\u0135\u0003\u001e\u000f"+
		"\u0000\u0135\u0136\u0005\u0015\u0000\u0000\u0136\u0137\u0006\u000e\uffff"+
		"\uffff\u0000\u0137\u0139\u0001\u0000\u0000\u0000\u0138\u0130\u0001\u0000"+
		"\u0000\u0000\u0138\u0132\u0001\u0000\u0000\u0000\u0139\u001d\u0001\u0000"+
		"\u0000\u0000\u013a\u013b\u0003 \u0010\u0000\u013b\u013c\u0006\u000f\uffff"+
		"\uffff\u0000\u013c\u0143\u0001\u0000\u0000\u0000\u013d\u013e\u0003\u001c"+
		"\u000e\u0000\u013e\u013f\u0005 \u0000\u0000\u013f\u0140\u0003 \u0010\u0000"+
		"\u0140\u0141\u0006\u000f\uffff\uffff\u0000\u0141\u0143\u0001\u0000\u0000"+
		"\u0000\u0142\u013a\u0001\u0000\u0000\u0000\u0142\u013d\u0001\u0000\u0000"+
		"\u0000\u0143\u001f\u0001\u0000\u0000\u0000\u0144\u0145\u0003\"\u0011\u0000"+
		"\u0145\u0146\u0006\u0010\uffff\uffff\u0000\u0146\u014d\u0001\u0000\u0000"+
		"\u0000\u0147\u0148\u0003\"\u0011\u0000\u0148\u0149\u0005\u001f\u0000\u0000"+
		"\u0149\u014a\u0003\"\u0011\u0000\u014a\u014b\u0006\u0010\uffff\uffff\u0000"+
		"\u014b\u014d\u0001\u0000\u0000\u0000\u014c\u0144\u0001\u0000\u0000\u0000"+
		"\u014c\u0147\u0001\u0000\u0000\u0000\u014d!\u0001\u0000\u0000\u0000\u014e"+
		"\u014f\u0003$\u0012\u0000\u014f\u0150\u0006\u0011\uffff\uffff\u0000\u0150"+
		"\u0157\u0001\u0000\u0000\u0000\u0151\u0152\u0003$\u0012\u0000\u0152\u0153"+
		"\u0005\u001e\u0000\u0000\u0153\u0154\u0003$\u0012\u0000\u0154\u0155\u0006"+
		"\u0011\uffff\uffff\u0000\u0155\u0157\u0001\u0000\u0000\u0000\u0156\u014e"+
		"\u0001\u0000\u0000\u0000\u0156\u0151\u0001\u0000\u0000\u0000\u0157#\u0001"+
		"\u0000\u0000\u0000\u0158\u0159\u0006\u0012\uffff\uffff\u0000\u0159\u015a"+
		"\u0003&\u0013\u0000\u015a\u015b\u0006\u0012\uffff\uffff\u0000\u015b\u0163"+
		"\u0001\u0000\u0000\u0000\u015c\u015d\n\u0001\u0000\u0000\u015d\u015e\u0005"+
		"\u0018\u0000\u0000\u015e\u015f\u0003&\u0013\u0000\u015f\u0160\u0006\u0012"+
		"\uffff\uffff\u0000\u0160\u0162\u0001\u0000\u0000\u0000\u0161\u015c\u0001"+
		"\u0000\u0000\u0000\u0162\u0165\u0001\u0000\u0000\u0000\u0163\u0161\u0001"+
		"\u0000\u0000\u0000\u0163\u0164\u0001\u0000\u0000\u0000\u0164%\u0001\u0000"+
		"\u0000\u0000\u0165\u0163\u0001\u0000\u0000\u0000\u0166\u0167\u0006\u0013"+
		"\uffff\uffff\u0000\u0167\u0168\u0003(\u0014\u0000\u0168\u0169\u0006\u0013"+
		"\uffff\uffff\u0000\u0169\u0171\u0001\u0000\u0000\u0000\u016a\u016b\n\u0001"+
		"\u0000\u0000\u016b\u016c\u0005\u001a\u0000\u0000\u016c\u016d\u0003(\u0014"+
		"\u0000\u016d\u016e\u0006\u0013\uffff\uffff\u0000\u016e\u0170\u0001\u0000"+
		"\u0000\u0000\u016f\u016a\u0001\u0000\u0000\u0000\u0170\u0173\u0001\u0000"+
		"\u0000\u0000\u0171\u016f\u0001\u0000\u0000\u0000\u0171\u0172\u0001\u0000"+
		"\u0000\u0000\u0172\'\u0001\u0000\u0000\u0000\u0173\u0171\u0001\u0000\u0000"+
		"\u0000\u0174\u0175\u0005\u0018\u0000\u0000\u0175\u0176\u0003(\u0014\u0000"+
		"\u0176\u0177\u0006\u0014\uffff\uffff\u0000\u0177\u0180\u0001\u0000\u0000"+
		"\u0000\u0178\u0179\u0005\u001d\u0000\u0000\u0179\u017a\u0003(\u0014\u0000"+
		"\u017a\u017b\u0006\u0014\uffff\uffff\u0000\u017b\u0180\u0001\u0000\u0000"+
		"\u0000\u017c\u017d\u0003*\u0015\u0000\u017d\u017e\u0006\u0014\uffff\uffff"+
		"\u0000\u017e\u0180\u0001\u0000\u0000\u0000\u017f\u0174\u0001\u0000\u0000"+
		"\u0000\u017f\u0178\u0001\u0000\u0000\u0000\u017f\u017c\u0001\u0000\u0000"+
		"\u0000\u0180)\u0001\u0000\u0000\u0000\u0181\u0182\u0003\u001c\u000e\u0000"+
		"\u0182\u0183\u0006\u0015\uffff\uffff\u0000\u0183\u019c\u0001\u0000\u0000"+
		"\u0000\u0184\u0185\u0005#\u0000\u0000\u0185\u0186\u0005\u0010\u0000\u0000"+
		"\u0186\u0187\u0003,\u0016\u0000\u0187\u0188\u0005\u0011\u0000\u0000\u0188"+
		"\u0189\u0006\u0015\uffff\uffff\u0000\u0189\u019c\u0001\u0000\u0000\u0000"+
		"\u018a\u018b\u0005\u0010\u0000\u0000\u018b\u018c\u0003\u001e\u000f\u0000"+
		"\u018c\u018d\u0005\u0011\u0000\u0000\u018d\u018e\u0006\u0015\uffff\uffff"+
		"\u0000\u018e\u019c\u0001\u0000\u0000\u0000\u018f\u0190\u0005$\u0000\u0000"+
		"\u0190\u019c\u0006\u0015\uffff\uffff\u0000\u0191\u0192\u0005%\u0000\u0000"+
		"\u0192\u019c\u0006\u0015\uffff\uffff\u0000\u0193\u0194\u0003\u001c\u000e"+
		"\u0000\u0194\u0195\u0005\u001b\u0000\u0000\u0195\u0196\u0006\u0015\uffff"+
		"\uffff\u0000\u0196\u019c\u0001\u0000\u0000\u0000\u0197\u0198\u0003\u001c"+
		"\u000e\u0000\u0198\u0199\u0005\u001c\u0000\u0000\u0199\u019a\u0006\u0015"+
		"\uffff\uffff\u0000\u019a\u019c\u0001\u0000\u0000\u0000\u019b\u0181\u0001"+
		"\u0000\u0000\u0000\u019b\u0184\u0001\u0000\u0000\u0000\u019b\u018a\u0001"+
		"\u0000\u0000\u0000\u019b\u018f\u0001\u0000\u0000\u0000\u019b\u0191\u0001"+
		"\u0000\u0000\u0000\u019b\u0193\u0001\u0000\u0000\u0000\u019b\u0197\u0001"+
		"\u0000\u0000\u0000\u019c+\u0001\u0000\u0000\u0000\u019d\u019e\u0003.\u0017"+
		"\u0000\u019e\u019f\u0006\u0016\uffff\uffff\u0000\u019f\u01a2\u0001\u0000"+
		"\u0000\u0000\u01a0\u01a2\u0001\u0000\u0000\u0000\u01a1\u019d\u0001\u0000"+
		"\u0000\u0000\u01a1\u01a0\u0001\u0000\u0000\u0000\u01a2-\u0001\u0000\u0000"+
		"\u0000\u01a3\u01a4\u0006\u0017\uffff\uffff\u0000\u01a4\u01a5\u0003 \u0010"+
		"\u0000\u01a5\u01a6\u0006\u0017\uffff\uffff\u0000\u01a6\u01ae\u0001\u0000"+
		"\u0000\u0000\u01a7\u01a8\n\u0002\u0000\u0000\u01a8\u01a9\u0005\u0017\u0000"+
		"\u0000\u01a9\u01aa\u0003 \u0010\u0000\u01aa\u01ab\u0006\u0017\uffff\uffff"+
		"\u0000\u01ab\u01ad\u0001\u0000\u0000\u0000\u01ac\u01a7\u0001\u0000\u0000"+
		"\u0000\u01ad\u01b0\u0001\u0000\u0000\u0000\u01ae\u01ac\u0001\u0000\u0000"+
		"\u0000\u01ae\u01af\u0001\u0000\u0000\u0000\u01af/\u0001\u0000\u0000\u0000"+
		"\u01b0\u01ae\u0001\u0000\u0000\u0000\u001a=I\\pz\u0087\u0089\u0095\u00a1"+
		"\u00ab\u00b5\u00c2\u00c4\u00d1\u0126\u012e\u0138\u0142\u014c\u0156\u0163"+
		"\u0171\u017f\u019b\u01a1\u01ae";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}