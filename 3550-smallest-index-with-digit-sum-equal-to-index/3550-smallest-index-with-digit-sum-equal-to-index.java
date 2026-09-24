class Solution {
    public int smallestIndex(int[] nums) {
        int n=nums.length;
        int sum[]=new int[n];
        for(int i=0;i<n;i++){
             int s=0,e=nums[i];
             while(e!=0){
                s+=e%10;
                e=e/10;
             }
             if(s==i)return i;
        }
        return -1;
    }
}