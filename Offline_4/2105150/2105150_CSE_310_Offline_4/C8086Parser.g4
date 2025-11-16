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
	extern std::vector<std::pair<std::string,std::string>> variables2;
	extern std::vector<std::vector<std::string>> var_dl;
	extern std::ofstream asmFIle;
}

@parser::members {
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
}


start : p = program
	{
		std:: string line_no = std::to_string($ctx->start->getLine());
		line_no = std::to_string($p.ctx->stop->getLine());
		writeIntoparserLogFile("Line " + line_no + ": start : program");
		st.printAll();
        writeIntoparserLogFile("Parsing completed successfully with " + std::to_string(syntaxErrorCount) + " syntax errors.");
		if(is_print_function )
			writeIntoAsm(print_functions);
		writeIntoAsm("END main");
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
si1->setVarType($t.str);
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
			// st.exitScope();
		  }

		| t = type_specifier ID  {SymbolInfo* si1 = new SymbolInfo($ID->getText(), "ID");
std :: string line_no1  = $t.var_list.getVar(0);
si1->setVarType($t.str);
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

stack_offset = 0;
si1->setVarType($t.str);
std :: string line_no1  = $t.var_list.getVar(0);
					bool success1 = st.insert(si1);
					if (!success1) {
						cout <<$ID->getText() << " id already exisits "  << " at line " << line_no1 << endl;
					}
					if(code_print == 0)
					{
						writeIntoAsm(".CODE");
						code_print = 1;
					}
					writeIntoAsm($ID->getText() + " PROC");
					writeFuncEntry($ID->getText());
					} LPAREN  p = parameter_list RPAREN 
					{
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

					}  c = compound_statement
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
					// writeIntoAsm("\tADD SP, " + std::to_string(stack_offset));
					if(is_return == 0)
					{
						writeIntoAsm("\tPOP BP");
					std::string type = $t.str;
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
					
					writeIntoAsm($ID->getText() + " ENDP");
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
		| t =type_specifier ID {SymbolInfo* si1 = new SymbolInfo($ID->getText(), "ID");
		if($ID->getText() == "main")
	{
		is_main_function = 1;
	}
		si1->setVarType($t.str);
std :: string line_no1  = $t.var_list.getVar(0);
					writeIntoparserLogFile("Line " + line_no1 + ": func_definition : type_specifier ID LPAREN RPAREN compound_statement");
					st.printAll();
					bool success1 = st.insert(si1);
					st.printAll();
					if (!success1) {
						cout <<$ID->getText() << " id already exisits "  << " at line " << line_no1 << endl;
					}
					stack_offset = 0;
					if(code_print == 0)
					{
						writeIntoAsm(".CODE");
						code_print = 1;
					}
					writeIntoAsm($ID->getText() + " PROC");
					writeFuncEntry($ID->getText());
					} LPAREN  RPAREN
					 c =compound_statement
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
			// if(stack_offset != 0)
				// writeIntoAsm("\tADD SP, " + std::to_string(stack_offset));
			if(is_return == 0)
			{
				writeIntoAsm("\tPOP BP");
			if($ID->getText() == "main")
			{
				writeIntoAsm("\tMOV AX, 4CH");
				writeIntoAsm("\tINT 21H");
			}
			else
			{
					writeIntoAsm("\tRET");
			}
			}
			
			writeIntoAsm($ID->getText() + " ENDP");
			is_return = 0;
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

 		
compound_statement returns [std:: string str] : LCURL 
	{
	if(just_in == 0)	
		st.enterScope();
	else
		just_in = 0;
	st.setPrevStackOffset(stack_offset);
	writeIntoparserLogFile("after entering a new scope prev stack offset is set to " + std::to_string(st.prev_stack_offset));
	} 
	  s = statements RCURL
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
			std::string global_credential = "DW 1 DUP (0000H)";
			std:: string line_no = std::to_string
			($ctx->start->getLine());
			std::string text = $ctx->getText();
			text = $t.str + " " + $dl.str+ ";";
			$str = text;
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
				si->setVarType($t.str);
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
			var_dl.push_back({$ID->getText(), "ID","No","1"});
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
			std::string array_size = $CONST_INT->getText();
			var_dl.push_back({$ID->getText(), "ID","Yes",array_size});

			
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
			var_dl.push_back({$ID->getText(), "ID","No","1"});

			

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
			std::string array_size = $CONST_INT->getText();
			var_dl.push_back({$ID->getText(), "ID","Yes",array_size});

			
		  }
 		  ;
 		  
