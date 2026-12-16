<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1770 — Maximum Score from Performing Multiplication Operations

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1770** | 🔴 Hard | Array, Dynamic Programming | [`Solution1770_MaximumScoreFromPerformingMultiplicationOperations.java`](./Solution1770_MaximumScoreFromPerformingMultiplicationOperations.java) | [Open Problem](https://leetcode.com/problems/maximum-score-from-performing-multiplication-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `nums` and `multipliers`**** of size `n` and `m` respectively, where `n >= m`.

You begin with a score of `0`. You want to perform **exactly** `m` operations. On the `i^th` operation (**0-indexed**) you will:

  * Choose one integer `x` from **either the start or the end** of the array `nums`.
  * Add `multipliers[i] * x` to your score. 
    * Note that `multipliers[0]` corresponds to the first operation, `multipliers[1]` to the second operation, and so on.
  * Remove `x` from `nums`.



Return _the**maximum** score after performing _`m` _operations._

**Example 1:**
    
    
    **Input:** nums = [1,2,3], multipliers = [3,2,1]
    **Output:** 14
    **Explanation:** An optimal solution is as follows:
    - Choose from the end, [1,2,**_3_**], adding 3 * 3 = 9 to the score.
    - Choose from the end, [1,**_2_**], adding 2 * 2 = 4 to the score.
    - Choose from the end, [**_1_**], adding 1 * 1 = 1 to the score.
    The total score is 9 + 4 + 1 = 14.

**Example 2:**
    
    
    **Input:** nums = [-5,-3,-3,-2,7,1], multipliers = [-10,-5,3,4,6]
    **Output:** 102
    **Explanation:** An optimal solution is as follows:
    - Choose from the start, [_**-5**_ ,-3,-3,-2,7,1], adding -5 * -10 = 50 to the score.
    - Choose from the start, [**_-3_** ,-3,-2,7,1], adding -3 * -5 = 15 to the score.
    - Choose from the start, [**_-3_** ,-2,7,1], adding -3 * 3 = -9 to the score.
    - Choose from the end, [-2,7,**_1_**], adding 1 * 4 = 4 to the score.
    - Choose from the end, [-2,**_7_**], adding 7 * 6 = 42 to the score. 
    The total score is 50 + 15 - 9 + 4 + 42 = 102.
    

**Constraints:**

  * `n == nums.length`
  * `m == multipliers.length`
  * `1 <= m <= 300`
  * `m <= n <= 10^5`` `
  * `-1000 <= nums[i], multipliers[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1770_MaximumScoreFromPerformingMultiplicationOperations.java`](./Solution1770_MaximumScoreFromPerformingMultiplicationOperations.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Watch this video \uD83E\uDC83 for the better explanation of the code.

https://t.me/dsacoder  \u2B05\u2B05 **Telegram link** to discuss leetcode daily questions and other dsa problems

**C++(1st without DP, TLE)**

  **C++(2nd with DP, NO TLE) optimized**

**JAVA**

**PYTHON**
https://leetcode.com/problems/maximum-score-from-performing-multiplication-operations/discuss/2582174/Python-Solution-or-Memoization-or-Tabulation

_Explanation source: [original post](https://leetcode.com/problems/maximum-score-from-performing-multiplication-operations/solutions/2582351/)_

```java
import java.util.*;

public class Solution1770_MaximumScoreFromPerformingMultiplicationOperations {
    public int maximumScore(int[] nums, int[] multipliers) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1770_MaximumScoreFromPerformingMultiplicationOperationsTest.java`](../../../../../../test/java/leetcode/dp/lc_1770_maximum_score_from_performing_multiplication_operations/java/Solution1770_MaximumScoreFromPerformingMultiplicationOperationsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
