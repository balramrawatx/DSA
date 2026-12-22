class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        Arrays.sort(nums);

        int[] misch = new int[2];

        int n = nums.length;
        for(int i =0; i<n-1; i++){
            if(nums[i]==nums[i+1]){
                misch[0] = nums[i];
                break;
            }
        }
        for(int i =n-1; i>1; i--){
            if(nums[i]==nums[i-1]){
                misch[1] = nums[i];
                break;
            }
        }
        return misch;
    }
}