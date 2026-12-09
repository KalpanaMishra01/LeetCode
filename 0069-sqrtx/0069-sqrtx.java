class Solution {
    public int mySqrt(int x) {
        int val = 0;
        for(long i = 0 ; i*i <= x ; i++){  // i in long format
            if(i*i <= x){
                val = (int)i;
            }
        }
        return val;
    }
}