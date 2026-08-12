class Solution {
    public int rec(int i,int j,int m,int n,int dp[][]){
        if(i>=m || j>=n)return -2;
        if(i==m-1 && j==n-1){
            return 1;
        }
        if(dp[i][j]!=-1)return dp[i][j];
        int ri=-2,dow=-2;
        ri=rec(i,j+1,m,n,dp);
        dow=rec(i+1,j,m,n,dp);
        if(ri==-2)ri=0;
        if(dow==-2)dow=0;
        return dp[i][j]=ri+dow;
    }
    public int uniquePaths(int m, int n) {
        List<Integer> x=new ArrayList<>();
        int dp[][]=new int[m+1][n+1];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }
        return rec(0,0,m,n,dp);
    }
}
