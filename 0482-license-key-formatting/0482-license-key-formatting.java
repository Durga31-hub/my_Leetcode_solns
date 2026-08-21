class Solution {
    public void func(int i,int n,int k,StringBuilder li,StringBuilder sb){
        for(int st=i;i<n;i=i+k){
            int en=Math.min(n,i+k);
            sb.append(li.substring(i,en));
            if(i!=n-k)sb.append('-');
        }
    }
    public String licenseKeyFormatting(String s, int k) {
        char arr[]=s.toCharArray();
        StringBuilder li=new StringBuilder();
        for(char i:arr){
            if(i!='-'){
            char d=Character.toUpperCase(i);
            li.append(d);
            }
        }
        int len=li.length();
        StringBuilder sb=new StringBuilder();
        if(len%k!=0){
            int rem=len%k;
            sb.append(li.substring(0,rem));
            if(li.length()>rem)sb.append('-');
            func(rem,len,k,li,sb);
        }
        else func(0,len,k,li,sb);
        return sb.toString();
    }
}