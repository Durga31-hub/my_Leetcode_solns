class Solution {
   /* public boolean comp(int rot[]){
        int c=0;
          for(int i=1;i<rot.length;i++){
            if(rot[i]<rot[i-1])c++;
          }
          if(c==0)return true;
          return false;
    }*/
    public boolean check(int[] nums) {
        int n=nums.length;
       /* int rot[]=new int[n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                rot[j]=nums[(j+i)%n];
            }
            if(comp(rot))return true;
        }
        return false;*/
        int c=0;
        for(int i=0;i<n;i++){
            if(nums[i]>nums[(i+1)%n])c++;
        }
        if(c>1)return false;
        return true;
    }
}