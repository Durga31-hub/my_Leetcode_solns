class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        int dp[]=new int[n+1];
        if(n==1)return nums[0];
        dp[0]=nums[0];
        dp[1]=Math.max(nums[0],nums[1]);
        for(int i=2;i<n;i++){
            int a=dp[i-2]+nums[i];
            int b=dp[i-1];
            dp[i]=Math.max(a,b);
        }
        return dp[n-1];
    }
}