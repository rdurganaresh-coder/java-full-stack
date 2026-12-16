[← Back to Binary Search](../../README.md)

# 🧩 #3288 — Length of the Longest Increasing Path (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3288_LengthOfTheLongestIncreasingPath_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3288_length_of_the_longest_increasing_path/Solution3288_LengthOfTheLongestIncreasingPath_Approach1_test.py) · [`Solution3288_LengthOfTheLongestIncreasingPath_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3288_length_of_the_longest_increasing_path/Solution3288_LengthOfTheLongestIncreasingPath_Approach2_test.py)

### 🐍 Python 1: 🚀 [Java/C++/Python] Clean O(N log N) Point Partitioning & 2D LIS | Russian Doll Technique — [`Solution3288_LengthOfTheLongestIncreasingPath_Approach1.py`](./Solution3288_LengthOfTheLongestIncreasingPath_Approach1.py)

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

```python
class Solution3288_LengthOfTheLongestIncreasingPath_Approach1:
    def maxPathLength(self, coordinates: List[List[int]], k: int) -> int:
        kx, ky = coordinates[k]
        left = [p for p in coordinates if p[0] < kx and p[1] < ky]
        right = [p for p in coordinates if p[0] > kx and p[1] > ky]

        def get_lis(pts: list[list[int]]) -> int:
            if not pts:
                return 0

            pts.sort(key=lambda p: (p[0], -p[1]))
            tails = []
            for _, y in pts:
                idx = bisect.bisect_left(tails, y)
                if idx == len(tails):
                    tails.append(y)
                else:
                    tails[idx] = y
            return len(tails)

        return 1 + get_lis(left) + get_lis(right)
```

### 🐍 Python 2: Python (Simple Binary Search) — [`Solution3288_LengthOfTheLongestIncreasingPath_Approach2.py`](./Solution3288_LengthOfTheLongestIncreasingPath_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/length-of-the-longest-increasing-path/solutions/7517238/)_

```python
class Solution3288_LengthOfTheLongestIncreasingPath_Approach2:
    def maxPathLength(self, coordinates, k):
        n = len(coordinates)

        less, greater = [], []

        for i in range(n):
            if coordinates[i][0] < coordinates[k][0] and coordinates[i][1] < coordinates[k][1]:
                less.append(coordinates[i])

            if coordinates[i][0] > coordinates[k][0] and coordinates[i][1] > coordinates[k][1]:
                greater.append(coordinates[i])


        def function(result):
            result.sort(key = lambda x: (x[0],-x[1]))

            ans = [r[1] for r in result]

            res = []

            for i in ans:
                idx = bisect.bisect_left(res,i)

                if idx == len(res):
                    res.append(i)
                else:
                    res[idx] = i 

            return len(res)

        return function(less) + function(greater) + 1
```
