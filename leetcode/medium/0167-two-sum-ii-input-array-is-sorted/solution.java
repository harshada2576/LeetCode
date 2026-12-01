class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        
        while (left < right) {
            int currentSum = numbers[left] + numbers[right];
            
            if (currentSum == target) {
                // Return 1-based indices immediately
                return new int[]{left + 1, right + 1};
            } else if (currentSum < target) {
                // Sum is too small, move the left pointer right to increase it
                left++;
            } else {
                // Sum is too large, move the right pointer left to decrease it
                right--;
            }
        }
        
        // Return an empty array or default if no solution is found
        return new int[]{-1, -1}; 
    }
}
