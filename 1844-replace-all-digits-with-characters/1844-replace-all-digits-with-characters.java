class Solution {
    public String replaceDigits(String s) {
        StringBuilder temp= new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='a'&&ch<='z'){
                temp.append(ch);
            }else{
                char prv=s.charAt(i-1);
                int num=ch-'0';
                temp.append((char)(prv+num));
            }
        }
        return temp.toString();
    }
}