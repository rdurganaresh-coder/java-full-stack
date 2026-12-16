<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1130 — Minimum Cost Tree From Leaf Values

### *Dynamic Programming · Array, Dynamic Programming, Stack, Greedy, Monotonic Stack, Cartesian Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1130** | 🟡 Medium | Array, Dynamic Programming, Stack, Greedy, Monotonic Stack, Cartesian Tree | [`Solution1130_MinimumCostTreeFromLeafValues.java`](./Solution1130_MinimumCostTreeFromLeafValues.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-tree-from-leaf-values/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `arr` of positive integers, consider all binary trees such that:

  * Each node has either `0` or `2` children;
  * The values of `arr` correspond to the values of each **leaf** in an in-order traversal of the tree.
  * The value of each non-leaf node is equal to the product of the largest leaf value in its left and right subtree, respectively.



Among all possible binary trees considered, return _the smallest possible sum of the values of each non-leaf node_. It is guaranteed this sum fits into a **32-bit** integer.

A node is a **leaf** if and only if it has zero children.

**Example 1:**

![](./images/lc_1130_minimum_cost_tree_from_leaf_values_img1.jpg)
    
    
    **Input:** arr = [6,2,4]
    **Output:** 32
    **Explanation:** There are two possible trees shown.
    The first has a non-leaf node sum 36, and the second has non-leaf node sum 32.
    

**Example 2:**

![](./images/lc_1130_minimum_cost_tree_from_leaf_values_img2.jpg)
    
    
    **Input:** arr = [4,11]
    **Output:** 44
    

**Constraints:**

  * `2 <= arr.length <= 40`
  * `1 <= arr[i] <= 15`
  * It is guaranteed that the answer fits into a **32-bit** signed integer (i.e., it is less than 2^31).

---

## ☕ Java Solutions

### 💡 Approach 1: 🌟 Super Easy Explanation 😄 | Beats 100% | Best Solution | 🚀 Recursion → 💡 DP → ⚡ Monotonic Stack — [`Solution1130_MinimumCostTreeFromLeafValues.java`](./Solution1130_MinimumCostTreeFromLeafValues.java)

#### 📝 Explanation

**🌟 Super Easy Explanation 😄 | Beats 100% | Best Solution | 🚀 Recursion → 💡 DP → ⚡ Monotonic Stack**

---

**🌱 Recursion (Brute Force)**

**Intuition**

The problem can be visualized as building a binary tree from an array of leaf values, where each internal node's value is the product of the maximum leaf values in its left and right subtrees.
To minimize the total sum of non-leaf node values, we need to carefully decide how to split the array into left and right parts at each step.
A natural first approach is to try all possible ways to split the array into two parts, compute the cost for each split, and take the minimum.

**Approach**

We use a recursive function `fun(l, h)` that computes the minimum cost of building a tree from the subarray `arr[l...h]`.
- **Base cases**:
  - If `l == h`, we have a single leaf → cost = 0 (no internal node).
  - If `l == h - 1`, we have exactly two leaves → cost = product of the two values.
- **Recursive case**:
  - For every possible split point `i` between `l` and `h`, split into:
    - Left part: `arr[l...i]`
    - Right part: `arr[i+1...h]`
  - Compute:
    - `max1` = maximum value in left part
    - `max2` = maximum value in right part
    - `mergeCost` = `max1 * max2`
    - `totalCost` = `mergeCost` + recursive cost of left + recursive cost of right
  - Take the minimum of `totalCost` over all split points.

We use a helper function `find_max(l, h)` to get the maximum leaf in a given range.

**Complexity**

- Time complexity:
  Finding max in a range takes O(n) and we try O(n) splits for O(n²) subproblems, resulting in **O(n³)** time complexity.
- Space complexity:
  The recursion depth can go up to O(n), so the space complexity is **O(n)** for the recursion stack.

**💡 Recursion + Memoization (Top-Down DP)**

