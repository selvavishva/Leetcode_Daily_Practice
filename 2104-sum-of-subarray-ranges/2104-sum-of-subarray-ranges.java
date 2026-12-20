class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        for(int i=0;i<nums.length;i++){
            int low=nums[i];
            int high=nums[i];
            for(int j=i+1;j<nums.length;j++){
               low=Math.min(low,nums[j]);
               high=Math.max(high,nums[j]);
                sum+=(long)high-low;
            }
        }
        return sum;
    }
}