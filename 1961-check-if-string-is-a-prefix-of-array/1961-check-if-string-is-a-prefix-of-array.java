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
//our first version 193 test case pass misunderstand of ques
// class Solution {
//     public boolean isPrefixString(String s, String[] words) {
//       boolean bol=true;
//       String str=Arrays.toString(words);
//         for(int i=0;i<s.length();i++){
//             char ch=s.charAt(i);
//             for(int j=0;j<str.length();j++){
//                 char ch1=str.charAt(j);
//                 if(ch==ch1){
//                     return true;
//                 }
//             }
//         }
//         return false;
//     }
// }