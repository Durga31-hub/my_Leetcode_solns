class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int n=nums.length;
        int lo=0;
        List<Integer> ev=new ArrayList<>();
        List<Integer> od=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0)ev.add(nums[i]);
            else od.add(nums[i]);
        }
        int i=0;
        for(int e:ev){
            nums[i]=e;
            i++;
        }
        for(int o:od){
            nums[i]=o;
            i++;
        }
        return nums;
    }
}