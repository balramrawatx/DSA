class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length;

        int low =1; 
        int high = n-2;
        int ans =-1;

        if(n==1) return nums[0];
        if(nums[0]!= nums[1]) return nums[0];
        if(nums[n-1]!=nums[n-2]) return nums[n-1];
        while(low<=high){
            int mid = low + (high-low)/2;
            if(nums[mid]!=nums[mid-1] && nums[mid]!=nums[mid+1]){
                return nums[mid];
            }
            // element is not on the left half (even,odd)
            if((mid%2==0 && nums[mid]==nums[mid+1]) || (mid%2!=0 && nums[mid] == nums[mid-1])) {
                low = mid+1;
            }
            // element is not on the right half
            else {
                high = mid-1;
            }
        }
        return ans;
    }
}