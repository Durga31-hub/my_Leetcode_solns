class Solution {
    public int find(int nums[],int k){
        int n=nums.length;
        int co=0,l=0;
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<n;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
            while(mp.size()>k){
                int fr=mp.get(nums[l]);
                if(fr==1)mp.remove(nums[l]);
                else mp.put(nums[l],fr-1);
                l++;
            }
            if(mp.size()<=k){
                co+=(i-l+1);
            }
        }
        return co;
    }
    public int countCompleteSubarrays(int[] nums) {
        int n=nums.length;
        HashSet<Integer> s=new HashSet<>();
        for(int i:nums)s.add(i);
        int k=s.size();
        return find(nums,k)-find(nums,k-1);
    }
}