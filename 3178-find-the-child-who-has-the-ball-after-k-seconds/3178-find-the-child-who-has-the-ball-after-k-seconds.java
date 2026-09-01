class Solution {
    public int numberOfChild(int n, int k) {
       int c=0,ans=0,i=0;
        boolean fl=true;
        int t=0;
        int ti=n-1;
        while(c<k){
            if(t!=0 && t%ti==0){
                fl=!fl;
            }
            if(fl)i++;
            else i--;
            t++;
            c++;
            ans=i;
        }
        return ans;
    }
}
