<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3138 — Minimum Length of Anagram Concatenation

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3138** | 🟡 Medium | Hash Table, String, Counting | [`Solution3138_MinimumLengthOfAnagramConcatenation.java`](./Solution3138_MinimumLengthOfAnagramConcatenation.java) | [Open Problem](https://leetcode.com/problems/minimum-length-of-anagram-concatenation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`, which is known to be a concatenation of **anagrams** of some string `t`.

Return the **minimum** possible length of the string `t`.

An **anagram** is formed by rearranging the letters of a string. For example, "aab", "aba", and, "baa" are anagrams of "aab".

**Example 1:**

**Input:** s = "abba"

**Output:** 2

**Explanation:**

One possible string `t` could be `"ba"`.

**Example 2:**

**Input:** s = "cdef"

**Output:** 4

**Explanation:**

One possible string `t` could be `"cdef"`, notice that `t` can be equal to `s`.

**Example 2:**

**Input:** s = "abcbcacabbaccba"

**Output:** 3

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consist only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3138_MinimumLengthOfAnagramConcatenation.java`](./Solution3138_MinimumLengthOfAnagramConcatenation.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Dry Run few examples and note your observations clearly

***Easy Video Explanation***

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(10^7)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    O(N)

**If you like the solution Please Upvote and subscribe to my youtube channel**

***It Motivates me to record more videos***

*Thank you* \uD83D\uDE00

_Explanation source: [original post](https://leetcode.com/problems/minimum-length-of-anagram-concatenation/solutions/5113718/)_

```java
import java.util.*;

public class Solution3138_MinimumLengthOfAnagramConcatenation {
    public int minAnagramLength(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3138_MinimumLengthOfAnagramConcatenationTest.java`](../../../../../../test/java/leetcode/strings/lc_3138_minimum_length_of_anagram_concatenation/java/Solution3138_MinimumLengthOfAnagramConcatenationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
