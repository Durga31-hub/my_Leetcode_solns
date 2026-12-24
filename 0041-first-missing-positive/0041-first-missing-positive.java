class Solution {
    public int firstMissingPositive(int[] nums) {
        int n=nums.length,i=0;;
        while(i<n){
            int co=nums[i]-1;
            if(nums[i]<=0||nums[i]>n){
                i++;
                continue;
            }
            if(nums[co]==nums[i]){
                i++;
            }
            else{
                int t=nums[i];
                nums[i]=nums[co];
                nums[co]=t;
            }  
        }
        for(int j=0;j<n;j++){
             if(nums[j]!=j+1){
                return j+1;
             }
            }
        return n+1;
    }
}
