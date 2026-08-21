class Solution {
    public void merge(List<int[]> li,List<Integer> me){
        int st=li.get(0)[0];
        int en=li.get(0)[1];
        for(int i=1;i<li.size();i++){
            if(li.get(i)[0]<=en){
                en=Math.max(en,li.get(i)[1]);
            }
            else{
                me.add(st);
                me.add(en);
                st=li.get(i)[0];
                en=li.get(i)[1];
            }
        }
        me.add(st);
        me.add(en);
        System.out.println(me);
    }
    public int findPoisonedDuration(int[] ti, int du) {
        List<int[]> li=new ArrayList<>();
        for(int i:ti){
            int[] x=new int[2];
            x[0]=i;
            x[1]=i+du-1;
            li.add(x);
        }
        List<Integer> me=new ArrayList<>();
        merge(li,me);
        int sec=0;
        for(int i=0;i<me.size()-1;i=i+2){
            sec+=(me.get(i+1)-me.get(i))+1;
        }
        return sec;
    }
}