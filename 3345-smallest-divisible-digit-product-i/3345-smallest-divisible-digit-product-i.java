class Solution {
    public int pro(int n){
         int p=1,org=n;
         while(org!=0){
            int r=org%10;
            p=p*r;
            org=org/10;
        }
        return p;
    }
    public int smallestNumber(int n, int t) {
        int st=n;
        int ans=pro(st);
        while(ans%t!=0){
            st++;
            ans=pro(st);
        }
        return st;
    }
}