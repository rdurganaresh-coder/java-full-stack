<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1387 — Sort Integers by The Power Value

### *Dynamic Programming · Dynamic Programming, Memoization, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1387** | 🟡 Medium | Dynamic Programming, Memoization, Sorting | [`Solution1387_SortIntegersByThePowerValue.java`](./Solution1387_SortIntegersByThePowerValue.java) | [Open Problem](https://leetcode.com/problems/sort-integers-by-the-power-value/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The power of an integer `x` is defined as the number of steps needed to transform `x` into `1` using the following steps:

  * if `x` is even then `x = x / 2`
  * if `x` is odd then `x = 3 * x + 1`



For example, the power of `x = 3` is `7` because `3` needs `7` steps to become `1` (`3 --> 10 --> 5 --> 16 --> 8 --> 4 --> 2 --> 1`).

Given three integers `lo`, `hi` and `k`. The task is to sort all integers in the interval `[lo, hi]` by the power value in **ascending order** , if two or more integers have **the same** power value sort them by **ascending order**.

Return the `k^th` integer in the range `[lo, hi]` sorted by the power value.

Notice that for any integer `x` `(lo <= x <= hi)` it is **guaranteed** that `x` will transform into `1` using these steps and that the power of `x` is will **fit** in a 32-bit signed integer.

**Example 1:**
    
    
    **Input:** lo = 12, hi = 15, k = 2
    **Output:** 13
    **Explanation:** The power of 12 is 9 (12 --> 6 --> 3 --> 10 --> 5 --> 16 --> 8 --> 4 --> 2 --> 1)
    The power of 13 is 9
    The power of 14 is 17
    The power of 15 is 17
    The interval sorted by the power value [12,13,14,15]. For k = 2 answer is the second element which is 13.
    Notice that 12 and 13 have the same power value and we sorted them in ascending order. Same for 14 and 15.
    

**Example 2:**
    
    
    **Input:** lo = 7, hi = 11, k = 4
    **Output:** 7
    **Explanation:** The power array corresponding to the interval [7, 8, 9, 10, 11] is [16, 3, 19, 6, 14].
    The interval sorted by power is [8, 10, 11, 7, 9].
    The fourth number in the sorted array is 7.
    

**Constraints:**

  * `1 <= lo <= hi <= 1000`
  * `1 <= k <= hi - lo + 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1387_SortIntegersByThePowerValue.java`](./Solution1387_SortIntegersByThePowerValue.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Instead of sorting an array, we can create a max heap and maintain its size to k. Then the answer will be the peek of the heap.

Time complexity: O(N(logK) * X), whereas in the sort it is O(Nlog(N) * X).

where X is the maximum number of steps.

Another thing for optimization is that we store the steps of each number we calculate, by this we only calculate the steps only once for each number.

_Explanation source: [original post](https://leetcode.com/problems/sort-integers-by-the-power-value/solutions/546479/)_

```java
import java.util.*;

public class Solution1387_SortIntegersByThePowerValue {
    public int getKth(int lo, int hi, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1387_SortIntegersByThePowerValueTest.java`](../../../../../../test/java/leetcode/dp/lc_1387_sort_integers_by_the_power_value/java/Solution1387_SortIntegersByThePowerValueTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
