class Solution {
    public String reverseOnlyLetters(String s) {
        char a[]=s.toCharArray();
        StringBuilder sb=new StringBuilder();
        for(int i=a.length-1;i>=0;i--){
            if(Character.isLetter(a[i])){
                sb.append(a[i]);
            }
        }
        StringBuilder ans=new StringBuilder();
        int j=0;
        for(int i=0;i<s.length();i++){
            if(Character.isLetter(a[i])){
                ans.append(sb.charAt(j));
                j++;
            }
            else{
                ans.append(a[i]);
            }
        }
        return ans.toString();
    }
}