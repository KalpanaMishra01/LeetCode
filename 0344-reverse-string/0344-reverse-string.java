class Solution {
    public static void reverseString(char[] s) {
        int st = 0;
        int en = s.length-1;
        while(st < en){
            char temp = s[st];
            s[st] = s[en];
            s[en] = temp;
            st++;
            en--;
        }
        // for(int i = 0 ; i < s.length ; i++){
        //     System.out.println(s[i] + " ");
        // }
    }
}