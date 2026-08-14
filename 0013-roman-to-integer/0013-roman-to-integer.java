class Solution {
    public int romanToInt(String s) {
        HashMap<Character,Integer> mp=new HashMap<>();
        mp.put('I',1);
        mp.put('V',5);
        mp.put('X',10);
        mp.put('L',50);
        mp.put('C',100);
        mp.put('D',500);
        mp.put('M',1000);
        int n=s.length();
        int sum=0;
        if(s.length()==1)return mp.get(s.charAt(0));
        for(int i=0;i<n-1;i++){
            char c=s.charAt(i);
            char ne=s.charAt(i+1);
            if((c=='I' && (ne=='V'||ne=='X'))||(c=='X' && (ne=='L'||ne=='C'))||
            (c=='C' && (ne=='D'||ne=='M'))){
                i++;
                sum+=mp.get(ne)-mp.get(c);
                System.out.println(sum);
            }
            else{
                sum+=mp.get(c);
            }
        }
        char la=s.charAt(s.length()-1);
        char pr=s.charAt(s.length()-2);
        boolean used=false;
        if((la=='V' && pr=='I')||(la=='X' && pr=='I')||(la=='L' && pr=='X')||(la=='C' && pr=='X')||
        (la=='D' && pr=='C')||(la=='M' && pr=='C')){
            used=true;
        }
        if(!used)sum+=mp.get(la);
        return sum;
    }
}