class Solution {
    public int lengthOfLastWord(String s) {
        int n = s.length();

        int sum = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == ' ') {
                n--;
            } else break;
        }
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == ' ') {
                break;
            }
            sum++;
        }
        return sum;
    }
}