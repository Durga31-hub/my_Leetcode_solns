class Solution {
    int func(int i,int j,int m,int n,int g[][],int dp[][]){
        if(i<0||i>=m||j<0||j>=n)return (int)1e9;
        if(i==m-1&&j==n-1){
            return g[i][j];
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int ri=func(i,j+1,m,n,g,dp);
        int down=func(i+1,j,m,n,g,dp);
        int ans=Math.min(ri,down);
        return dp[i][j]=g[i][j]+ans;
    }
    public int minPathSum(int[][] g) {
        int m=g.length;
        int n=g[0].length;
        int dp[][]=new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }
        return func(0,0,m,n,g,dp);
    }
}
