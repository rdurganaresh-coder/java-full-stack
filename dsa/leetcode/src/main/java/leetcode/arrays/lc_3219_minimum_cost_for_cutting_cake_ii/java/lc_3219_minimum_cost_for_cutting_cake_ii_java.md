<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3219 — Minimum Cost for Cutting Cake II

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3219** | 🔴 Hard | Array, Greedy, Sorting | [`Solution3219_MinimumCostForCuttingCakeIi.java`](./Solution3219_MinimumCostForCuttingCakeIi.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-for-cutting-cake-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an `m x n` cake that needs to be cut into `1 x 1` pieces.

You are given integers `m`, `n`, and two arrays:

  * `horizontalCut` of size `m - 1`, where `horizontalCut[i]` represents the cost to cut along the horizontal line `i`.
  * `verticalCut` of size `n - 1`, where `verticalCut[j]` represents the cost to cut along the vertical line `j`.



In one operation, you can choose any piece of cake that is not yet a `1 x 1` square and perform one of the following cuts:

  1. Cut along a horizontal line `i` at a cost of `horizontalCut[i]`.
  2. Cut along a vertical line `j` at a cost of `verticalCut[j]`.



After the cut, the piece of cake is divided into two distinct pieces.

The cost of a cut depends only on the initial cost of the line and does not change.

Return the **minimum** total cost to cut the entire cake into `1 x 1` pieces.

**Example 1:**

**Input:** m = 3, n = 2, horizontalCut = [1,3], verticalCut = [5]

**Output:** 13

**Explanation:**

![](./images/lc_3219_minimum_cost_for_cutting_cake_ii_img1.gif)

  * Perform a cut on the vertical line 0 with cost 5, current total cost is 5.
  * Perform a cut on the horizontal line 0 on `3 x 1` subgrid with cost 1.
  * Perform a cut on the horizontal line 0 on `3 x 1` subgrid with cost 1.
  * Perform a cut on the horizontal line 1 on `2 x 1` subgrid with cost 3.
  * Perform a cut on the horizontal line 1 on `2 x 1` subgrid with cost 3.



The total cost is `5 + 1 + 1 + 3 + 3 = 13`.

**Example 2:**

**Input:** m = 2, n = 2, horizontalCut = [7], verticalCut = [4]

**Output:** 15

**Explanation:**

  * Perform a cut on the horizontal line 0 with cost 7.
  * Perform a cut on the vertical line 0 on `1 x 2` subgrid with cost 4.
  * Perform a cut on the vertical line 0 on `1 x 2` subgrid with cost 4.



The total cost is `7 + 4 + 4 = 15`.

**Constraints:**

  * `1 <= m, n <= 10^5`
  * `horizontalCut.length == m - 1`
  * `verticalCut.length == n - 1`
  * `1 <= horizontalCut[i], verticalCut[i] <= 10^3`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3219_MinimumCostForCuttingCakeIi.java`](./Solution3219_MinimumCostForCuttingCakeIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

1. Make the most expensive cut as early as possible, which leads to a greedy solution.
2. The order of `horizontalCut` and `verticalCut` doesn\'t matter, so we can sort them.
<br>

**Explanation**

1. Sort cuts
2. Make the most expensive cut, and cut the slice into 1 * 1 cakes.
3. Repeat this.
<br>

**Prove**

- The order of continuous cuts in same directly,
won\'t change the total cost.

- Consider the cost `h` and `v` of continuous cuts in difference direction.
If cut in horizontal line first, we will pay one more `v`
If cut in vertical line first, we will pay one more `h`

- Take an example of 2 * 2.
Cut `h` first, total cost is `h + v + v`
Cut `v` first, total cost is `v + h + h`

As a result, we\'ll cur the more expensive line first.
<br>

**Complexity**

Time `O(sort)`
Space `O(sort)`
<br>

**Java**

**C++**

**Python**

<br>

**Solution 2: Python 1-Line**

Time `O(mn)`
Space `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-for-cutting-cake-ii/solutions/5473140/)_

```java
import java.util.*;

public class Solution3219_MinimumCostForCuttingCakeIi {
    public long minimumCost(int m, int n, int[] horizontalCut, int[] verticalCut) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3219_MinimumCostForCuttingCakeIiTest.java`](../../../../../../test/java/leetcode/arrays/lc_3219_minimum_cost_for_cutting_cake_ii/java/Solution3219_MinimumCostForCuttingCakeIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
