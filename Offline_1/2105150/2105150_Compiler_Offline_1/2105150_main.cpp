#include "2105150_symbol_table.cpp"
int split_string(string cmd,string*& cmd_parts);
void handleInsert(SymbolTable &st,string *cmd_parts,int len_cmd);
int main(int argc, char* argv[])
{
        if (argc < 3) {
            cerr << "Usage: " << argv[0] << " <input_file> <output_file>\n";
            return 1;
    }
    const char* input_filename  = argv[1];
    const char* output_filename = argv[2];
    if (freopen(input_filename, "r", stdin) == nullptr) {
        cerr << "Failed to open input file: " << input_filename << "\n";
        return 1;
    }
    if (freopen(output_filename, "w", stdout) == nullptr) {
        cerr << "Failed to open output file: " << output_filename << "\n";
        return 1;
    }
    int no_of_buckets;
    cin >> no_of_buckets;
    cin.ignore(); // to ignore space
    SymbolTable st(no_of_buckets,1);
    cout << "\tScopeTable# " << "1" << " created" << endl;
    string cmd, *cmd_parts;
    int cmd_line,cmd_count = 0,len_cmd;
    while(1)
    {
        getline(cin,cmd);
        cmd_count++;
        cout << "Cmd " << cmd_count << ": " << cmd <<endl;
        len_cmd = split_string(cmd,cmd_parts);
        
        if (len_cmd <= 0)
            continue;
        if (cmd_parts[0] == "I")
        {
            handleInsert(st,cmd_parts,len_cmd);
        }
        else if (cmd_parts[0] == "P")
        {
            if(len_cmd != 2)
            {
                cout<<"Number of parameters mismatch for the command P"<<endl;
            }
            else if (cmd_parts[1] == "C")
            {
                st.printCurrent();
            }
            else if (cmd_parts[1] == "A")
            {
                st.printAll();
            } 
            else{
                cout<<"\tNumber of parameters mismatch for the command P"<<endl;
            }
        }
        else if (cmd_parts[0] == "L")
        {
            if(len_cmd != 2)
                cout<<"\tNumber of parameters mismatch for the command L"<<endl;
            else
            {
                st.lookUp(cmd_parts[1]);
            }
        }
        else if (cmd_parts[0] == "D")
        {
            if(len_cmd != 2)
                cout<<"\tNumber of parameters mismatch for the command D"<<endl;
            else
            {
                st.remove(cmd_parts[1]);
            }
        }
        else if (cmd_parts[0] == "S")
        {
            if(len_cmd != 1)
                cout<<"\tNumber of parameters mismatch for the command S"<<endl;
            st.enterScope();
        }
        else if (cmd_parts[0] == "E")
        {
            if(len_cmd != 1)
                cout<<"\tNumber of parameters mismatch for the command E"<<endl;
            st.exitScope();
        }
        else if(cmd_parts[0] == "Q")
        {
            if(len_cmd != 1)
            cout<<"\tNumber of parameters mismatch for the command Q"<<endl;
            delete[] cmd_parts;
            break;

        }
        else{
            cout<<"\t invalid command"<<endl;
        }
        delete [] cmd_parts;
    }
    
}
int split_string(string cmd,string*& cmd_parts)
{
    int len_cmd = 0,start = 0,k = 0,end;
    cmd_parts = new string[cmd.length()];
    bool ws = false;
    for (int i = 0; i < cmd.length(); i++)
    {
        if(cmd[i] == ' ' && ws == false)
            continue;
        else if (cmd[i] != ' ' && ws == false)
        {
            ws = true;
            start = i;
        }
        else if(cmd[i] == ' ' && ws == true)
        {
           
            end = i-1;
            int word_size = end - start +1;
            string s = cmd.substr(start,word_size);
            cmd_parts[len_cmd] = s;
            ws = false;
            len_cmd++;
        }

    }
    if (ws == true )
    {
        int word_size = cmd.length() - start ;
        cmd_parts[len_cmd] = cmd.substr(start,word_size);
        len_cmd++;
    }
    return len_cmd;
}
void handleInsert(SymbolTable &st,string *cmd_parts,int len_cmd)
{
    string name = cmd_parts[1];
    string type = cmd_parts[2];
    if(len_cmd < 3)
    {
        cout << "\tWrong number of arguments for the command I" << endl;
        return;
    }
    
    else if (len_cmd == 3)
    {
        
        SymbolInfo* si = new SymbolInfo(name,type);
        st.insert(si); 
    }
    else{
        if (cmd_parts[2] == "FUNCTION" && len_cmd  >= 5 )
        {
            string return_type = cmd_parts[3];
            string arg_type1 = cmd_parts[4];
            Variations* args = new Variations(arg_type1);
            SymbolInfo* si = new SymbolInfo(name,type,return_type,args);
            if(len_cmd  > 5)
            {
                for(int i = 5; i < len_cmd ; i++)
                {
                    si->addArg(cmd_parts[i]);
                }
            }
            st.insert(si);
        }
        else if ((cmd_parts[2] == "STRUCT" ||cmd_parts[2] == "UNION") && (len_cmd >= 5 ) && (len_cmd % 2 != 0) )
        {
            string mem_type = cmd_parts[3];
            string mem_name = cmd_parts[4];
            Variations* mem = new Variations(mem_type,mem_name);
            SymbolInfo* si = new SymbolInfo(name,type,"",nullptr,mem);
            if(len_cmd  > 5)
            {
                for(int i = 5; i< len_cmd ; i = i + 2)
                {
                    mem_type = cmd_parts[i];
                    mem_name = cmd_parts[i + 1];
                    
                    si->addMember(mem_type,mem_name);
                }
            }
            st.insert(si);
        }
        else {
            cout << "\tWrong number of arguments for the command I" << endl;
        }
    }
    
}