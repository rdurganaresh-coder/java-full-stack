<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3218 — Minimum Cost for Cutting Cake I

### *Dynamic Programming · Array, Two Pointers, Dynamic Programming, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3218** | 🟡 Medium | Array, Two Pointers, Dynamic Programming, Greedy, Sorting | [`Solution3218_MinimumCostForCuttingCakeI.java`](./Solution3218_MinimumCostForCuttingCakeI.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-for-cutting-cake-i/) |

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

![](./images/lc_3218_minimum_cost_for_cutting_cake_i_img1.gif)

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

  * `1 <= m, n <= 20`
  * `horizontalCut.length == m - 1`
  * `verticalCut.length == n - 1`
  * `1 <= horizontalCut[i], verticalCut[i] <= 10^3`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3218_MinimumCostForCuttingCakeI.java`](./Solution3218_MinimumCostForCuttingCakeI.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

1. Make the most expensive cut as early as possible, which leads to a greedy solution.
2. The order of `horizontalCut` and `verticalCut` doesn\'t matter, so we can sort them.
<br>

**Explanation**

Compare each pair of `<h,v>` cuts,
we will make the more expensive cut first,
and then the cheaper cut will be make one more time.

And each cut will be made at lease once initilly.

For example,
If we cut horizontal `k` times,
there is `k + 1` parts in vertical direction,
and each vertical cut need to make `k + 1` times,
`k` more times than once.

Time `O(mn)`
Space `O(1)`

**Java**

**C++**

**Python**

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

**Solution 2: Sort**

Time `O(sort)`
Space `O(sort)`

See post in [3219. Minimum Cost for Cutting Cake II](https://leetcode.com/problems/minimum-cost-for-cutting-cake-ii/discuss/5473140/JavaC%2B%2BPython-Greedy)

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-for-cutting-cake-i/solutions/5473151/)_

```java
import java.util.*;

public class Solution3218_MinimumCostForCuttingCakeI {
    public int minimumCost(int m, int n, int[] horizontalCut, int[] verticalCut) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3218_MinimumCostForCuttingCakeITest.java`](../../../../../../test/java/leetcode/dp/lc_3218_minimum_cost_for_cutting_cake_i/java/Solution3218_MinimumCostForCuttingCakeITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
