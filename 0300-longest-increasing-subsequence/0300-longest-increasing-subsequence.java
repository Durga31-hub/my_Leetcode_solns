class Solution {
    int func(int i,int arr[],int dp[]){
        int ans=1;
        if(dp[i]!=-1)return dp[i];
        for(int j=i+1;j<arr.length;j++){
            if(arr[j]>arr[i]){
            ans=Math.max(ans,1+func(j,arr,dp));
        }
        }
        return dp[i]=ans;
    }
    public int lengthOfLIS(int[] nums) {
        int max=0;
        int dp[]=new int[nums.length];
        Arrays.fill(dp,-1);
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,func(i,nums,dp));
        }
        return max;
    }
}