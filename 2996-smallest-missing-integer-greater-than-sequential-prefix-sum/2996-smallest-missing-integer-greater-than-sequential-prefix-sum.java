class Solution {
    public int missingInteger(int[] nums) {
        int s=nums[0],i=0;
        int n=nums.length;
        List<Integer> x=new ArrayList<>();
        x.add(nums[0]);
        for(i=1;i<n;i++){
            if(nums[i]==nums[i-1]+1){
                s+=nums[i];
            }
            else{
                break;
            }
        }
        for(int j=i;j<n;j++)x.add(nums[j]);
        int tar=s;
        while(x.contains(tar)){
            tar++;
        }
        return tar;
    }
}
