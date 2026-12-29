class Solution {
    // Bucket sort. Time O(n) average, Space O(n)
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int n : nums)
            count.merge(n, 1, Integer::sum);

        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i <= nums.length; i++)
            buckets.add(new ArrayList<>());
        for (var e : count.entrySet())
            buckets.get(e.getValue()).add(e.getKey());

        int[] result = new int[k];
        int filled = 0;
        for (int f = nums.length; f > 0 && filled < k; f--) {
            for (int n : buckets.get(f)) {
                result[filled++] = n;
                if (filled == k)
                    break;
            }
        }
        return result;
    }
}