<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1594 — Maximum Non Negative Product in a Matrix

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1594** | 🟡 Medium | Array, Dynamic Programming, Matrix | [`Solution1594_MaximumNonNegativeProductInAMatrix_Approach1.java`](./Solution1594_MaximumNonNegativeProductInAMatrix_Approach1.java) · [`Solution1594_MaximumNonNegativeProductInAMatrix_Approach2.java`](./Solution1594_MaximumNonNegativeProductInAMatrix_Approach2.java) · [`Solution1594_MaximumNonNegativeProductInAMatrix_Approach3.java`](./Solution1594_MaximumNonNegativeProductInAMatrix_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-non-negative-product-in-a-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a `m x n` matrix `grid`. Initially, you are located at the top-left corner `(0, 0)`, and in each step, you can only **move right or down** in the matrix.

Among all possible paths starting from the top-left corner `(0, 0)` and ending in the bottom-right corner `(m - 1, n - 1)`, find the path with the **maximum non-negative product**. The product of a path is the product of all integers in the grid cells visited along the path.

Return the _maximum non-negative product**modulo** _`10^9 + 7`. _If the maximum product is**negative** , return _`-1`.

Notice that the modulo is performed after getting the maximum product.

**Example 1:**

![](./images/lc_1594_maximum_non_negative_product_in_a_matrix_img1.jpg)
    
    
    **Input:** grid = [[-1,-2,-3],[-2,-3,-3],[-3,-3,-2]]
    **Output:** -1
    **Explanation:** It is not possible to get non-negative product in the path from (0, 0) to (2, 2), so return -1.
    

**Example 2:**

![](./images/lc_1594_maximum_non_negative_product_in_a_matrix_img2.jpg)
    
    
    **Input:** grid = [[1,-2,1],[1,-2,1],[3,-4,1]]
    **Output:** 8
    **Explanation:** Maximum non-negative product is shown (1 * 1 * -2 * -4 * 1 = 8).
    

**Example 3:**

![](./images/lc_1594_maximum_non_negative_product_in_a_matrix_img3.jpg)
    
    
    **Input:** grid = [[1,3],[0,-4]]
    **Output:** 0
    **Explanation:** Maximum non-negative product is shown (1 * 0 * -4 = 0).
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 15`
  * `-4 <= grid[i][j] <= 4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1594_MaximumNonNegativeProductInAMatrix_Approach1.java`](./Solution1594_MaximumNonNegativeProductInAMatrix_Approach1.java)

```java
import java.util.*;

public class Solution1594_MaximumNonNegativeProductInAMatrix_Approach1 {

    public int maxProductPath(int[][] grid) {
        final int MOD = 1000000000 + 7;
        int m = grid.length;
        int n = grid[0].length;
        long[][] maxgt = new long[m][n];
        long[][] minlt = new long[m][n];

        maxgt[0][0] = minlt[0][0] = grid[0][0];
        for (int i = 1; i < n; i++) {
            maxgt[0][i] = minlt[0][i] = maxgt[0][i - 1] * grid[0][i];
        }
        for (int i = 1; i < m; i++) {
            maxgt[i][0] = minlt[i][0] = maxgt[i - 1][0] * grid[i][0];
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (grid[i][j] >= 0) {
                    maxgt[i][j] =
                        Math.max(maxgt[i][j - 1], maxgt[i - 1][j]) * grid[i][j];
                    minlt[i][j] =
                        Math.min(minlt[i][j - 1], minlt[i - 1][j]) * grid[i][j];
                } else {
                    maxgt[i][j] =
                        Math.min(minlt[i][j - 1], minlt[i - 1][j]) * grid[i][j];
                    minlt[i][j] =
                        Math.max(maxgt[i][j - 1], maxgt[i - 1][j]) * grid[i][j];
                }
            }
        }
        if (maxgt[m - 1][n - 1] < 0) {
            return -1;
        } else {
            return (int) (maxgt[m - 1][n - 1] % MOD);
        }
    }
}
```

### 💡 Approach 2: beats 100% | using Dynamic programming | Video solution — [`Solution1594_MaximumNonNegativeProductInAMatrix_Approach2.java`](./Solution1594_MaximumNonNegativeProductInAMatrix_Approach2.java)

#### 📝 Explanation

**Intuition**

Steps:
1. store max and min product at each point
2. mx[i][j] is the maximum product from (0,0) to (i,j) and mn[i][j] is the minimum product from (0,0) to (i,j)
3. we can reach to (i,j) from (i-1,j) and (i,j-1)
4. so let's say x = grid[i][j] then
mx[i][j] = max({mx[i-1][j]*x, mn[i-1][j] *x, mx[i][j-1] *x , mn[i][j-1] *x})
mn[i][j] = min({mx[i-1][j]*x, mn[i-1][j] *x, mx[i][j-1] *x , mn[i][j-1] *x})
5. if mx[m-1][n-1]<0 return -1, else return mx[m-1][n-1] % 1000000007

**Please upvote and watch the video for better understanding**

_Explanation source: [original post](https://leetcode.com/problems/maximum-non-negative-product-in-a-matrix/solutions/7682006/)_

```java
import java.util.*;

