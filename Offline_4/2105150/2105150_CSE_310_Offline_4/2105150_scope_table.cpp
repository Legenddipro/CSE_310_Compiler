// #include <bits/stdc++.h>
// using namespace std;
    
#include "2105150_scope_table.hpp"

Variations::Variations(const string &t , const string &n , Variations *nx)
    : name(n), type(t), next(nx) {};


    // Memory Leak........................................
    SymbolInfo::SymbolInfo(string name, string type, string return_type , Variations *args , Variations *members , SymbolInfo *next)
    {
        this->next = next;
        this->name = name;
        this->type = type;
        this->return_type = return_type;
        this->args = args;
        this->members = members;
        this->is_array = false;
        this->is_global = false;
        this->is_parameter = false;
    }
    SymbolInfo::~SymbolInfo()
    {
        if(args != nullptr)
        {
            Variations* prev;
            while(args != nullptr)
            {
                prev = args;
                args = args->next;
                delete prev;
            }
        }
        if(members != nullptr)
        {
            Variations* prev;
            while(members != nullptr)
            {
                prev = members;
                members = members->next;
                delete prev;
            }
        }
        this->next = nullptr;
    }
    string & SymbolInfo:: getSymbolName()
    {
        return name;
    }
    string  SymbolInfo:: getVarType()
    {
        return var_type;
    }
    string & SymbolInfo:: getSymbolType()
    {
        return type;
    }
    void SymbolInfo:: setSymbolName(string &name)
    {
        this->name = name;
    }
    void SymbolInfo:: setSymbolType(string &type)
    {
        this->type = type;
    }
    void SymbolInfo:: setNext(SymbolInfo *next)
    {
        this->next = next;
    }
    SymbolInfo* SymbolInfo::getNext()
    {
        return this->next;
    }
    void SymbolInfo::setVarType( string var_type) { this->var_type = var_type; }

    void SymbolInfo::setReturnType(const string &rt) { return_type = rt; }
    void SymbolInfo::setIdScopeTable (string id) { id_scope_table = id; }
    string SymbolInfo::getIdScopeTable() { return id_scope_table; }
    void SymbolInfo::setBucketNo(unsigned int bucket_no) { this->bucket_no = bucket_no; }
    unsigned int SymbolInfo::getBucketNo() { return bucket_no; }
    void SymbolInfo::setPos(int pos) { this->pos = pos; }
    int SymbolInfo::getPos() { return pos; }
    void SymbolInfo::addArg(const string &st)
    {
        Variations *vr = new Variations(st);
        vr->next = args;
        args = vr;
    }
    void SymbolInfo::addMember(const string &type, const string &n)
    {
        Variations *vr = new Variations(type, n);
        vr->next = members;
        members = vr;
    }
    void SymbolInfo::printList(Variations *head, bool is_member)
    {
        int cnt = 0;
        for (Variations *p = head; p; p = p->next)
            cnt++;
        Variations **arr = new Variations *[cnt];
        int i = 0;
        for (Variations *p = head; p; p = p->next)
            arr[i++] = p;
        // Reverse
        int j = cnt - 1;
        while (j >= 0)
        {
            if (is_member == true)
            {
                cout << "(" << arr[j]->type << "," << arr[j]->name << ")";
            }
            else
                cout << arr[j]->type;
            
            if (j > 0)
                cout << ",";
            j--;
        }
        delete[] arr;
    }
    void SymbolInfo::print()
    {
        // cout << "<" << name << "," << type;
        //(log_out,"< %s,%s > ",name.c_str(),type.c_str());
        if (type == "FUNCTION")
        {
            cout << "," << return_type << "<==(";
            printList(args);
            cout << ")";
        }
        else if (type == "STRUCT" || type == "UNION")
        {
            cout << ",{";
            printList(members, true);
            cout << "}";
        }
        cout << "> ";
    }

//ScopeTable..................................


    ScopeTable::ScopeTable(int n,ScopeTable *parent , HashFn fn)
    {
        this->hash_func = fn;
        // string name = "name";
        // cout<<"Output" << this->hash_func (name,7);
        this->no_of_buckets = n;
        // this->id = id;
        hash_table = new SymbolInfo *[n];
        for (int i = 0; i < n; i++)
        {
            hash_table[i] = nullptr;
        }
        collision = 0;
        child_count = 0;
        this->parent_scope = parent;
        if(parent_scope != nullptr)
        {
            parent_scope->increaseChild();
            suffix = parent_scope->getChildCount();
            id_print = parent_scope->getIdPrint() + "." + to_string(suffix);
        }  
        else
        {
            id_print = "1";
        }
    }
    ScopeTable::~ScopeTable()
    {
        for (unsigned i = 0; i < no_of_buckets; ++i)
        {
            SymbolInfo *cur = hash_table[i];
            while (cur)
            {
                SymbolInfo *tmp = cur;
                cur = cur->getNext();
                delete tmp;
            }
        }
        delete[] hash_table;
    }
    void ScopeTable::increaseChild() { child_count++; }
    int ScopeTable::getChildCount() { return child_count; }
    string ScopeTable::getIdPrint()
    {
        return id_print;
    }
    ScopeTable::HashFn ScopeTable::getHash()
    {
        return hash_func;
    }
    void ScopeTable::setHashFunc(HashFn hash_func)
    {
        this->hash_func = hash_func;
    }
    int ScopeTable::getId()
    {
        return id;
    }
    int ScopeTable::getCollision()
    {
        return collision;
    }
    float ScopeTable::getRatio()
    {
        return collision * 1.0 / no_of_buckets;
    }
    // static unsigned int SDBMHash(string &str, unsigned int num_buckets)
    // {
    //     unsigned int hash = 0;
    //     unsigned int len = str.length();
    //     for (unsigned int i = 0; i < len; i++)
    //     {
    //         hash = ((str[i]) + (hash << 6) + (hash << 16) - hash) %
    //                num_buckets;
    //     }
    //     return hash;
    // }
    unsigned int ScopeTable::SDBMHash(const char *p) {
        unsigned int hash = 0;
        auto *str = (unsigned char *) p;
        int c;
        while ((c = *str++)) {
        hash = c + (hash << 6) + (hash << 16) - hash;
        }
        return hash;
        }

