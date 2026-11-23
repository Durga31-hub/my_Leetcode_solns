class Solution {
    public boolean checkString(String s) {
        int n=s.length();
        for(int i=1;i<n-1;i++){
            if(s.charAt(i)=='a'&&(s.charAt(i-1)=='b')){
                return false;
            }
        }
        if(n>1 && s.charAt(n-1)=='a' && s.charAt(n-2)=='b')return false;
        return true;
    }
}