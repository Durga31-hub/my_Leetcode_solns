class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=1;i<n;i++){
                if(n%i!=0)continue;
                String sub=s.substring(0,i);
                sb=new StringBuilder(sub);
                while(sb.length()<n){
                    sb.append(sub);
                }
                if(sb.toString().equals(s))return true;
            }
        return false;
    }
}