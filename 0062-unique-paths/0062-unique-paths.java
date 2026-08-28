class Solution {
    public int rec(int i,int j,int m,int n,int dp[][]){
        if(i>=m || j>=n)return 0;
        if(i==m-1 && j==n-1){
            return 1;
        }
        if(dp[i][j]!=-1)return dp[i][j];
        int ri=rec(i,j+1,m,n,dp);
        int dow=rec(i+1,j,m,n,dp);
        return dp[i][j]=ri+dow;
    }
    public int uniquePaths(int m, int n) {
        int dp[][]=new int[m+1][n+1];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }
        return rec(0,0,m,n,dp);
    }
}
