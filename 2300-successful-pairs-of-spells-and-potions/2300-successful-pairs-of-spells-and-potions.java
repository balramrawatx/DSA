class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int n = spells.length;
        int m = potions.length;
        
        int[] ans = new int[n];
        Arrays.sort(potions);

        for(int i =0; i<n; i++){
            int a = spells[i];
            int low =0; 
            int high = m-1;
            int countMax =0;
            
            while(low<=high){
                int mid = low + (high-low)/2;
                int count = 0;
                if(((long)a*potions[mid])>=success){
                    high = mid-1;
                    count = m-mid;
                }else{
                    low = mid+1;
                }
                countMax = Math.max(count, countMax);
            }
            ans[i] = countMax;
        }
        return ans;
    }
}