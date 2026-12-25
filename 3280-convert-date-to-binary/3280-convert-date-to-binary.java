class Solution {
    public String convertDateToBinary(String date) {
        int n = date.length();

        StringBuilder sb1 = new StringBuilder();
        for(int i =0; i<4; i++){
            sb1.append(date.charAt(i));
        }
        String s1 = sb1.toString();
        int num1 = Integer.parseInt(s1);
        String binary1 = Integer.toBinaryString(num1);

        StringBuilder sb2 = new StringBuilder();
        for(int i =5; i<7; i++){
            sb2.append(date.charAt(i));
        }
        String s2 = sb2.toString();
        int num2 = Integer.parseInt(s2);
        String binary2 = Integer.toBinaryString(num2);

        StringBuilder sb3 = new StringBuilder();
        for(int i =8; i<n; i++){
            sb3.append(date.charAt(i));
        }
        String s3 = sb3.toString();
        int num3 = Integer.parseInt(s3);
        String binary3 = Integer.toBinaryString(num3);
        

        StringBuilder sb = new StringBuilder();
        sb.append(binary1);
        sb.append("-");
        sb.append(binary2);
        sb.append("-");
        sb.append(binary3);

        return sb.toString();
    }
}