class Solution {
    public int maxProfit(int[] prices) {
        if (prices.length <= 1) {
            return 0;
        }

        Set<Integer> integers = new HashSet<Integer>();

        for (int i = 0; i < prices.length; i++) {
            int element = prices[i];
            for (int j = i + 1; j < prices.length; j++) {
                integers.add(prices[j] - element);
            }
        }

        int x = integers.stream().max(Comparator.comparingInt(i -> i)).get();
        return ((x < 0) ? 0 : x);
    }
}
