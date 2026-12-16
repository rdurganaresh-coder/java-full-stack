<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2609 — Find the Longest Balanced Substring of a Binary String

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2609** | 🟢 Easy | String | [`Solution2609_FindTheLongestBalancedSubstringOfABinaryString.java`](./Solution2609_FindTheLongestBalancedSubstringOfABinaryString.java) | [Open Problem](https://leetcode.com/problems/find-the-longest-balanced-substring-of-a-binary-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary string `s` consisting only of zeroes and ones.

A substring of `s` is considered balanced if**all zeroes are before ones** and the number of zeroes is equal to the number of ones inside the substring. Notice that the empty substring is considered a balanced substring.

Return _the length of the longest balanced substring of_`s`.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "01000111"
    **Output:** 6
    **Explanation:** The longest balanced substring is "000111", which has length 6.
    

**Example 2:**
    
    
    **Input:** s = "00111"
    **Output:** 4
    **Explanation:** The longest balanced substring is "0011", which has length 4. 
    

**Example 3:**
    
    
    **Input:** s = "111"
    **Output:** 0
    **Explanation:** There is no balanced substring except the empty substring, so the answer is 0.
    

**Constraints:**

  * `1 <= s.length <= 50`
  * `'0' <= s[i] <= '1'`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2609_FindTheLongestBalancedSubstringOfABinaryString.java`](./Solution2609_FindTheLongestBalancedSubstringOfABinaryString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Increase zeros count, while there are zeros in the string.
2. Then increase ones count, while there are ones.
3. Get minimum between the zeros and ones, and update total max.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$, one pass over the string.

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$, just few variables to store counts.

_Explanation source: [original post](https://leetcode.com/problems/find-the-longest-balanced-substring-of-a-binary-string/solutions/3368852/)_

```java
import java.util.*;

public class Solution2609_FindTheLongestBalancedSubstringOfABinaryString {
    public int findTheLongestBalancedSubstring(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2609_FindTheLongestBalancedSubstringOfABinaryStringTest.java`](../../../../../../test/java/leetcode/strings/lc_2609_find_the_longest_balanced_substring_of_a_binary_string/java/Solution2609_FindTheLongestBalancedSubstringOfABinaryStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
