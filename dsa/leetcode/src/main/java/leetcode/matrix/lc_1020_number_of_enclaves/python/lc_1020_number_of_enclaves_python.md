[← Back to Matrices & Grids](../../README.md)

# 🧩 #1020 — Number of Enclaves (Python)

## 📖 Problem Statement

You are given an `m x n` binary matrix `grid`, where `0` represents a sea cell and `1` represents a land cell.

A **move** consists of walking from one land cell to another adjacent (**4-directionally**) land cell or walking off the boundary of the `grid`.

Return _the number of land cells in_ `grid` _for which we cannot walk off the boundary of the grid in any number of**moves**_.

**Example 1:**

![](../java/images/lc_1020_number_of_enclaves_img1.jpg)
    
    
    **Input:** grid = [[0,0,0,0],[1,0,1,0],[0,1,1,0],[0,0,0,0]]
    **Output:** 3
    **Explanation:** There are three 1s that are enclosed by 0s, and one 1 that is not enclosed because its on the boundary.
    

**Example 2:**

![](../java/images/lc_1020_number_of_enclaves_img2.jpg)
    
    
    **Input:** grid = [[0,1,1,0],[0,0,1,0],[0,0,1,0],[0,0,0,0]]
    **Output:** 0
    **Explanation:** All 1s are either on the boundary or can reach the boundary.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 500`
  * `grid[i][j]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1020_NumberOfEnclaves_test.py`](../../../../../../test/python/matrix/lc_1020_number_of_enclaves/Solution1020_NumberOfEnclaves_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution1020_NumberOfEnclaves.py`](./Solution1020_NumberOfEnclaves.py)

```python
class Solution1020_NumberOfEnclaves:
    def numEnclaves(self, grid: List[List[int]]) -> int:

        ROWS, COLS = len(grid), len(grid[0])

        def dfs(grid, row, col):
            if 0 <= row < ROWS and 0 <= col < COLS:
                if grid[row][col] == 1:
                    grid[row][col] = 0
                    dfs(grid, row + 1, col)
                    dfs(grid, row - 1, col)
                    dfs(grid, row, col + 1)
                    dfs(grid, row, col - 1)
               
        for row in range(ROWS):
            dfs(grid, row, 0)
            dfs(grid, row, COLS - 1)

        for col in range(COLS):
            dfs(grid, 0, col)
            dfs(grid, ROWS - 1, col)

        return sum(grid[row][col] == 1 for row in range(ROWS) for col in range(COLS))
```
