<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1297 — Maximum Number of Occurrences of a Substring

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1297** | 🟡 Medium | Hash Table, String, Sliding Window | [`Solution1297_MaximumNumberOfOccurrencesOfASubstring.java`](./Solution1297_MaximumNumberOfOccurrencesOfASubstring.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-occurrences-of-a-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return the maximum number of occurrences of **any** substring under the following rules:

  * The number of unique characters in the substring must be less than or equal to `maxLetters`.
  * The substring size must be between `minSize` and `maxSize` inclusive.



**Example 1:**
    
    
    **Input:** s = "aababcaab", maxLetters = 2, minSize = 3, maxSize = 4
    **Output:** 2
    **Explanation:** Substring "aab" has 2 occurrences in the original string.
    It satisfies the conditions, 2 unique letters and size 3 (between minSize and maxSize).
    

**Example 2:**
    
    
    **Input:** s = "aaaa", maxLetters = 1, minSize = 3, maxSize = 3
    **Output:** 2
    **Explanation:** Substring "aaa" occur 2 times in the string. It can overlap.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `1 <= maxLetters <= 26`
  * `1 <= minSize <= maxSize <= min(26, s.length)`
  * `s` consists of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1297_MaximumNumberOfOccurrencesOfASubstring.java`](./Solution1297_MaximumNumberOfOccurrencesOfASubstring.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

We want to count the number of valid substrings between minSize and maxSize. A key insight is that if a substring is of size N, at least as many substrings of size N-1 must be in the string. Therefore, we only need to test substrings of length minSize.

**Approach**

Sliding window: define a window length of minSize. Capture each substring within the window as we move through the string from left to right. Count the frequency of each substring and store it in a hashmap.

Once we have traversed the string, we will have a hashmap consisting of all the substrings of size minSize. We check each to see whether each candidate substring is valid (so long as it is longer than the current valid max length substring), by checking whether it consists of <= maxLetters.

**Complexity**

- Time complexity:
$$O(n)$$ (The length (N) of the string + the number of valid substrings V * the length of each valid substring VL)  O(n + V * VL)
At most, if each character in string S is a valid substring, we will iterate through the entire string twice, giving us a time complexity of O(2n) = O(n)

- Space complexity:
$$O(n)$$ the size of the hashmap

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-occurrences-of-a-substring/solutions/4158907/)_

```java
import java.util.*;

public class Solution1297_MaximumNumberOfOccurrencesOfASubstring {
    public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1297_MaximumNumberOfOccurrencesOfASubstringTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1297_maximum_number_of_occurrences_of_a_substring/java/Solution1297_MaximumNumberOfOccurrencesOfASubstringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
