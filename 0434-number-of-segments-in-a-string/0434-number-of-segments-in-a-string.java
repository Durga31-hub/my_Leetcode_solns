class Solution {
    public int countSegments(String s) {
        String[] str=s.split(" ");
        int c=0;
        for(String i:str){
            i=i.trim();
            if(i.equals(""))continue;
            if(!i.equals(""))c++;
            System.out.println(i);
        }
        return c;
    }
}