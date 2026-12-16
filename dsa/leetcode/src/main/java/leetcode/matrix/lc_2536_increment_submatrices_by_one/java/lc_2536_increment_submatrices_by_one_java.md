<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2536 — Increment Submatrices by One

### *Matrices & Grids · Array, Matrix, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2536** | 🟡 Medium | Array, Matrix, Prefix Sum | [`Solution2536_IncrementSubmatricesByOne_Approach1.java`](./Solution2536_IncrementSubmatricesByOne_Approach1.java) · [`Solution2536_IncrementSubmatricesByOne_Approach2.java`](./Solution2536_IncrementSubmatricesByOne_Approach2.java) · [`Solution2536_IncrementSubmatricesByOne_Approach3.java`](./Solution2536_IncrementSubmatricesByOne_Approach3.java) | [Open Problem](https://leetcode.com/problems/increment-submatrices-by-one/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `n`, indicating that we initially have an `n x n` **0-indexed** integer matrix `mat` filled with zeroes.

You are also given a 2D integer array `query`. For each `query[i] = [row1_i, col1_i, row2_i, col2_i]`, you should do the following operation:

  * Add `1` to **every element** in the submatrix with the **top left** corner `(row1_i, col1_i)` and the **bottom right** corner `(row2_i, col2_i)`. That is, add `1` to `mat[x][y]` for all `row1_i <= x <= row2_i` and `col1_i <= y <= col2_i`.



Return _the matrix_ `mat` _after performing every query._

**Example 1:**

![](./images/lc_2536_increment_submatrices_by_one_img1.png)
    
    
    **Input:** n = 3, queries = [[1,1,2,2],[0,0,1,1]]
    **Output:** [[1,1,0],[1,2,1],[0,1,1]]
    **Explanation:** The diagram above shows the initial matrix, the matrix after the first query, and the matrix after the second query.
    - In the first query, we add 1 to every element in the submatrix with the top left corner (1, 1) and bottom right corner (2, 2).
    - In the second query, we add 1 to every element in the submatrix with the top left corner (0, 0) and bottom right corner (1, 1).
    

**Example 2:**

![](./images/lc_2536_increment_submatrices_by_one_img2.png)
    
    
    **Input:** n = 2, queries = [[0,0,1,1]]
    **Output:** [[1,1],[1,1]]
    **Explanation:** The diagram above shows the initial matrix and the matrix after the first query.
    - In the first query we add 1 to every element in the matrix.
    

**Constraints:**

  * `1 <= n <= 500`
  * `1 <= queries.length <= 10^4`
  * `0 <= row1_i <= row2_i < n`
  * `0 <= col1_i <= col2_i < n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2536_IncrementSubmatricesByOne_Approach1.java`](./Solution2536_IncrementSubmatricesByOne_Approach1.java)

```java
import java.util.*;

public class Solution2536_IncrementSubmatricesByOne_Approach1 {

    public int[][] rangeAddQueries(int n, int[][] queries) {
        int[][] diff = new int[n + 1][n + 1];
        for (int[] q : queries) {
            int row1 = q[0];
            int col1 = q[1];
            int row2 = q[2];
            int col2 = q[3];
            diff[row1][col1] += 1;
            diff[row2 + 1][col1] -= 1;
            diff[row1][col2 + 1] -= 1;
            diff[row2 + 1][col2 + 1] += 1;
        }

        int[][] mat = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int x1 = (i == 0) ? 0 : mat[i - 1][j];
                int x2 = (j == 0) ? 0 : mat[i][j - 1];
                int x3 = (i == 0 || j == 0) ? 0 : mat[i - 1][j - 1];
                mat[i][j] = diff[i][j] + x1 + x2 - x3;
            }
        }
        return mat;
    }
}
```

### 💡 Approach 2: ☠️ Super Duper Easy Solution ☠️ || Difference Array Technique 🔥🔥 — [`Solution2536_IncrementSubmatricesByOne_Approach2.java`](./Solution2536_IncrementSubmatricesByOne_Approach2.java)

#### 📝 Explanation

**Note**

This question becomes very easy once you understand the difference array technique, because it allows you to apply range updates efficiently using only start and end markers followed by a prefix sum.
**Intuition**

We need to apply multiple +1 updates on sub-rectangles of an n x n grid.
If we try to update each cell inside every query directly, it becomes O(q * n²) — too slow.

So we use the 2D version of a difference array.

Then run prefix sums on all rows to form the final matrix.

**Approach**

Create a 2D diff array.

For each query [r1, c1, r2, c2]:

