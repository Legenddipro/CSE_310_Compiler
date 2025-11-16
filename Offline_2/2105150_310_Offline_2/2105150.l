%option noyywrap yylineno 
%x SINGLESTRING
%x MULTISTRING
%x SINGLELINECOMMENT
%x MULTICOMMENT
%{
#include "stdio.h"
#include "stdlib.h"
#include "string"
#include "2105150_symbol_table.cpp"
using namespace std;
char getAscii(char c)
{
    char ch;
    switch(c)
    {
        case '\\':
            return ch;
        break;
        case '\'':
            return ch;
        break;
        case 'n':
            return '\n';
        break;
        case 't':
            return '\t';
        break;
        case 'a':
            return '\a';
        break;
        case 'f':
            return '\f';
        break;
        case 'r':
            return '\r';
        break;
        case 'b':
            return '\b';
        break;
        case 'v':
            return '\v';
        break;
        case '0':
            return '\0';
        break;
        case '"':
            return '\"';
        break;
        default:
            return -1;
    }
}
char findAscii()
{
    if (yytext[1] == '\\')
    {
        return getAscii(yytext[2]);
    }
    else
        return yytext[1];
}
void removeUnescapeSingleLine(const char* source, char* result,int n)
{
    char temp[n+1];
    strcpy(temp,source);
    int i = 1, j = 0;
    while(i < (n - 1))
    {
        if(temp[i] == '\\')
        {
            char c = getAscii(temp[i + 1]);
            result[j] = c;
            i++;
        }
        else
        {
            result[j] = temp[i];
        }
        i++;
        j++;
    }
    result[j] = '\0';
}
void removeUnescapeMultiLine(const char* source, char* result,int n)
{
    char temp[n+1];
    strcpy(temp,source);
    int i = 1, j = 0;
    while(i < (n - 1))
    {
        if(temp[i] == '\\')
        {
            if(temp[i+1] == '\n')
            {
                result[j] = '\t';
                i += 2;
                continue;
            }
            char c = getAscii(temp[i + 1]);
            result[j] = c;
            i++;
        }
        else
        {
            result[j] = temp[i];
        }
        i++;
        j++;
    }
    result[j] = '\0';
}
int line_count = 1;
int error_count = 0;
int unreg_escape_count = 0;
int string_lineno ;
int comment_lineno ;
string output_cmnt = "";
string output_string ="";
FILE *log_out;
FILE *token_out;
SymbolTable st(7,1);

%}
/* Defination .................................................................... */
/* \f (form-feed)
    Historically, this told a printer to advance to the top of the next physical page.
    In many modern contexts it’s rarely used—most text files and terminals ignore it or treat it like a space.
\r (carriage-return)
    Originates from old typewriters or teletypes: it moved the “carriage” (the print head) back to the left margin, without advancing to the next line.
    On its own, it doesn’t move down a line—that’s what \n (newline, or line-feed) does.
    In Windows text files, a new line is represented by the two-character sequence \r\n (carriage-return + line-feed), whereas Unix/Linux simply use \n. */
