class Solution {
    public int firstMissingPositive(int[] nums) {
        int max=nums[0];
        HashSet<Integer> x=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
            x.add(nums[i]);
        }
        for(int i=1;i<=max;i++){
            if(!x.contains(i))return i;
        }
        if(max<=0)return 1;
        else return max+1;
    }
}
