class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int result[] = new int[arr1.length];
        int r = 0;

        for(int j = 0 ; j < arr2.length ; j++){
            int elem = arr2[j];
            int count = 0;
            boolean flag = true;
            for(int i = 0 ; i < arr1.length ; i++){
                if(arr1[i] == elem){
                    count++;
                }
            }
            for(int k = 0 ; k < count ; k++){
                result[r] = arr2[j];
                r++;
            }
        }
        
        int nr[] = new int[arr1.length];
        int s = -1;

        for(int i = 0 ; i < arr1.length ; i++){
            boolean flag = true;
            for(int j = 0 ; j < arr2.length ; j++){
                if(arr1[i] == arr2[j]){
                    flag = false;
                    break;
                }
            }
            if(flag){
                nr[++s] = arr1[i];
                
            }
        }
        Arrays.sort(nr);

        for(int i = 0 ; i < arr1.length ; i++){
            result[i] = result[i] + nr[i];
        }

        return result;
    }
}