class Solution {
    public int missingMultiple(int[] nums, int k) {
           List<Integer> li=new ArrayList<>();
           for(int i:nums)li.add(i);
           int i=1;
           while(li.contains(k*i)){
                i++;
           }
           return k*i;
    }
}