class Solution {
    public String makeSmallestPalindrome(String s) {
        int n=s.length();
        int st=0,en=n-1;
        StringBuilder sb=new StringBuilder(s);
        while(st<en){
            char f=sb.charAt(st);
            char l=sb.charAt(en);
            if(f!=l){
                int fv=f-'0';
                int lv=l-'0';
                if(fv<lv)sb.setCharAt(en,f);
                else sb.setCharAt(st,l);
            }
            st++;
            en--;
        }
        return sb.toString();
     }
}