class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int i = 0, j = 0, maxLen = 0;

        while (j < nums.length) {
            if (nums[j] == 1) {
                while (j < nums.length && nums[j] == 1) {
                    j++;
                }
                maxLen = Math.max(maxLen, j - i);
            } else {
                j++;
                i = j; 
            }
        }
        return maxLen;
    }
}
