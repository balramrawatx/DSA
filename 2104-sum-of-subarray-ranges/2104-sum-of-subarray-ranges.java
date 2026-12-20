class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum =0;
        for(int i =0; i<n; i++){
            int la = nums[i];
            int sm = nums[i];
            for(int j =i+1; j<n; j++){
                if(nums[j]>la){
                    la = nums[j];
                }
                if(nums[j]<sm){
                    sm = nums[j];
                }
                sum+=(la-sm);
            }
            
        }
        return sum;
    }
}