<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2953 — Count Complete Substrings

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2953** | 🔴 Hard | Hash Table, String, Sliding Window | [`Solution2953_CountCompleteSubstrings.java`](./Solution2953_CountCompleteSubstrings.java) | [Open Problem](https://leetcode.com/problems/count-complete-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `word` and an integer `k`.

A substring `s` of `word` is **complete** if:

  * Each character in `s` occurs **exactly** `k` times.
  * The difference between two adjacent characters is **at most** `2`. That is, for any two adjacent characters `c1` and `c2` in `s`, the absolute difference in their positions in the alphabet is **at most** `2`.



Return _the number of**complete** substrings of_ `word`.

A **substring** is a **non-empty** contiguous sequence of characters in a string.

**Example 1:**
    
    
    **Input:** word = "igigee", k = 2
    **Output:** 3
    **Explanation:** The complete substrings where each character appears exactly twice and the difference between adjacent characters is at most 2 are: _**igig**_ ee, igig _**ee**_ , _**igigee**_.
    

**Example 2:**
    
    
    **Input:** word = "aaabbbccc", k = 3
    **Output:** 6
    **Explanation:** The complete substrings where each character appears exactly three times and the difference between adjacent characters is at most 2 are: **_aaa_** bbbccc, aaa _**bbb**_ ccc, aaabbb _**ccc**_ , **_aaabbb_** ccc, aaa _**bbbccc**_ , _**aaabbbccc**_.
    

**Constraints:**

  * `1 <= word.length <= 10^5`
  * `word` consists only of lowercase English letters.
  * `1 <= k <= word.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2953_CountCompleteSubstrings.java`](./Solution2953_CountCompleteSubstrings.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

- Segment the string into parts ensuring that no two adjacent characters have a difference of more than 2. For each segmented part, Calculate the solution and aggregate them into the final result.

- The process of calculating the solution for each part involves counting substrings where each character appears exactly `k` times. Since the string is composed of only 26 unique characters, the length of the substring should be k times the number of unique characters `j`.

- Iterate through all possible substring lengths from `1 * k` to `26 * k`. For a substring of length `j * k`, I use a frequency array to verify that there are `j` characters with a frequency of `k`. The sliding window technique is employed to examine substrings of each length, starting from `1 * k`.

_Explanation source: [original post](https://leetcode.com/problems/count-complete-substrings/solutions/4356147/)_

```java
import java.util.*;

public class Solution2953_CountCompleteSubstrings {
    public int countCompleteSubstrings(String word, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2953_CountCompleteSubstringsTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2953_count_complete_substrings/java/Solution2953_CountCompleteSubstringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
