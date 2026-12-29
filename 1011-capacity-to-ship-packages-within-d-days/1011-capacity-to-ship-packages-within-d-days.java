class Solution {
    public static int capacity(int[] w, int mincap) {
        int n = w.length;
        int days = 1;
        int load = 0;
        for (int i = 0; i < n; i++) {
            if (w[i] + load > mincap) {
                days++;
                load = w[i];
            } else {
                load += w[i];
            }
        }
        return days;

    }

    public int shipWithinDays(int[] weights, int days) {
        int n = weights.length;
        int minCap = 0;
        int maxCap = 0;
        for (int i = 0; i < n; i++) {
            minCap = Math.max(minCap, weights[i]);
            maxCap += weights[i];
        }
        int low = minCap;
        int high = maxCap;

        while(low<=high){
            int mid = low + (high-low)/2;
            int reqDays = capacity(weights, mid);
            if(reqDays<=days){
                high = mid-1;
            }else {
                low =mid+1;
            }
        }

        return low;

    }
}