<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1876 — Substrings of Size Three with Distinct Characters

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1876** | 🟢 Easy | Hash Table, String, Sliding Window, Counting | [`Solution1876_SubstringsOfSizeThreeWithDistinctCharacters.java`](./Solution1876_SubstringsOfSizeThreeWithDistinctCharacters.java) | [Open Problem](https://leetcode.com/problems/substrings-of-size-three-with-distinct-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A string is **good** if there are no repeated characters.

Given a string `s`​​​​​, return _the number of**good substrings** of length **three** in _`s`​​​​​​.

Note that if there are multiple occurrences of the same substring, every occurrence should be counted.

A **substring** is a contiguous sequence of characters in a string.

**Example 1:**
    
    
    **Input:** s = "xyzzaz"
    **Output:** 1
    **Explanation:** There are 4 substrings of size 3: "xyz", "yzz", "zza", and "zaz". 
    The only good substring of length 3 is "xyz".
    

**Example 2:**
    
    
    **Input:** s = "aababcabc"
    **Output:** 4
    **Explanation:** There are 7 substrings of size 3: "aab", "aba", "bab", "abc", "bca", "cab", and "abc".
    The good substrings are "abc", "bca", "cab", and "abc".
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s`​​​​​​ consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1876_SubstringsOfSizeThreeWithDistinctCharacters.java`](./Solution1876_SubstringsOfSizeThreeWithDistinctCharacters.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

A standard approach to count repeated characters in a sliding window.

**C++**

**Java**

_Explanation source: [original post](https://leetcode.com/problems/substrings-of-size-three-with-distinct-characters/solutions/1238676/)_

```java
import java.util.*;

public class Solution1876_SubstringsOfSizeThreeWithDistinctCharacters {
    public int countGoodSubstrings(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1876_SubstringsOfSizeThreeWithDistinctCharactersTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1876_substrings_of_size_three_with_distinct_characters/java/Solution1876_SubstringsOfSizeThreeWithDistinctCharactersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
