class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> list = new ArrayList<>();

        int n= words.length;
        for(int i =0; i<n; i++){
            int len = words[i].length();
            String word = words[i];
            for(int j =0; j<len; j++){
                if(word.charAt(j)==(char)x){
                    list.add(i);
                    break;
                }
            }
        }
        return list;
    }
}