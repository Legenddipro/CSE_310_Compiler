#include "2105150_scope_table.cpp"

    
    SymbolTable::SymbolTable()
    {

    }
    SymbolTable::SymbolTable(int size,int id,HashFn fn )
    {
        curr_scope_table = new ScopeTable(size);
        curr_scope_table->id = 0;
        this-> size = size;
        this->id = 1;
        this->prev_stack_offset = 0;
    }
    SymbolTable::~SymbolTable()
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
    void SymbolTable::setHash(HashFn hash_func)
    {
        curr_scope_table->setHashFunc(hash_func);
    }
    bool SymbolTable::insert(SymbolInfo* si)
    {
        bool success = curr_scope_table->insert(si);
        // cout<<"Hi";
        if(!success)
            delete si;
        return success;
    }
    void SymbolTable::setCurrScopeTable(ScopeTable* curr_scope_table)
    {
        this->curr_scope_table = curr_scope_table;
    }
    ScopeTable* SymbolTable::getCurrScopeTable()
    {
        return curr_scope_table;
    }
    void SymbolTable::enterScope()
    {
        id++;
        // Start.....................................................
        ScopeTable* new_scope_table = new ScopeTable(size,curr_scope_table);
        new_scope_table->id = id;
        // new_scope_table->setParentScope(curr_scope_table);
        curr_scope_table = new_scope_table;
        // cout << "\tScopeTable# " << id << " created" << endl;
    }
    bool SymbolTable::remove(string name)
    {
        return curr_scope_table->deleteEntry(name);
    }
    void SymbolTable::exitScope()
    {
        int id = curr_scope_table->id;
        if(id == 0)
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
    SymbolInfo* SymbolTable::lookUp(string name)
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
    void SymbolTable::printAll()
    {
        // string indent = "\t";
        for (ScopeTable* s = curr_scope_table; s; s = s->getParentScope()) {
            s->printScope();
            // indent += "\t";    // increase indent by one tab for the next (parent) scope
        }
        //fprintf(log_out,"\n");
    }
    float SymbolTable::meanRatio()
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
    string SymbolTable::getCurrScopeTableId()
    {
        return curr_scope_table->getIdPrint();
    }
    void SymbolTable::setPrevStackOffset(int offset)
    {
        // this->prev_stack_offset = offset;
        curr_scope_table->prev_stack_offset = offset;
    }
    int SymbolTable::getPrevStackOffset()
    {
        return curr_scope_table->prev_stack_offset;
    }
