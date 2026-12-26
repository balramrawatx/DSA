class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> list = new ArrayList<>();

        int n = candies.length;
        int[] arr = Arrays.copyOf(candies, n);
        Arrays.sort(arr);
        int max = arr[n - 1];
        for (int i = 0; i < n; i++) {

            if (candies[i] + extraCandies >= max) {
                list.add(true);
            } else
                list.add(false);
        }
        return list;
    }
}