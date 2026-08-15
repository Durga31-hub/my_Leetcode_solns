class Solution {
    public int func(int i,int n,int amt,int arr[],int dp[][]){
        if(amt<0||i>=n)return Integer.MAX_VALUE;
        if(amt==0)return 0;
        if(dp[i][amt]!=-1)return dp[i][amt];
        int t=Integer.MAX_VALUE,nt=Integer.MAX_VALUE;
        if(arr[i]<=amt){
            int an=func(i,n,amt-arr[i],arr,dp);
            if(an!=Integer.MAX_VALUE)t=1+an;
        }
        nt=func(i+1,n,amt,arr,dp);
        int ans=Math.min(t,nt);
        return dp[i][amt]=ans;
    }
    public int coinChange(int[] coins, int amt) {
        int n=coins.length;
        int dp[][]=new int[n+1][amt+1];
        for(int i=0;i<=n;i++){
            Arrays.fill(dp[i],-1);
        }
        int f=func(0,n,amt,coins,dp);
        if(f==Integer.MAX_VALUE)return -1;
        return f;
    }
}