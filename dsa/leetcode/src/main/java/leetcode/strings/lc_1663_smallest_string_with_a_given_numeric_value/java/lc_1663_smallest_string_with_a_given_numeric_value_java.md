<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1663 — Smallest String With A Given Numeric Value

### *Strings · String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1663** | 🟡 Medium | String, Greedy | [`Solution1663_SmallestStringWithAGivenNumericValue.java`](./Solution1663_SmallestStringWithAGivenNumericValue.java) | [Open Problem](https://leetcode.com/problems/smallest-string-with-a-given-numeric-value/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **numeric value** of a **lowercase character** is defined as its position `(1-indexed)` in the alphabet, so the numeric value of `a` is `1`, the numeric value of `b` is `2`, the numeric value of `c` is `3`, and so on.

The **numeric value** of a **string** consisting of lowercase characters is defined as the sum of its characters' numeric values. For example, the numeric value of the string `"abe"` is equal to `1 + 2 + 5 = 8`.

You are given two integers `n` and `k`. Return _the**lexicographically smallest string** with **length** equal to `n` and **numeric value** equal to `k`._

Note that a string `x` is lexicographically smaller than string `y` if `x` comes before `y` in dictionary order, that is, either `x` is a prefix of `y`, or if `i` is the first position such that `x[i] != y[i]`, then `x[i]` comes before `y[i]` in alphabetic order.

**Example 1:**
    
    
    **Input:** n = 3, k = 27
    **Output:** "aay"
    **Explanation:** The numeric value of the string is 1 + 1 + 25 = 27, and it is the smallest string with such a value and length equal to 3.
    

**Example 2:**
    
    
    **Input:** n = 5, k = 73
    **Output:** "aaszz"
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `n <= k <= 26 * n`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1663_SmallestStringWithAGivenNumericValue.java`](./Solution1663_SmallestStringWithAGivenNumericValue.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Mehtod 1: Greedily reversely place values**

1. Make sure each value of the n characters is at least  `1`: initialized all as `\'a\'`;
2. Put as more value at the end of the String as possible.

**Analysis:**
Time & space: O(n)

----
**Method 2: Math**
Compute the total number of `z` at the end, and the number of not `a` characters right before those `z`: `r`; The remaining are `a`\'s .

The above codes can be further simplified as follows:

**Analysis:**
Time & space: O(n)

_Explanation source: [original post](https://leetcode.com/problems/smallest-string-with-a-given-numeric-value/solutions/944594/)_

```java
import java.util.*;

public class Solution1663_SmallestStringWithAGivenNumericValue {
    public String getSmallestString(int n, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1663_SmallestStringWithAGivenNumericValueTest.java`](../../../../../../test/java/leetcode/strings/lc_1663_smallest_string_with_a_given_numeric_value/java/Solution1663_SmallestStringWithAGivenNumericValueTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
