class Solution {
    public int find(int nums[],int k){
        int co=0,l=0;
        int n=nums.length;
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<n;i++){
            if(nums[i]%2==1)mp.put(i,nums[i]);
            while(mp.size()>k && l<i){
               if(mp.containsKey(l)){
                  mp.remove(l);
               }
               l++;
            }
            if(mp.size()<=k){
                co+=(i-l+1);
      }
    }
    return co;
    }
    public int numberOfSubarrays(int[] nums, int k) {
        return find(nums,k)-find(nums,k-1);
    }
}