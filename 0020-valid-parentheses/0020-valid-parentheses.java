class Solution {
    public boolean isValid(String s) {
        int top = -1;
        int size = s.length();
        char st[] = new char[size];
        
        if(size%2 != 0){
            return false;
        }

        for(int i = 0 ; i < size ; i++){
            char ch = s.charAt(i);

            if(ch == '(' || ch == '{' || ch == '['){
                top++;
                st[top] = ch;
            }else{
                if(top == -1){
                    return false;
                }else if( (st[top] == '(' && ch == ')' )
                 || (st[top] == '[' && ch == ']' )
                 || (st[top] == '{' && ch == '}' ) ){
                    top--;
                }else{
                    return false;
                }
            }
        }
        if(top == -1){
            return true;
        }else{
            return false;
        }

    }
}
