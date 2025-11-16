parser grammar C8086Parser;

options {
    tokenVocab = C8086Lexer;
}

@parser::header {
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
}

@parser::members {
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
}


start : p = program
	{
		std:: string line_no = std::to_string($ctx->start->getLine());
		line_no = std::to_string($p.ctx->stop->getLine());
		writeIntoparserLogFile("Line " + line_no + ": start : program");
		st.printAll();
        writeIntoparserLogFile("Parsing completed successfully with " + std::to_string(syntaxErrorCount) + " syntax errors.");
	}
	;

program returns [std:: string str] : p = program u = unit 
	      {
			std:: string line_no = std::to_string($ctx->start->getLine());
			line_no = std::to_string($u.ctx->stop->getLine());
			std::string text = $ctx->getText();
			text = $p.str + "\n" + $u.str;
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": program : program unit ");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	| u = unit
	 {
			$str = $u.str;
			std:: string line_no = std::to_string($ctx->start->getLine());
			line_no = std::to_string($u.ctx->stop->getLine());
			std::string text = $ctx->getText();
			text = $u.str;
			writeIntoparserLogFile("Line " + line_no + ": program : unit");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	;
	
unit returns [std:: string str] : v = var_declaration
		 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = $v.str;
			text = $str;
			writeIntoparserLogFile("Line " + line_no + ": unit : var_declaration");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
     | func_declaration
	 	 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			text = $func_declaration.str;
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": unit : func_declaration");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
     | f = func_definition
	    {
					std:: string line_no = std::to_string($ctx->start->getLine());
					line_no = std::to_string($f.ctx->stop->getLine());
					std::string text = $ctx->getText();
					text = $f.str;
					$str = text;
					writeIntoparserLogFile("Line " + line_no + ": unit : func_definition");
					writeIntoparserLogFile("");
					writeIntoparserLogFile(text);
					writeIntoparserLogFile("");
		  }
     ;
     
func_declaration returns [std:: string str] : t = type_specifier ID {SymbolInfo* si1 = new SymbolInfo($ID->getText(), "ID");
std :: string line_no1  = $t.var_list.getVar(0);
					bool success1 = st.insert(si1);
					if (!success1) {
						cout <<$ID->getText() << " id already exisits "  << " at line " << line_no1 << endl;
					}}  LPAREN parameter_list RPAREN SEMICOLON
		 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			text = $type_specifier.str + " " + $ID->getText() + "(" + $parameter_list.str + ");";
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": func_declaration : type_specifier ID LPAREN parameter_list RPAREN SEMICOLON");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			st.exitScope();
		  }

		| t = type_specifier ID  {SymbolInfo* si1 = new SymbolInfo($ID->getText(), "ID");
std :: string line_no1  = $t.var_list.getVar(0);
					bool success1 = st.insert(si1);
					if (!success1) {
						cout <<$ID->getText() << " id already exisits "  << " at line " << line_no1 << endl;
					}} LPAREN  RPAREN sm = SEMICOLON
		 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			text = $t.str + " " + $ID->getText() + "();";
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": func_declaration : type_specifier ID LPAREN  RPAREN SEMICOLON");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			
		  }
		;

func_definition returns [std::string str] : t = type_specifier ID{SymbolInfo* si1 = new SymbolInfo($ID->getText(), "ID");
std :: string line_no1  = $t.var_list.getVar(0);
					bool success1 = st.insert(si1);
					if (!success1) {
						cout <<$ID->getText() << " id already exisits "  << " at line " << line_no1 << endl;
					}} LPAREN  p = parameter_list RPAREN  c = compound_statement
		 {
					std:: string line_no = std::to_string($ctx->start->getLine());
					line_no = std::to_string($c.ctx->stop->getLine());
					std::string text = $ctx->getText();
					text = $t.str + " " + $ID->getText() + "(" + $p.str + ")" + $c.str;
					$str = text;
					writeIntoparserLogFile("Line " + line_no + ": func_definition : type_specifier ID LPAREN parameter_list RPAREN compound_statement");
					writeIntoparserLogFile("");
					writeIntoparserLogFile(text);
					writeIntoparserLogFile("");

					
					
					variables.clear();
					
			
		  }
		| t =type_specifier ID {SymbolInfo* si1 = new SymbolInfo($ID->getText(), "ID");
std :: string line_no1  = $t.var_list.getVar(0);
					bool success1 = st.insert(si1);
					if (!success1) {
						cout <<$ID->getText() << " id already exisits "  << " at line " << line_no1 << endl;
					}} LPAREN  RPAREN c =compound_statement
		 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			line_no = std::to_string($c.ctx->stop->getLine());
			std::string text = $ctx->getText();
			text = $t.str + " " + $ID->getText() + "()" + $c.str;
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": func_definition : type_specifier ID LPAREN RPAREN compound_statement");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			
			
		  }
 		;				

