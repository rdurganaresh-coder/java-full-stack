<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1895 — Largest Magic Square

### *Matrices & Grids · Array, Matrix, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1895** | 🟡 Medium | Array, Matrix, Prefix Sum | [`Solution1895_LargestMagicSquare_Approach1.java`](./Solution1895_LargestMagicSquare_Approach1.java) · [`Solution1895_LargestMagicSquare_Approach2.java`](./Solution1895_LargestMagicSquare_Approach2.java) · [`Solution1895_LargestMagicSquare_Approach3.java`](./Solution1895_LargestMagicSquare_Approach3.java) | [Open Problem](https://leetcode.com/problems/largest-magic-square/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A `k x k` **magic square** is a `k x k` grid filled with integers such that every row sum, every column sum, and both diagonal sums are **all equal**. The integers in the magic square **do not have to be distinct**. Every `1 x 1` grid is trivially a **magic square**.

Given an `m x n` integer `grid`, return _the**size** (i.e., the side length _`k` _) of the**largest magic square** that can be found within this grid_.

**Example 1:**

![](./images/lc_1895_largest_magic_square_img1.jpg)
    
    
    **Input:** grid = [[7,1,4,5,6],[2,5,1,6,4],[1,5,4,3,2],[1,2,7,3,4]]
    **Output:** 3
    **Explanation:** The largest magic square has a size of 3.
    Every row sum, column sum, and diagonal sum of this magic square is equal to 12.
    - Row sums: 5+1+6 = 5+4+3 = 2+7+3 = 12
    - Column sums: 5+5+2 = 1+4+7 = 6+3+3 = 12
    - Diagonal sums: 5+4+3 = 6+4+2 = 12
    

**Example 2:**

![](./images/lc_1895_largest_magic_square_img2.jpg)
    
    
    **Input:** grid = [[5,1,3,1],[9,3,3,1],[1,3,3,8]]
    **Output:** 2
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 50`
  * `1 <= grid[i][j] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1895_LargestMagicSquare_Approach1.java`](./Solution1895_LargestMagicSquare_Approach1.java)

```java
import java.util.*;

public class Solution1895_LargestMagicSquare_Approach1 {

    public int largestMagicSquare(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        // prefix sum of each row
        int[][] rowsum = new int[m][n];
        for (int i = 0; i < m; ++i) {
            rowsum[i][0] = grid[i][0];
            for (int j = 1; j < n; ++j) {
                rowsum[i][j] = rowsum[i][j - 1] + grid[i][j];
            }
        }
        // prefix sum of each column
        int[][] colsum = new int[m][n];
        for (int j = 0; j < n; ++j) {
            colsum[0][j] = grid[0][j];
            for (int i = 1; i < m; ++i) {
                colsum[i][j] = colsum[i - 1][j] + grid[i][j];
            }
        }

        // enumerate edge lengths from largest to smallest
        for (int edge = Math.min(m, n); edge >= 2; --edge) {
            // enumerate the top-left corner position (i,j) of the square
            for (int i = 0; i + edge <= m; ++i) {
                for (int j = 0; j + edge <= n; ++j) {
                    // the value for each row, column, and diagonal should be calculated (using the first row as a sample)
                    int stdsum =
                        rowsum[i][j + edge - 1] -
                        (j > 0 ? rowsum[i][j - 1] : 0);
                    boolean check = true;
                    // enumerate each row and directly compute the sum using prefix sums
                    for (int ii = i + 1; ii < i + edge; ++ii) {
                        if (
                            rowsum[ii][j + edge - 1] -
                                (j > 0 ? rowsum[ii][j - 1] : 0) !=
                            stdsum
                        ) {
                            check = false;
                            break;
                        }
                    }
                    if (!check) continue;
                    // enumerate each column and directly calculate the sum using prefix sums
                    for (int jj = j; jj < j + edge; ++jj) {
                        if (
                            colsum[i + edge - 1][jj] -
                                (i > 0 ? colsum[i - 1][jj] : 0) !=
                            stdsum
                        ) {
                            check = false;
                            break;
                        }
                    }
                    if (!check) continue;
                    // 两条对角线的和
                    int d1 = 0;
                    int d2 = 0;
                    for (int k = 0; k < edge; ++k) {
                        d1 += grid[i + k][j + k];
                        d2 += grid[i + k][j + edge - 1 - k];
                    }
                    if (d1 == stdsum && d2 == stdsum) {
                        return edge;
                    }
                }
            }
        }
        return 1;
    }
}
```

### 💡 Approach 2: ✅ SIMPLE SOLUTION ✅ ⚡ Time: O(m x n x min(m, n)²) Space: O(1) ⚡✅ EXPLAINED ✅ — [`Solution1895_LargestMagicSquare_Approach2.java`](./Solution1895_LargestMagicSquare_Approach2.java)

#### 📝 Explanation

Primarily coded in `Java`. Time/Space complexity for other codes may vary.

**What this code does?**

> 1. Checks whether a `side × side` subgrid starting at `(i, j)` can be a magic square.
> 1. Computes the sum of the first row and treats it as the reference sum.
> 1. Verifies that every row in the subgrid has the same sum.
> 1. Verifies that every column in the subgrid has the same sum.
> 1. Computes the main diagonal sum (top-left → bottom-right) and compares it with the reference sum.
> 1. Computes the anti-diagonal sum (top-right → bottom-left) and compares it with the reference sum.
> 1. Returns `false` immediately if any row, column, or diagonal sum differs.
> 1. Returns `true` only if all sums match exactly.
> 1. Uses only constant extra space and does not modify the grid.

_Explanation source: [original post](https://leetcode.com/problems/largest-magic-square/solutions/7503429/)_

```java
import java.util.*;

