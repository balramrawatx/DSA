class Solution {
    public int secondHighest(String s) {
        int secL = -1;
        int Largest = -1;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            
            if (ch >= '0' && ch <='9') {
                int num = ch - '0';
                if(num>Largest){
                    secL=Largest;
                    Largest = num;
                }  
                else if(num<Largest && secL<num){
                    secL = num;
                }         
            }
        }
        return secL;
    }
}