class Solution {
    public boolean checkDivisibility(int n) {
        int g=0,org=n;
        int s=0,p=1;
        while(n!=0){
            int rem=n%10;
            s+=rem;
            p*=rem;
            n/=10;
        }
        g=s+p;
        if(org%g==0)return true;
        return false;
    }
}