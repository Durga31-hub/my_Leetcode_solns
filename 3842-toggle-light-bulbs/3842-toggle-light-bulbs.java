class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeMap<Integer,Integer> mp=new TreeMap<>();
        for(Integer i:bulbs){
            if(mp.containsKey(i))mp.remove(i);
            else mp.put(i,1);
        }
        List<Integer> t=new ArrayList<>();
        for(Integer i:mp.keySet()){
            t.add(i);
        }
        return t;
    }
}