statements returns [std::string str] :

 s = statement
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
	   |  ss =  statements 
	//    {
	// 		writeLabel();
	//    } 
	   s =statement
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
			writeLabel();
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
			writeLabel();
		  }
	  | compound_statement
		{
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = $compound_statement.str;
			text = $compound_statement.str;
			writeIntoparserLogFile("Line " + line_no + ": statement : compound_statement");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			writeLabel();
		  }
	  | FOR LPAREN expression_statement
	  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			writeIntoAsm("\t; Line " + line_no + " For loop");
			std::string loop_condition_label = getNewLabel();
			loop_condition_labels.push_back(loop_condition_label);
			printLabel(loop_condition_label);
	  } expression_statement
	  {	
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
	  }

	   expression
	   {
			writeIntoAsm("\tPOP AX");
			writeIntoAsm("\t; Line " + line_no + " For loop");
			writeIntoAsm("\tJMP "+ loop_condition_labels.back());

	   }
	    RPAREN
		{
			writeIntoAsm("\t; Line " + line_no + " For loop");
			printLabel(loop_statement_labels.back());
		} statement
	  {
			// std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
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
	  | FORIN LPAREN loopVar = ID IN CONST_INT TO end = CONST_INT RPAREN compound_statement
	  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			
			std::string text = $ctx->getText();
			$str = text;
			SymbolInfo *si = st.lookUp($loopVar->getText());
			
			if(!si || si->getVarType() != "int")
			{
				writeIntoErrorFile("Line No. " + line_no + " Loop variable " + $loopVar->getText() + " is not integer\n");
				syntaxErrorCount++;
			}

			writeIntoparserLogFile("Line " + line_no + ": statement :  FORIN LPAREN ID IN CONST_INT TO CONST_INT RPAREN compound_statement");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			writeLabel();
	  } 
	  //start..................................
	  | FOREACH LPAREN ID IN array = ID RPAREN compound_statement
	  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			SymbolInfo *si_arr = st.lookUp($array->getText());
			if(!si_arr || si_arr->is_array != true)
			{
				writeIntoErrorFile("Line No. " + line_no  + $array->getText() + " is not array\n");
				syntaxErrorCount++;
			}
			writeIntoparserLogFile("Line " + line_no + ": statement : FOREACH LPAREN ID IN array = ID LPAREN compound_statement");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
	  }
	  | IF LPAREN expression
	  {
			std:: string else_label = getNewLabel();
			else_labels.push_back(else_label);
			std:: string line_no = std::to_string($ctx->start->getLine());
			writeIntoAsm("\t; Line " + line_no);
			writeIntoAsm("\tPOP AX");
			writeIntoAsm("\tCMP AX, 0");
			writeIntoAsm("\tJE " + else_label);
	  }
	   RPAREN statement 
	   {
			std::string exit_label = getNewLabel();
			exit_labels.push_back(exit_label);
			writeIntoAsm("\tJMP " + exit_label);
			writeIntoAsm("; else label "+ line_no);
			writeIntoAsm(else_labels.back() + ":");
			else_labels.pop_back();
	   } ELSE statement
	  {
			// std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": statement : IF LPAREN expression RPAREN statement ELSE statement");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			writeIntoAsm("; exit label " + line_no);
			writeIntoAsm(exit_labels.back() + ":");
			exit_labels.pop_back();
		  }
	  | IF LPAREN expression 
	  {
		    std:: string exit_label = getNewLabel();
			exit_labels.push_back(exit_label);
			std:: string line_no = std::to_string($ctx->start->getLine());
			writeIntoAsm("\t; Line " + line_no);
			writeIntoAsm("\tPOP AX");
			writeIntoAsm("\tCMP AX, 0");
			writeIntoAsm("\tJE " + exit_label);
	  } RPAREN statement
	  {

			// std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": statement : IF LPAREN expression RPAREN statement");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			writeIntoAsm("; exit label " + line_no);
			writeIntoAsm(exit_labels.back() + ":");
			exit_labels.pop_back();
		  }
	  | WHILE LPAREN 
	  {
		std:: string line_no = std::to_string($ctx->start->getLine());
		writeIntoAsm("\t; Line " + line_no + " while loop");
		std::string loop_condition_label = getNewLabel();
		loop_condition_labels.push_back(loop_condition_label);
		printLabel(loop_condition_label);

	  } expression
	{
		std::string statement_label = getNewLabel();
		loop_statement_labels.push_back(statement_label);
		std:: string exit_label = getNewLabel();
		exit_labels.push_back(exit_label);
		writeIntoAsm("\t; Line " + line_no + " while loop");
		writeIntoAsm("\tPOP AX");
		writeIntoAsm("\tCMP AX, 0");
		writeIntoAsm("\tJNE " + statement_label);
		writeIntoAsm("\tJMP " + exit_label);


	}
	   RPAREN
	   {
			writeIntoAsm("\t; Line " + line_no + " while loop");
			printLabel(loop_statement_labels.back());
	   }
	    statement
	  {
			
			std::string text = $ctx->getText();
			$str = text;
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
	  | PRINTLN LPAREN ID RPAREN SEMICOLON
	  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": statement : PRINTLN LPAREN ID RPAREN SEMICOLON");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			st.printAll();
			SymbolInfo *si = st.lookUp($ID->getText());
			if(!si)
			{
				writeIntoErrorFile("Line No. " + line_no + " Variable " + $ID->getText() + " not declared\n");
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
	  ;
	  
expression_statement 	: SEMICOLON			
			{
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": expression_statement : SEMICOLON");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			}
			| expression SEMICOLON 
			 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": expression_statement : expression SEMICOLON");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			writeIntoAsm("\tPop AX");
		  }
			;
	  
