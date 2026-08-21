class Solution {
    public char findTheDifference(String s, String t) {
         char arr[]=s.toCharArray();
         char b[]=t.toCharArray();
         char ans=0;
         for(char i:arr)ans=(char)(ans^i);
         for(char i:b)ans=(char)(ans^i);
         return ans;
}
}
