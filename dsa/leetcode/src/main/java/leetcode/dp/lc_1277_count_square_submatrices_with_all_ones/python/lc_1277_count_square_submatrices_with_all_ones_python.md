[← Back to Dynamic Programming](../../README.md)

# 🧩 #1277 — Count Square Submatrices with All Ones (Python)

## 📖 Problem Statement

Given a `m * n` matrix of ones and zeros, return how many **square** submatrices have all ones.

**Example 1:**
    
    
    **Input:** matrix =
    [
      [0,1,1,1],
      [1,1,1,1],
      [0,1,1,1]
    ]
    **Output:** 15
    **Explanation:** 
    There are **10** squares of side 1.
    There are **4** squares of side 2.
    There is  **1** square of side 3.
    Total number of squares = 10 + 4 + 1 = **15**.
    

**Example 2:**
    
    
    **Input:** matrix = 
    [
      [1,0,1],
      [1,1,0],
      [1,1,0]
    ]
    **Output:** 7
    **Explanation:** 
    There are **6** squares of side 1.  
    There is **1** square of side 2. 
    Total number of squares = 6 + 1 = **7**.
    

**Constraints:**

  * `1 <= arr.length <= 300`
  * `1 <= arr[0].length <= 300`
  * `0 <= arr[i][j] <= 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1277_CountSquareSubmatricesWithAllOnes_Approach1_test.py`](../../../../../../test/python/dp/lc_1277_count_square_submatrices_with_all_ones/Solution1277_CountSquareSubmatricesWithAllOnes_Approach1_test.py) · [`Solution1277_CountSquareSubmatricesWithAllOnes_Approach2_test.py`](../../../../../../test/python/dp/lc_1277_count_square_submatrices_with_all_ones/Solution1277_CountSquareSubmatricesWithAllOnes_Approach2_test.py) · [`Solution1277_CountSquareSubmatricesWithAllOnes_Approach3_test.py`](../../../../../../test/python/dp/lc_1277_count_square_submatrices_with_all_ones/Solution1277_CountSquareSubmatricesWithAllOnes_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1277_CountSquareSubmatricesWithAllOnes_Approach1.py`](./Solution1277_CountSquareSubmatricesWithAllOnes_Approach1.py)

```python
class Solution1277_CountSquareSubmatricesWithAllOnes_Approach1:
    def countSquares(self, matrix: List[List[int]]) -> int:
        row, col = len(matrix), len(matrix[0])
        dp = [[0] * (col + 1) for _ in range(row + 1)]
        ans = 0
        for i in range(row):
            for j in range(col):
                if matrix[i][j]:
                    dp[i + 1][j + 1] = (
                        min(dp[i][j + 1], dp[i + 1][j], dp[i][j]) + 1
                    )
                    ans += dp[i + 1][j + 1]
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1277_CountSquareSubmatricesWithAllOnes_Approach2.py`](./Solution1277_CountSquareSubmatricesWithAllOnes_Approach2.py)

```python
class Solution1277_CountSquareSubmatricesWithAllOnes_Approach2:
    def solve(self, i, j, grid, dp):
        # If the cell lies outside the grid, return 0.
        if i >= len(grid) or j >= len(grid[0]):
            return 0
        if grid[i][j] == 0:
            return 0
        # If we have already visited this cell, return the memoized value.
        if dp[i][j] != -1:
            return dp[i][j]
        # Find the answer for the cell to the right of the current cell.
        right = self.solve(i, j + 1, grid, dp)
        # Find the answer for the cell to the diagonal of the current cell.
        diagonal = self.solve(i + 1, j + 1, grid, dp)
        # Find the answer for the cell below the current cell.
        below = self.solve(i + 1, j, grid, dp)
        dp[i][j] = 1 + min(right, min(diagonal, below))
        return dp[i][j]

    def countSquares(self, matrix: List[List[int]]) -> int:
        ans = 0
        dp = [[-1 for _ in range(len(matrix[0]))] for _ in range(len(matrix))]
        for i in range(len(matrix)):
            for j in range(len(matrix[0])):
                ans += self.solve(i, j, matrix, dp)
        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1277_CountSquareSubmatricesWithAllOnes_Approach3.py`](./Solution1277_CountSquareSubmatricesWithAllOnes_Approach3.py)

```python
class Solution1277_CountSquareSubmatricesWithAllOnes_Approach3:
    def countSquares(self, matrix: List[List[int]]) -> int:
        row, col, result, prev = len(matrix), len(matrix[0]), 0, 0
        dp = [0 for _ in range(col + 1)]

        for i in range(1, row + 1):
            for j in range(1, col + 1):
                if matrix[i - 1][j - 1] == 1:
                    temp = dp[j]
                    dp[j] = 1 + min(prev, min(dp[j - 1], dp[j]))
                    prev = temp
                    result += dp[j]
                else:
                    dp[j] = 0

        return result
```
