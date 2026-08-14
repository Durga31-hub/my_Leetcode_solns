class Solution {
    public int smallestRangeI(int[] nums, int k) {
        int n=nums.length,min=nums[0],max=nums[0];
        for(int i:nums){
            max=Math.max(i,max);
            min=Math.min(i,min);
        }
        int ans=(max-k)-(min+k);
        return Math.max(0,ans);
    }
}