We loop from row r1 to row r2.

On each row:

Add +1 at diff[row][c1] → start of increment

Add -1 at diff[row][c2 + 1] (if inside the grid) → end of increment
This ensures only columns c1 to c2 get incremented.

That's what we do in 1D difference array but applied row-wise.

For each row, run a prefix sum:
diff[i][j] += diff[i][j - 1];

This spreads the increments across the row and produces the final values.

Return the diff array as the final matrix.

**Complexity**

- Time complexity:
Processing queries: at most n rows per query → O(q * n)
Prefix sum on the whole matrix → O(n²)
Total: O(q*n + n²)

- Space complexity:
O(n²) for the 2D diff array we created.

_Explanation source: [original post](https://leetcode.com/problems/increment-submatrices-by-one/solutions/7347730/)_

```java
import java.util.*;

public class Solution2536_IncrementSubmatricesByOne_Approach2 {
    public int[][] rangeAddQueries(int n, int[][] queries) {
        int[][] diff = new int[n][n];
        
        for(int[] q : queries){// diff array
            int row1 = q[0];
            int col1 = q[1];
            int row2 = q[2];
            int col2 = q[3];

            for(int i=row1;i<=row2;i++){
                diff[i][col1] += 1;
                if(col2+1 < n) diff[i][col2+1] -= 1;
            }
        }
        for(int i=0;i<n;i++){ // prefix sum row wise
            for(int j=1;j<n;j++){
                diff[i][j] += diff[i][j-1];
            }
        }

        return diff;
    }
}
```

### 💡 Approach 3: ⚡️Solution of the Day || 🎯96.92% Beats ||💤All in One Solution — [`Solution2536_IncrementSubmatricesByOne_Approach3.java`](./Solution2536_IncrementSubmatricesByOne_Approach3.java)

#### 📝 Explanation

**Intuition**

1. Instead of updating millions of cells, update four corners.

1. Use 2D difference arrays to record how updates start/end.

1. Use 2D prefix sums to convert those signals into actual increments.

1. Dramatically faster than brute force.

**Approach**

**1.The Efficient Trick: 2D Difference Array**

- Instead of updating every cell, mark only the corners of each rectangular update.

**Why it works**

A difference array lets you say:

"Start adding +1 from here onward"
"Stop adding +1 after this boundary"

For a rectangle (r1, c1) → (r2, c2):

| Position              | Meaning                        |
| --------------------- | ------------------------------ |
| diff[r1][c1] += 1     | start adding +1 in this region |
| diff[r2+1][c1] -= 1   | stop vertical propagation      |
| diff[r1][c2+1] -= 1   | stop horizontal propagation    |
| diff[r2+1][c2+1] += 1 | cancel the double negative     |

After placing these 4 markers, the diff array contains all “start” and “stop” signals.

**2.Build the Final Matrix using 2D Prefix Sum**

- To convert the diff array back to the actual matrix:

- For each cell (i, j):

- This is the standard 2D prefix sum relation.

- The prefix summation spreads the “start adding here” signals through the matrix and produces the final result.

**Complexity**

- Time complexity:
O(q + n²)

- Space complexity:
O(n²)

_Explanation source: [original post](https://leetcode.com/problems/increment-submatrices-by-one/solutions/7347648/)_

```java
import java.util.*;

public class Solution2536_IncrementSubmatricesByOne_Approach3 {
    public int[][] rangeAddQueries(int n, int[][] Q) {
        int[][] res = new int[n][n];
        for (var q : Q) {
            int r0 = q[0], c0 = q[1], r1 = q[2]+1, c1 = q[3]+1;
            res[r0][c0]++;
            if (c1 < n) res[r0][c1]--;
            if (r1 < n) {
                res[r1][c0]--;
                if (c1 < n) res[r1][c1]++;
            }
        }

        for (int i = 0; i < n; i++) for (int j = 1; j < n; j++)
            res[i][j] += res[i][j-1];

        for (int i = 1; i < n; i++) for (int j = 0; j < n; j++)
            res[i][j] += res[i-1][j];

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2536_IncrementSubmatricesByOne_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2536_increment_submatrices_by_one/java/Solution2536_IncrementSubmatricesByOne_Approach1Test.java)
- [`Solution2536_IncrementSubmatricesByOne_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2536_increment_submatrices_by_one/java/Solution2536_IncrementSubmatricesByOne_Approach2Test.java)
- [`Solution2536_IncrementSubmatricesByOne_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_2536_increment_submatrices_by_one/java/Solution2536_IncrementSubmatricesByOne_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
