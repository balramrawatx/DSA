class Solution {
    public int gcd(int x, int y){
        if(y == 0){
            return Math.abs(x);
        }
        return gcd(y, x%y);
    }
    public int findGCD(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int a = nums[0], b = nums[n - 1];
        return gcd(b, a);

        
        
    }
}