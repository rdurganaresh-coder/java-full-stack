<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1420 — Build Array Where You Can Find The Maximum Exactly K Comparisons

### *Dynamic Programming · Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1420** | 🔴 Hard | Dynamic Programming, Prefix Sum | [`Solution1420_BuildArrayWhereYouCanFindTheMaximumExactlyKComparisons.java`](./Solution1420_BuildArrayWhereYouCanFindTheMaximumExactlyKComparisons.java) | [Open Problem](https://leetcode.com/problems/build-array-where-you-can-find-the-maximum-exactly-k-comparisons/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given three integers `n`, `m` and `k`. Consider the following algorithm to find the maximum element of an array of positive integers:

![](./images/lc_1420_build_array_where_you_can_find_the_maximum_exactly_k_compariso_img1.png)

You should build the array arr which has the following properties:

  * `arr` has exactly `n` integers.
  * `1 <= arr[i] <= m` where `(0 <= i < n)`.
  * After applying the mentioned algorithm to `arr`, the value `search_cost` is equal to `k`.



Return _the number of ways_ to build the array `arr` under the mentioned conditions. As the answer may grow large, the answer **must be** computed modulo `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 2, m = 3, k = 1
    **Output:** 6
    **Explanation:** The possible arrays are [1, 1], [2, 1], [2, 2], [3, 1], [3, 2] [3, 3]
    

**Example 2:**
    
    
    **Input:** n = 5, m = 2, k = 3
    **Output:** 0
    **Explanation:** There are no possible arrays that satisfy the mentioned conditions.
    

**Example 3:**
    
    
    **Input:** n = 9, m = 1, k = 1
    **Output:** 1
    **Explanation:** The only possible array is [1, 1, 1, 1, 1, 1, 1, 1, 1]
    

**Constraints:**

  * `1 <= n <= 50`
  * `1 <= m <= 100`
  * `0 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1420_BuildArrayWhereYouCanFindTheMaximumExactlyKComparisons.java`](./Solution1420_BuildArrayWhereYouCanFindTheMaximumExactlyKComparisons.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Upon reading the problem, we\'re tasked with finding the number of arrays of length `n` with values in the range `[1, m]` such that the array has exactly `k`  cost. The challenge is not only in understanding what constitutes this cost but also in devising an efficient algorithm to count these arrays given the constraints.

**Live Coding & Explaining**

**Approach**

The problem can be tackled with dynamic programming, where we try to build the solution incrementally. We can break down the problem into sub-problems where we consider smaller arrays and try to determine the number of valid arrays we can form given a certain cost and maximum value.

We use the following states:
- `i`: the length of the array.
- `maxNum`: the maximum number in the array.
- `cost`: the cost of the array.

We define `dp[i][maxNum][cost]` as the number of arrays of length `i` with a maximum value of `maxNum` and a cost of `cost`. To compute this, we consider two cases:

1. The last number added to the array isn\'t a new maximum. In this case, it can be any number from 1 to `maxNum`, and the cost remains unchanged.
2. The last number added is a new maximum. Here, the previous maximum could be any number from 1 to `maxNum - 1`, and the cost decreases by 1 since we\'ve added a new maximum.

However, summing over possible maximums for each state would be inefficient. To accelerate this, we introduce a prefix sum array that keeps track of the sum of valid arrays for a given cost up to the current maximum.

**Complexity**

- **Time complexity:** $$O(n \\times m \\times k)$$
    The main loop iterates `n` times. For each iteration, we consider `m` possible maximum values and `k` possible costs, making the time complexity cubic.

- **Space complexity:** $$O(m \\times k)$$
    We use two 2D arrays, `dp` and `prefix`, each of size $$m \\times k$$, and two other arrays, `prevDp` and `prevPrefix`, for storing the previous state. Hence, the space complexity is quadratic.

**Performance**

| Language  | Execution Time (ms) | Memory Usage (MB) |
|-----------|---------------------|-------------------|
| Go        | 3                   | 2.4               |
| Rust      | 3                   | 2.2               |
| Java      | 9                   | 39.2              |
| C++       | 16                  | 7.4               |
| C#        | 26                  | 26.8              |
| PHP       | 45                  | 19.9              |
| JavaScript| 94                  | 49.4              |
| Python3   | 153                 | 16.8              |

**Why does it work?**

The approach works because at each stage we\'re considering all possible ways an array can be formed based on its last element. We\'re effectively breaking down the problem into smaller subproblems (smaller arrays) and using solutions to these subproblems to build solutions to larger ones.

**Logic behind the solution**

The logic is rooted in dynamic programming, where we leverage previously computed results to avoid redundant computations. The introduction of the prefix sum array is a common optimization technique in dynamic programming to quickly sum up results from prior states.

**Naive vs. Optimized version**

The naive approach would involve brute-forcing every possible array, calculating the cost for each one, and checking if it matches the desired cost. This approach would be factorial in time complexity and thus infeasible.

Our current solution, on the other hand, is much more optimized. It avoids redundant calculations by storing and reusing prior results in the `dp` and `prefix` tables.

**What we learned?**

- **Problem Decomposition:** We learned how to break down a seemingly complex problem into smaller, more manageable subproblems.

- **Dynamic Programming:** This problem reinforced the utility of dynamic programming in solving problems where subproblems overlap.

- **Optimization:** The use of prefix sums showcased how to optimize certain operations in dynamic programming to improve efficiency.

_Explanation source: [original post](https://leetcode.com/problems/build-array-where-you-can-find-the-maximum-exactly-k-comparisons/solutions/4139874/)_

```java
import java.util.*;

public class Solution1420_BuildArrayWhereYouCanFindTheMaximumExactlyKComparisons {
    public int numOfArrays(int n, int m, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1420_BuildArrayWhereYouCanFindTheMaximumExactlyKComparisonsTest.java`](../../../../../../test/java/leetcode/dp/lc_1420_build_array_where_you_can_find_the_maximum_exactly_k_compariso/java/Solution1420_BuildArrayWhereYouCanFindTheMaximumExactlyKComparisonsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
