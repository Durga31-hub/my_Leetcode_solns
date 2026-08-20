class Solution {
    public boolean pal(String s){
            int i=0,n=s.length()-1;
            while(i<n){
                if(s.charAt(i)!=s.charAt(n))return false;
                i++;
                n--;
            }
            return true;
        }
    public void func(int i,int n,String s,List<List<String>> x,List<String> y){
        if(i==n){
            x.add(new ArrayList<>(y));
            return;
        }
        for(int j=i;j<n;j++){
            String tar=s.substring(i,j+1);
            if(pal(tar)){
                y.add(tar);
                func(j+1,n,s,x,y);
                y.remove(y.size()-1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> x=new ArrayList<>();
        List<String> y=new ArrayList<>();
        int n=s.length();
        func(0,n,s,x,y);
        return x;
    }     
}