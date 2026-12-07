class Solution {
    public int majorityElement(int[] nums) {
        // int n = nums.length;
        Arrays.sort(nums);

        // int count = 0;
        // int maxCount = 0;
        // int element = nums[0];

        return nums[(nums.length)/2];
        // for(int i = 0; i<n-1; i++){
        //     if(nums[i]!=nums[i+1]){
        //         if(count>=maxCount){
        //             element = nums[i];
        //         }
        //         maxCount = Math.max(maxCount,count);
        //         count = 0;
        //     }
        //     else count++;
        // }
        // return element;

    }
}