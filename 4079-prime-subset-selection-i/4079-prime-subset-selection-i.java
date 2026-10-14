class Solution {
    public List<Integer> maxPrimes(int n, int s) {
      boolean pr[]=new boolean[n+1];
      Arrays.fill(pr,true);
      for(int i=0;i<=n;i++){
        if(i<=1)pr[i]=false;
        if(pr[i]){
            for(int k=2*i;k<=n;k+=i){
                pr[k]=false;
            }
        }
      }
      List<Integer> li=new ArrayList<>();
      for(int i=2;i<=n;i++){
        if(pr[i])li.add(i);
      }
      int sum=0,i=0;
      List<Integer> m=new ArrayList<>();
      while(i<li.size() && sum+li.get(i)<=s){
        sum+=li.get(i);
        m.add(li.get(i));
        i++;
      }  
      return m;
    }
}
