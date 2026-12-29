class Solution {
    public int find(int[] nums,int k){
        int n=nums.length;
        int co=0;
        HashMap<Integer,Integer> mp=new HashMap<>();
        int l=0,mx=0;
        for(int i=0;i<n;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
            while(mp.size()>k && l<i){
                int fr=mp.get(nums[l]);
                if(fr-1==0)mp.remove(nums[l]);
                else mp.put(nums[l],fr-1);
                l++;
            }
            if(mp.size()<=k){
                co+=(i-l+1);
            }
        }
        return co;
    }
    public int subarraysWithKDistinct(int[] nums, int k) {
        return find(nums,k)-find(nums,k-1);
    }
}