<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1044 — Longest Duplicate Substring

### *Binary Search · String, Binary Search, Sliding Window, Rolling Hash, Suffix Array, Hash Function, Suffix Automaton, Suffix Tree, Z Algorithm, Boyer–Moore String-Search Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1044** | 🔴 Hard | String, Binary Search, Sliding Window, Rolling Hash, Suffix Array, Hash Function, Suffix Automaton, Suffix Tree, Z Algorithm, Boyer–Moore String-Search Algorithm | [`Solution1044_LongestDuplicateSubstring.java`](./Solution1044_LongestDuplicateSubstring.java) | [Open Problem](https://leetcode.com/problems/longest-duplicate-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, consider all _duplicated substrings_ : (contiguous) substrings of s that occur 2 or more times. The occurrences may overlap.

Return **any** duplicated substring that has the longest possible length. If `s` does not have a duplicated substring, the answer is `""`.

**Example 1:**
    
    
    **Input:** s = "banana"
    **Output:** "ana"
    

**Example 2:**
    
    
    **Input:** s = "abcd"
    **Output:** ""
    

**Constraints:**

  * `2 <= s.length <= 3 * 10^4`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1044_LongestDuplicateSubstring.java`](./Solution1044_LongestDuplicateSubstring.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**`hash() : `** computes hash for a given string
**`nextHash() :`** computes next hash by removing first letter and adding next letter
**`getDup() :`** returns a duplicate string for a given window size

Here i chose **`31`** as the prime number for helping with hash

_Explanation source: [original post](https://leetcode.com/problems/longest-duplicate-substring/solutions/695419/)_

```java
import java.util.*;

public class Solution1044_LongestDuplicateSubstring {
    public String longestDupSubstring(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1044_LongestDuplicateSubstringTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1044_longest_duplicate_substring/java/Solution1044_LongestDuplicateSubstringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
