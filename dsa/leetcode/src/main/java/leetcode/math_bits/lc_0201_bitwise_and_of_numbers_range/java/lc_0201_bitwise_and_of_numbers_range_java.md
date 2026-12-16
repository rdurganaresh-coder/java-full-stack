<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #201 — Bitwise AND of Numbers Range

### *Bit Manipulation & Math · Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#201** | 🟡 Medium | Bit Manipulation | [`Solution0201_BitwiseAndOfNumbersRange.java`](./Solution0201_BitwiseAndOfNumbersRange.java) | [Open Problem](https://leetcode.com/problems/bitwise-and-of-numbers-range/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integers `left` and `right` that represent the range `[left, right]`, return _the bitwise AND of all numbers in this range, inclusive_.

**Example 1:**
    
    
    **Input:** left = 5, right = 7
    **Output:** 4
    

**Example 2:**
    
    
    **Input:** left = 0, right = 0
    **Output:** 0
    

**Example 3:**
    
    
    **Input:** left = 1, right = 2147483647
    **Output:** 0
    

**Constraints:**

  * `0 <= left <= right <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0201_BitwiseAndOfNumbersRange.java`](./Solution0201_BitwiseAndOfNumbersRange.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The trick here is that :
**Bitwise-AND of any two numbers will always produce a number less than or equal to the smaller number.**

Consider the following example:

\t\t\t\t\t\t\t\t\t\t12 ---- 1100
\t\t\t\t\t\t\t\t\t\t11 ---- 1011
\t\t\t\t\t\t\t\t\t\t10 ---- 1010
\t\t\t\t\t\t\t\t\t\t9  ---- 1001
\t\t\t\t\t\t\t\t\t\t8  ---- 1000
\t\t\t\t\t\t\t\t\t\t7  ---- 0111
\t\t\t\t\t\t\t\t\t\t6  ---- 0110
\t\t\t\t\t\t\t\t\t\t5  ---- 0101
\t\t\t\t\t\t\t\t\t\t
Desired Range: [5,12]\t\t\t\t\t\t\t\t\t\t

Starting from 12, the loop will first do
12 & 11 = 8

Next iteration, the loop will do
8 & 7 = 0

why did we skip anding of 10,9? Because even if we did so, the result would eventually be anded with 8 whose value would be lesser than equal to 8.

Hence, you start from the range end and keep working your way down the range till you reach the start.

_Explanation source: [original post](https://leetcode.com/problems/bitwise-and-of-numbers-range/solutions/593317/)_

```java
import java.util.*;

public class Solution0201_BitwiseAndOfNumbersRange {
    public int rangeBitwiseAnd(int left, int right) {
        int i = 0;
        while(left != right){
            left = left >> 1;
            right = right >> 1;
            i += 1;
        }
        return left << i;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0201_BitwiseAndOfNumbersRangeTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0201_bitwise_and_of_numbers_range/java/Solution0201_BitwiseAndOfNumbersRangeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