variable returns [str_list var_list,std::string str,std::string var_name] : ID 	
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
			SymbolInfo *si = st.lookUp($ID->getText());
			if(!si)
			{
				writeIntoErrorFile("Line No. " + line_no + " Variable " + $ID->getText() + " not declared\n");
				syntaxErrorCount++;
			
			}
			else if(si->is_global == true)
			{
				
			    	$var_name = $ID->getText();
				

			}
			else
			{
				if(si->is_parameter == true)
				{
					$var_name = "\[BP+" + std::to_string(si->stack_offset) + "\]";
					if(PRINT_BP_PLUS == 1)
						writeIntoparserLogFile("Here we set the var " + $ID->getText() + " to BP + " + std::to_string(si->stack_offset));
					// $var_name = "\[BP+" + std::to_string(si->parameter_offset) + "\]";
				}
				else 
					$var_name = "\[BP-" + std::to_string(si->stack_offset)+ "\]";
			}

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
			SymbolInfo *si = st.lookUp($ID->getText());
			std::string arr_var_name = $ID->getText();
			writeIntoAsm("\tPOP BX");
			writeIntoAsm("\tPUSH AX");
			writeIntoAsm("\tMOV AX,2");
			writeIntoAsm("\tMUL BX");
			writeIntoAsm("\tMOV BX, AX");
			if(si->is_global == true)
			{
				
				writeIntoAsm("\tPOP AX");
				$var_name = arr_var_name + "[BX]";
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
				$var_name = "[BP+SI]";
			}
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
	   | v=variable ASSIGNOP logic_expression 
	    {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": expression : variable ASSIGNOP logic_expression");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			writeIntoAsm("\tPOP AX");
			writeIntoAsm("\tMOV " + $v.var_name + ", AX");
			const_part = "";
			writeIntoAsm("\tPUSH AX");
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
			std::string logicop = $LOGICOP->getText();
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
			std::string relop = $RELOP->getText();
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
		;
				
