class Solution {
    public int fact(int k){
        int f=1;
        for(int i=1;i<=k;i++)f*=i;
        return f;
    }
    public String getPermutation(int n, int k) {
        List<Integer> x=new ArrayList<>();
        for(int i=1;i<=n;i++)x.add(i);
        StringBuilder sb=new StringBuilder();
        k=k-1;
        while(x.size()>=1){
            int bl=fact(n-1);
            int ind=k/bl;
            sb.append(x.get(ind));
            x.remove(ind);
            k=k%bl;
            n--;
        }
        return sb.toString();
    }
}