//D......................................
parameter_list returns [std:: string str]  : p = parameter_list COMMA t = type_specifier ID
		 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			text = $p.str + ", " + $t.str + " " + $ID->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": parameter_list : parameter_list COMMA type_specifier ID");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			variables.push_back({$ID->getText(), $t.str});
			
		  }
		| p = parameter_list COMMA type_specifier
		 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			text = $p.str + ", " + $type_specifier.str;
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": parameter_list : parameter_list COMMA type_specifier");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			
		  }
 		| t = type_specifier ID
		 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			text = $t.str + " " + $ID->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": parameter_list : type_specifier ID");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			variables.push_back({$ID->getText(), $t.str});
		  }
		| type_specifier
		 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": parameter_list : type_specifier");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
 		;

 		
compound_statement returns [std:: string str] : LCURL {st.enterScope();}   s = statements RCURL
					{
					std:: string line_no = std::to_string($ctx->start->getLine());
					line_no = std::to_string($RCURL->getLine());
					std::string text = $ctx->getText();
					text = $LCURL->getText() + "\n" + $s.str + "\n" + $RCURL->getText();
					$str = text;
					writeIntoparserLogFile("Line " + line_no + ": compound_statement : LCURL statements RCURL");
					writeIntoparserLogFile("");
					writeIntoparserLogFile(text);
					writeIntoparserLogFile("");
					for(int i = 0; i < variables.size(); i++) {
						SymbolInfo* si = new SymbolInfo(variables[i].first, "ID");
						st.insert(si);
						cout << variables[i].first << " id inserted at line " << variables[i].second << endl;
					}
					st.printAll();
					st.exitScope();
		         }
 		    | LCURL RCURL
			 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			line_no = std::to_string($RCURL->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": compound_statement : LCURL RCURL");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			
		  }
 		    ;
 		    
var_declaration returns [std::string str]
    : t=type_specifier dl=declaration_list sm=SEMICOLON 
	 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			text = $t.str + " " + $dl.str+ ";";
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": var_declaration : type_specifier declaration_list SEMICOLON");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");

		  }
        

    | t=type_specifier de=declaration_list_err sm=SEMICOLON {
        writeIntoErrorFile(
            std::string("Line# ") + std::to_string($sm->getLine()) +
            " with error name: " + $de.error_name +
            " - Syntax error at declaration list of variable declaration"
        );
        syntaxErrorCount++;
      }
    ;

declaration_list_err returns [std::string error_name]: {
        $error_name = "Error in declaration list";
    };

 		 
	
type_specifier returns [str_list var_list,std::string str]
        : INT {
            
			
			std::string type = $INT->getText();
			$str = type;
			std::string line_no = std::to_string($INT->getLine());
			$var_list.add(line_no);
			$var_list.add(type);
			
			writeIntoparserLogFile("Line " + line_no + ": type_specifier: " + "INT");
			writeIntoparserLogFile("");
			writeIntoparserLogFile($var_list.getVar(1));
			writeIntoparserLogFile("");

        }
 		| FLOAT {
            std::string type = $FLOAT->getText();
			$str = type;
			std::string line_no = std::to_string($FLOAT->getLine());
			$var_list.add(line_no);
			$var_list.add(type);
			
			writeIntoparserLogFile("Line " + line_no + ": type_specifier: " + "FLOAT");
			writeIntoparserLogFile("");
			writeIntoparserLogFile($var_list.getVar(1));
			writeIntoparserLogFile("");
        }
 		| VOID {
            std::string type = $VOID->getText();
			$str = type;
			std::string line_no = std::to_string($VOID->getLine());
			$var_list.add(line_no);
			$var_list.add(type);
			
			writeIntoparserLogFile("Line " + line_no + ": type_specifier: " + "VOID");
			writeIntoparserLogFile("");
			writeIntoparserLogFile($var_list.getVar(1));
			writeIntoparserLogFile("");
        }
 		;

