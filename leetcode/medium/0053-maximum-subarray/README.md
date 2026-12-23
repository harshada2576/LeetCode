# Maximum Subarray

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums`, find the subarray with the largest sum, and return *its sum*.

 

Original
Java
 **Example 1:** 

```
Input:
int[] nums = new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4};
Output: 6
Explanation: The subarray [4,-1,2,1] has the largest sum 6.

```

 **Example 2:** 

```
Input:
int[] nums = new int[]{1};
Output: 1
Explanation: The subarray [1] has the largest sum 1.

```

 **Example 3:** 

```
Input:
int[] nums = new int[]{5, 4, -1, 7, 8};
Output: 23
Explanation: The subarray [5,4,-1,7,8] has the largest sum 23.

```

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-104 <= nums[i] <= 104`

 

 **Follow up:** If you have figured out the `O(n)` solution, try coding another solution using the **divide and conquer** approach, which is more subtle.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 76.7 MB (beats 43.66%)  
**Submitted:** 2026-12-23T04:41:44.392Z  

```java
class Solution {
    // Kadane's algorithm. Time O(n), Space O(1)
    public int maxSubArray(int[] nums) {
        int current = nums[0];
        int best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);
        }
        return best;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-subarray/)