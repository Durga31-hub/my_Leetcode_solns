class Solution {
    public boolean threeFibonacciSum(int n) {
        int a=0,b=1,c=a+b;
        int e=c,pr=a;
        while(c<n){
            c=a+b;
            pr=a;
            a=b;
            b=c;
            if(pr+a+b==n)return true;
        }
        return false;
    }
}