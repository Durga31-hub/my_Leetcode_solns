class Solution {
    public int sumCounts(List<Integer> nums) {
        int su=0,n=nums.size();
        for(int i=0;i<n;i++){
            HashSet s=new HashSet<>();
            for(int j=i;j<n;j++){
                s.add(nums.get(j));
                su+=(s.size()*s.size());
            }
        }
        return su;
   }
}