class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> x=new ArrayList<>();
        Arrays.sort(nums);
        int s=nums[0],e=nums[nums.length-1];
        int i=0;
        while(s<=e && i<nums.length){
            if(s!=nums[i]){
                x.add(s);
            }
            else {
                i++;
            }
             s++;
        }
        return x;
    }
}