delim [ \t\f\r\v]
whitespace {delim}+
tab [\t]+
/* \n   → Unix-style line feed (LF)
\r\n → Windows-style carriage-return + line-feed (CR LF)
\r   → Old Mac-style carriage-return (CR) */
newline (\n|\r\n|\n)
letter [A-Za-z]
digit [0-9]
id ({letter}|_)({letter}|{digit}|_)*
number {digit}+(\.{digit}+)?(E[+-]?{digit}+)?|\.{digit}+|{digit}+\.
/* start................................................................... */
const_character \'((\\['"\\ntafrbv0])|[^'"\\\n])\'
single_line_string \"(\\['\\ntafrbv0]|[^'\\\n])*\"
unreg_escape_string (\\[^'"\\ntafrbv0])
string_without_quote ((\\['"\\ntafrbv0])|[^\"\\\n])*
too_many_decimal_points {digit}*(\.)({digit}*\.)+{digit}*
ill_formed_number {digit}+(\.{digit}+)?(E[+-]?{digit}*(\.{digit}*)+)
invalid_suffix {digit}+{id}
multichar \'((\\['"\\ntafrbv0])|[^'"\\\n])((\\['"\\ntafrbv0])|[^'"\\\n])+\'
unfinished_char (\'((\\['"\\ntafrbv0])|[^'"\\\n]))|(\'\\\')|(\')
empty_char (\'\')
unreg_escape_char \'{unreg_escape_string}\'

%%




"if"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found \n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"for"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found \n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"do"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"int"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"float"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"void"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"switch"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"default"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"else"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"while"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"break"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"char"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"double"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"return"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"case"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"continue"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"goto"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"long"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"short"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
        }

"static"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
            }

"unsigned"    {
            char token_name[yyleng+1];
            for (int i = 0; i < yyleng; i++)
            {
                token_name[i] = toupper((unsigned char)yytext[i]);
            }
            token_name[yyleng] = '\0';

            fprintf(token_out,"<%s> ",token_name);
            fprintf(log_out,"Line no %d: Token <%s> Lexeme %s found\n",yylineno,token_name,yytext);
            fprintf(log_out,"\n");
            }

{digit}+   {
                fprintf(token_out,"<CONST_INT, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <CONST_INT> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
                SymbolInfo* si = new SymbolInfo(yytext,"CONST_INT");
                bool success = st.insert(si);
                if (success)
                    st.printAll();
                else
                    {
                        string temp(yytext);
                        si = st.lookUp(temp);

                        fprintf(log_out,"< %s : CONST_INT > already exists in ScopeTable# %s at position %u, %d\n",yytext,si->getIdScopeTable().c_str(),si->getBucketNo(),   si->getPos());     
                        fprintf(log_out,"\n");             
                    }
            }

{number}    {
                fprintf(token_out,"<CONST_FLOAT, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <CONST_FLOAT> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
                SymbolInfo* si = new SymbolInfo(yytext,"CONST_FLOAT");
                bool success = st.insert(si);
                if (success)
                    st.printAll();
                else
                    {
                        string temp(yytext);
                        si = st.lookUp(temp);
                        
                        fprintf(log_out,"< %s : CONST_FLOAT > already exists in ScopeTable# %s at postion %u, %d\n",yytext,si->getIdScopeTable().c_str(),si->getBucketNo(),   si->getPos());       
                        fprintf(log_out,"\n");           
                    }
            }
{ill_formed_number} {
    

        fprintf(log_out,"Error at line no %d: Ill formed number %s\n",yylineno,yytext);
        fprintf(log_out,"\n");
        error_count++;
    }
{too_many_decimal_points} { 
    
        fprintf(log_out,"Error at line no %d: Too many decimal points %s \n",yylineno,yytext);
        fprintf(log_out,"\n");
        error_count++;
    }

{const_character} {
            
                char c = findAscii();
                fprintf(token_out,"<CONST_CHAR, %c> ",c);
                fprintf(log_out,"Line no %d: Token <CONST_CHAR> Lexeme %s found --> <CONST_CHAR, %c> \n",yylineno,yytext,c);
                fprintf(log_out,"\n");
                SymbolInfo* si = new SymbolInfo(yytext,"CONST_CHAR");
                bool success = st.insert(si);
                if (success)
                    st.printAll();
                else
                    {
                        string temp(yytext);
                        si = st.lookUp(temp);
                        fprintf(log_out,"< %s : CONST_CHAR > already exists in ScopeTable# %s at postion %u, %d\n",yytext,si->getIdScopeTable().c_str(),si->getBucketNo(),   si->getPos());         
                        fprintf(log_out,"\n");         
                    }
            }
{unreg_escape_char} {
    
                        fprintf(log_out,"Error at line no %d: Unrecognized escape char %s\n",yylineno,yytext);
                        fprintf(log_out,"\n");
                        error_count++;
                    }
{empty_char}        {
    
                        fprintf(log_out,"Error at line no %d: Empty character constant error %s\n",yylineno,yytext);
                        fprintf(log_out,"\n");
                        error_count++;
                    }
{unfinished_char}   {
                        fprintf(log_out, "Error at line no %d: Unterminated character %s\n", yylineno, yytext);
                        fprintf(log_out,"\n");
                        error_count++;
}
{multichar} {
    
        fprintf(log_out,"Error at line no %d: Multi character constant error %s\n",yylineno,yytext);
        fprintf(log_out,"\n");
        error_count++;
    }

"+"|"-" {
            
                fprintf(token_out,"<ADDOP, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <ADDOP> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
            }
"*"|"/"|"%" {
            
                fprintf(token_out,"<MULOP, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <MULOP> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
            }
"++"|"--" {
            
                fprintf(token_out,"<INCOP, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <INCOP> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
            }
"<"|"<="|">"|">="|"=="|"!=" {
            
                fprintf(token_out,"<RELOP, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <RELOP> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
            }
"=" {
            
                fprintf(token_out,"<ASSIGNOP, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <ASSIGNOP> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
            }
"&&"|"||"   {
            
                fprintf(token_out,"<LOGICOP, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <LOGICOP> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
            }
"!"         {
            
                fprintf(token_out,"<NOT, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <NOT> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
            }
"("         {
            
                fprintf(token_out,"<LPAREN, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <LPAREN> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
            }
")"         {
            
                fprintf(token_out,"<RPAREN, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <RPAREN> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
            }
"{"         {
            
                st.enterScope();
                fprintf(token_out,"<LCURL, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <LCURL> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
            }
"}"         {
            
                st.exitScope();
                fprintf(token_out,"<RCURL, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <RCURL> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
            }
"["         {
            
                fprintf(token_out,"<LTHIRD, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <LTHIRD> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
            }
"]"         {
            
                fprintf(token_out,"<RTHIRD, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <RTHIRD> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
            }
","         {
           
                fprintf(token_out,"<COMMA, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <COMMA> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
            }
";"         {
           
                fprintf(token_out,"<SEMICOLON, %s> ",yytext);
                fprintf(log_out,"Line no %d: Token <SEMICOLON> Lexeme %s found\n",yylineno,yytext);
                fprintf(log_out,"\n");
            }

{id}        {
    
        fprintf(token_out,"<ID, %s> ",yytext);
        fprintf(log_out,"Line no %d: Token <ID> Lexeme %s found\n",yylineno,yytext);
        fprintf(log_out,"\n");
        SymbolInfo* si = new SymbolInfo(yytext,"ID");
        bool success = st.insert(si);
        if (success)
            st.printAll();
        else
            {
                string temp(yytext);
                si = st.lookUp(temp);
                fprintf(log_out,"< %s : ID > already exists in ScopeTable# %s at position %u, %d\n",yytext,si->getIdScopeTable().c_str(),si->getBucketNo(),   si->getPos());     
                fprintf(log_out,"\n");             
            }
    }
{invalid_suffix} {
    
        fprintf(log_out,"Error at line no %d: Invalid prefix on ID or invalid suffix on Number %s\n",yylineno,yytext);
        fprintf(log_out,"\n");
        error_count++;
    }
\"{string_without_quote} {

        string_lineno = yylineno;
        string temp(yytext);
        output_string = temp;
        unreg_escape_count = 0;
        BEGIN(SINGLESTRING);
    }

<SINGLESTRING>{string_without_quote}\" {

        string temp(yytext);
        output_string += temp;
        int n = output_string.length();
        char final_string[n+1];
        removeUnescapeSingleLine(output_string.c_str(),final_string,n);
        if(unreg_escape_count >= 1)
        {
            fprintf(log_out,"Error at line no %d: Unrecognized escape sequence %s \n",string_lineno-1,output_string.c_str());
            fprintf(log_out,"\n");
            error_count++;
            unreg_escape_count = 0 ;
        }
        else
        {
            fprintf(token_out,"<STRING, %s> ",final_string);
            fprintf(log_out,"Line no %d: Token <STRING> Lexeme %s found --> <STRING, %s>\n",yylineno,output_string.c_str(),final_string);
            fprintf(log_out,"\n");
        }
        BEGIN(INITIAL);
    }
 
<SINGLESTRING>{string_without_quote}\\\n {

        string temp(yytext);
        output_string += temp;
        BEGIN(MULTISTRING);
    }
<SINGLESTRING>(({string_without_quote})({unreg_escape_string}+)) {
        
        unreg_escape_count++;
        string temp(yytext);
        output_string += temp;
    }


<SINGLESTRING>{string_without_quote}\n {
        // if a single string goes to new line without "\"
        string temp(yytext);
        output_string += temp;
        error_count++;
        fprintf(log_out,"Error at line no %d: Unterminated string %s\n",string_lineno,output_string.c_str());
        fprintf(log_out,"\n");
        BEGIN(INITIAL);
    }
<SINGLESTRING><<EOF>> {
        string temp(yytext);
        output_string += temp;
        error_count++;
        fprintf(log_out,"Error at line no %d: Unterminated string %s\n",string_lineno,output_string.c_str());
        fprintf(log_out,"\n");
        BEGIN(INITIAL);
}
<MULTISTRING>{string_without_quote}\\\n {
    
        string temp(yytext);
        output_string += temp;
        BEGIN(MULTISTRING);
    }
    
<MULTISTRING>{string_without_quote}\" {
    
        string temp(yytext);
        output_string += temp;
        int n = output_string.length();
        char final_string[n+1];
        char source_string[n+1];
        strcpy(source_string,output_string.c_str());
        removeUnescapeMultiLine(output_string.c_str(),final_string,n);
        if(unreg_escape_count >= 1)
        {
            fprintf(log_out,"Error at line no %d: Unrecognized escape sequence %s \n",string_lineno,output_string.c_str());
            fprintf(log_out,"\n");
            error_count++;
            unreg_escape_count = 0 ;
        }
        else
        {
            fprintf(token_out,"<STRING, %s> ",final_string);
            fprintf(log_out,"Line no %d: Token <STRING> Lexeme %s found --> <STRING, %s>\n",yylineno,output_string.c_str(),final_string);
            fprintf(log_out,"\n");
        }
        BEGIN(INITIAL);
    }
     
<MULTISTRING>(({string_without_quote})({unreg_escape_string}+)) {

        unreg_escape_count++;
        string temp(yytext);
        output_string += temp;
    }
   
<MULTISTRING>{string_without_quote}[\n] {
        // if a single string goes to new line without "\"
        string temp(yytext);
        output_string += temp;
        error_count++;
        fprintf(log_out,"Error at line no %d: Unterminated string %s \n",string_lineno,output_string.c_str());
        fprintf(log_out,"\n");
        BEGIN(INITIAL);
    }
<MULTISTRING><<EOF>>  {
        string temp(yytext);
        output_string += temp;
        error_count++;
        fprintf(log_out,"Error at line no %d: Unterminated string %s \n",yylineno,output_string.c_str());
        fprintf(log_out,"\n");
        BEGIN(INITIAL);
    }

"//"  {
   
        comment_lineno = yylineno;
        string temp(yytext);
        output_cmnt = temp;
        BEGIN(SINGLELINECOMMENT);
    }
<SINGLELINECOMMENT>{newline}  {}
<SINGLELINECOMMENT>(^{whitespace}) {}

<SINGLELINECOMMENT>.*\\$ {
        // if a line ends with literal backslash
        string temp(yytext);
        output_cmnt += temp;
        output_cmnt += '\n';
    }
<SINGLELINECOMMENT>.*  {
        // end of comment
        string temp(yytext);
        output_cmnt += temp;
        fprintf(log_out,"Line no %d: Token <COMMENT> Lexeme %s found\n",yylineno,output_cmnt.c_str());
        fprintf(log_out,"\n");
        output_cmnt = "";
        BEGIN(INITIAL);
    }
<SINGLELINECOMMENT><<EOF>> {
        string temp(yytext);
        output_cmnt += temp;
        error_count++;
        fprintf(log_out,"Error at line no %d: Unterminated comment %s \n",comment_lineno,output_cmnt.c_str());
        fprintf(log_out,"\n");
        output_cmnt = "";
        BEGIN(INITIAL);
    }

"/*"   {
  
        comment_lineno = yylineno;
        string temp(yytext);
        output_cmnt = temp;
        BEGIN(MULTICOMMENT);
    }

<MULTICOMMENT>"*/" {
        string temp(yytext);
        output_cmnt += temp;
        fprintf(log_out,"Line no %d: Token <COMMENT> Lexeme %s found\n",yylineno,output_cmnt.c_str());
        fprintf(log_out,"\n");
        BEGIN(INITIAL);
    }

<MULTICOMMENT>^(([^*]|\n)+) {
        // beginning chunk without star till new line character
        string temp(yytext);
        output_cmnt += "\t" + temp;
    }

<MULTICOMMENT>(([^*]|\n)+) {
        // repeated chunks without star till new line character
        string temp(yytext);
        output_cmnt +=  temp;
    }

<MULTICOMMENT>^(\*) {
        // beginning chunk with star
        string temp(yytext);
        output_cmnt += "\t" + temp;
    }

<MULTICOMMENT>(\*) {
        // repeated chunk with star
        string temp(yytext);
        output_cmnt +=  temp;
    }
<MULTICOMMENT><<EOF>> {
        string temp(yytext);
        output_cmnt += temp;
        error_count++;
        fprintf(log_out,"Error at line no %d: Unterminated comment %s \n",comment_lineno,output_cmnt.c_str());
        fprintf(log_out,"\n");
        output_cmnt = "";
        BEGIN(INITIAL);
    }
{whitespace} {}
{newline} {line_count++;}
.   { 
      
        fprintf(log_out,"Error at line no %d:  Unrecognized character %s\n",yylineno,yytext);
        fprintf(log_out,"\n");
        error_count++;
    }

%%
int main(int argc, char** argv)
{
    if(argc != 2)
    {
        printf("Invalid no of arguments");
        return 0;
    }
    FILE *fin = fopen(argv[1],"r");
    if(fin == NULL)
    {
        printf("error opening file");
        return 0 ;
    }
    log_out = fopen("2105150_log_out.txt","w");
    token_out = fopen("2105150_token_out.txt","w");
    yyin = fin;
    yylineno = 1;
    yylex();
    st.printAll();
    fprintf(log_out,"Total lines: %d\nTotal errors: %d\n",yylineno,error_count);
    fclose(yyin);
    fclose(token_out);
    fclose(log_out);
    return 0 ;
}
