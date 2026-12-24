# Valid Anagram

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

 

Original
Java
 **Example 1:** 

 **Input:** s = "anagram", t = "nagaram"

 **Output:** true

 **Example 2:** 

 **Input:** s = "rat", t = "car"

 **Output:** false

 

 **Constraints:** 

- `1 <= s.length, t.length <= 5 * 104`
- `s` and `t` consist of lowercase English letters.

 

 **Follow up:** What if the inputs contain Unicode characters? How would you adapt your solution to such a case?

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 90.60%)  
**Memory:** 46.2 MB (beats 15.84%)  
**Submitted:** 2026-12-24T16:18:15.343Z  

```java
class Solution {
    public boolean isAnagram(String a, String b) {
        if (a.length() != b.length())
            return false;
        char[] arrA = a.toCharArray();
        char[] arrB = b.toCharArray();
        java.util.Arrays.sort(arrA);
        java.util.Arrays.sort(arrB);
        return java.util.Arrays.equals(arrA, arrB);

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-anagram/)