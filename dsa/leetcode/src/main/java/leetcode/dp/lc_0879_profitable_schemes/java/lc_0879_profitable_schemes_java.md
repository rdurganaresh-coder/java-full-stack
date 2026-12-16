<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #879 — Profitable Schemes

### *Dynamic Programming · Array, Dynamic Programming, Knapsack Problem, 0-1 Knapsack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#879** | 🔴 Hard | Array, Dynamic Programming, Knapsack Problem, 0-1 Knapsack | [`Solution0879_ProfitableSchemes.java`](./Solution0879_ProfitableSchemes.java) | [Open Problem](https://leetcode.com/problems/profitable-schemes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a group of `n` members, and a list of various crimes they could commit. The `i^th` crime generates a `profit[i]` and requires `group[i]` members to participate in it. If a member participates in one crime, that member can't participate in another crime.

Let's call a **profitable scheme** any subset of these crimes that generates at least `minProfit` profit, and the total number of members participating in that subset of crimes is at most `n`.

Return the number of schemes that can be chosen. Since the answer may be very large, **return it modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 5, minProfit = 3, group = [2,2], profit = [2,3]
    **Output:** 2
    **Explanation:** To make a profit of at least 3, the group could either commit crimes 0 and 1, or just crime 1.
    In total, there are 2 schemes.

**Example 2:**
    
    
    **Input:** n = 10, minProfit = 5, group = [2,3,5], profit = [6,7,8]
    **Output:** 7
    **Explanation:** To make a profit of at least 5, the group could commit any crimes, as long as they commit one.
    There are 7 possible schemes: (0), (1), (2), (0,1), (0,2), (1,2), and (0,1,2).

**Constraints:**

  * `1 <= n <= 100`
  * `0 <= minProfit <= 100`
  * `1 <= group.length <= 100`
  * `1 <= group[i] <= 100`
  * `profit.length == group.length`
  * `0 <= profit[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0879_ProfitableSchemes.java`](./Solution0879_ProfitableSchemes.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Video Solution (`Aryan Mittal`) - Link in LeetCode Profile**

`Profitable Schemes` by `Aryan Mittal`

**Approach & Intution**

**Memoization Code**

**Bottom-Up DP Code**

**Bottom-Up DP Optimized Code**

_Explanation source: [original post](https://leetcode.com/problems/profitable-schemes/solutions/3439788/)_

```java
import java.util.*;

public class Solution0879_ProfitableSchemes {
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0879_ProfitableSchemesTest.java`](../../../../../../test/java/leetcode/dp/lc_0879_profitable_schemes/java/Solution0879_ProfitableSchemesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
