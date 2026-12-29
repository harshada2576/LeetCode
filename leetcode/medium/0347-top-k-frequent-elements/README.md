# Top K Frequent Elements

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums` and an integer `k`, return *the* `k` *most frequent elements*. You may return the answer in **any order**.

 

Original
Java
 **Example 1:** 

 **Input:** 
int[] nums = new int[]{1, 1, 1, 2, 2, 3};
int k = 2;

 **Output:** [1,2]

 **Example 2:** 

 **Input:** 
int[] nums = new int[]{1};
int k = 1;

 **Output:** [1]

 **Example 3:** 

 **Input:** 
int[] nums = new int[]{1, 2, 1, 2, 1, 2, 3, 1, 3, 2};
int k = 2;

 **Output:** [1,2]

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-104 <= nums[i] <= 104`
- `k` is in the range `[1, the number of unique elements in the array]`.
- It is **guaranteed** that the answer is **unique**.

 

 **Follow up:** Your algorithm's time complexity must be better than `O(n log n)`, where n is the array's size.

## Solution

**Language:** Java  
**Runtime:** 11 ms (beats 96.93%)  
**Memory:** 50.7 MB (beats 5.48%)  
**Submitted:** 2026-12-29T05:12:26.746Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/top-k-frequent-elements/)