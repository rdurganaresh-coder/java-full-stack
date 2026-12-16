<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2132 — Stamping the Grid

### *Matrices & Grids · Array, Greedy, Matrix, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2132** | 🔴 Hard | Array, Greedy, Matrix, Prefix Sum | [`Solution2132_StampingTheGrid.java`](./Solution2132_StampingTheGrid.java) | [Open Problem](https://leetcode.com/problems/stamping-the-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` binary matrix `grid` where each cell is either `0` (empty) or `1` (occupied).

You are then given stamps of size `stampHeight x stampWidth`. We want to fit the stamps such that they follow the given **restrictions** and **requirements** :

  1. Cover all the **empty** cells.
  2. Do not cover any of the **occupied** cells.
  3. We can put as **many** stamps as we want.
  4. Stamps can **overlap** with each other.
  5. Stamps are not allowed to be **rotated**.
  6. Stamps must stay completely **inside** the grid.



Return `true` _if it is possible to fit the stamps while following the given restrictions and requirements. Otherwise, return_ `false`.

**Example 1:**

![](./images/lc_2132_stamping_the_grid_img1.png)
    
    
    **Input:** grid = [[1,0,0,0],[1,0,0,0],[1,0,0,0],[1,0,0,0],[1,0,0,0]], stampHeight = 4, stampWidth = 3
    **Output:** true
    **Explanation:** We have two overlapping stamps (labeled 1 and 2 in the image) that are able to cover all the empty cells.
    

**Example 2:**

![](./images/lc_2132_stamping_the_grid_img2.png)
    
    
    **Input:** grid = [[1,0,0,0],[0,1,0,0],[0,0,1,0],[0,0,0,1]], stampHeight = 2, stampWidth = 2 
    **Output:** false 
    **Explanation:** There is no way to fit the stamps onto all the empty cells without the stamps going outside the grid.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[r].length`
  * `1 <= m, n <= 10^5`
  * `1 <= m * n <= 2 * 10^5`
  * `grid[r][c]` is either `0` or `1`.
  * `1 <= stampHeight, stampWidth <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 👍👍 — [`Solution2132_StampingTheGrid.java`](./Solution2132_StampingTheGrid.java)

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

_Explanation source: [original post](https://leetcode.com/problems/stamping-the-grid/solutions/8342977/)_

```java
import java.util.*;

public class Solution2132_StampingTheGrid {
    public boolean possibleToStamp(int[][] grid, int stampHeight, int stampWidth) {
        int m = grid.length;
        int n = grid[0].length;
        
        int[][] pref = new int[m + 1][n + 1];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                pref[i + 1][j + 1] = grid[i][j] + pref[i][j + 1] + pref[i + 1][j] - pref[i][j];
            }
        }
        
        int[][] diff = new int[m + 2][n + 2];
        
        for (int i = 0; i + stampHeight <= m; i++) {
            for (int j = 0; j + stampWidth <= n; j++) {
                int r2 = i + stampHeight;
                int c2 = j + stampWidth;
                
                int countOnes = pref[r2][c2] - pref[i][c2] - pref[r2][j] + pref[i][j];
                
                if (countOnes == 0) {
                    diff[i + 1][j + 1]++;
                    diff[i + 1][c2 + 1]--;
                    diff[r2 + 1][j + 1]--;
                    diff[r2 + 1][c2 + 1]++;
                }
            }
        }

        int[][] cnt = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                cnt[i][j] = diff[i][j] + cnt[i - 1][j] + cnt[i][j - 1] - cnt[i - 1][j - 1];
                if (grid[i - 1][j - 1] == 0 && cnt[i][j] == 0) {
                    return false;
                }
            }
        }
        
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2132_StampingTheGridTest.java`](../../../../../../test/java/leetcode/matrix/lc_2132_stamping_the_grid/java/Solution2132_StampingTheGridTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
