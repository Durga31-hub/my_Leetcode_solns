class Solution {
    public static int solve(int n,int dp[]){
        if(n==0)return 1;
        if(n<0)return 0;
        if(dp[n]!=-1)return dp[n];
        int twojump=solve(n-2,dp);
        int onejump=solve(n-1,dp);
        return dp[n]=onejump+twojump;
    }
    public int climbStairs(int n) {
       int dp[]=new int[n+1];
       Arrays.fill(dp,-1);
       return solve(n,dp);
    }
}
