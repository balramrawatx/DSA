class Solution {
    public int minElement(int[] nums) {
        int element = Integer.MAX_VALUE;

        for(int i =0; i<nums.length; i++){
            int sumofdigit =0;
            while(nums[i]>0){
                int rem = nums[i]%10;
                sumofdigit+=rem;
                nums[i]/=10;
            }
          element = Math.min(element, sumofdigit);
        }
        return element;
    }
}