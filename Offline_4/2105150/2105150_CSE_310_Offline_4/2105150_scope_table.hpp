#pragma once
#include <bits/stdc++.h>
extern std::ofstream parserLogFile;
using namespace std;
class Variations{
    public:
    string name;
    string type;
    Variations *next;
    Variations(const string &t = "", const string &n = "", Variations *nx = nullptr);
    
};
class SymbolInfo
{
    string name;
    string type;
    string var_type;
    string return_type;
    SymbolInfo *next;
    Variations *args;
    Variations *members;
    string id_scope_table;
    unsigned int bucket_no;
    int pos;
    
    
    
    public:
    // Memory 
    bool is_array;
    bool is_global;
    int stack_offset ;
    string var_name;
    int array_size;
    bool is_parameter;
    int parameter_offset;
    string global_name;
    // Memory Leak........................................
    SymbolInfo(string name, string type, string return_type = "", Variations *args = nullptr, Variations *members = nullptr, SymbolInfo *next = nullptr);
    ~SymbolInfo();
    string &getSymbolName();
    string &getSymbolType();
    string getVarType();
    void setSymbolName(string &name);
    void setSymbolType(string &type);
    void setNext(SymbolInfo *next);
    SymbolInfo *getNext();
    void setReturnType(const string &rt);
    void setIdScopeTable (string id);
    string getIdScopeTable();
    void setBucketNo(unsigned int bucket_no);
    unsigned int getBucketNo();
    void setPos(int pos);
    int getPos();
    void addArg(const string &st);
    void addMember(const string &type, const string &n);
    void printList(Variations *head, bool is_member = false);
    void print();
    void setVarType(string var_type);
};

class ScopeTable
{
    // using HashFn = unsigned int (*)(string &, unsigned int);
    using HashFn = unsigned int (*)(const char*);
    SymbolInfo **hash_table;
    unsigned int no_of_buckets;
    HashFn hash_func;
    ScopeTable *parent_scope=nullptr;
    
    string id_print;
    int suffix;
    int child_count;
    int collision;
public:
    // ScopeTable(int n,HashFn fn = &ScopeTable::SDBMHash)
    // ScopeTable(int n,int id = 1, HashFn fn = ScopeTable::SDBMHash)
    int id;
    int prev_stack_offset;
    ScopeTable(int n,ScopeTable *parent = nullptr, HashFn fn = ScopeTable::SDBMHash);
    ~ScopeTable();
    void increaseChild();
    int getChildCount();
    string getIdPrint();
    HashFn getHash();
    void setHashFunc(HashFn hash_func);
    int getId();
    int getCollision();
    float getRatio();
    static unsigned int SDBMHash(const char *p);
    SymbolInfo* lookUp(string name,bool isDel = false);
    bool insert(SymbolInfo* symbol_info);
    void printScope();
    bool deleteEntry(string name);
    ScopeTable* getParentScope();
    void setParentScope(ScopeTable* parent);
};

class SymbolTable
{
    // using HashFn = unsigned int (*)(string &, unsigned int);
    using HashFn = unsigned int (*)(const char*);
    
    ScopeTable* curr_scope_table;
    int size;
    int id;
    public:
    int prev_stack_offset;
    SymbolTable();
    SymbolTable(int size,int id,HashFn fn = &ScopeTable::SDBMHash);
    ~SymbolTable();
    void setHash(HashFn hash_func);
    bool insert(SymbolInfo* si);
    void setCurrScopeTable(ScopeTable* curr_scope_table);
    ScopeTable* getCurrScopeTable();
    void enterScope();
    bool remove(string name);
    void exitScope();
    SymbolInfo* lookUp(string name);
    void printAll();
    float meanRatio();
    string getCurrScopeTableId();
    void setPrevStackOffset(int offset) ;
    int getPrevStackOffset() ;


};
