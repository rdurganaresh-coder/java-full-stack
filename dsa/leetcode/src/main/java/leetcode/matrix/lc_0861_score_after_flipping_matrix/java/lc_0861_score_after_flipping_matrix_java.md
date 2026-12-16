<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #861 — Score After Flipping Matrix

### *Matrices & Grids · Array, Greedy, Bit Manipulation, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#861** | 🟡 Medium | Array, Greedy, Bit Manipulation, Matrix | [`Solution0861_ScoreAfterFlippingMatrix_Approach1.java`](./Solution0861_ScoreAfterFlippingMatrix_Approach1.java) · [`Solution0861_ScoreAfterFlippingMatrix_Approach2.java`](./Solution0861_ScoreAfterFlippingMatrix_Approach2.java) · [`Solution0861_ScoreAfterFlippingMatrix_Approach3.java`](./Solution0861_ScoreAfterFlippingMatrix_Approach3.java) | [Open Problem](https://leetcode.com/problems/score-after-flipping-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` binary matrix `grid`.

A **move** consists of choosing any row or column and toggling each value in that row or column (i.e., changing all `0`'s to `1`'s, and all `1`'s to `0`'s).

Every row of the matrix is interpreted as a binary number, and the **score** of the matrix is the sum of these numbers.

Return _the highest possible**score** after making any number of **moves** (including zero moves)_.

**Example 1:**

![](./images/lc_0861_score_after_flipping_matrix_img1.jpg)
    
    
    **Input:** grid = [[0,0,1,1],[1,0,1,0],[1,1,0,0]]
    **Output:** 39
    **Explanation:** 0b1111 + 0b1001 + 0b1111 = 15 + 9 + 15 = 39
    

**Example 2:**
    
    
    **Input:** grid = [[0]]
    **Output:** 1
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 20`
  * `grid[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0861_ScoreAfterFlippingMatrix_Approach1.java`](./Solution0861_ScoreAfterFlippingMatrix_Approach1.java)

```java
import java.util.*;

public class Solution0861_ScoreAfterFlippingMatrix_Approach1 {

    public int matrixScore(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        // Set first column
        for (int i = 0; i < m; i++) {
            if (grid[i][0] == 0) {
                // Flip row
                for (int j = 0; j < n; j++) {
                    grid[i][j] = 1 - grid[i][j];
                }
            }
        }

        // Optimize columns except first column
        for (int j = 1; j < n; j++) {
            int countZero = 0;
            // Count zeros
            for (int i = 0; i < m; i++) {
                if (grid[i][j] == 0) {
                    countZero++;
                }
            }
            // Flip the column if there are more zeros for better score
            if (countZero > m - countZero) {
                for (int i = 0; i < m; i++) {
                    grid[i][j] = 1 - grid[i][j];
                }
            }
        }

        // Calculate the final score considering bit positions
        int score = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Left shift bit by place value of column to find column contribution
                int columnScore = grid[i][j] << (n - j - 1);
                // Add contribution to score
                score += columnScore;
            }
        }

        // return final result
        return score;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0861_ScoreAfterFlippingMatrix_Approach2.java`](./Solution0861_ScoreAfterFlippingMatrix_Approach2.java)

```java
import java.util.*;

public class Solution0861_ScoreAfterFlippingMatrix_Approach2 {

    public int matrixScore(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        // Set score to summation of first column
        int score = (1 << (n - 1)) * m;

        // Loop over all other columns
        for (int j = 1; j < n; j++) {
            int countSameBits = 0;
            for (int i = 0; i < m; i++) {
                // Count elements matching first in row
                if (grid[i][j] == grid[i][0]) {
                    countSameBits++;
                }
            }
            // Calculate score based on the number of same bits in a column
            countSameBits = Math.max(countSameBits, m - countSameBits);
            // Calculate the score contribution for the current column
            int columnScore = (1 << (n - j - 1)) * countSameBits;
            // Add contribution to score
            score += columnScore;
        }

        return score;
    }
}
```

### 💡 Approach 3: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution0861_ScoreAfterFlippingMatrix_Approach3.java`](./Solution0861_ScoreAfterFlippingMatrix_Approach3.java)

#### 📝 Explanation

**Intuition**

This problem asks us to maximize the sum of binary numbers formed by matrix rows through row and column flips. The key insight is to use a greedy approach: first ensure all rows start with 1 (flip rows starting with 0), then maximize each column by ensuring more 1s than 0s (flip columns with more 0s). This works because leftmost bits contribute most to the total.

**Approach**

We'll use a two-phase greedy optimization strategy:
1. **Row optimization**: Flip any row starting with 0 to make it start with 1 (maximizes most significant bit)
2. **XOR toggle**: Use XOR with 1 to flip bits efficiently
3. **Column optimization**: For each column, count 0s and 1s
4. **Majority flip**: If a column has more 0s than 1s, flip the entire column
5. **Decimal conversion**: Convert each row from binary to decimal and sum all values

This greedy approach works because MSB positions have exponentially higher value than LSB positions.

**Complexity**

- Time complexity: $$O(m \times n)$$
  Where m is rows and n is columns, for row flips, column analysis, column flips, and decimal conversion.

- Space complexity: $$O(1)$$
  We modify the matrix in-place using only constant extra space for counters.

_Explanation source: [original post](https://leetcode.com/problems/score-after-flipping-matrix/solutions/7490607/)_

```java
import java.util.*;

public class Solution0861_ScoreAfterFlippingMatrix_Approach3 {
    int calDeci(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int totalSum = 0;

        for (int i = 0; i < rows; i++) {
            int x = 1;
            for (int j = cols - 1; j >= 0; j--) {
                if (grid[i][j] == 1)
                    totalSum += x;
                x *= 2;
            }
        }
        return totalSum;
    }

    void flipCol(int[][] grid, int col) {
        for (int i = 0; i < grid.length; i++) {
            grid[i][col] ^= 1;
        }
    }

    public int matrixScore(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;

        for (int i = 0; i < rows; i++) {
            if (grid[i][0] == 0) {
                for (int j = 0; j < cols; j++)
                    grid[i][j] ^= 1;
            }
        }

        for (int i = 0; i < cols; i++) {
            int count0 = 0, count1 = 0;
            for (int j = 0; j < rows; j++) {
                if (grid[j][i] == 0) count0++;
                else count1++;
            }
            if (count0 > count1)
                flipCol(grid, i);
        }

        return calDeci(grid);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0861_ScoreAfterFlippingMatrix_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0861_score_after_flipping_matrix/java/Solution0861_ScoreAfterFlippingMatrix_Approach1Test.java)
- [`Solution0861_ScoreAfterFlippingMatrix_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0861_score_after_flipping_matrix/java/Solution0861_ScoreAfterFlippingMatrix_Approach2Test.java)
- [`Solution0861_ScoreAfterFlippingMatrix_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0861_score_after_flipping_matrix/java/Solution0861_ScoreAfterFlippingMatrix_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
