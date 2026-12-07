# Q3. Find All Numbers Disappeared in an Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array `nums` of `n` integers where `nums[i]` is in the range `[1, n]`, return  *an array of all the integers in the range*  `[1, n]`  *that do not appear in*  `nums`.

 

Original
Java
 **Example 1:** 

```
Input: nums = [4,3,2,7,8,2,3,1]
Output: [5,6]

```

 **Example 2:** 

```
Input: nums = [1,1]
Output: [2]

```

 

 **Constraints:** 

- n == nums.length
- 1 <= n <= 105
- 1 <= nums[i] <= n

 

 **Follow up:**  Could you do it without extra space and in `O(n)` runtime? You may assume the returned list does not count as extra space.

## Solution

**Language:** Java  
**Runtime:** 28 ms (beats 5.31%)  
**Memory:** 70.4 MB (beats 34.82%)  
**Submitted:** 2026-12-07T13:41:03.748Z  

```java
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

```

---

[View on LeetCode](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/)