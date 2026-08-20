class Solution {
    public void func(int i,int n,char bo[][],List<List<String>> x){
        if(i==n){
            List<String> a=new ArrayList<>();
            for(int k=0;k<n;k++){
                a.add(new String(bo[k]));
            }
            x.add(a);
            return;
        }
        for(int c=0;c<n;c++){
            if(isSafe(i,c,n,bo)){
                bo[i][c]='Q';
                func(i+1,n,bo,x);
                bo[i][c]='.';
            }  
        }
    }
    public boolean isSafe(int r,int c,int n,char bo[][]){
        //col check
        for(int i=0;i<r;i++){
            if(bo[i][c]=='Q')return false;
        }
        //upper left diagonal check 
        for(int i=r-1,j=c-1;i>=0 && j>=0;i--,j--){
            if(bo[i][j]=='Q')return false;
        }
         //upper ryt diagonal check 
        for(int i=r-1,j=c+1;i>=0 && j<n;i--,j++){
            if(bo[i][j]=='Q')return false;
        }
        return true;
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> x=new ArrayList<>();
        char bo[][]=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                bo[i][j]='.';
            }
        }
        func(0,n,bo,x);
        return x;
    }
}