SymbolInfo* ScopeTable::lookUp(string name,bool isDel)
    {
        unsigned int bucket_no = hash_func(name.c_str()) % no_of_buckets;       
        SymbolInfo *info = hash_table[bucket_no];
        unsigned int pos = 1;
        while (info != nullptr)
        {
            
            if (info->getSymbolName() == name)
            {
                if(isDel == false)
                cout << "\t'" << name << "' found in ScopeTable# " << id << " at position " << (bucket_no + 1) << ", " << pos << endl;
                return info;
            }
            pos++;
            info = info->getNext();
        }
        return nullptr;
    }
    bool ScopeTable::insert(SymbolInfo* symbol_info)
    {
        string name = symbol_info->getSymbolName();
            
            int pos = 0;
            // cout<<"Hi3";
            // unsigned int bucket_no = hash_func(name, no_of_buckets);
            unsigned int bucket_no = hash_func(name.c_str()) % no_of_buckets;
            // cout<<"Hi2";
            SymbolInfo *info = hash_table[bucket_no];
            if (info == nullptr)
            {
                // info = symbol_info;
                hash_table[bucket_no] = symbol_info;
            }
            else
            {
                if(info->getSymbolName() == name)
                {
                    // cout << "\t'" << name << "' already exists in the current ScopeTable" << endl;

                    return false;
                }
                else {
                while (info->getNext())
                {
                    collision ++;
                    pos++;
                    info = info->getNext();
                    if(info->getSymbolName() == name)
                    {
                        // cout << "\t'" << name << "' already exists in the current ScopeTable" << endl;
                        return false;
                    }
                }
                pos++;
                info->setNext(symbol_info);
            }
            }
            // cout << "\tInserted in ScopeTable# " << id << " at position " << (bucket_no + 1) << ", " << pos << endl;
            symbol_info->setIdScopeTable(id_print);
            symbol_info->setBucketNo(bucket_no);
            symbol_info->setPos(pos);
            return true;         
    }
   
    // void printScope()
    // {
    //     cout << "\tScopeTable# " << id << "\n";
    //     for (int i = 0; i < no_of_buckets; i++)
    //     {
    //         cout << "\t" << i + 1 << "--> ";
    //         for (SymbolInfo *p = hash_table[i]; p; p = p->getNext())
    //             p->print();
    //         cout << "\n";
    //     }
    // }
   

// void printScope(string indent = "")  {
    
//     // std::cout << indent << "ScopeTable# " << id << "\n";
//     //(log_out,"\tScopeTable# %d\n",id);
//     for (int i = 0; i < no_of_buckets; ++i) {
//         // std::cout << indent
//         //           << (i + 1) << "--> ";
//         //(log_out,"\t%d--> ",(i+1));
//         for (SymbolInfo* p = hash_table[i]; p; p = p->getNext())
//             p->print();
//         // std::cout << "\n";
//         //(log_out,"\n");
//     }
// }
void ScopeTable::printScope()
{
   
    string msg = "ScopeTable # " + id_print + "\n";
    parserLogFile << msg;
    
    for (unsigned int i = 0;i < no_of_buckets; i++)
    {
        SymbolInfo* curr = hash_table[i];
        if(!curr)
        {
            continue;
        }
        //(log_out,"%d --> ",i );
        parserLogFile << i << " --> ";
        while(curr)
        {
            //(log_out,"< %s : %s >",curr->getSymbolName().c_str(),curr->getSymbolType().c_str());
            parserLogFile << "< " << curr->getSymbolName() << " : " << curr->getSymbolType() << " > ";
            curr = curr->getNext();
        }
        //(log_out,"\n");
        parserLogFile << "\n";
    }
}
    bool ScopeTable::deleteEntry(string name)
    {
        if (lookUp(name,true) == nullptr)
        {
            cout << "\tNot found in the current ScopeTable" << endl;
            return false;
        }
        else
        {
            // unsigned int bucket_no = hash_func(name, no_of_buckets);
            unsigned int bucket_no = hash_func(name.c_str());
            unsigned int pos = 1;
            SymbolInfo* prev;
            SymbolInfo* curr;
            prev = curr = hash_table[bucket_no];
            while(curr->getSymbolName() != name)
            {
                prev = curr;
                curr = curr->getNext();
                pos++;
            }
            if(pos == 1)
            {
                hash_table[bucket_no] = curr->getNext();
            }
            else{
                prev->setNext(curr->getNext());               
            }
            // cout << "Hi" << endl;
            delete curr;
            cout << "\tDeleted '" << name << "' from ScopeTable# "<< id << " at position " << (bucket_no+1) << ", " << pos << endl;
            return true;
        }
    }
    ScopeTable* ScopeTable::getParentScope()
    {
        return parent_scope;
    }
    void ScopeTable::setParentScope(ScopeTable* parent)
    {
        this->parent_scope = parent;
    }
