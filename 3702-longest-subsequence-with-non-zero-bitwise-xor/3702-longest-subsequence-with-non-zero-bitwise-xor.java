class Solution {
    public int longestSubsequence(int[] nums) {
        int xor=0,n=nums.length;
        boolean zero=true;
        for(int x:nums){
            xor=xor^x;
            if(x!=0){
                zero=false;
            }
        }
        if(xor!=0)return n;
        if(!zero)return n-1;
        return 0;
    }
}