class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        int countDistinct = 0;
        for (int i = 0; i < n; i++) {
            String ch = arr[i];
            boolean Dis = true;
            for (int j = 0; j < n; j++) {
                if(i==j) continue;
                if (ch.equals(arr[j]) ) {
                    Dis = false;
                    break;
                }

            }
            if (Dis) {
                countDistinct++;
            }
            if(countDistinct==k){
                return ch;
            }

        }
        return "";
    }
}