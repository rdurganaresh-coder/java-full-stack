<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3165 — Maximum Sum of Subsequence With Non-adjacent Elements

### *Trees & Tries · Array, Divide and Conquer, Dynamic Programming, Segment Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3165** | 🔴 Hard | Array, Divide and Conquer, Dynamic Programming, Segment Tree | [`Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements.java`](./Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements.java) | [Open Problem](https://leetcode.com/problems/maximum-sum-of-subsequence-with-non-adjacent-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` consisting of integers. You are also given a 2D array `queries`, where `queries[i] = [pos_i, x_i]`.

For query `i`, we first set `nums[pos_i]` equal to `x_i`, then we calculate the answer to query `i` which is the **maximum** sum of a subsequence of `nums` where **no two adjacent elements are selected**.

Return the _sum_ of the answers to all queries.

Since the final answer may be very large, return it **modulo** `10^9 + 7`.

A **subsequence** is an array that can be derived from another array by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**

**Input:** nums = [3,5,9], queries = [[1,-2],[0,-3]]

**Output:** 21

**Explanation:**  
After the 1^st query, `nums = [3,-2,9]` and the maximum sum of a subsequence with non-adjacent elements is `3 + 9 = 12`.  
After the 2^nd query, `nums = [-3,-2,9]` and the maximum sum of a subsequence with non-adjacent elements is 9.

**Example 2:**

**Input:** nums = [0,-1], queries = [[0,-5]]

**Output:** 0

**Explanation:**  
After the 1^st query, `nums = [-5,-1]` and the maximum sum of a subsequence with non-adjacent elements is 0 (choosing an empty subsequence).

**Constraints:**

  * `1 <= nums.length <= 5 * 10^4`
  * `-10^5 <= nums[i] <= 10^5`
  * `1 <= queries.length <= 5 * 10^4`
  * `queries[i] == [pos_i, x_i]`
  * `0 <= pos_i <= nums.length - 1`
  * `-10^5 <= x_i <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 [Java] Optimal O(N + Q log N) Segment Tree | House Robber DP | 100% Beat & No -INF — [`Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements.java`](./Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements.java)

#### 📝 Explanation

**Intuition**

Computing the classic **House Robber** Dynamic Programming from scratch for each query requires $\mathcal{O}(N)$ time, causing an overall time complexity of $\mathcal{O}(N \times Q) \approx 50,000 \times 50,000 = 2.5 \times 10^9$ operations and leading to **Time Limit Exceeded (TLE)**.

Because each query is a **point update** (modifying a single element at an index), we can maintain the non-adjacent subsequence DP states inside a **Segment Tree**. Each point update takes $\mathcal{O}(\log N)$, and the answer after each query is available immediately at the root node in $\mathcal{O}(1)$ time.

**Approach**

1. **Segment Tree Node States**: For every segment $[L, R]$, store $4$ states representing boundary constraints:
   - `v00`: Maximum sum where $L$ is **excluded** and $R$ is **excluded**.
   - `v01`: Maximum sum where $L$ is **excluded** and $R$ is **free** (can be included or not).
   - `v10`: Maximum sum where $L$ is **free** and $R$ is **excluded**.
   - `v11`: Maximum sum where both ends are **free** (the global answer for the segment).

2. **Relaxed Merge (Zero Underflow Risk)**:
   Across the boundary between left child $A$ and right child $B$, adjacent elements cannot both be taken. Therefore:
   - `v00 = max(A.v00 + B.v10, A.v01 + B.v00)`
   - `v01 = max(A.v00 + B.v11, A.v01 + B.v01)`
   - `v10 = max(A.v10 + B.v10, A.v11 + B.v00)`
   - `v11 = max(A.v10 + B.v11, A.v11 + B.v01)`
   *All values are guaranteed non-negative ($\ge 0$), eliminating the need for $-\infty$ sentinels.*

3. **Base Case ($L == R$)**:
   - `v00 = 0`, `v01 = 0`, `v10 = 0`
   - `v11 = max(0, val)` (empty subsequence yields 0).

4. **Answer Accumulation**:
   After each point update, add `tree[1][3]` (i.e. `v11` of root) modulo $10^9 + 7$.

**Complexity**

- Time complexity: $$\mathcal{O}(N + Q \log N)$$ — Build takes $\mathcal{O}(N)$ and each query update takes $\mathcal{O}(\log N)$. Total operations $\approx 8 \times 10^5$, running in ~15ms.
- Space complexity: $$\mathcal{O}(N)$$ — Stored in a flat contiguous array of size $4N$.

**Comparison of All Approaches**

| Approach | Time Complexity | Space Complexity | Status |
| :--- | :--- | :--- | :--- |
| Brute Force DP per Query | $\mathcal{O}(N \times Q)$ | $\mathcal{O}(N)$ | TLE ($\approx 2.5 \times 10^9$ ops) |
| Segment Tree + Boundary DP | $\mathcal{O}(N + Q \log N)$ | $\mathcal{O}(N)$ | **Accepted (~15ms)** |

**Java**

**Edge Cases**

- **All elements negative:** Subsequence sum defaults to $0$ (empty subsequence). Handled by `max(0, val)` at leaf initialization.
- **Single element array ($N = 1$):** Leaf node directly functions as the root.
- **Negative query values:** Seamlessly handled without extra branches.

**Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-subsequence-with-non-adjacent-elements/solutions/8505067/)_

```java
import java.util.*;

public class Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements {
    private static final long MOD = 1_000_000_007L;
    private long[][] tree;

    private void merge(int node, int lc, int rc) {
        long a00 = tree[lc][0], a01 = tree[lc][1], a10 = tree[lc][2], a11 = tree[lc][3];
        long b00 = tree[rc][0], b01 = tree[rc][1], b10 = tree[rc][2], b11 = tree[rc][3];

        tree[node][0] = Math.max(a00 + b10, a01 + b00);
        tree[node][1] = Math.max(a00 + b11, a01 + b01);
        tree[node][2] = Math.max(a10 + b10, a11 + b00);
        tree[node][3] = Math.max(a10 + b11, a11 + b01);
    }

    private void build(int node, int l, int r, int[] nums) {
        if (l == r) {
            tree[node][0] = 0L;
            tree[node][1] = 0L;
            tree[node][2] = 0L;
            tree[node][3] = Math.max(0L, (long) nums[l]);
            return;
        }
        int mid = l + (r - l) / 2;
        int lc = 2 * node, rc = 2 * node + 1;
        build(lc, l, mid, nums);
        build(rc, mid + 1, r, nums);
        merge(node, lc, rc);
    }

    private void update(int node, int l, int r, int pos, int val) {
        if (l == r) {
            tree[node][0] = 0L;
            tree[node][1] = 0L;
            tree[node][2] = 0L;
            tree[node][3] = Math.max(0L, (long) val);
            return;
        }
        int mid = l + (r - l) / 2;
        int lc = 2 * node, rc = 2 * node + 1;
        if (pos <= mid) update(lc, l, mid, pos, val);
        else update(rc, mid + 1, r, pos, val);
        merge(node, lc, rc);
    }

    public int maximumSumSubsequence(int[] nums, int[][] queries) {
        int n = nums.length;
        tree = new long[4 * n][4];
        build(1, 0, n - 1, nums);

        long totalSum = 0;
        for (int[] q : queries) {
            update(1, 0, n - 1, q[0], q[1]);
            totalSum = (totalSum + tree[1][3]) % MOD;
        }
        return (int) totalSum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElementsTest.java`](../../../../../../test/java/leetcode/trees/lc_3165_maximum_sum_of_subsequence_with_non_adjacent_elements/java/Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElementsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
