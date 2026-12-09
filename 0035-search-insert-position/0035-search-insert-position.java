class Solution {
    public int searchInsert(int[] nums, int target) {
        // int idx = -1;
        // for(int i = 0 ; i < nums.length ; i++){
        //     if(nums[i] == target){
        //         return i;
        //     }else if(nums[i] < target){
        //         idx = i;
        //     }
        // }
        // return idx+1;   // just after this number

        int idx = -1;
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i] == target){
                return i;
            }else if(nums[i] > target){
                idx = i;
                return idx ;  // woh no. isi idx pr aaega nd greater wala iske baad , hence return idx only
            }
        }
        return nums.length;  



    }
}