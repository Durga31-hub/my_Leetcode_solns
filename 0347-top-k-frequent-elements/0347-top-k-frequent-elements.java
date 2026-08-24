class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i:nums)mp.put(i,mp.getOrDefault(i,0)+1);
        List<int[]> x=new ArrayList<>();
        for(Integer i:mp.keySet()){
            int[] a=new int[2];
            a[0]=i;
            a[1]=mp.get(i);
            x.add(a);
        }
        Collections.sort(x,(a,b)->(b[1]-a[1]));
        int[] arr=new int[k];
        for(int i=0;i<k;i++){
            arr[i]=x.get(i)[0];
        }
        return arr;
    }
}
