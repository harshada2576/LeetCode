# Java Anagrams

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Two strings, $a$ and $b$, are called anagrams if they contain all the same characters in the same frequencies.  For this challenge, the test is not case-sensitive. For example, the anagrams of `CAT` are `CAT`, `ACT`, `tac`, `TCA`, `aTC`, and `CtA`.

**Function Description**    

Complete the *isAnagram* function in the editor.   

*isAnagram* has the following parameters:  

- *string a:* the first string   
- *string b:* the second string   

**Returns**   

- *boolean:* If $a$ and $b$ are case-insensitive anagrams, return true.  Otherwise, return false.   

**Input Format**

The first line contains a string $a$.		
The second line contains a string $b$.

**Constraints**

- $1 \le length(a), length(b) \le 50$
- Strings $a$ and $b$ consist of English alphabetic characters.
- The comparison should NOT be case sensitive. 

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-24T16:01:43.868Z  

```java


    static boolean isAnagram(String a, String b) {
        if(a.length() != b.length())
            return false;
            a = a.toLowerCase();
    b = b.toLowerCase();

    // Convert to char arrays
    char[] arrA = a.toCharArray();
    char[] arrB = b.toCharArray();

    // Sort both arrays
    java.util.Arrays.sort(arrA);
    java.util.Arrays.sort(arrB);

    // Compare sorted arrays
    return java.util.Arrays.equals(arrA, arrB);

            

    }


```

---

[View on HackerRank](https://www.hackerrank.com/challenges/java-anagrams/problem)