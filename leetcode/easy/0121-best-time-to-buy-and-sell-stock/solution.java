class Solution {
    // Time O(n), Space O(1)
    public int maxProfit(int[] prices) {
        int low = Integer.MAX_VALUE;
        int best = 0;
        for (int price : prices) {
            low = Math.min(low, price);
            best = Math.max(best, price - low);
        }
        return best;
    }
}