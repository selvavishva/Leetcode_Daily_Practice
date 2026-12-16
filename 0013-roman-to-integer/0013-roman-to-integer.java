class Solution {
    public int romanToInt(String s) {
     int sum=0;
     for(int i=0;i<s.length();i++){
         int cur=0;
        int nex=0;
        char ch=s.charAt(i);
        switch(ch){
            case 'I' : cur=1;  break;
            case 'V' : cur=5; break;
            case 'X' : cur=10; break;
            case 'L' :cur=50; break;
            case 'C' : cur=100; break;
            case 'D' : cur=500;break;
            case 'M' : cur=1000; break;
        }
        if(i+1<s.length()){
         switch(s.charAt(i+1)){
            case 'I' : nex=1;  break;
            case 'V' : nex=5; break;
            case 'X' : nex=10; break;
            case 'L' : nex=50; break;
            case 'C' : nex=100; break;
            case 'D' : nex=500;break;
            case 'M' : nex=1000; break;
        }
        }
        if(cur<nex){
            sum=sum-cur;
        }else{
            sum=sum+cur;
        } 
     }  
     return sum;
    }
}