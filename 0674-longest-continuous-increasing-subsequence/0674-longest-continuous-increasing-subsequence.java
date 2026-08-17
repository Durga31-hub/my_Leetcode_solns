class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int mx=1,n=nums.length;
        int c=1;
        for(int i=1;i<n;i++){
            if(nums[i]>nums[i-1]){
                c++;
                mx=Math.max(mx,c);
            }
            else{
                c=1;
            }
        }
        return mx;
    }
}
