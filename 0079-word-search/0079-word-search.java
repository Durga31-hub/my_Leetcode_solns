class Solution {
    int idir[]={-1,1,0,0};
    int jdir[]={0,0,-1,1};
    public static boolean ans;
    public void dfs(int i,int j,char pat[],int ind,char[][] b,boolean[][] vis,int r,int c){
        if(i<0||i>=r||j<0||j>=c||vis[i][j]||ind>=pat.length)return;
        if(pat[ind]!=b[i][j])return;
        if(ind==pat.length-1){
             ans=true;
             return;
        }
        vis[i][j]=true;
        for(int k=0;k<4;k++){
            dfs(i+idir[k],j+jdir[k],pat,ind+1,b,vis,r,c);
        }  
        vis[i][j]=false;
    }
    public boolean exist(char[][] b, String word) {
        char[] pat=word.toCharArray();
        int r=b.length;
        int c=b[0].length;
        ans=false;
        boolean vis[][]=new boolean[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(b[i][j]==pat[0]){
                    dfs(i,j,pat,0,b,vis,r,c);
                    if(ans)return true;
                }
            }
        }
        return ans;
    }
}