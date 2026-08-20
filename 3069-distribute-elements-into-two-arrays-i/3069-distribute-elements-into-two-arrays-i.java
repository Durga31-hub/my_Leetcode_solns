class Solution {
    public int[] resultArray(int[] nums) {
        int n=nums.length;
        List<Integer> x=new ArrayList<>();
        List<Integer> y=new ArrayList<>();
        x.add(nums[0]);
        y.add(nums[1]);
        for(int i=2;i<n;i++){
            if(x.get(x.size()-1)>y.get(y.size()-1))x.add(nums[i]);
            else y.add(nums[i]);
        }
        int i=0;
        for(int e:x){
            nums[i]=e;
            i++;
        }
        for(int e:y){
            nums[i]=e;
            i++;
        }
        return nums;
    }
}