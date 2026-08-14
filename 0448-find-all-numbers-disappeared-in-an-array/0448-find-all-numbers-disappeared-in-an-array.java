class Solution {
    public List<Integer> findDisappearedNumbers(int[] arr) {
        Arrays.sort(arr);
        HashMap<Integer,Integer> mp=new HashMap<>();
        List<Integer> x=new ArrayList<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
           mp.put(arr[i],mp.getOrDefault(arr[i],0)+1);
        }
        for(int i=1;i<=n;i++){
            if(!mp.containsKey(i))x.add(i);
        }
        return x;
    }
}