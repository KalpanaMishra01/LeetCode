class Solution {
    public int maxArea(int[] height) {
        // int maxarea = 0;
        // int area = 0;
        // int n = height.length;
        // // n-1 --> j = i+1 --> prevents out of bound exception
        // for(int i = 0; i < n-1 ; i++){
        //     for(int j = i+1 ; j < n ; j++){
        //         int l = (j-i);
        //         int b = Math.min(height[i] , height[j]);
        //         area = l*b;
        //         maxarea = Math.max(maxarea , area); // inside 1st for loop as area will get updated and may lost maxwater value 
        //     }
        // }
        // return maxarea;


        int maxarea = 0;
        int n = height.length;
        int i = 0;
        int j = n-1;

        while(i < j){
            int l = Math.min(height[i] , height[j]);
            int b = j - i;

            maxarea = Math.max(l*b , maxarea);

            if(height[i] > height[j]){
                j--;
            }else{
                i++;
            }

        }
        return maxarea;
    }
}