class Solution {
    public int solve(int i,int j,int m,int n,int g[][],int dp[][]){
        if(i>=m||j>=n)return Integer.MAX_VALUE;
        if(i==m-1 && j==n-1)return g[i][j];
        if(dp[i][j]!=-1)return dp[i][j];
        int ri=Integer.MAX_VALUE;
        int dow=Integer.MAX_VALUE;
        ri=solve(i,j+1,m,n,g,dp);
        dow=solve(i+1,j,m,n,g,dp);
        return dp[i][j]=g[i][j]+Math.min(ri,dow);
    }
    public int minPathSum(int[][] gr) {
        int m=gr.length;
        int n=gr[0].length;
        int dp[][]=new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(0,0,m,n,gr,dp);
    }
}