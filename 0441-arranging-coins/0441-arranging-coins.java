class Solution {
    public int arrangeCoins(int n) {
        int c=0,i=1;
        while(n-i>=0){
            n=n-i;
            c++;
            i++;
        }    
        return c;
    }
}