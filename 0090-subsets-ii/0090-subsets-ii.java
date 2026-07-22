class Solution {
    static void gen(int ind,int a[],List<Integer> t,Set<List<Integer>> s){
        if(ind==a.length){
            s.add(new ArrayList<>(t));
            return;
        }
        t.add(a[ind]);
        gen(ind+1,a,t,s);
        t.remove(t.size()-1);
        gen(ind+1,a,t,s);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> x=new HashSet<>();
        List<Integer> y=new ArrayList<>();
        gen(0,nums,y,x);
        List<List<Integer>> d=new ArrayList<>(x);
        return d;
    }
}