simple_expression returns  [str_list var_list,std::string line_no,std::string const_value]: t = term 
		  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": simple_expression: term");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			$const_value = $t.const_value;
		  }
		  | s =simple_expression ADDOP t = term 
		  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": simple_expression: simple_expression ADDOP term");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			const_part_2nd = $s.const_value;
			writeIntoAsm("\tPOP DX");
			writeIntoAsm("\tPOP AX");
			if($ADDOP->getText() == "+")
			{
				writeIntoAsm("\tADD AX, DX");
			}
			else
			{
				writeIntoAsm("\tSUB AX, DX");
			}
			writeIntoAsm("\tPUSH AX");
		  }
		  ;
					
term returns [str_list var_list,std::string line_no,std:: string str,std::string const_value] :	u = unary_expression
	   {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			$str = text;
			writeIntoparserLogFile("Line " + line_no + ": term: unary_expression");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			$const_value = $u.const_value;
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
			if($MULOP->getText() == "*")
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
				if($MULOP->getText() == "/")
				{
					writeIntoAsm("\tPUSH AX");
				}
				else 
					writeIntoAsm("\tPUSH DX");
			}
			
			
		  }
     ;

unary_expression returns [str_list var_list,std::string line_no,std:: string const_value]  : ADDOP unary_expression  
		 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": unary_expression: ADDOP unary_expression");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			if($ADDOP->getText() == "-")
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
		 | NOT unary_expression 
		  {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": unary_expression: NOT unary_expression");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
		 | f = factor 
		 
			 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": unary_expression: factor");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			$const_value = $f.str;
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
			// std:: string loop_label = getNewLabel();
			// loop_labels.push_back(loop_label);
			// printLabel(loop_label);
			writeIntoAsm("\t; Line "+line_no);
			writeIntoAsm("\tPUSH " + $v.var_name);
		  }
	
	| ID LPAREN argument_list RPAREN
	 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": factor: ID LPAREN argument_list RPAREN");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			writeIntoAsm("\t; Line "+line_no + " Function Call");
			std::string function_name = $ID->getText();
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
			const_part = text;
			writeIntoparserLogFile("Line " + line_no + ": factor: CONST_INT");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			writeIntoAsm("\t; Line "+line_no);
			writeIntoAsm("\tPush " + text);
		  }
	| CONST_FLOAT
	 {
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			const_part = text;
			writeIntoparserLogFile("Line " + line_no + ": factor: CONST_FLOAT");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	| v=variable INCOP 
	{
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": factor: variable INCOP");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			writeIntoAsm("\tMOV AX, " + $v.var_name);
			writeIntoAsm("\tPUSH AX");
			writeIntoAsm("\tINC AX");
			writeIntoAsm("\tMOV " + $v.var_name + ", AX");
		  }
	| v=variable DECOP
	{
			std:: string line_no = std::to_string($ctx->start->getLine());
			std::string text = $ctx->getText();
			writeIntoparserLogFile("Line " + line_no + ": factor: variable DECOP");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
			writeIntoAsm("\tMOV AX, " + $v.var_name);
			writeIntoAsm("\tPUSH AX");
			writeIntoAsm("\tDEC AX");
			writeIntoAsm("\tMOV " + $v.var_name + ", AX");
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
			writeIntoparserLogFile("Line " + line_no + ": arguments : logic_expression");
			writeIntoparserLogFile("");
			writeIntoparserLogFile(text);
			writeIntoparserLogFile("");
		  }
	      ;
