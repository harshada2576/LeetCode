# Kth Missing Positive Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array `arr` of positive integers sorted in a **strictly increasing order**, and an integer `k`.

Return *the* `kth` ***positive** integer that is **missing** from this array.*

 

Original
Java
 **Example 1:** 

```
Input: arr = [2,3,4,7,11], k = 5
Output: 9
Explanation: The missing positive integers are [1,5,6,8,9,10,12,13,...]. The 5th missing positive integer is 9.

```

 **Example 2:** 

```
Input: arr = [1,2,3,4], k = 2
Output: 6
Explanation: The missing positive integers are [5,6,7,...]. The 2nd missing positive integer is 6.

```

 

 **Constraints:** 

- `1 <= arr.length <= 1000`
- `1 <= arr[i] <= 1000`
- `1 <= k <= 1000`
- `arr[i] < arr[j]` for `1 <= i < j <= arr.length`

 

 **Follow up:** 

Could you solve this problem in less than O(n) complexity?

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 14.90%)  
**Memory:** 45.2 MB (beats 7.72%)  
**Submitted:** 2026-12-31T17:55:02.625Z  

```java
class Solution {
    public int findKthPositive(int[] arr, int k) {

        ArrayList<Integer> missing = new ArrayList<>();
        int start = 1;   // must begin from 1, not arr[0]

        int i = 0;
        while (missing.size() < k) {

            if (i < arr.length && arr[i] == start) {
                // number exists in array → move to next array element
                i++;
            } else {
                // number is missing → add it
                missing.add(start);
            }

            start++;
        }

        return missing.get(k - 1);  // list is 0‑indexed
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/kth-missing-positive-number/)