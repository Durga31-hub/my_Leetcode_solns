class Solution {
    public int findMirrorException(int[] nums) {
        int n=nums.length;
        int ans=-1;
        List<Integer> li=new ArrayList<>();
        for(int i:nums)li.add(i);
        for(int i=0;i<n;i++){
            int num=0,org=nums[i];
            while(org!=0){
                int rem=org%10;
                num=(num*10)+rem;
                org=org/10;
            }
            if(!li.contains(num))return nums[i];
        }
        return ans;
    }
}