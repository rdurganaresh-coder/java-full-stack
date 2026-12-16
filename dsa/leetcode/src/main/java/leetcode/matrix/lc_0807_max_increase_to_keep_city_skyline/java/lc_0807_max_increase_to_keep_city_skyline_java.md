<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #807 — Max Increase to Keep City Skyline

### *Matrices & Grids · Array, Greedy, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#807** | 🟡 Medium | Array, Greedy, Matrix | [`Solution0807_MaxIncreaseToKeepCitySkyline_Approach1.java`](./Solution0807_MaxIncreaseToKeepCitySkyline_Approach1.java) · [`Solution0807_MaxIncreaseToKeepCitySkyline_Approach2.java`](./Solution0807_MaxIncreaseToKeepCitySkyline_Approach2.java) | [Open Problem](https://leetcode.com/problems/max-increase-to-keep-city-skyline/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a city composed of `n x n` blocks, where each block contains a single building shaped like a vertical square prism. You are given a **0-indexed** `n x n` integer matrix `grid` where `grid[r][c]` represents the **height** of the building located in the block at row `r` and column `c`.

A city's **skyline** is the outer contour formed by all the building when viewing the side of the city from a distance. The **skyline** from each cardinal direction north, east, south, and west may be different.

We are allowed to increase the height of **any number of buildings by any amount** (the amount can be different per building). The height of a `0`-height building can also be increased. However, increasing the height of a building should **not** affect the city's **skyline** from any cardinal direction.

Return _the**maximum total sum** that the height of the buildings can be increased by **without** changing the city's **skyline** from any cardinal direction_.

**Example 1:**

![](./images/lc_0807_max_increase_to_keep_city_skyline_img1.png)
    
    
    **Input:** grid = [[3,0,8,4],[2,4,5,7],[9,2,6,3],[0,3,1,0]]
    **Output:** 35
    **Explanation:** The building heights are shown in the center of the above image.
    The skylines when viewed from each cardinal direction are drawn in red.
    The grid after increasing the height of buildings without affecting skylines is:
    gridNew = [ [8, 4, 8, 7],
                [7, 4, 7, 7],
                [9, 4, 8, 7],
                [3, 3, 3, 3] ]
    

**Example 2:**
    
    
    **Input:** grid = [[0,0,0],[0,0,0],[0,0,0]]
    **Output:** 0
    **Explanation:** Increasing the height of any building will result in the skyline changing.
    

**Constraints:**

  * `n == grid.length`
  * `n == grid[r].length`
  * `2 <= n <= 50`
  * `0 <= grid[r][c] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0807_MaxIncreaseToKeepCitySkyline_Approach1.java`](./Solution0807_MaxIncreaseToKeepCitySkyline_Approach1.java)

```java
import java.util.*;

public class Solution0807_MaxIncreaseToKeepCitySkyline_Approach1 {
    public int maxIncreaseKeepingSkyline(int[][] grid) {
        int N = grid.length;
        int[] rowMaxes = new int[N];
        int[] colMaxes = new int[N];

        for (int r = 0; r < N; ++r)
            for (int c = 0; c < N; ++c) {
                rowMaxes[r] = Math.max(rowMaxes[r], grid[r][c]);
                colMaxes[c] = Math.max(colMaxes[c], grid[r][c]);
        }

        int ans = 0;
        for (int r = 0; r < N; ++r)
            for (int c = 0; c < N; ++c)
                ans += Math.min(rowMaxes[r], colMaxes[c]) - grid[r][c];

        return ans;
    }
}
```

### 💡 Approach 2: Simple observation and implementation | Beats 100% 💯 | All language Codes✅ — [`Solution0807_MaxIncreaseToKeepCitySkyline_Approach2.java`](./Solution0807_MaxIncreaseToKeepCitySkyline_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The skyline from left/right is determined by the maximum of each row.

- The skyline from top/bottom is determined by the maximum of each column.

- To not change the skyline, a building can only be increased to:

- For each cell, calculate how much you can increase it and add to the total sum.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Calculate rowMax[i] — the max of each row.

1. Calculate colMax[j] — the max of each column.

1. For each cell (i, j):

    - The new height = min(rowMax[i], colMax[j])

    - Increase = new height − old height

    - Add the increase to the total.

**Complexity**

- Time complexity: 𝑂(𝑛2)
One pass for row maxes, one for column maxes, and one for computing increases.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: 𝑂(𝑛)
For storing row and column max values.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/max-increase-to-keep-city-skyline/solutions/6901213/)_

```java
import java.util.*;

public class Solution0807_MaxIncreaseToKeepCitySkyline_Approach2 {
    public int maxIncreaseKeepingSkyline(int[][] grid) {
        int n = grid.length;
        int[] rowMax = new int[n];
        int[] colMax = new int[n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                rowMax[i] = Math.max(rowMax[i], grid[i][j]);
                colMax[j] = Math.max(colMax[j], grid[i][j]);
            }

        int sum = 0;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                int increase = Math.min(rowMax[i], colMax[j]) - grid[i][j];
                sum += increase;
            }

        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0807_MaxIncreaseToKeepCitySkyline_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0807_max_increase_to_keep_city_skyline/java/Solution0807_MaxIncreaseToKeepCitySkyline_Approach1Test.java)
- [`Solution0807_MaxIncreaseToKeepCitySkyline_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0807_max_increase_to_keep_city_skyline/java/Solution0807_MaxIncreaseToKeepCitySkyline_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
