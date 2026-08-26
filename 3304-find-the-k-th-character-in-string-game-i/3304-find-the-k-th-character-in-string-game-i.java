class Solution {
    public char kthCharacter(int k) {
        StringBuilder sb=new StringBuilder();
        StringBuilder sm=new StringBuilder();
        sb.append('a');
        while(sb.length()<k){
            sm=new StringBuilder();
            for(int i=0;i<sb.length();i++){
                char d=(char)((int)sb.charAt(i)+1);
                sm.append(d);
            }
            sb.append(sm);
        }
        return sb.charAt(k-1);
    }
}