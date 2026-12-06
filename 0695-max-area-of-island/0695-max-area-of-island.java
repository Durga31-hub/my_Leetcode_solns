class Solution {
    static int mx;
    static int co;
    public void dfs(int i,int j,int[][] gr,int r,int c,boolean vis[][]){
             if(i<0||i>=r||j<0||j>=c||gr[i][j]==0||vis[i][j])return;
             vis[i][j]=true;
             co++;
             dfs(i+1,j,gr,r,c,vis);
             dfs(i,j+1,gr,r,c,vis);
             dfs(i-1,j,gr,r,c,vis);
             dfs(i,j-1,gr,r,c,vis);
    }
    public int maxAreaOfIsland(int[][] gr) {
        int r=gr.length;
        mx=0;
        int c=gr[0].length;
        co=0; 
        boolean vis[][]=new boolean[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(gr[i][j]==1 && !vis[i][j]){
                    dfs(i,j,gr,r,c,vis);
                    mx=Math.max(mx,co);
                    co=0;
                }
            }
        }
        return mx;
    }
}