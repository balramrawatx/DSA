class Solution {
    public int minPartitions(String n) {
        int maxDigit = 0;
        int len = n.length();
        for(int i =0; i<len; i++){
            int c = (int)(n.charAt(i) - '0');
            if(c>maxDigit){
                maxDigit = c;
            }
        }
        return maxDigit;
    }
}