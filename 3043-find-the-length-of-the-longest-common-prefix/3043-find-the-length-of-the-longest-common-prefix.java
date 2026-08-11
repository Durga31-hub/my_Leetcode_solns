class Solution {
    public int longestCommonPrefix(int[] arr1, int[] arr2) {
        HashSet<String> x=new HashSet<>();
        HashSet<String> y=new HashSet<>();
        int max=0;
        for(int i=0;i<arr1.length;i++){
            int tar=arr1[i];
            String str=String.valueOf(tar);
            for(int k=0;k<str.length();k++){
                x.add(str.substring(0,k+1));
            }
        }
        for(int i=0;i<arr2.length;i++){
            int t=arr2[i];
            String str=String.valueOf(t);
            for(int k=0;k<str.length();k++){
                String tar=str.substring(0,k+1);
                if(x.contains(tar)){
                    max=Math.max(max,tar.length());
                }
            }
        }
        return max;
    }
}