class Solution {
    public int[] twoSum(int[] nums, int target) {
        // int []op = new int[2];
        for(int i = 0 ; i < nums.length ; i++){
            for(int j = i+1 ; j < nums.length ; j++){
                if(nums[i] + nums[j] == target){
                    // op[0] = i;
                    // op[1] = j;
                    return new int[] {i,j};
                }
            }
        }
        return new int[] {-1,-1};

        // int []arr = new int[nums.length];
        // for(int i = 0 ; i < nums.length ; i++){
        //     arr[i] = nums[i];
        // }

        // Arrays.sort(nums);/

        // int i = 0;
        // int j = nums.length - 1;

        // while(i < j){
        //     if(nums[i] + nums[j] == target){
        //         return new int[] {i,j};
        //     }else if(nums[i] + nums[j] > target){
        //         j--;
        //     }else{
        //         i++;
        //     }
        // }
        // return new int[] {-1 , -1};
    }
}