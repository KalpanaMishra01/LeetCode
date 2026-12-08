class Solution {
    static int count = 1;
    public int fib(int n) {
        if(count == 0){
            return fib(n-1) + fib(n-2);
        }
        // int val = 0;
        if(n == 0){
            return 0;
        }else if(n == 1){
            return 1;
        }
        count++;
        return fib(n-1) + fib(n-2);
        

    }
    
}