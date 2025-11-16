#include <bits/stdc++.h>
using namespace std;
extern FILE *log_out;
extern FILE *token_out;
class Variations
{
public:
    string name;
    string type;
    Variations *next;
    Variations(const string &t = "", const string &n = "", Variations *nx = nullptr)
        : name(n), type(t), next(nx) {}
};
class SymbolInfo
{
    string name;
    string type;
    string return_type;
    SymbolInfo *next;
    Variations *args;
    Variations *members;
    string id_scope_table;
    unsigned int bucket_no;
    int pos;

public:
    // Memory Leak........................................
    SymbolInfo(string name, string type, string return_type = "", Variations *args = nullptr, Variations *members = nullptr, SymbolInfo *next = nullptr)
    {
        this->next = next;
        this->name = name;
        this->type = type;
        this->return_type = return_type;
        this->args = args;
        this->members = members;
    }
    ~SymbolInfo()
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
    string &getSymbolName()
    {
        return name;
    }
    string &getSymbolType()
    {
        return type;
    }
    void setSymbolName(string &name)
    {
        this->name = name;
    }
    void setSymbolType(string &type)
    {
        this->type = type;
    }
    void setNext(SymbolInfo *next)
    {
        this->next = next;
    }
    SymbolInfo *getNext()
    {
        return this->next;
    }
    void setReturnType(const string &rt) { return_type = rt; }
    void setIdScopeTable (string id) { id_scope_table = id; }
    string getIdScopeTable() { return id_scope_table; }
    void setBucketNo(unsigned int bucket_no) { this->bucket_no = bucket_no; }
    unsigned int getBucketNo() { return bucket_no; }
    void setPos(int pos) { this->pos = pos; }
    int getPos() { return pos; }
    void addArg(const string &st)
    {
        Variations *vr = new Variations(st);
        vr->next = args;
        args = vr;
    }
    void addMember(const string &type, const string &n)
    {
        Variations *vr = new Variations(type, n);
        vr->next = members;
        members = vr;
    }
    void printList(Variations *head, bool is_member = false)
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
    void print()
    {
        // cout << "<" << name << "," << type;
        fprintf(log_out,"< %s,%s > ",name.c_str(),type.c_str());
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
};
class ScopeTable
{
    // using HashFn = unsigned int (*)(string &, unsigned int);
    using HashFn = unsigned int (*)(const char*);
    SymbolInfo **hash_table;
    unsigned int no_of_buckets;
    HashFn hash_func;
    ScopeTable *parent_scope=nullptr;
    int id;
    string id_print;
    int suffix;
    int child_count;
    int collision;
public:
    // ScopeTable(int n,HashFn fn = &ScopeTable::SDBMHash)
    // ScopeTable(int n,int id = 1, HashFn fn = ScopeTable::SDBMHash)

    ScopeTable(int n,ScopeTable *parent = nullptr, HashFn fn = ScopeTable::SDBMHash)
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
    ~ScopeTable()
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
    void increaseChild() { child_count++; }
    int getChildCount() { return child_count; }
    string getIdPrint()
    {
        return id_print;
    }
    HashFn getHash()
    {
        return hash_func;
    }
    void setHashFunc(HashFn hash_func)
    {
        this->hash_func = hash_func;
    }
    int getId()
    {
        return id;
    }
    int getCollision()
    {
        return collision;
    }
    float getRatio()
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
    static unsigned int SDBMHash(const char *p) {
        unsigned int hash = 0;
        auto *str = (unsigned char *) p;
        int c{};
        while ((c = *str++)) {
        hash = c + (hash << 6) + (hash << 16) - hash;
        }
        return hash;
        }

    SymbolInfo *lookUp(string name,bool isDel = false)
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
    bool insert(SymbolInfo* symbol_info)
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
//     fprintf(log_out,"\tScopeTable# %d\n",id);
//     for (int i = 0; i < no_of_buckets; ++i) {
//         // std::cout << indent
//         //           << (i + 1) << "--> ";
//         fprintf(log_out,"\t%d--> ",(i+1));
//         for (SymbolInfo* p = hash_table[i]; p; p = p->getNext())
//             p->print();
//         // std::cout << "\n";
//         fprintf(log_out,"\n");
//     }
// }
void printScope()
{
    fprintf(log_out,"ScopeTable # %s\n",id_print.c_str());
    for (unsigned int i = 0;i < no_of_buckets; i++)
    {
        SymbolInfo* curr = hash_table[i];
        if(!curr)
        {
            continue;
        }
        fprintf(log_out,"%d --> ",i );
        while(curr)
        {
            fprintf(log_out,"< %s : %s >",curr->getSymbolName().c_str(),curr->getSymbolType().c_str());
            curr = curr->getNext();
        }
        fprintf(log_out,"\n");
    }
}
    bool deleteEntry(string name)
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
    ScopeTable* getParentScope()
    {
        return parent_scope;
    }
    void setParentScope(ScopeTable* parent)
    {
        this->parent_scope = parent;
    }
};