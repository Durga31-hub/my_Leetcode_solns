class Solution {
    public int co;
    public void func(int i,int n,char bo[][]){
        if(i==n){
            co++;
            return;
        }
        for(int c=0;c<n;c++){
            if(issafe(i,c,n,bo)){
                bo[i][c]='Q';
                func(i+1,n,bo);
                bo[i][c]='.';
            }
        }
    }
    public boolean issafe(int r,int c,int n,char bo[][]){
        for(int i=0;i<r;i++){
            if(bo[i][c]=='Q')return false;
        }
        for(int i=r-1,j=c-1;i>=0 && j>=0;i--,j--){
            if(bo[i][j]=='Q')return false;
        }
        for(int i=r-1,j=c+1;i>=0 && j<n;i--,j++){
            if(bo[i][j]=='Q')return false;
        }
        return true;
    }    
    public int totalNQueens(int n) {
        co=0;
        char bo[][]=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                bo[i][j]='.';
            }
        }
        func(0,n,bo);
        return co;
    }
}