// declaration_list : declaration_list COMMA ID
//                   | declaration_list COMMA ID LTHIRD CONST_INT RTHIRD
//                   | ID
// 					 | ID LTHIRD CONST_INT RTHIRD

declaration_list returns [std::string str] : dl=declaration_list  COMMA ID 
			 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": declaration_list : declaration_list COMMA ID");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			SymbolInfo* si = new SymbolInfo($ID->getText(), "ID");
			bool success = st.insert(si);
			if (!success) {
				cout <<$ID->getText() << " id already exisits "  << " at line " << line_no << endl;
			}
		  }
 		  | dl = declaration_list  COMMA ID LTHIRD 
		  CONST_INT RTHIRD
		   {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": declaration_list : declaration_list COMMA ID LTHIRD CONST_INT RTHIRD");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			SymbolInfo* si = new SymbolInfo($ID->getText(), "ID");
			bool success = st.insert(si);
			if (!success) {
				cout <<$ID->getText() << " id already exisits "  << " at line " << line_no << endl;
			}
		  }
			
 		  | ID 
		   {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": declaration_list : ID");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			SymbolInfo* si = new SymbolInfo($ID->getText(), "ID");
			bool success = st.insert(si);
			if (!success) {
				cout <<$ID->getText() << " id already exisits "  << " at line " << line_no << endl;
			}

		  }
 		  | ID LTHIRD CONST_INT RTHIRD
		  	 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": declaration_list : ID LTHIRD CONST_INT RTHIRD");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			SymbolInfo* si = new SymbolInfo($ID->getText(), "ID");
			bool success = st.insert(si);
			if (!success) {
				cout <<$ID->getText() << " id already exisits "  << " at line " << line_no << endl;
				 
			}
		  }
 		  ;
 		  
statements returns [std::string str] : s = statement
	         {
					std:: string line_no = std::to_string($ctx->start->getLine());
					std::string text = $ctx->getText();
					text = $s.str;
					$str = text;
					writeIntoparserLogFile("Line " + line_no + ": statements : statement");
					writeIntoparserLogFile("");
					writeIntoparserLogFile(text);
					writeIntoparserLogFile("");
		  }
	   |  ss =  statements s =statement
	    {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			text = $ss.str + "\n" + $s.str;
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": statements : statements statement");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	   ;
	   
statement returns [std::string str]  : var_declaration
	        {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			text = $var_declaration.str;
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": statement : var_declaration");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	  | expression_statement
	   {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": statement : expression_statement");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	  | compound_statement
		{
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = $compound_statement.str;
			text = $compound_statement.str;
			writeIntoparserLogFile("Line " + line_no + ": factor: variable INCOP");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	  | FOR LPAREN expression_statement expression_statement expression RPAREN statement
	  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": statement : FOR LPAREN expression_statement expression_statement expression RPAREN statement");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	  | IF LPAREN expression RPAREN statement ELSE statement
	  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": statement : IF LPAREN expression RPAREN statement ELSE statement");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	  | IF LPAREN expression RPAREN statement
	  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": statement : IF LPAREN expression RPAREN statement");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	  | WHILE LPAREN expression RPAREN statement
	  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": statement : WHILE LPAREN expression RPAREN statement");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	  | PRINTLN LPAREN ID RPAREN SEMICOLON
	  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": statement : PRINTLN LPAREN ID RPAREN SEMICOLON");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			
		  }
	  | RETURN e = expression SEMICOLON
	   {
					std:: string line_no = std::to_string($ctx->start->getLine());
					std::string text = $ctx->getText();
					text = "return " + $e.str + ";";
					$str = text;
					writeIntoparserLogFile("Line " + line_no + ": statement : RETURN expression SEMICOLON");
					writeIntoparserLogFile("");
					writeIntoparserLogFile(text);
					writeIntoparserLogFile("");
		  }
	  ;
	  
