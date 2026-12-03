class Solution {
    public void moveZeroes(int[] nums) {
        int j = 0; // stores non_ zero elements 1 by 1
        for(int i = 0 ; i < nums.length ; i++){ // i'll find non_zero and swaps with j
            if(nums[i] != 0){
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
                j++;
            }else{
                continue;
            }
        }
    }
}