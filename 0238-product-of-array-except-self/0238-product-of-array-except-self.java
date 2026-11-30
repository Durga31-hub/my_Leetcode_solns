class Solution {
    public int[] productExceptSelf(int[] nums) {
        int m=1;
        int n=nums.length;
        int p[]=new int[n];
        int s[]=new int[n];
        p[0]=1;
        s[n-1]=1;
        int rp=1;
        int sf=1;
        for(int i=1;i<n;i++){
            p[i]=rp*nums[i-1];
            rp=p[i];
        }
        for(int i=n-2;i>=0;i--){
           s[i]=sf*nums[i+1];
           sf=s[i];
        }
        int ans[]=new int[n];
        for(int i=0;i<n;i++){
            ans[i]=p[i]*s[i];
        }
        return ans;
    }
}