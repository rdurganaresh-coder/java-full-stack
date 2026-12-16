[← Back to Dynamic Programming](../../README.md)

# 🧩 #1289 — Minimum Falling Path Sum II (Python)

## 📖 Problem Statement

Given an `n x n` integer matrix `grid`, return _the minimum sum of a**falling path with non-zero shifts**_.

A **falling path with non-zero shifts** is a choice of exactly one element from each row of `grid` such that no two elements chosen in adjacent rows are in the same column.

**Example 1:**

![](../java/images/lc_1289_minimum_falling_path_sum_ii_img1.jpg)
    
    
    **Input:** grid = [[1,2,3],[4,5,6],[7,8,9]]
    **Output:** 13
    **Explanation:** 
    The possible falling paths are:
    [1,5,9], [1,5,7], [1,6,7], [1,6,8],
    [2,4,8], [2,4,9], [2,6,7], [2,6,8],
    [3,4,8], [3,4,9], [3,5,7], [3,5,9]
    The falling path with the smallest sum is [1,5,7], so the answer is 13.
    

**Example 2:**
    
    
    **Input:** grid = [[7]]
    **Output:** 7
    

**Constraints:**

  * `n == grid.length == grid[i].length`
  * `1 <= n <= 200`
  * `-99 <= grid[i][j] <= 99`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1289_MinimumFallingPathSumIi_Approach1_test.py`](../../../../../../test/python/dp/lc_1289_minimum_falling_path_sum_ii/Solution1289_MinimumFallingPathSumIi_Approach1_test.py) · [`Solution1289_MinimumFallingPathSumIi_Approach2_test.py`](../../../../../../test/python/dp/lc_1289_minimum_falling_path_sum_ii/Solution1289_MinimumFallingPathSumIi_Approach2_test.py) · [`Solution1289_MinimumFallingPathSumIi_Approach3_test.py`](../../../../../../test/python/dp/lc_1289_minimum_falling_path_sum_ii/Solution1289_MinimumFallingPathSumIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1289_MinimumFallingPathSumIi_Approach1.py`](./Solution1289_MinimumFallingPathSumIi_Approach1.py)

```python
class Solution1289_MinimumFallingPathSumIi_Approach1:
    def minFallingPathSum(self, grid: List[List[int]]) -> int:
        # Save the size of the square grid
        n = len(grid)

        # The optimal(row, col) function returns the minimum sum of a 
        # falling path with non-zero shifts, starting from grid[row][col]
        def optimal(row, col):
            # If the last row, then return the value of the cell itself
            if row == n - 1:
                return grid[row][col]

            # Select grid[row][col], and move on to next row. For next
            # row, choose the cell that leads to the minimum sum
            next_minimum = inf
            for next_row_col in range(n):
                if next_row_col != col:
                    next_minimum = min(next_minimum, optimal(row + 1, next_row_col))

            # Minimum cost from this cell
            return grid[row][col] + next_minimum

        # We can select any element from the first row. We will select
        # the element which leads to minimum sum.
        answer = inf
        for col in range(n):
            answer = min(answer, optimal(0, col))

        # Return the minimum sum
        return answer
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1289_MinimumFallingPathSumIi_Approach2.py`](./Solution1289_MinimumFallingPathSumIi_Approach2.py)

```python
class Solution1289_MinimumFallingPathSumIi_Approach2:
    def minFallingPathSum(self, grid: List[List[int]]) -> int:
        # Save the size of the square grid
        n = len(grid)

        # Initialize a hash map to cache the result of each sub-problem
        memo = {}

        # The optimal(row, col) function returns the minimum sum of a 
        # falling path with non-zero shifts, starting from grid[row][col]
        def optimal(row, col):
            # If the last row, then return the value of the cell itself
            if row == n - 1:
                return grid[row][col]

            # If the result of this sub-problem is already cached
            if (row, col) in memo:
                return memo[(row, col)]

            # Select grid[row][col], and move on to next row. For next
            # row, choose the cell that leads to the minimum sum
            next_minimum = inf
            for next_row_col in range(n):
                if next_row_col != col:
                    next_minimum = min(next_minimum, optimal(row + 1, next_row_col))

            # Minimum cost from this cell
            memo[(row, col)] = grid[row][col] + next_minimum
            return memo[(row, col)]

        # We can select any element from the first row. We will select
        # the element which leads to minimum sum.
        answer = inf
        for col in range(n):
            answer = min(answer, optimal(0, col))

        # Return the minimum sum
        return answer
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1289_MinimumFallingPathSumIi_Approach3.py`](./Solution1289_MinimumFallingPathSumIi_Approach3.py)

```python
class Solution1289_MinimumFallingPathSumIi_Approach3:
    def minFallingPathSum(self, grid: List[List[int]]) -> int:
        # Save the size of the square grid
        n = len(grid)

        # Initialize a two-dimensional array to cache the result of each sub-problem
        memo = [[inf] * n for _ in range(n)]

        # Fill the base case
        for col in range(n):
            memo[n - 1][col] = grid[n - 1][col]

        # Fill the recursive cases
        for row in range(n - 2, -1, -1):
            for col in range(n):
                # Select minimum from valid cells of the next row
                next_minimum = inf
                for next_row_col in range(n):
                    if next_row_col != col:
                        next_minimum = min(next_minimum, memo[row + 1][next_row_col])

                # Minimum cost from this cell
                memo[row][col] = grid[row][col] + next_minimum

        # Find the minimum from the first row
        answer = inf
        for col in range(n):
            answer = min(answer, memo[0][col])

        # Return the answer
        return answer
```
