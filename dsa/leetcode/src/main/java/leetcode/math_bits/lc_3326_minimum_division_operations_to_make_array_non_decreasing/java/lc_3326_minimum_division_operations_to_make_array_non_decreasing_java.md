<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3326 — Minimum Division Operations to Make Array Non Decreasing

### *Bit Manipulation & Math · Array, Math, Greedy, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3326** | 🟡 Medium | Array, Math, Greedy, Number Theory | [`Solution3326_MinimumDivisionOperationsToMakeArrayNonDecreasing.java`](./Solution3326_MinimumDivisionOperationsToMakeArrayNonDecreasing.java) | [Open Problem](https://leetcode.com/problems/minimum-division-operations-to-make-array-non-decreasing/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

Any **positive** divisor of a natural number `x` that is **strictly less** than `x` is called a **proper divisor** of `x`. For example, 2 is a _proper divisor_ of 4, while 6 is not a _proper divisor_ of 6.

You are allowed to perform an **operation** any number of times on `nums`, where in each **operation** you select any _one_ element from `nums` and divide it by its **greatest** **proper divisor**.

Return the **minimum** number of **operations** required to make the array **non-decreasing**.

If it is **not** possible to make the array _non-decreasing_ using any number of operations, return `-1`.

**Example 1:**

**Input:** nums = [25,7]

**Output:** 1

**Explanation:**

Using a single operation, 25 gets divided by 5 and `nums` becomes `[5, 7]`.

**Example 2:**

**Input:** nums = [7,7,6]

**Output:** -1

**Example 3:**

**Input:** nums = [1,1,1,1]

**Output:** 0

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3326_MinimumDivisionOperationsToMakeArrayNonDecreasing.java`](./Solution3326_MinimumDivisionOperationsToMakeArrayNonDecreasing.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

To make the array non-decreasing, we need to reduce elements that violate the condition. The best way to reduce a number is by dividing it by its largest proper divisor.

**Approach**

1. Traverse the array from right to left.
2. If an element is greater than the one next to it, divide it by its largest proper divisor that makes it less than or equal to the next element.
3. Use a helper function to find the largest proper divisor.
4. If no valid division can make the array non-decreasing, return `-1`.

**Complexity**

- Time complexity: $$O(n * sqrt(m))$$, where n is the length of the array and m is the maximum element in the array.

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-division-operations-to-make-array-non-decreasing/solutions/5939788/)_

```java
import java.util.*;

public class Solution3326_MinimumDivisionOperationsToMakeArrayNonDecreasing {
    public int minOperations(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3326_MinimumDivisionOperationsToMakeArrayNonDecreasingTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3326_minimum_division_operations_to_make_array_non_decreasing/java/Solution3326_MinimumDivisionOperationsToMakeArrayNonDecreasingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
