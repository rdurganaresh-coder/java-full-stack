<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3546 — Equal Sum Grid Partition I

### *Matrices & Grids · Array, Matrix, Enumeration, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3546** | 🟡 Medium | Array, Matrix, Enumeration, Prefix Sum | [`Solution3546_EqualSumGridPartitionI_Approach1.java`](./Solution3546_EqualSumGridPartitionI_Approach1.java) · [`Solution3546_EqualSumGridPartitionI_Approach2.java`](./Solution3546_EqualSumGridPartitionI_Approach2.java) · [`Solution3546_EqualSumGridPartitionI_Approach3.java`](./Solution3546_EqualSumGridPartitionI_Approach3.java) | [Open Problem](https://leetcode.com/problems/equal-sum-grid-partition-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` matrix `grid` of positive integers. Your task is to determine if it is possible to make **either one horizontal or one vertical cut** on the grid such that:

  * Each of the two resulting sections formed by the cut is **non-empty**.
  * The sum of the elements in both sections is **equal**.



Return `true` if such a partition exists; otherwise return `false`.

**Example 1:**

**Input:** grid = [[1,4],[2,3]]

**Output:** true

**Explanation:**

![](./images/lc_3546_equal_sum_grid_partition_i_img1.png)![](./images/lc_3546_equal_sum_grid_partition_i_img2.jpg)

A horizontal cut between row 0 and row 1 results in two non-empty sections, each with a sum of 5. Thus, the answer is `true`.

**Example 2:**

**Input:** grid = [[1,3],[2,4]]

**Output:** false

**Explanation:**

No horizontal or vertical cut results in two non-empty sections with equal sums. Thus, the answer is `false`.

**Constraints:**

  * `1 <= m == grid.length <= 10^5`
  * `1 <= n == grid[i].length <= 10^5`
  * `2 <= m * n <= 10^5`
  * `1 <= grid[i][j] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3546_EqualSumGridPartitionI_Approach1.java`](./Solution3546_EqualSumGridPartitionI_Approach1.java)

```java
import java.util.*;

public class Solution3546_EqualSumGridPartitionI_Approach1 {

    public boolean canPartitionGrid(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        long[][] sum = new long[m + 1][n + 1];
        long total = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                sum[i + 1][j + 1] =
                    sum[i + 1][j] + sum[i][j + 1] - sum[i][j] + grid[i][j];
                total += grid[i][j];
            }
        }
        for (int i = 0; i < m - 1; i++) {
            if (total == sum[i + 1][n] * 2) {
                return true;
            }
        }
        for (int i = 0; i < n - 1; i++) {
            if (total == sum[m][i + 1] * 2) {
                return true;
            }
        }
        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3546_EqualSumGridPartitionI_Approach2.java`](./Solution3546_EqualSumGridPartitionI_Approach2.java)

```java
import java.util.*;

public class Solution3546_EqualSumGridPartitionI_Approach2 {

    public boolean canPartitionGrid(int[][] grid) {
        long total = 0;
        int m = grid.length;
        int n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                total += grid[i][j];
            }
        }
        for (int k = 0; k < 2; k++) {
            long sum = 0;
            m = grid.length;
            n = grid[0].length;
            for (int i = 0; i < m - 1; i++) {
                for (int j = 0; j < n; j++) {
                    sum += grid[i][j];
                }
                if (sum * 2 == total) {
                    return true;
                }
            }
            grid = rotation(grid);
        }
        return false;
    }

    public int[][] rotation(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] tmp = new int[n][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                tmp[j][m - 1 - i] = grid[i][j];
            }
        }
        return tmp;
    }
}
```

### 💡 Approach 3: || ALL LANGUAGE SOLUTION || C++ / Java / Python / Rust / Go / JS / TS / C / C# / kotlin / Swift || — [`Solution3546_EqualSumGridPartitionI_Approach3.java`](./Solution3546_EqualSumGridPartitionI_Approach3.java)

#### 📝 Explanation

**If this solution helped you, please consider upvoting.**

**Have a nice day.**

_Explanation source: [original post](https://leetcode.com/problems/equal-sum-grid-partition-i/solutions/7689721/)_

```java
import java.util.*;

public class Solution3546_EqualSumGridPartitionI_Approach3 {
    public boolean canPartitionGrid(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        long total = 0;
        
        for (int[] row : grid)
            for (int x : row)
                total += x;
        
        if ((total & 1) == 1) return false;
        
        long target = total / 2, sum = 0;
        
        for (int i = 0; i < m - 1; i++) {
            for (int j = 0; j < n; j++)
                sum += grid[i][j];
            if (sum == target) return true;
        }
        
        sum = 0;
        
        for (int j = 0; j < n - 1; j++) {
            for (int i = 0; i < m; i++)
                sum += grid[i][j];
            if (sum == target) return true;
        }
        
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3546_EqualSumGridPartitionI_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3546_equal_sum_grid_partition_i/java/Solution3546_EqualSumGridPartitionI_Approach1Test.java)
- [`Solution3546_EqualSumGridPartitionI_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3546_equal_sum_grid_partition_i/java/Solution3546_EqualSumGridPartitionI_Approach2Test.java)
- [`Solution3546_EqualSumGridPartitionI_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_3546_equal_sum_grid_partition_i/java/Solution3546_EqualSumGridPartitionI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
