<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1375 — Number of Times Binary String Is Prefix-Aligned

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1375** | 🟡 Medium | Array | [`Solution1375_NumberOfTimesBinaryStringIsPrefixAligned.java`](./Solution1375_NumberOfTimesBinaryStringIsPrefixAligned.java) | [Open Problem](https://leetcode.com/problems/number-of-times-binary-string-is-prefix-aligned/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a **1-indexed** binary string of length `n` where all the bits are `0` initially. We will flip all the bits of this binary string (i.e., change them from `0` to `1`) one by one. You are given a **1-indexed** integer array `flips` where `flips[i]` indicates that the bit at index `flips[i]` will be flipped in the `i^th` step.

A binary string is **prefix-aligned** if, after the `i^th` step, all the bits in the **inclusive** range `[1, i]` are ones and all the other bits are zeros.

Return _the number of times the binary string is**prefix-aligned** during the flipping process_.

**Example 1:**
    
    
    **Input:** flips = [3,2,4,1,5]
    **Output:** 2
    **Explanation:** The binary string is initially "00000".
    After applying step 1: The string becomes "00100", which is not prefix-aligned.
    After applying step 2: The string becomes "01100", which is not prefix-aligned.
    After applying step 3: The string becomes "01110", which is not prefix-aligned.
    After applying step 4: The string becomes "11110", which is prefix-aligned.
    After applying step 5: The string becomes "11111", which is prefix-aligned.
    We can see that the string was prefix-aligned 2 times, so we return 2.
    

**Example 2:**
    
    
    **Input:** flips = [4,1,2,3]
    **Output:** 1
    **Explanation:** The binary string is initially "0000".
    After applying step 1: The string becomes "0001", which is not prefix-aligned.
    After applying step 2: The string becomes "1001", which is not prefix-aligned.
    After applying step 3: The string becomes "1101", which is not prefix-aligned.
    After applying step 4: The string becomes "1111", which is prefix-aligned.
    We can see that the string was prefix-aligned 1 time, so we return 1.
    

**Constraints:**

  * `n == flips.length`
  * `1 <= n <= 5 * 10^4`
  * `flips` is a permutation of the integers in the range `[1, n]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1375_NumberOfTimesBinaryStringIsPrefixAligned.java`](./Solution1375_NumberOfTimesBinaryStringIsPrefixAligned.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Since all numbers are distinct and none can be repeated, for any index i, if the max till that is equal to i+1 then only all the switches are lit up. Because all the elements from 1 to i+1 are covered. We can simply prove this by taking contradiction. If we assume that one of the bulbs from 1 to i+1 is not on to complete the network, then we will obviously have another value greater than i+1 at a ceratin index which will be greater than our maximum(i+1) and hence we will have all the bulbs turned on at that new max index since all the bulbs from 1 to new max must be on to complete the network.

_Explanation source: [original post](https://leetcode.com/problems/number-of-times-binary-string-is-prefix-aligned/solutions/900538/)_

```java
import java.util.*;

public class Solution1375_NumberOfTimesBinaryStringIsPrefixAligned {
    public int numTimesAllBlue(int[] flips) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1375_NumberOfTimesBinaryStringIsPrefixAlignedTest.java`](../../../../../../test/java/leetcode/arrays/lc_1375_number_of_times_binary_string_is_prefix_aligned/java/Solution1375_NumberOfTimesBinaryStringIsPrefixAlignedTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
