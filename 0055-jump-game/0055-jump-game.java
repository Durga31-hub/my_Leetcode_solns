class Solution {
    public boolean func(int ind,int n,int nums[],int dp[]){
        if(ind>=n-1)return true;
        if(nums[ind]==0)return false;
        if(dp[ind]!=-1)return dp[ind]==1;
        for(int j=1;j<=nums[ind];j++){
            boolean ans=func(ind+j,n,nums,dp);
            if(ans==true){
                dp[ind]=1;
                return true;
            }
            else dp[ind]=0;
        }
        return false;
    }
    public boolean canJump(int[] nums) {
        int n=nums.length;
        int dp[]=new int[n];
        Arrays.fill(dp,-1);
        return func(0,n,nums,dp);
    }
}