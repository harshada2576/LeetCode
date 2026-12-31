# Arranging Coins

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You have `n` coins and you want to build a staircase with these coins. The staircase consists of `k` rows where the `ith` row has exactly `i` coins. The last row of the staircase **may be** incomplete.

Given the integer `n`, return *the number of **complete rows** of the staircase you will build*.

 

Original
Java
 **Example 1:** 

```
Input: n = 5
Output: 2
Explanation: Because the 3rd row is incomplete, we return 2.

```

 **Example 2:** 

```
Input: n = 8
Output: 3
Explanation: Because the 4th row is incomplete, we return 3.

```

 

 **Constraints:** 

- `1 <= n <= 231 - 1`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 99.60%)  
**Memory:** 42.6 MB (beats 5.07%)  
**Submitted:** 2026-12-31T17:29:18.242Z  

```java
class Solution {
    public int arrangeCoins(int n) {
       long left = 1;
        long right = n;   // max possible rows

        while (left <= right) {
            long mid = left + (right - left) / 2;

            long coinsNeeded = mid * (mid + 1) / 2;

            if (coinsNeeded == n) {
                return (int) mid;
            } else if (coinsNeeded < n) {
                left = mid + 1;   // we can try more rows
            } else {
                right = mid - 1;  // too many coins, reduce rows
            }
        }

        return (int) right;  // right is the largest k where sum(k) ≤ n
   }
}
```

---

[View on LeetCode](https://leetcode.com/problems/arranging-coins/)