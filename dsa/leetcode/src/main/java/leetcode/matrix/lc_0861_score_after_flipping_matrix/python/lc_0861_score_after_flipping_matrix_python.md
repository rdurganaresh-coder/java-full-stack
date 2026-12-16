[← Back to Matrices & Grids](../../README.md)

# 🧩 #861 — Score After Flipping Matrix (Python)

## 📖 Problem Statement

You are given an `m x n` binary matrix `grid`.

A **move** consists of choosing any row or column and toggling each value in that row or column (i.e., changing all `0`'s to `1`'s, and all `1`'s to `0`'s).

Every row of the matrix is interpreted as a binary number, and the **score** of the matrix is the sum of these numbers.

Return _the highest possible**score** after making any number of **moves** (including zero moves)_.

**Example 1:**

![](../java/images/lc_0861_score_after_flipping_matrix_img1.jpg)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution0861_ScoreAfterFlippingMatrix_Approach1_test.py`](../../../../../../test/python/matrix/lc_0861_score_after_flipping_matrix/Solution0861_ScoreAfterFlippingMatrix_Approach1_test.py) · [`Solution0861_ScoreAfterFlippingMatrix_Approach2_test.py`](../../../../../../test/python/matrix/lc_0861_score_after_flipping_matrix/Solution0861_ScoreAfterFlippingMatrix_Approach2_test.py) · [`Solution0861_ScoreAfterFlippingMatrix_Approach3_test.py`](../../../../../../test/python/matrix/lc_0861_score_after_flipping_matrix/Solution0861_ScoreAfterFlippingMatrix_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0861_ScoreAfterFlippingMatrix_Approach1.py`](./Solution0861_ScoreAfterFlippingMatrix_Approach1.py)

```python
class Solution0861_ScoreAfterFlippingMatrix_Approach1:
    def matrixScore(self, grid: List[List[int]]) -> int:
        m = len(grid)
        n = len(grid[0])

        # Set first column
        for i in range(m):
            if grid[i][0] == 0:
                # Flip row
                for j in range(n):
                    grid[i][j] = 1 - grid[i][j]  # Bitwise XOR for flip

        # Optimize columns except first column
        for j in range(1, n):
            count_zero = 0
            # Count zeros
            for i in range(m):
                if grid[i][j] == 0:
                    count_zero += 1
            # Flip the column if more zeros for better score
            if count_zero > m - count_zero:
                for i in range(m):
                    grid[i][j] ^= 1  # Bitwise XOR for flip

        # Calculate the final score considering bit positions
        score = 0
        for i in range(m):
            for j in range(n):
                # Left shift bit by place value of column to find column contribution
                columnScore = grid[i][j] << (n - j - 1)
                # Add contribution to score
                score += columnScore

        # Return final result
        return score
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0861_ScoreAfterFlippingMatrix_Approach2.py`](./Solution0861_ScoreAfterFlippingMatrix_Approach2.py)

```python
class Solution0861_ScoreAfterFlippingMatrix_Approach2:
    def matrixScore(self, grid: List[List[int]]) -> int:
        m = len(grid)
        n = len(grid[0])

        # Set score to summation of first column
        score = (1 << (n - 1)) * m

        # Loop over all other columns
        for j in range(1, n):
            count_same_bits = 0
            for i in range(m):
                # Count elements matching first in row
                if grid[i][j] == grid[i][0]:
                    count_same_bits += 1

            # Calculate score based on the number of same bits in a column
            count_same_bits = max(count_same_bits, m - count_same_bits)
            # Calculate the score contribution for the current column
            column_score = (1 << (n - j - 1)) * count_same_bits
            # Add contribution to score
            score += column_score

        return score
```

### 🐍 Python 3: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution0861_ScoreAfterFlippingMatrix_Approach3.py`](./Solution0861_ScoreAfterFlippingMatrix_Approach3.py)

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

```python
class Solution0861_ScoreAfterFlippingMatrix_Approach3:
    def calDeci(self, grid):
        rows, cols = len(grid), len(grid[0])
        totalSum = 0

        for i in range(rows):
            x = 1
            for j in range(cols - 1, -1, -1):
                if grid[i][j] == 1:
                    totalSum += x
                x *= 2
        return totalSum

    def flipCol(self, grid, col):
        rows = len(grid)
        for i in range(rows):
            grid[i][col] ^= 1

    def matrixScore(self, grid):
        rows, cols = len(grid), len(grid[0])

        for i in range(rows):
            if grid[i][0] == 0:
                for j in range(cols):
                    grid[i][j] ^= 1

        for i in range(cols):
            count0 = count1 = 0
            for j in range(rows):
                if grid[j][i] == 0:
                    count0 += 1
                else:
                    count1 += 1
            if count0 > count1:
                self.flipCol(grid, i)

        return self.calDeci(grid)
```
