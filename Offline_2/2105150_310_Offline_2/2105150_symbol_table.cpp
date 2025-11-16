#include "2105150_scope_table.cpp"
class SymbolTable
{
    // using HashFn = unsigned int (*)(string &, unsigned int);
    using HashFn = unsigned int (*)(const char*);
    
    ScopeTable* curr_scope_table;
    int size;
    int id;
    public:
    SymbolTable()
    {

    }
    SymbolTable(int size,int id,HashFn fn = &ScopeTable::SDBMHash)
    {
        curr_scope_table = new ScopeTable(size);
        this-> size = size;
        this->id = 1;
    }
    ~SymbolTable()
    {
        ScopeTable* temp = curr_scope_table;
        while(temp != nullptr)
        {
            curr_scope_table = curr_scope_table->getParentScope();
            cout<<"\tScopeTable# "<<temp->getId()<< " removed"<<endl;
            delete temp;
            temp = curr_scope_table;
        }
    }
    void setHash(HashFn hash_func)
    {
        curr_scope_table->setHashFunc(hash_func);
    }
    bool insert(SymbolInfo* si)
    {
        bool success = curr_scope_table->insert(si);
        // cout<<"Hi";
        if(!success)
            delete si;
        return success;
    }
    void setCurrScopeTable(ScopeTable* curr_scope_table)
    {
        this->curr_scope_table = curr_scope_table;
    }
    ScopeTable* getCurrScopeTable()
    {
        return curr_scope_table;
    }
    void enterScope()
    {
        id++;
        // Start.....................................................
        ScopeTable* new_scope_table = new ScopeTable(size,curr_scope_table);
        // new_scope_table->setParentScope(curr_scope_table);
        curr_scope_table = new_scope_table;
        // cout << "\tScopeTable# " << id << " created" << endl;
    }
    bool remove(string name)
    {
        return curr_scope_table->deleteEntry(name);
    }
    void exitScope()
    {
        int id = curr_scope_table->getId();
        if(id == 1)
        {
            // cout << "\tScopeTable# " << id << " cannot be removed" << endl;
        }
        else {
        ScopeTable* temp1 = curr_scope_table;
        ScopeTable* temp2 = curr_scope_table->getParentScope();
        curr_scope_table->setParentScope(temp2->getParentScope());
        curr_scope_table = temp2;
        delete temp1;
        // cout << "\tScopeTable# " << id << " removed" << endl;
    }
    }
    SymbolInfo* lookUp(string name)
    {
        ScopeTable* temp = curr_scope_table;
        while(temp != nullptr)
        {
            SymbolInfo* si = temp->lookUp(name);
            if(si != nullptr)
            {
                return si;
            }
            else
            {
                // cerr << "Checking the scopetable: " << temp;
            
                temp = temp->getParentScope();
                // cerr << "Checking the scopetable: " << temp;
            
            }
        }
        cout << "\t'" << name << "' not found in any of the ScopeTables" << endl;
        return nullptr;
    }
    // void printCurrent()
    // {
    //     curr_scope_table->printScope("\t");
    // }
    void printAll()
    {
        // string indent = "\t";
        for (ScopeTable* s = curr_scope_table; s; s = s->getParentScope()) {
            s->printScope();
            // indent += "\t";    // increase indent by one tab for the next (parent) scope
        }
        fprintf(log_out,"\n");
    }
    float meanRatio()
    {
        // string indent = "\t";
        float ratio = 0,count = 0;
        for (ScopeTable* s = curr_scope_table; s; s = s->getParentScope()) {
            ratio += s->getRatio();
            count++;
            // increase indent by one tab for the next (parent) scope
        }
        return ratio / count;
    }
};
