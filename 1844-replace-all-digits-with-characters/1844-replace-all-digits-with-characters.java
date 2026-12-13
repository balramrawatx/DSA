class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int m = s.length();
        int n = m % 2 == 0 ? m : (m - 1);
        for (int i = 0; i < n; i += 2) {
            char tempc = s.charAt(i);
            int tempi = s.charAt(i + 1) - '0';

            sb.append(tempc);
            sb.append((char) (tempc + tempi));
        }
        if (m % 2 != 0) {
            sb.append(s.charAt(m-1));
        }
        return sb.toString();
    }
}