public class Solution1594_MaximumNonNegativeProductInAMatrix_Approach2 {
    public int maxProductPath(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        long MOD = 1000000007;

        long[][] mx = new long[m][n];
        long[][] mn = new long[m][n];

        mx[0][0] = mn[0][0] = grid[0][0];

        // first row
        for (int j = 1; j < n; j++) {
            mx[0][j] = mn[0][j] = mx[0][j - 1] * grid[0][j];
        }

        // first column
        for (int i = 1; i < m; i++) {
            mx[i][0] = mn[i][0] = mx[i - 1][0] * grid[i][0];
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                long x = grid[i][j];

                long a = mx[i - 1][j] * x;
                long b = mn[i - 1][j] * x;
                long c = mx[i][j - 1] * x;
                long d = mn[i][j - 1] * x;

                mx[i][j] = Math.max(Math.max(a, b), Math.max(c, d));
                mn[i][j] = Math.min(Math.min(a, b), Math.min(c, d));
            }
        }

        long ans = mx[m - 1][n - 1];
        if (ans < 0) return -1;
        return (int)(ans % MOD);
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution1594_MaximumNonNegativeProductInAMatrix_Approach3.java`](./Solution1594_MaximumNonNegativeProductInAMatrix_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**THE ESSENCE OF THE PROBLEM**

We have an **m × n** grid, starting at the top‑left `(0, 0)` and moving only **right** or **down** to reach the bottom‑right `(m‑1, n‑1)`. We multiply all the numbers we visit. Among all possible paths, we want the **largest product that is not negative**. If every product is negative, return `‑1`. Otherwise, return that maximum product **modulo 10⁹ + 7**.

**Key insight:** Because we multiply, the sign flips when we hit a negative number. So the “best” product for a cell might come from the *smallest* (most negative) product of the previous cell, multiplied by a negative current value. That’s why we have to track **both the maximum and the minimum** product reachable at every cell.

---
**EXAMPLES OF WORK**

**💠 **Example 1**

Every possible product is negative → result = `‑1`.

**💠 **Example 2**

One path: `1 → 1 → -2 → -4 → 1` = `1 × 1 × (-2) × (-4) × 1 = 8` (maximum non‑negative).
Output = `8`.

**💠 **Example 3**

Paths:
`1 → 3 → -4` = `‑12` (negative)
`1 → 0 → -4` = `0` (non‑negative)
Maximum non‑negative = `0`.

---

**Why two DP tables?**

Imagine you’re building the answer cell by cell. For any cell `(i, j)`, the only ways to get there are from the top `(i‑1, j)` or from the left `(i, j‑1)`. For each of those two previous cells we have two numbers: the *largest* product and the *smallest* product among all paths leading there.

Now, when we multiply those by the current cell’s value, we get four candidates:

- `max_from_top × current`
- `min_from_top × current`
- `max_from_left × current`
- `min_from_left × current`

From these four, we choose the **new maximum** and the **new minimum** for `(i, j)`. That’s all – by storing both extremes we never lose a possibility.

---

**LINE‑BY‑LINE EXPLANATION OF THE CODE**

**What’s happening here:**
We create two 2D arrays to store, for each cell, the smallest and the largest product among all paths that lead to it. Using `long` because intermediate products can grow large (values up to ±4, up to 15 steps → up to 4¹⁵, which fits in `long` but not in `int`).

---

**First cell:**
At the start, there’s only one path, so both min and max are just the grid’s value.

---

**Edge rows/columns:**
For the top row, you can only arrive from the left. So the only product is the previous cell’s product multiplied by the current cell. Since there’s no choice, both max and min become that single value. Same logic for the first column (only from above).

---

**Main loop:**
We start from `(1,1)` because the first row and column are already set.

---

**Fetching previous extremes:**
We retrieve the two stored values from the top neighbour and the two from the left neighbour.

---

**Four candidates:**
Every combination of previous extreme × current value.

---

**Selecting new extremes:**
The new max for cell `(i,j)` is the largest of the four, and the new min is the smallest.

---

**Store them:**
Now `max_dp[i][j]` and `min_dp[i][j]` are ready to be used by cells below or to the right.

---

**Final step:**
The largest product among all paths is stored in `max_dp` at the bottom‑right corner. If it’s negative, we return `‑1`. Otherwise, we return it modulo `10⁹ + 7` (cast to `int` because the result fits after modulo).

---

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-non-negative-product-in-a-matrix/solutions/7682887/)_

```java
import java.util.*;

public class Solution1594_MaximumNonNegativeProductInAMatrix_Approach3 {
    public int maxProductPath(int[][] grid) {
        int MOD = (int)1e9 + 7;                     // Modulo for the final result
        int m = grid.length, n = grid[0].length;    // Dimensions of the grid

        // Two tables: min_dp and max_dp
        long[][] min_dp = new long[m][n];
        long[][] max_dp = new long[m][n];
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1594_MaximumNonNegativeProductInAMatrix_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1594_maximum_non_negative_product_in_a_matrix/java/Solution1594_MaximumNonNegativeProductInAMatrix_Approach1Test.java)
- [`Solution1594_MaximumNonNegativeProductInAMatrix_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1594_maximum_non_negative_product_in_a_matrix/java/Solution1594_MaximumNonNegativeProductInAMatrix_Approach2Test.java)
- [`Solution1594_MaximumNonNegativeProductInAMatrix_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1594_maximum_non_negative_product_in_a_matrix/java/Solution1594_MaximumNonNegativeProductInAMatrix_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
