class Solution {
    public int minDeletion(String s, int k) {
       int[] freq=new int[26];
        int del=0;
        char[] si=s.toCharArray();
        for(int i=0;i<si.length;i++){
            freq[si[i]-'a']++;
        }
        Arrays.sort(freq);
        for(int j=0;j<26-k;j++){
             del=del+freq[j];
        }

        return del;
    }
}