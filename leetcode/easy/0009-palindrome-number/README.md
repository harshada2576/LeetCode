# Palindrome Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer `x`, return `true` if `x` is a  **palindrome**, and `false` otherwise.

 

Original
Java
 **Example 1:** 

```
Input: x = 121
Output: true
Explanation: 121 reads as 121 from left to right and from right to left.

```

 **Example 2:** 

```
Input: x = -121
Output: false
Explanation: From left to right, it reads -121. From right to left, it becomes 121-. Therefore it is not a palindrome.

```

 **Example 3:** 

```
Input: x = 10
Output: false
Explanation: Reads 01 from right to left. Therefore it is not a palindrome.

```

 

 **Constraints:** 

- -231 <= x <= 231 - 1

 

 **Follow up:**  Could you solve it without converting the integer to a string?

## Solution

**Language:** Java  
**Runtime:** 13 ms (beats 92.69%)  
**Memory:** 45.7 MB (beats 15.23%)  
**Submitted:** 2026-12-10T14:00:41.299Z  

```java
class Solution {
    public boolean isPalindrome(int x) {
       int reversed = 0;
       int n = x;
       while(n > 0){
        int digit = n % 10;
        reversed = reversed * 10 + digit;
        n = n / 10;
       } 
       return reversed == x;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/palindrome-number/)