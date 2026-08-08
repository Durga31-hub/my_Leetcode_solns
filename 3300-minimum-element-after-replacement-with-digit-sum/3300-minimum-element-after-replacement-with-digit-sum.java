class Solution {
    public int minElement(int[] nums) {
        int n=nums.length,min=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            int x=nums[i],s=0;
            while(x!=0){
                int r=x%10;
                s+=r;
                x=x/10;
            }
            min=Math.min(s,min);
        }
        return min;
    }
}