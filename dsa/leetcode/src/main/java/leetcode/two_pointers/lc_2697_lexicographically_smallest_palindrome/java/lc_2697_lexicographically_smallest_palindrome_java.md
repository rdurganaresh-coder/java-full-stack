<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2697 — Lexicographically Smallest Palindrome

### *Sliding Window & Two Pointers · Two Pointers, String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2697** | 🟢 Easy | Two Pointers, String, Greedy | [`Solution2697_LexicographicallySmallestPalindrome.java`](./Solution2697_LexicographicallySmallestPalindrome.java) | [Open Problem](https://leetcode.com/problems/lexicographically-smallest-palindrome/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of **lowercase English letters** , and you are allowed to perform operations on it. In one operation, you can **replace** a character in `s` with another lowercase English letter.

Your task is to make `s` a **palindrome** with the **minimum** **number** **of operations** possible. If there are **multiple palindromes** that can be made using the **minimum** number of operations, make the **lexicographically smallest** one.

A string `a` is lexicographically smaller than a string `b` (of the same length) if in the first position where `a` and `b` differ, string `a` has a letter that appears earlier in the alphabet than the corresponding letter in `b`.

Return _the resulting palindrome string._

**Example 1:**
    
    
    **Input:** s = "egcfe"
    **Output:** "efcfe"
    **Explanation:** The minimum number of operations to make "egcfe" a palindrome is 1, and the lexicographically smallest palindrome string we can get by modifying one character is "efcfe", by changing 'g'.
    

**Example 2:**
    
    
    **Input:** s = "abcd"
    **Output:** "abba"
    **Explanation:** The minimum number of operations to make "abcd" a palindrome is 2, and the lexicographically smallest palindrome string we can get by modifying two characters is "abba".
    

**Example 3:**
    
    
    **Input:** s = "seven"
    **Output:** "neven"
    **Explanation:** The minimum number of operations to make "seven" a palindrome is 1, and the lexicographically smallest palindrome string we can get by modifying one character is "neven".
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists of only lowercase English letters**.**

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2697_LexicographicallySmallestPalindrome.java`](./Solution2697_LexicographicallySmallestPalindrome.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

Compare each `s[i]` with its symmetrical postion in palindrome,
which is `s[n - 1 - i]`.

To make the lexicographically smallest palindrome,
we make `s[i] = s[n - 1 - i] = min(s[i], s[n - i - 1])`
<br>

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-palindrome/solutions/3546745/)_

```java
import java.util.*;

public class Solution2697_LexicographicallySmallestPalindrome {
    public String makeSmallestPalindrome(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2697_LexicographicallySmallestPalindromeTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2697_lexicographically_smallest_palindrome/java/Solution2697_LexicographicallySmallestPalindromeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
