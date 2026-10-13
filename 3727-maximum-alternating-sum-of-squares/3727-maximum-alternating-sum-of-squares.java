class Solution {
    public long maxAlternatingSum(int[] nums) {
        long s=0;
        List<Integer> lo=new ArrayList<>();
        List<Integer> sm=new ArrayList<>();
        int n=nums.length,h=n/2,a=0,b=0;
        for(int i=0;i<n;i++){
            nums[i]=nums[i]*nums[i];
        }
        Arrays.sort(nums);
        for(int i=0;i<h;i++)sm.add(nums[i]);
        for(int i=h;i<n;i++)lo.add(nums[i]);
        System.out.println(sm+" "+lo);
        for(int i=0;i<n;i++){
            long e=0;
            if(i%2==0){
                e=lo.get(a);
                s+=e;
                a++;
            }
            else{ 
               e=sm.get(b);
               s-=e;
               b++;
            }
        }
        return s;
    }
}