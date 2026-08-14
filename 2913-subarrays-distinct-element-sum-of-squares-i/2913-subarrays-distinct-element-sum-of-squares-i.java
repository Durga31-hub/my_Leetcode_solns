class Solution {
    public int sumCounts(List<Integer> nums) {
        int c=0;
        int n=nums.size();
        for(int i=0;i<n;i++){
            HashMap<Integer,Integer> mp=new HashMap<>();
            for(int j=i;j<n;j++){
                for(int k=i;k<=j;k++){
                   mp.put(nums.get(k),mp.getOrDefault(nums.get(k),0)+1);
               }
              int s=mp.size();
              c+=(s*s);
            }
        }
        return c;
    }
}


