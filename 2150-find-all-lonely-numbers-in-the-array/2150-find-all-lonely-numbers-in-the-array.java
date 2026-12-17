class Solution {
    public List<Integer> findLonely(int[] nums) {
        List<Integer> x=new ArrayList<>();
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i:nums)mp.put(i,mp.getOrDefault(i,0)+1);
        for(int i:nums){
            boolean pre=true;
            if(mp.containsKey(i-1) || mp.containsKey(i+1)||mp.get(i)>1)pre=false;
            if(pre)x.add(i);
        }
        return x;
    }
}