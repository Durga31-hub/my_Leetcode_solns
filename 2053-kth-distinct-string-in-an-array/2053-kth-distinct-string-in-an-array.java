class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> mp=new HashMap<>();
        for(String i:arr){
            mp.put(i,mp.getOrDefault(i,0)+1);
        }
        int c=0;
        for(String i:arr){
               if(mp.get(i)==1){
                c++;
                if(c==k)return i;
               }
        }
        return "";
    }
}