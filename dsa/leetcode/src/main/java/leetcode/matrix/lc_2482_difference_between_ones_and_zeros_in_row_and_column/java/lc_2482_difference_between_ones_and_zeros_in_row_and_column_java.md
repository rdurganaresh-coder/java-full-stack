<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2482 — Difference Between Ones and Zeros in Row and Column

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2482** | 🟡 Medium | Array, Matrix, Simulation | [`Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach1.java`](./Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach1.java) · [`Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach2.java`](./Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach2.java) | [Open Problem](https://leetcode.com/problems/difference-between-ones-and-zeros-in-row-and-column/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** `m x n` binary matrix `grid`.

A **0-indexed** `m x n` difference matrix `diff` is created with the following procedure:

  * Let the number of ones in the `i^th` row be `onesRow_i`.
  * Let the number of ones in the `j^th` column be `onesCol_j`.
  * Let the number of zeros in the `i^th` row be `zerosRow_i`.
  * Let the number of zeros in the `j^th` column be `zerosCol_j`.
  * `diff[i][j] = onesRow_i + onesCol_j - zerosRow_i - zerosCol_j`



Return _the difference matrix_`diff`.

**Example 1:**

![](./images/lc_2482_difference_between_ones_and_zeros_in_row_and_column_img1.png)
    
    
    **Input:** grid = [[0,1,1],[1,0,1],[0,0,1]]
    **Output:** [[0,0,4],[0,0,4],[-2,-2,2]]
    **Explanation:**
    - diff[0][0] = onesRow_0 + onesCol_0 - zerosRow_0 - zerosCol_0 = 2 + 1 - 1 - 2 = 0 
    - diff[0][1] = onesRow_0 + onesCol_1 - zerosRow_0 - zerosCol_1 = 2 + 1 - 1 - 2 = 0 
    - diff[0][2] = onesRow_0 + onesCol_2 - zerosRow_0 - zerosCol_2 = 2 + 3 - 1 - 0 = 4 
    - diff[1][0] = onesRow_1 + onesCol_0 - zerosRow_1 - zerosCol_0 = 2 + 1 - 1 - 2 = 0 
    - diff[1][1] = onesRow_1 + onesCol_1 - zerosRow_1 - zerosCol_1 = 2 + 1 - 1 - 2 = 0 
    - diff[1][2] = onesRow_1 + onesCol_2 - zerosRow_1 - zerosCol_2 = 2 + 3 - 1 - 0 = 4 
    - diff[2][0] = onesRow_2 + onesCol_0 - zerosRow_2 - zerosCol_0 = 1 + 1 - 2 - 2 = -2
    - diff[2][1] = onesRow_2 + onesCol_1 - zerosRow_2 - zerosCol_1 = 1 + 1 - 2 - 2 = -2
    - diff[2][2] = onesRow_2 + onesCol_2 - zerosRow_2 - zerosCol_2 = 1 + 3 - 2 - 0 = 2
    

**Example 2:**

![](./images/lc_2482_difference_between_ones_and_zeros_in_row_and_column_img2.png)
    
    
    **Input:** grid = [[1,1,1],[1,1,1]]
    **Output:** [[5,5,5],[5,5,5]]
    **Explanation:**
    - diff[0][0] = onesRow_0 + onesCol_0 - zerosRow_0 - zerosCol_0 = 3 + 2 - 0 - 0 = 5
    - diff[0][1] = onesRow_0 + onesCol_1 - zerosRow_0 - zerosCol_1 = 3 + 2 - 0 - 0 = 5
    - diff[0][2] = onesRow_0 + onesCol_2 - zerosRow_0 - zerosCol_2 = 3 + 2 - 0 - 0 = 5
    - diff[1][0] = onesRow_1 + onesCol_0 - zerosRow_1 - zerosCol_0 = 3 + 2 - 0 - 0 = 5
    - diff[1][1] = onesRow_1 + onesCol_1 - zerosRow_1 - zerosCol_1 = 3 + 2 - 0 - 0 = 5
    - diff[1][2] = onesRow_1 + onesCol_2 - zerosRow_1 - zerosCol_2 = 3 + 2 - 0 - 0 = 5
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 10^5`
  * `1 <= m * n <= 10^5`
  * `grid[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach1.java`](./Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal is to create a difference matrix `diff`, where each element `diff[i][j]` is calculated based on the number of ones and zeros in the corresponding row and column of the original matrix `grid`. The formula for each element is:

***`diff[i][j]=onesRow[i]+onesCol[j]\u2212zerosRow[i]\u2212zerosCol[j]`***

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize arrays `rowOnes` and `colOnes` to store the count of ones in each row and each column, respectively.
2. Traverse the `grid` matrix to populate the `rowOnes` and `colOnes` arrays.
3. Iterate through the `grid` matrix again and calculate each element of the `diff` matrix using the provided formula.
4. Update each element of the `grid` matrix with the calculated difference.
5. Return the modified `grid` matrix as the resulting `diff`.

**Complexity**

- Time complexity: `O(m x n)`, where \\(m\\) is the number of rows and \\(n\\) is the number of columns in the `grid` matrix.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: `(O(m + n)` for the `rowOnes` and `colOnes` arrays.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/difference-between-ones-and-zeros-in-row-and-column/solutions/4401899/)_

```java
import java.util.*;

public class Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach1 {
  public int[][] onesMinusZeros(int[][] grid) {
    int m = grid.length;
    int n = grid[0].length;

    int[] onesRow = new int[m];
    int[] onesCol = new int[n];

    Arrays.fill(onesRow, 0);
    Arrays.fill(onesCol, 0);

    for (int i = 0; i < m; i++) {
      for (int j = 0; j < n; j++) {
        onesRow[i] += grid[i][j];
        onesCol[j] += grid[i][j];
      }
    }

    int[][] diff = new int[m][n];
    for (int i = 0; i < m; i++) {
      for (int j = 0; j < n; j++) {
        diff[i][j] = 2 * onesRow[i] + 2 * onesCol[j] - n - m;
      }
    }

    return diff;
  }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach2.java`](./Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach2.java)

```java
import java.util.*;

public class Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach2 {
    public int[][] onesMinusZeros(int[][] grid) {
        int r = grid.length, c = grid[0].length;
        int[] onesRow = new int[r];
        int[] onesCol = new int[c];

        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                onesRow[i] += grid[i][j];
                onesCol[j] += grid[i][j];
            }
        }

        int[][] res = new int[r][c];
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                int no = 2 * onesRow[i] + 2 * onesCol[j] - r - c;
                res[i][j] = no;
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2482_difference_between_ones_and_zeros_in_row_and_column/java/Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach1Test.java)
- [`Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2482_difference_between_ones_and_zeros_in_row_and_column/java/Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
