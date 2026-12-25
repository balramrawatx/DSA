class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int count =0;

        int jn = jewels.length();
        int sn = stones.length();

        for(int i =0; i<jn; i++){
            char ch = jewels.charAt(i);
            for(int j =0; j<sn; j++){
                if(ch==stones.charAt(j)){
                    count++;
                }
            }
        }
        return count;
    }
}