The plain recursion approach tries all possible splits for every subarray and recalculates results multiple times.
Given the constraints (`2 <= arr.length <= 40`), recalculating overlapping subproblems causes the O(n³) recursion to be inefficient.
We can store the results of subarray computations in a DP table to avoid recomputation.

**Approach**

We use the same recursive logic as before by just adding DP memoization to it.

**Optimization**:
We introduce a 2D DP array `dp[l][h]` where:
- `l` = starting index of the subarray
- `h` = ending index of the subarray
- `dp[l][h]` stores the minimum cost of building a tree from `arr[l...h]`.

**Complexity**

- Time complexity: **O(n³)** in the worst case, but much faster in practice due to memoization and only computing each `(l, h)` once.
- Space complexity: **O(n²)** for the DP table + **O(n)** recursion depth.

**📊 Bottom-Up DP**

Instead of solving recursively and using memoization, we can fill the DP table iteratively from smaller subarrays to larger subarrays, which avoids recursion stack usage.

**Approach**

We create a 2D DP table `dp[l][r]` representing the minimum cost for the subarray `arr[l...r]`.
- Initialize base cases:
  - `dp[i][i] = 0` (single element → no cost)
  - `dp[i][i+1] = arr[i] * arr[i+1]` (two elements → one internal node)
- Fill the table from shorter intervals to longer intervals.
- For each `(l, r)`, try all possible splits `i` and take the minimum cost.

**Complexity**

- Time complexity: **O(n³)** (due to the nested loops and `find_max` inside).
- Space complexity: **O(n²)** for the DP table.

**⚡ Most Optimal (Monotonic Stack, O(n))**

**Intuition**

The main cost in the tree comes from multiplying the largest leaves in each split.
To minimize the total sum, we should try to merge smaller values first so that their product is as small as possible.
This can be achieved by maintaining a **monotonic decreasing stack**:
- When we see a new value `a` greater than or equal to the stack top, we pop the smaller element and merge it with the smaller of its two neighbors (either the new value or the element now at the top of the stack).
- This ensures small numbers are multiplied earlier, preventing them from being paired with large numbers later.

**Approach**

1. Initialize a stack with a sentinel value `INT_MAX` to avoid empty checks.
2. Iterate over each value in `arr`:
   - While the top of the stack is less than or equal to the current value:
     - Pop it and add to result: `mid * min(st.top(), current value)`.
   - Push the current value.
3. After processing the array, merge remaining stack elements until only the sentinel is left.
4. The result is the minimal total sum of non-leaf node values.

**Complexity**

- Time complexity: **O(n)** (each element is pushed and popped at most once).
- Space complexity: **O(n)** for the stack.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-tree-from-leaf-values/solutions/7067156/)_

```java
import java.util.*;

public class Solution1130_MinimumCostTreeFromLeafValues {
    int findMax(int l, int h, int[] arr) {
        int maxi = 0;
        for (int i = l; i <= h; i++)
            maxi = Math.max(maxi, arr[i]);
        return maxi;
    }

    int fun(int l, int h, int[] arr) {
        if (l == h) return 0;
        if (l == h - 1) return arr[l] * arr[h];
        int ans = Integer.MAX_VALUE;
        for (int i = l; i < h; i++) {
            int max1 = findMax(l, i, arr);
            int max2 = findMax(i + 1, h, arr);
            int temp = fun(l, i, arr) + fun(i + 1, h, arr);
            ans = Math.min(ans, (max1 * max2) + temp);
        }
        return ans;
    }

    public int mctFromLeafValues(int[] arr) {
        return fun(0, arr.length - 1, arr);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1130_MinimumCostTreeFromLeafValuesTest.java`](../../../../../../test/java/leetcode/dp/lc_1130_minimum_cost_tree_from_leaf_values/java/Solution1130_MinimumCostTreeFromLeafValuesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
