class Solution {
    public String[] createGrid(int m, int n) {
        String[] s=new String[m];
        StringBuilder sb=new StringBuilder();
        if(m==1){
            char[] r=new char[n];
            for(int k=0;k<n;k++)r[k]='.';
            s[0]=new String(r);
            return s;
        }
        if(n==1){
            for(int i=0;i<m;i++){
                s[i]=".";
            }
            return s;
        }
        for(int i=0;i<m;i++){
            char[] r=new char[n];
            for(int j=0;j<n;j++)r[j]='#';
            if(i==0){
                for(int j=0;j<n-1;j++)r[j]='.';
            }
            else if(i==m-1){
                r[n-2]='.';
                r[n-1]='.';
            }
            else{
                r[n-2]='.';
            }
            s[i]=new String(r);
        }
        return s;
    }
}







