<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1771 — Maximize Palindrome Length From Subsequences

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1771** | 🔴 Hard | String, Dynamic Programming | [`Solution1771_MaximizePalindromeLengthFromSubsequences.java`](./Solution1771_MaximizePalindromeLengthFromSubsequences.java) | [Open Problem](https://leetcode.com/problems/maximize-palindrome-length-from-subsequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings, `word1` and `word2`. You want to construct a string in the following manner:

  * Choose some **non-empty** subsequence `subsequence1` from `word1`.
  * Choose some **non-empty** subsequence `subsequence2` from `word2`.
  * Concatenate the subsequences: `subsequence1 + subsequence2`, to make the string.



Return _the**length** of the longest **palindrome** that can be constructed in the described manner. _If no palindromes can be constructed, return `0`.

A **subsequence** of a string `s` is a string that can be made by deleting some (possibly none) characters from `s` without changing the order of the remaining characters.

A **palindrome** is a string that reads the same forward as well as backward.

**Example 1:**
    
    
    **Input:** word1 = "cacb", word2 = "cbba"
    **Output:** 5
    **Explanation:** Choose "ab" from word1 and "cba" from word2 to make "abcba", which is a palindrome.

**Example 2:**
    
    
    **Input:** word1 = "ab", word2 = "ab"
    **Output:** 3
    **Explanation:** Choose "ab" from word1 and "a" from word2 to make "aba", which is a palindrome.

**Example 3:**
    
    
    **Input:** word1 = "aa", word2 = "bb"
    **Output:** 0
    **Explanation:** You cannot construct a palindrome from the described method, so return 0.

**Constraints:**

  * `1 <= word1.length, word2.length <= 1000`
  * `word1` and `word2` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1771_MaximizePalindromeLengthFromSubsequences.java`](./Solution1771_MaximizePalindromeLengthFromSubsequences.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

this is a problem that similar with problem `1035. Uncrossed Lines` , so the detail of the solution I have already explained in that problem, can refer to [this link](https://leetcode.com/problems/uncrossed-lines/discuss/2186539/Simple-Java-DP-Solution-with-Visualized-Explanation).

but this problem need to do some more preprocessing before DP, which is different with 1035.

before start DP, we should find the  `word1` first char\'s idx that have a same char in `word2`, and find the idx of `word2`\'s last char that has a same char in `word1`. then concact `word1.substring(idx1)` with `word2.substirng(0,idx2+1)`, then start DP.

_Explanation source: [original post](https://leetcode.com/problems/maximize-palindrome-length-from-subsequences/solutions/2193811/)_

```java
import java.util.*;

public class Solution1771_MaximizePalindromeLengthFromSubsequences {
    public int longestPalindrome(String word1, String word2) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1771_MaximizePalindromeLengthFromSubsequencesTest.java`](../../../../../../test/java/leetcode/dp/lc_1771_maximize_palindrome_length_from_subsequences/java/Solution1771_MaximizePalindromeLengthFromSubsequencesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