public class Solution1895_LargestMagicSquare_Approach2 {
    public int largestMagicSquare(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int side = Math.min(m,n);

        while(side > 0){
            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    if(i+side<=m && j+side<=n){
                        if(isValid(grid,m,n,i,j,side))return side;
                    }
                }
            }
            side--;
        }

        return 0;
    }

    private boolean isValid(int[][] grid, int m, int n, int i, int j, int side) {
        int sum = 0;

        // rows
        for (int x = i; x < i + side; x++) {
            int summ = 0;
            for (int y = j; y < j + side; y++) {
                summ += grid[x][y];
            }
            if (x == i) sum = summ;
            else if (sum != summ) return false;
        }

        // columns
        for (int x = j; x < j + side; x++) {
            int summ = 0;
            for (int y = i; y < i + side; y++) {
                summ += grid[y][x];
            }
            if (sum != summ) return false;
        }

        // main diagonal
        int summ = 0;
        for (int k = 0; k < side; k++) {
            summ += grid[i + k][j + k];
        }
        if (sum != summ) return false;

        // anti-diagonal
        summ = 0;
        for (int k = 0; k < side; k++) {
            summ += grid[i + k][j + side - 1 - k];
        }
        if (sum != summ) return false;

        return true;
    }

}
```

### 💡 Approach 3: Tired of Scrolling Solutions? Read This One Last Time 😎 — [`Solution1895_LargestMagicSquare_Approach3.java`](./Solution1895_LargestMagicSquare_Approach3.java)

#### 📝 Explanation

**💎This is a classic Prefix Sum + Pruning Based Matrix Problem**

**🧩 Overview**

**😎 Think Like**

**☝️ Lets Visualise**

---
**Algorithm (Prefix Sum + Greedy Pruning)**

1️⃣ Build prefix sums for each row
2️⃣ Build prefix sums for each column
3️⃣ Iterate each cell as top-left corner
4️⃣ Try square sizes from large → small
5️⃣ Validate rows, columns, diagonals
6️⃣ Store maximum size found

---

---
**⏱ Complexity Analysis**

Time Complexity: O(N³)
Space Complexity: O(N²)

---
Even Iron Man failed hundreds of times before building the suit.
Keep solving — one day your “bugs” become your superpower 💪

If this solution saved even 10 minutes of your day — please connect with me on LinkedIn 🤝

🅾 Instagram: anupsingh5831

🔥 Let’s grow together!

_Explanation source: [original post](https://leetcode.com/problems/largest-magic-square/solutions/7503365/)_

```java
import java.util.*;

public class Solution1895_LargestMagicSquare_Approach3 {

    public int largestMagicSquare(int[][] mat) {
        int R = mat.length;
        int C = mat[0].length;

        // Row prefix sums
        int[][] rowSum = new int[R][C];
        for (int r = 0; r < R; r++) {
            rowSum[r][0] = mat[r][0];
            for (int c = 1; c < C; c++) {
                rowSum[r][c] = rowSum[r][c - 1] + mat[r][c];
            }
        }

        // Column prefix sums
        int[][] colSum = new int[R][C];
        for (int c = 0; c < C; c++) {
            colSum[0][c] = mat[0][c];
            for (int r = 1; r < R; r++) {
                colSum[r][c] = colSum[r - 1][c] + mat[r][c];
            }
        }

        int maxSize = 1;

        // Try every cell as top-left
        for (int r = 0; r < R; r++) {
            for (int c = 0; c < C; c++) {
                int maxPossible = Math.min(R - r, C - c);

                // Try bigger squares first
                for (int size = maxPossible; size > maxSize; size--) {
                    if (isMagic(r, c, size, mat, rowSum, colSum)) {
                        maxSize = size;
                        break;
                    }
                }
            }
        }
        return maxSize;
    }

    private boolean isMagic(
            int sr, int sc, int size,
            int[][] mat, int[][] rowSum, int[][] colSum) {

        // Target sum from first row
        int target = rowSum[sr][sc + size - 1]
                   - (sc > 0 ? rowSum[sr][sc - 1] : 0);

        // Check rows
        for (int r = sr; r < sr + size; r++) {
            int sum = rowSum[r][sc + size - 1]
                    - (sc > 0 ? rowSum[r][sc - 1] : 0);
            if (sum != target) return false;
        }

        // Check columns
        for (int c = sc; c < sc + size; c++) {
            int sum = colSum[sr + size - 1][c]
                    - (sr > 0 ? colSum[sr - 1][c] : 0);
            if (sum != target) return false;
        }

        // Main diagonal
        int d1 = 0;
        for (int k = 0; k < size; k++)
            d1 += mat[sr + k][sc + k];
        if (d1 != target) return false;

        // Anti-diagonal
        int d2 = 0;
        for (int k = 0; k < size; k++)
            d2 += mat[sr + size - 1 - k][sc + k];

        return d2 == target;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1895_LargestMagicSquare_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1895_largest_magic_square/java/Solution1895_LargestMagicSquare_Approach1Test.java)
- [`Solution1895_LargestMagicSquare_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1895_largest_magic_square/java/Solution1895_LargestMagicSquare_Approach2Test.java)
- [`Solution1895_LargestMagicSquare_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_1895_largest_magic_square/java/Solution1895_LargestMagicSquare_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
