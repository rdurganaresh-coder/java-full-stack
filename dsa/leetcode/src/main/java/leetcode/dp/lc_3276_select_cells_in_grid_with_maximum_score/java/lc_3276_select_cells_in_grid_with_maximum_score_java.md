<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3276 — Select Cells in Grid With Maximum Score

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation, Matrix, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3276** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation, Matrix, Bitmask | [`Solution3276_SelectCellsInGridWithMaximumScore.java`](./Solution3276_SelectCellsInGridWithMaximumScore.java) | [Open Problem](https://leetcode.com/problems/select-cells-in-grid-with-maximum-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D matrix `grid` consisting of positive integers.

You have to select _one or more_ cells from the matrix such that the following conditions are satisfied:

  * No two selected cells are in the **same** row of the matrix.
  * The values in the set of selected cells are **unique**.



Your score will be the **sum** of the values of the selected cells.

Return the **maximum** score you can achieve.

**Example 1:**

**Input:** grid = [[1,2,3],[4,3,2],[1,1,1]]

**Output:** 8

**Explanation:**

![](./images/lc_3276_select_cells_in_grid_with_maximum_score_img1.png)

We can select the cells with values 1, 3, and 4 that are colored above.

**Example 2:**

**Input:** grid = [[8,7,6],[8,3,2]]

**Output:** 15

**Explanation:**

![](./images/lc_3276_select_cells_in_grid_with_maximum_score_img2.png)

We can select the cells with values 7 and 8 that are colored above.

**Constraints:**

  * `1 <= grid.length, grid[i].length <= 10`
  * `1 <= grid[i][j] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 [Java/C++/Python] Optimal O(V * 2^M * M) Bitmask DP | Clean 1024-State Solution — [`Solution3276_SelectCellsInGridWithMaximumScore.java`](./Solution3276_SelectCellsInGridWithMaximumScore.java)

#### 📝 Explanation

**Intuition**

Since the number of rows is small ($M \le 10$) while values are bounded by $100$, tracking row occupancy using a bitmask of $M$ bits ($2^{10} = 1024$ states) is significantly more efficient than tracking values. By iterating through each distinct value $V \in [1, 100]$, we ensure that no value is selected more than once.

**Approach**

1. **Bitmask per Value**: Build `rowMask[v]` storing a bitmask of rows containing value $v$.
2. **DP State**: Let `dp[mask]` be the maximum score achievable using the subset of rows in `mask`.
3. **Transitions**: For each value $v \in [1, 100]$:
   - For every reachable `mask`, iterate over rows $r$ where $v$ appears:
     - If row $r$ is unassigned (`!(mask & (1 << r))`), update:
       $$\text{nextDp}[\text{mask} \mid (1 \ll r)] = \max(\text{nextDp}[\text{mask} \mid (1 \ll r)], \; \text{dp}[\text{mask}] + v)$$
4. The maximum value in `dp` is the answer.

**Complexity**

- Time complexity: $$\mathcal{O}(V \cdot 2^M \cdot M)$$ where $V \le 100, M \le 10$ ($\approx 10^6$ operations, ~3ms).
- Space complexity: $$\mathcal{O}(2^M)$$ for the DP state array.

**Comparison of All Approaches**

| Approach | Time Complexity | Space Complexity | Status |
| :--- | :--- | :--- | :--- |
| Backtracking Search | $\mathcal{O}(M!)$ | $\mathcal{O}(M)$ | TLE |
| Bitmask DP over Values | $\mathcal{O}(V \cdot 2^M \cdot M)$ | $\mathcal{O}(2^M)$ | **Accepted (~3ms)** |

**C++**

**Java**

**Python**

**Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/select-cells-in-grid-with-maximum-score/solutions/8512191/)_

```java
import java.util.*;

public class Solution3276_SelectCellsInGridWithMaximumScore {
    public int maxScore(List<List<Integer>> grid) {
        int m = grid.size(), n = grid.get(0).size();
        int[] rowMask = new int[101];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                rowMask[grid.get(r).get(c)] |= (1 << r);
            }
        }
        int numStates = 1 << m;
        int[] dp = new int[numStates];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int v = 1; v <= 100; v++) {
            if (rowMask[v] == 0) continue;
            int[] nextDp = dp.clone();
            int rowsWithV = rowMask[v];
            for (int mask = 0; mask < numStates; mask++) {
                if (dp[mask] == -1) continue;
                for (int r = 0; r < m; r++) {
                    if ((rowsWithV & (1 << r)) != 0 && (mask & (1 << r)) == 0) {
                        int nextMask = mask | (1 << r);
                        nextDp[nextMask] = Math.max(nextDp[nextMask], dp[mask] + v);
                    }
                }
            }
            dp = nextDp;
        }
        int ans = 0;
        for (int s : dp) ans = Math.max(ans, s);
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3276_SelectCellsInGridWithMaximumScoreTest.java`](../../../../../../test/java/leetcode/dp/lc_3276_select_cells_in_grid_with_maximum_score/java/Solution3276_SelectCellsInGridWithMaximumScoreTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
