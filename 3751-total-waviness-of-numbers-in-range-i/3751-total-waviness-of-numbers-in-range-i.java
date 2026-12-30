class Solution {
    public int totalWaviness(int num1, int num2) {
        int waviness = 0;

        for (int i = num1; i <= num2; i++) {
            int x = i;
            if (x < 100)
                continue;
            int remP, remC, remN;
            remP = x % 10;
            x /= 10;
            remC = x % 10;
            x /= 10;

            while (x > 0) {
                remN = x % 10;

                if ((remP < remC && remC > remN) || (remP > remC && remC < remN)) {
                    waviness++;
                }

                remP = remC;
                remC = remN;
                x/=10;
            }

        }
        return waviness;
    }
}