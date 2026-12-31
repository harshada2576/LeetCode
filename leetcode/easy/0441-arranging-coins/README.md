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
**Runtime:** 10 ms (beats 7.94%)  
**Memory:** 42.1 MB (beats 63.74%)  
**Submitted:** 2026-12-31T17:26:46.421Z  

```java
class Solution {
    public int arrangeCoins(int n) {
        int num = n;
       int rows = 0;
       int sum = 0;
       int i = 1;
       while(sum <= num && n >= i){
        sum = sum + i;
        n = n - i;
        rows = rows + 1;
        i = i + 1;
       } 
       return rows ;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/arranging-coins/)