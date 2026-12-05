class Solution {
    public double myPow(double x, int n) {
        if(n == 0){
            return 1.0;
        }else if(n == 1){
            return x;
        }
        if(n < 0){
            // x = 1/x;
            // // n = -1 * (n);
            // // n = -(n+1);
            // n = -n;
            // return myPow(x , n);

            return 1.0 / (x * myPow(x, -(n + 1)));
        }
        double half = myPow(x , n/2);
        if(n % 2 == 0){
            return half * half;
        }else{
            return half * half * x;
        }
    }
}