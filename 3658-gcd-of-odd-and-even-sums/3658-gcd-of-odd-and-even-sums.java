class Solution {
    public int gcdOfOddEvenSums(int n) {
        int sumofOdd =0;
        int sumofEven = 0;

        for(int i =1; i<=n; i++){
            sumofOdd+=(2*i-1);
        }
        for(int i =1; i<=n; i++){
            sumofEven+=(2*i);
        }

        //Euclidean Algo
        while(sumofOdd!=0){
            int temp = sumofOdd;
            sumofOdd = sumofEven%sumofOdd;
            sumofEven = temp;
        }
        return sumofEven;

    }
}