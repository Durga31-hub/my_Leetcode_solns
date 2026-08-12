class Solution {
    public int solve(int i,int j,int m,int n,int dp[][],int og[][]){
        if(i>=m||j>=n||og[i][j]==1)return 0;
        if(i==m-1 && j==n-1)return 1;
        if(dp[i][j]!=-1)return dp[i][j];
        int ri=solve(i+1,j,m,n,dp,og);
        int dow=solve(i,j+1,m,n,dp,og);
        return dp[i][j]=ri+dow;
    }
    public int uniquePathsWithObstacles(int[][] og) {
        int m=og.length;
        int n=og[0].length;
        int dp[][]=new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(0,0,m,n,dp,og);
    }
}