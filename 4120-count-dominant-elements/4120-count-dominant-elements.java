class Solution {
    public int countDominantElements(int[] nums) {
        int n=nums.length;
        if(n==1)return 1;
        int fa=nums[1],c=0;
        if(nums[0]>=fa)c++;
        fa=nums[n-2];
        if(nums[n-1]>=fa)c++;
        for(int i=1;i<n-1;i++){
            float a=((float)nums[i-1]+(float)nums[i+1])/2;
            if(nums[i]>=(int)(Math.ceil(a)))c++;
        }
        return c;
    }
}