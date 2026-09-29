class Solution {
    public int maxSubArray(int[] nums) {
        int n=nums.length;
        int ps[]=new int[n];
        ps[0]=nums[0];
        int mx=nums[0];
        for(int i=1;i<n;i++){
            int d=ps[i-1]+nums[i];
            if(d>nums[i])ps[i]=d;
            else ps[i]=nums[i];
            mx=Math.max(mx,ps[i]);
        }
        return mx;
    }
}
