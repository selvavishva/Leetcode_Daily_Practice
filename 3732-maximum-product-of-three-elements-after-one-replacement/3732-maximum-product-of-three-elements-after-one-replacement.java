class Solution {
    public long maxProduct(int[] nums) {
       long a=0;
       long b=0;
        for(int temp:nums){
            temp=Math.abs(temp);
            if(temp>a){
            b=a;
            a=temp;
            }else if(temp>b){
                b=temp;
            }
        }
        int c=100000;
        return a*b*c;
    }
}