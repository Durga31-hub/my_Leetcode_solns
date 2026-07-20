class Solution {
    public double power(double x,long n){
        if(n==0)return 1.0;
    if(n==1)return x;
    if(n%2==0){
        return power(x*x,n/2);
    }
    else return x*power(x,n-1);
}
    public double myPow(double x, int nu) {
        double ans;
        long n=nu;
      if(n<0){
        n=-n;
        ans=power(x,n);
        return 1.0/ans;
   }
     return power(x,n);
}
}