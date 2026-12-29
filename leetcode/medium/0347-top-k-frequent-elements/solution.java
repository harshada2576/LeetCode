class Solution {
    // Sorting approach. Time O(n log n), Space O(n)
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int n : nums)
            count.merge(n, 1, Integer::sum);

        List<Integer> values = new ArrayList<>(count.keySet());
        values.sort((a, b) -> count.get(b) - count.get(a));

        int[] result = new int[k];
        for (int i = 0; i < k; i++)
            result[i] = values.get(i);
        return result;
    }
}