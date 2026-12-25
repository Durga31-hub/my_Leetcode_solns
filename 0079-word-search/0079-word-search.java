class Solution {
    int idir[]={-1,1,0,0};
    int jdir[]={0,0,-1,1};
    public boolean dfs(int i,int j,char pat[],int ind,char[][] b,boolean[][] vis,int r,int c){
        if(i<0||i>=r||j<0||j>=c||vis[i][j]||ind>=pat.length)return false;
        if(pat[ind]!=b[i][j])return false;
        vis[i][j]=true;
        if(ind==pat.length-1){
             return true;
        }
        boolean ans=dfs(i-1,j,pat,ind+1,b,vis,r,c)||dfs(i+1,j,pat,ind+1,b,vis,r,c)||dfs(i,j-1,pat,ind+1,b,vis,r,c)||dfs(i,j+1,pat,ind+1,b,vis,r,c);
        vis[i][j]=false;
        return ans;
    }
    public boolean exist(char[][] b, String word) {
        char[] pat=word.toCharArray();
        int r=b.length;
        int c=b[0].length;
        boolean vis[][]=new boolean[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(b[i][j]==pat[0]){
                    boolean ans=dfs(i,j,pat,0,b,vis,r,c);
                    if(ans)return true;
                }
            }
        }
        return false;
    }
}