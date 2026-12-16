<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1799 — Maximize Score After N Operations

### *Dynamic Programming · Array, Math, Dynamic Programming, Backtracking, Bit Manipulation, Number Theory, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1799** | 🔴 Hard | Array, Math, Dynamic Programming, Backtracking, Bit Manipulation, Number Theory, Bitmask | [`Solution1799_MaximizeScoreAfterNOperations.java`](./Solution1799_MaximizeScoreAfterNOperations.java) | [Open Problem](https://leetcode.com/problems/maximize-score-after-n-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given `nums`, an array of positive integers of size `2 * n`. You must perform `n` operations on this array.

In the `i^th` operation **(1-indexed)** , you will:

  * Choose two elements, `x` and `y`.
  * Receive a score of `i * gcd(x, y)`.
  * Remove `x` and `y` from `nums`.



Return _the maximum score you can receive after performing_`n` _operations._

The function `gcd(x, y)` is the greatest common divisor of `x` and `y`.

**Example 1:**
    
    
    **Input:** nums = [1,2]
    **Output:** 1
    **Explanation:** The optimal choice of operations is:
    (1 * gcd(1, 2)) = 1
    

**Example 2:**
    
    
    **Input:** nums = [3,4,6,8]
    **Output:** 11
    **Explanation:** The optimal choice of operations is:
    (1 * gcd(3, 6)) + (2 * gcd(4, 8)) = 3 + 8 = 11
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4,5,6]
    **Output:** 14
    **Explanation:** The optimal choice of operations is:
    (1 * gcd(1, 5)) + (2 * gcd(2, 4)) + (3 * gcd(3, 6)) = 1 + 4 + 9 = 14
    

**Constraints:**

  * `1 <= n <= 7`
  * `nums.length == 2 * n`
  * `1 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1799_MaximizeScoreAfterNOperations.java`](./Solution1799_MaximizeScoreAfterNOperations.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Since n<=14, it is intuitively to use bitmask to traverse all cases. We can use bitmask to record the positions where the numbers are used. For example, 3 ->00000011, it means the first and second number are used.

Then we employ an array dp to record the maximum score where **dp[i]** represents the maximum score we can get by using those numbers correponding to the bitmask of **i**. Then **dp[(2^n-1]** indicates the final answer.

Since each operation takes 2 numbers, so if the current bitcounts is odd, it can be skipped.

The steps of the solution are as follows:
1. Compute all candidate GCD pairs, and record the bitmask and GCD value.
2. Traverse **i** from 0 to 2^n-1, check for each GCD pair. If the bitmask **k** of such GCD pair is overlapped with **i** (e.g., **i & k != 0**), it means at least one number of this pair is already used, skip it. Otherwise, update **dp[i^k] = Math.max(dp[i^k], dp[i] + GCD_value(k) * bitCounts(i) / 2 + 1)**. Here the **bitCounts(i) / 2** means the number of operations for bitmask **i**.

_Explanation source: [original post](https://leetcode.com/problems/maximize-score-after-n-operations/solutions/1118875/)_

```java
import java.util.*;

public class Solution1799_MaximizeScoreAfterNOperations {
    public int maxScore(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1799_MaximizeScoreAfterNOperationsTest.java`](../../../../../../test/java/leetcode/dp/lc_1799_maximize_score_after_n_operations/java/Solution1799_MaximizeScoreAfterNOperationsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
