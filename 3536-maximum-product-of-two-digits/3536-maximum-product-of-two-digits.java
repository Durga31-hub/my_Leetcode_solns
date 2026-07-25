class Solution {
    public int maxProduct(int n) {
        List<Integer> x=new ArrayList<>();
        while(n!=0){
            int r=n%10;
            x.add(r);
            n=n/10;
        }
        Collections.sort(x);
        int a=x.get(x.size()-1);
        int b=x.get(x.size()-2);
        return a*b;
    }
}