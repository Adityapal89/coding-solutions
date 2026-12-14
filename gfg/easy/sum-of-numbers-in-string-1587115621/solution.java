class Solution {
    public static int findSum(String s) {
        // code here
        int ans = 0;
        int num = 0;
        for(int i=0; i<s.length(); i++){
            int val = s.charAt(i);
            if(val < 97){
                num = num*10+s.charAt(i)-'0';
            }
            if(val >= 97){
                ans += num;
                num=0;
            }
        }
        
        return ans+num;
    }
}