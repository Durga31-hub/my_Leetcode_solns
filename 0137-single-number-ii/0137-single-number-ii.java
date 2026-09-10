class Solution {
    public int singleNumber(int[] nums) {
        Arrays.sort(nums);
        int ele=-1;
        int c=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]){
                c++;
            }
            else{
                if(c==1){
                   ele=nums[i-1];
                }
                c=1;
            }
        }
        if(ele==-1)return nums[nums.length-1];
        return ele;
    }
}