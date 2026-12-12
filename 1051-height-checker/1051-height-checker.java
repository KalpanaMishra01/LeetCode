class Solution {
    public int heightChecker(int[] heights) {
        int []expt = new int[heights.length];

        for(int i = 0 ; i < heights.length ; i++){
            expt[i] = heights[i];
        }

        for(int i = 0 ; i < heights.length - 1 ; i++){
            int min = i;
            for(int j = i+1 ; j < heights.length ; j++){
                if(heights[min] > heights[j]){
                    min = j;
                }
            }
            int temp = heights[min];
            heights[min] = heights[i];
            heights[i] = temp;
        }
        
        int count = 0;
        for(int i = 0 ; i < heights.length ; i++){
            if(expt[i] != heights[i]){
                count++;
            }
        }
        return count;
    }
}