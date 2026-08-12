class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        int n=nums.length;
        HashMap<Integer,Integer> mp=new HashMap<>();
        int l=0,mx=0;
        for(int i=0;i<n;i++){
            int e=nums[i];
            mp.put(e,mp.getOrDefault(nums[i],0)+1);
            int f=mp.getOrDefault(e,0);
            if(f<=k){
                mx=Math.max(mx,i-l+1);
            }
            while(mp.get(e)>k){
                int fr=mp.get(nums[l]);
                mp.put(nums[l],mp.getOrDefault(nums[l],0)-1);
                if(mp.get(nums[l])==0)mp.remove(nums[l]);
                l++;
            }
        }
        return mx;
    }
}