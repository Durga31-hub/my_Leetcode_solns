class Solution {
    public int maxSubArray(int[] nums) {
            int mx=nums[0],s=nums[0],n=nums.length;
            for(int i=1;i<n;i++){
                if(s+nums[i]>nums[i]){
                    s+=nums[i];
                }
                else{
                    s=nums[i];
                }
                mx=Math.max(mx,s);
            }
         return mx; 
    }
}