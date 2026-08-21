class Solution {
    public char findTheDifference(String s, String t) {
         char arr[]=s.toCharArray();
         char b[]=t.toCharArray();
         Arrays.sort(arr);
         Arrays.sort(b);
         for(int i=0;i<b.length;i++){
            if(i>=arr.length)return b[i];
            else if(arr[i]!=b[i])return b[i];
         }
         return b[0];
}
}