expression_statement 	: SEMICOLON			
			| expression SEMICOLON 
			 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": expression_statement : expression SEMICOLON");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
			;
	  
variable returns [str_list var_list,std::string str] : ID 	
		{
			std ::string line_no = std::to_string($ID->getLine());
			std::string id = $ID->getText();
			$var_list.add(line_no);
			$var_list.add(id);
			writeIntoparserLogFile("Line " + std::to_string($ID->getLine()) + ": variable: ID");
			writeIntoparserLogFile("");
			writeIntoparserLogFile($ID->getText());
			$str = $ID->getText();
			writeIntoparserLogFile("");
			

		}	
	 | ID LTHIRD expression RTHIRD 
	  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": variable: ID LTHIRD expression RTHIRD");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			
		  }
	 ;
	 
 expression returns [std::string str] : logic_expression	
               {
					std:: string line_no = std::to_string($ctx->start->getLine());
					std::string text = $ctx->getText();
					$str = text;
					writeIntoparserLogFile("Line " + line_no + ": expression : logic_expression");
					writeIntoparserLogFile("");
					writeIntoparserLogFile(text);
					writeIntoparserLogFile("");
		  }
	   | variable ASSIGNOP logic_expression 
	    {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": expression : variable ASSIGNOP logic_expression");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }	
	   ;
			
logic_expression : rel_expression 	
	              {
					std:: string line_no = std::to_string($ctx->start->getLine());
					std::string text = $ctx->getText();
					writeIntoparserLogFile("Line " + line_no + ": logic_expression : rel_expression");
					writeIntoparserLogFile("");
					writeIntoparserLogFile(text);
					writeIntoparserLogFile("");
		  }
		 | rel_expression LOGICOP rel_expression 	
		  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": logic_expression : rel_expression LOGICOP rel_expression");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
		 ;
			
rel_expression	: simple_expression 
				 {
					std:: string line_no = std::to_string($ctx->start->getLine());
					std::string text = $ctx->getText();
					writeIntoparserLogFile("Line " + line_no + ": rel_expression	: simple_expression");
					writeIntoparserLogFile("");
					writeIntoparserLogFile(text);
					writeIntoparserLogFile("");
		  		}
		| simple_expression RELOP simple_expression	
		 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": rel_expression	: simple_expression RELOP simple_expression");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
		;
				
simple_expression returns  [str_list var_list,std::string line_no]: t = term 
		  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": simple_expression: term");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
		  | simple_expression ADDOP term 
		  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": simple_expression: simple_expression ADDOP term");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
		  ;
					
term returns [str_list var_list,std::string line_no,std:: string str] :	u = unary_expression
	   {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": term: unary_expression");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
     |  term MULOP unary_expression
	  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": term: term MULOP unary_expression");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
     ;

unary_expression returns [str_list var_list,std::string line_no]  : ADDOP unary_expression  
		 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": unary_expression: ADDOP unary_expression");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
		 | NOT unary_expression 
		  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": unary_expression: NOT unary_expression");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
		 | factor 
		 
			 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": unary_expression: factor");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
		  
		 
		 ;
	
factor returns [std::string str]	: v = variable 
	
		 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			text = $v.str;
			writeIntoparserLogFile("Line " + line_no + ": factor: variable");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	
	| ID LPAREN argument_list RPAREN
	 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": factor: ID LPAREN argument_list RPAREN");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			
		  }
	| LPAREN expression RPAREN
	 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": factor: LPAREN expression RPAREN");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	| CONST_INT 
	 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": factor: CONST_INT");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	| CONST_FLOAT
	 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": factor: CONST_FLOAT");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	| variable INCOP 
	{
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": factor: variable INCOP");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	| variable DECOP
	{
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": factor: variable DECOP");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	;
	
argument_list : arguments
			   {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": argument_list : arguments");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
			  |
			  ;
	
arguments : arguments COMMA logic_expression
			{
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": arguments : arguments COMMA logic_expression");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	      | logic_expression
		  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": arguments : arguments logic_expression");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	      ;
