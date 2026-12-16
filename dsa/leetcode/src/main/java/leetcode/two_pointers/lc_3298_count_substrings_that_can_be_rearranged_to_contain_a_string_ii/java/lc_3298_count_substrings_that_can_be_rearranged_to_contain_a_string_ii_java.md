<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3298 — Count Substrings That Can Be Rearranged to Contain a String II

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3298** | 🔴 Hard | Hash Table, String, Sliding Window | [`Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi.java`](./Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi.java) | [Open Problem](https://leetcode.com/problems/count-substrings-that-can-be-rearranged-to-contain-a-string-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `word1` and `word2`.

A string `x` is called **valid** if `x` can be rearranged to have `word2` as a prefix.

Return the total number of **valid** substrings of `word1`.

**Note** that the memory limits in this problem are **smaller** than usual, so you **must** implement a solution with a _linear_ runtime complexity.

**Example 1:**

**Input:** word1 = "bcca", word2 = "abc"

**Output:** 1

**Explanation:**

The only valid substring is `"bcca"` which can be rearranged to `"abcc"` having `"abc"` as a prefix.

**Example 2:**

**Input:** word1 = "abcabc", word2 = "abc"

**Output:** 10

**Explanation:**

All the substrings except substrings of size 1 and size 2 are valid.

**Example 3:**

**Input:** word1 = "abcabc", word2 = "aaabc"

**Output:** 0

**Constraints:**

  * `1 <= word1.length <= 10^6`
  * `1 <= word2.length <= 10^4`
  * `word1` and `word2` consist only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi.java`](./Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The primary task is to count how many substrings in word1 contain all characters of word2
- We use two arrays (represented as mpp), where:
   - mpp[x][0] keeps track of the frequency of each character in the current sliding window of word1.
   - mpp[x][1] holds the required frequency of characters based on word2.
- The sliding window is dynamically adjusted
    - It expands when the window is too small to contain all characters from word2.
    - It contracts when all characters are present, counting valid substrings as it does so.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Setup the frequency table for word2:**
    - For each character in word2, increment its frequency count in the mpp array at mpp[character][1].
    - This helps us keep track of how many occurrences of each character we need in the sliding window from word1.
1. **Sliding Window:**
    - Initialize two pointers: l (left) and r (right) to represent the bounds of the sliding window.
    - Traverse through word1 using the r pointer. For each character at position r, check if it is part of word2:
        - If the character count in the sliding window (tracked by mpp[x][0]) is less than the count in word2, increment the size (indicating that more of the necessary characters have been found).
        - If all characters from word2 are found (size == m), begin contracting the window from the left (l) and count all valid substrings.
1. **Count Valid Substrings:**
    For each valid window (where the window contains all characters of word2), the count of valid substrings starting at the current l and ending at any position after r is (n - r + 1) (because all substrings starting at l and ending from r to the end of the string are valid).
1. **Final Cleanup:**
    After processing the string with the r pointer, handle any remaining valid substrings by continuing to contract the window with the l pointer until it no longer contains all characters of word2.

**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(26)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-that-can-be-rearranged-to-contain-a-string-ii/solutions/5818740/)_

```java
import java.util.*;

public class Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi {
    public long validSubstringCount(String word1, String word2) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIiTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_3298_count_substrings_that_can_be_rearranged_to_contain_a_string_ii/java/Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
