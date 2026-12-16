[← Back to Dynamic Programming](../../README.md)

# 🧩 #2617 — Minimum Number of Visited Cells in a Grid (Python)

## 📖 Problem Statement

You are given a **0-indexed** `m x n` integer matrix `grid`. Your initial position is at the **top-left** cell `(0, 0)`.

Starting from the cell `(i, j)`, you can move to one of the following cells:

  * Cells `(i, k)` with `j < k <= grid[i][j] + j` (rightward movement), or
  * Cells `(k, j)` with `i < k <= grid[i][j] + i` (downward movement).



Return _the minimum number of cells you need to visit to reach the**bottom-right** cell_ `(m - 1, n - 1)`. If there is no valid path, return `-1`.

**Example 1:**

![](../java/images/lc_2617_minimum_number_of_visited_cells_in_a_grid_img1.png)
    
    
    **Input:** grid = [[3,4,2,1],[4,2,3,1],[2,1,0,0],[2,4,0,0]]
    **Output:** 4
    **Explanation:** The image above shows one of the paths that visits exactly 4 cells.
    

**Example 2:**

![](../java/images/lc_2617_minimum_number_of_visited_cells_in_a_grid_img2.png)
    
    
    **Input:** grid = [[3,4,2,1],[4,2,1,1],[2,1,1,0],[3,4,1,0]]
    **Output:** 3
    **Explanation:** The image above shows one of the paths that visits exactly 3 cells.
    

**Example 3:**

![](../java/images/lc_2617_minimum_number_of_visited_cells_in_a_grid_img3.png)
    
    
    **Input:** grid = [[2,1,0],[1,0,0]]
    **Output:** -1
    **Explanation:** It can be proven that no path exists.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 10^5`
  * `1 <= m * n <= 10^5`
  * `0 <= grid[i][j] < m * n`
  * `grid[m - 1][n - 1] == 0`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2617_MinimumNumberOfVisitedCellsInAGrid_test.py`](../../../../../../test/python/dp/lc_2617_minimum_number_of_visited_cells_in_a_grid/Solution2617_MinimumNumberOfVisitedCellsInAGrid_test.py)

### 🐍 Python 1: DP/Heap O(mn log(m + n)) Time, O(mn) Space — [`Solution2617_MinimumNumberOfVisitedCellsInAGrid.py`](./Solution2617_MinimumNumberOfVisitedCellsInAGrid.py)

```python
from heapq import *
from math import inf

class Solution2617_MinimumNumberOfVisitedCellsInAGrid:
    def minimumVisitedCells(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        rows = [[] for _ in range(m)]
        rows[0] = [(0, 0)]
        cols = [[] for _ in range(n)]
        cols[0] = [(0, 0)]

        def find_steps(i, j):
            while cols[j] and cols[j][0][1] < i:
                    heappop(cols[j])
            while rows[i] and rows[i][0][1] < j:
                    heappop(rows[i])
            steps = inf
            if cols[j]:
                steps = min(steps, cols[j][0][0])
            if rows[i]:
                steps = min(steps, rows[i][0][0])
            return steps + 1

        for i in range(m):
            for j in range(n):
                steps = find_steps(i, j)
                if steps < inf:
                    heappush(cols[j], (steps, i + grid[i][j]))
                    heappush(rows[i], (steps, j + grid[i][j]))

        steps = find_steps(m - 1, n - 1)
        if steps < inf:
            return steps
        else:
            return -1
```
