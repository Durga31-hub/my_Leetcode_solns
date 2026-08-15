class Solution {
    public String longestPalindrome(String s) {
        int mx=0;
        String lstr=new String();
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                String str=s.substring(i,j+1);
                int st=0,e=str.length()-1;
                boolean pal=true;
                while(st!=e && st<e){
                    if(str.charAt(st)!=str.charAt(e)){
                        pal=false;
                        break;
                    }
                    st++;
                    e--;
                }
                if(pal && str.length()>mx){
                    mx=str.length();
                    lstr=str;
            }
            }
        }
        return lstr;
    }
}