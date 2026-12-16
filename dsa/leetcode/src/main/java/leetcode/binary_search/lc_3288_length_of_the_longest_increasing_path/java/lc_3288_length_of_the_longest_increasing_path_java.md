<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3288 — Length of the Longest Increasing Path

### *Binary Search · Array, Binary Search, Sorting, Longest Increasing Subsequence*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3288** | 🔴 Hard | Array, Binary Search, Sorting, Longest Increasing Subsequence | [`Solution3288_LengthOfTheLongestIncreasingPath.java`](./Solution3288_LengthOfTheLongestIncreasingPath.java) | [Open Problem](https://leetcode.com/problems/length-of-the-longest-increasing-path/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D array of integers `coordinates` of length `n` and an integer `k`, where `0 <= k < n`.

`coordinates[i] = [x_i, y_i]` indicates the point `(x_i, y_i)` in a 2D plane.

An **increasing path** of length `m` is defined as a list of points `(x_1, y_1)`, `(x_2, y_2)`, `(x_3, y_3)`, ..., `(x_m, y_m)` such that:

  * `x_i < x_i + 1` and `y_i < y_i + 1` for all `i` where `1 <= i < m`.
  * `(x_i, y_i)` is in the given coordinates for all `i` where `1 <= i <= m`.



Return the **maximum** length of an **increasing path** that contains `coordinates[k]`.

**Example 1:**

**Input:** coordinates = [[3,1],[2,2],[4,1],[0,0],[5,3]], k = 1

**Output:** 3

**Explanation:**

`(0, 0)`, `(2, 2)`, `(5, 3)` is the longest increasing path that contains `(2, 2)`.

**Example 2:**

**Input:** coordinates = [[2,1],[7,0],[5,6]], k = 2

**Output:** 2

**Explanation:**

`(2, 1)`, `(5, 6)` is the longest increasing path that contains `(5, 6)`.

**Constraints:**

  * `1 <= n == coordinates.length <= 10^5`
  * `coordinates[i].length == 2`
  * `0 <= coordinates[i][0], coordinates[i][1] <= 10^9`
  * All elements in `coordinates` are **distinct**.
  * `0 <= k <= n - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 [Java/C++/Python] Clean O(N log N) Point Partitioning & 2D LIS | Russian Doll Technique — [`Solution3288_LengthOfTheLongestIncreasingPath.java`](./Solution3288_LengthOfTheLongestIncreasingPath.java)

#### 📝 Explanation

**💡 Intuition**

We want the longest strictly increasing path that **must include** the target point $P_k = (x_k, y_k)$.
Because strict inequality $P_a < P_k < P_b$ is strictly transitive, any point before $P_k$ must satisfy $x < x_k \land y < y_k$, and any point after $P_k$ must satisfy $x > x_k \land y > y_k$.
The choices before and after $P_k$ are completely independent!
Therefore:
$$\text{Ans} = 1 + \text{LIS}(P < P_k) + \text{LIS}(P > P_k)$$
To compute 2D LIS in $\mathcal{O}(N \log N)$:
Sort points by $x$ ascending and $y$ descending on ties, then run 1D LIS on $y$ via binary search!

**🛠️ Approach**

1. Filter `coordinates` into two subsets:
   - `left`: Points with $x < x_k$ and $y < y_k$.
   - `right`: Points with $x > x_k$ and $y > y_k$.
2. For each subset:
   - Sort primarily by $x$ ascending, secondarily by $y$ descending.
   - Maintain a `tails` array for patience sorting. For each $y$, binary search (`lower_bound`) for its replacement position.
3. Return $1 + \text{LIS}(left) + \text{LIS}(right)$.

**📊 Complexity Analysis**

- Time complexity: $\mathcal{O}(N \log N)$ — Sorting and binary search patience sorting.
- Space complexity: $\mathcal{O}(N)$ auxiliary space.

**⚖️ Comparison of Approaches**

| Approach | Time Complexity | Space Complexity | Status |
| :--- | :--- | :--- | :--- |
| 2D DP / Graph DAG | $\mathcal{O}(N^2)$ | $\mathcal{O}(N)$ | ❌ TLE ($10^{10}$ ops) |
| Segment Tree on 2D Coordinates | $\mathcal{O}(N \log N)$ | $\mathcal{O}(N)$ | ⚠️ Overkill & heavy constants |
| **Point Partitioning + Patience LIS** | **$\mathcal{O}(N \log N)$** | **$\mathcal{O}(N)$** | **✅ Accepted (~35ms, 100%)** |

**💻 Code (C++)**

**💻 Code (Java)**

**💻 Code (Python 3)**

**🌟 Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/length-of-the-longest-increasing-path/solutions/8522923/)_

```java
import java.util.*;

public class Solution3288_LengthOfTheLongestIncreasingPath {
    public int maxPathLength(int[][] coordinates, int k) {
        int kx = coordinates[k][0], ky = coordinates[k][1];
        List<int[]> left = new ArrayList<>();
        List<int[]> right = new ArrayList<>();
        
        for (int[] p : coordinates) {
            if (p[0] < kx && p[1] < ky) left.add(p);
            else if (p[0] > kx && p[1] > ky) right.add(p);
        }
        
        return 1 + getLis(left) + getLis(right);
    }
    
    private int getLis(List<int[]> pts) {
        if (pts.isEmpty()) return 0;
        pts.sort((a, b) -> (a[0] != b[0]) ? Integer.compare(a[0], b[0]) : Integer.compare(b[1], a[1]));
        
        int[] tails = new int[pts.size()];
        int len = 0;
        for (int[] p : pts) {
            int y = p[1], l = 0, r = len - 1, pos = len;
            while (l <= r) {
                int mid = (l + r) >>> 1;
                if (tails[mid] >= y) { pos = mid; r = mid - 1; }
                else l = mid + 1;
            }
            tails[pos] = y;
            if (pos == len) len++;
        }
        return len;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3288_LengthOfTheLongestIncreasingPathTest.java`](../../../../../../test/java/leetcode/binary_search/lc_3288_length_of_the_longest_increasing_path/java/Solution3288_LengthOfTheLongestIncreasingPathTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
