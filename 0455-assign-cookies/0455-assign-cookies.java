class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int glen = g.length;
        int slen = s.length;
        int count =0;
        for(int i =0; i<glen; i++){
            int greed = g[i];
            for(int j =0; j<slen; j++){
                if(s[j]>=greed){
                    count++;
                    s[j]=0;
                    break;
                }
            }
        }
        return count;
    }
}