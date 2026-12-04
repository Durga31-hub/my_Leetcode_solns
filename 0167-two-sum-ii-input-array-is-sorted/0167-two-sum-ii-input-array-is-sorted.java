class Solution {
    public int[] twoSum(int[] nums, int t) {
        int n=nums.length;
        int ans[]=new int[2];
        int l=0,r=n-1;
        while(l<r){
            int sum=nums[l]+nums[r];
            if(sum==t){
                ans[0]=l+1;
                ans[1]=r+1;
                return ans;
            }
            else if(sum<t)l++;
            else r--;
        }
        return ans;
    }
}