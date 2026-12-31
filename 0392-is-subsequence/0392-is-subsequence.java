class Solution {
    public boolean isSubsequence(String s, String t) {
        int n = s.length(); //small
        int m = t.length(); //large
        boolean found;
        int start =0;
        for(int i =0; i<n; i++){
            found = false;
            char ch = s.charAt(i);
            for(int j =start; j<m; j++){
                if(ch == t.charAt(j)){
                    start = ++j; 
                    found = true;
                    break;
                }
            }
            if(!found){
                return false;
            }
        }
        return true;

    }
}