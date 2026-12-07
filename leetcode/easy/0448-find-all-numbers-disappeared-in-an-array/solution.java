class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        Arrays.sort(nums);
        int k = 1;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (nums[i] == k) {
                k++;
            } else if (nums[i] > k) {
                while (k < nums[i]) {
                    ans.add(k);
                    k++;
                }
                k++; // Advance past the current nums[i]
            }
            // If nums[i] < k, it's a duplicate; do nothing and let i advance
        }

        // Catch any missing numbers at the end of the range [1, n]
        while (k <= n) {
            ans.add(k);
            k++;
        }

        return ans;
    }
}
