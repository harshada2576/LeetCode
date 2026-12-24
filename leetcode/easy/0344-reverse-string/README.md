# Reverse String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Write a function that reverses a string. The input string is given as an array of characters `s`.

You must do this by modifying the input array in-place with `O(1)` extra memory.

 

Original
Java
 **Example 1:** 

```
Input:
char[] s = new char[]{'h', 'e', 'l', 'l', 'o'};
Output: ["o","l","l","e","h"]

```

 **Example 2:** 

```
Input:
char[] s = new char[]{'H', 'a', 'n', 'n', 'a', 'h'};
Output: ["h","a","n","n","a","H"]

```

 

 **Constraints:** 

- `1 <= s.length <= 105`
- `s[i]` is a printable ascii character.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 11.30%)  
**Memory:** 47.7 MB (beats 51.63%)  
**Submitted:** 2026-12-24T16:13:48.011Z  

```java
class Solution {
    public void reverseString(char[] s) {
        StringBuilder str= new StringBuilder();
            for(int i=0; i < s.length ; i++) {
                str.append(s[i]);
            }
        str.reverse();
        for(int i=0; i< s.length; i++)
            {
                s[i]=str.charAt(i);
            }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/reverse-string/)