#include <iostream>
#include <fstream>
#include <string>
#include <vector>
#include "antlr4-runtime.h"
#include "C8086Lexer.h"
#include "C8086Parser.h"
#include "2105150_scope_table.hpp"
using namespace antlr4;
using namespace std;                                

ofstream parserLogFile; // global output stream
ofstream errorFile; // global error stream
ofstream lexLogFile; // global lexer log stream
ofstream asmFIle;
SymbolTable st(7,1);
std::vector<std::pair<std::string,std::string>> variables;
std::vector<std::pair<std::string,std::string>> variables2;
std::vector<std::vector<std::string>> var_dl;
std::string head_line = "cr EQU 0Dh\nlf EQU 0Ah\n.MODEL SMALL\n.STACK 1000H\n.Data\n\tnumber DB \"00000$\"\n";
int syntaxErrorCount;
int countLines(const char *filename) {
    std::ifstream in(filename);
    int lines = 0;
    std::string tmp;
    while (std::getline(in, tmp)) ++lines;
    return lines;
}
int main(int argc, const char* argv[]) {
    
    if (argc < 2) {
        cerr << "Usage: " << argv[0] << " <input_file>" << endl;
        return 1;
    }

    // ---- Input File ----
    ifstream inputFile(argv[1]);
    if (!inputFile.is_open()) {
        cerr << "Error opening input file: " << argv[1] << endl;
        return 1;
    }

    string outputDirectory = "output/";
    string parserLogFileName = outputDirectory + "parserLog.txt";
    string errorFileName = outputDirectory + "errorLog.txt";
    string lexLogFileName = outputDirectory + "lexerLog.txt";
    string asmFileName = outputDirectory + "My_code.asm";

    // create output directory if it doesn't exist
    system(("mkdir -p " + outputDirectory).c_str());

    // ---- Output Files ----
    parserLogFile.open(parserLogFileName);
    if (!parserLogFile.is_open()) {
        cerr << "Error opening parser log file: " << parserLogFileName << endl;
        return 1;
    }

    errorFile.open(errorFileName);
    if (!errorFile.is_open()) {
        cerr << "Error opening error log file: " << errorFileName << endl;
        return 1;
    }

    lexLogFile.open(lexLogFileName);
    if (!lexLogFile.is_open()) {
        cerr << "Error opening lexer log file: " << lexLogFileName << endl;
        return 1;
    }

    asmFIle.open(asmFileName);
    if (!asmFIle.is_open())
    {
        cerr << "Error opening asm file: " << lexLogFileName << endl;
        return 1;
    }

   
    // ---- Parsing Flow ----
    ANTLRInputStream input(inputFile);
    C8086Lexer lexer(&input);
    CommonTokenStream tokens(&lexer);
    C8086Parser parser(&tokens);

    // this is necessary to avoid the default error listener and use our custom error handling
    parser.removeErrorListeners();
    asmFIle << head_line;
    // start parsing at the 'start' rule
    parser.start();

    // clean up
    inputFile.close();
    int lineCount = countLines(argv[1]);
    parserLogFile << "Total lines in input file: " << lineCount << endl;
    parserLogFile.close();
    errorFile.close();
    lexLogFile.close();
    asmFIle.close();
    cout << "Parsing completed. Check the output files for details." << endl;
    return 0;
}
