class Solution {
    public boolean isPrefixString(String s, String[] words) {
         String str="";
            for(int j=0;j<words.length;j++){
             str=str+words[j];
                if(str.equals(s)){
                    return true;
                }
                if(str.length()>s.length()){
                    return false;
                }
            }
        return false;
    }
}