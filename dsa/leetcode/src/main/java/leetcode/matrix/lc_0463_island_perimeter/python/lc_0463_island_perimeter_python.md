[← Back to Matrices & Grids](../../README.md)

# 🧩 #463 — Island Perimeter (Python)

## 📖 Problem Statement

You are given `row x col` `grid` representing a map where `grid[i][j] = 1` represents land and `grid[i][j] = 0` represents water.

Grid cells are connected **horizontally/vertically** (not diagonally). The `grid` is completely surrounded by water, and there is exactly one island (i.e., one or more connected land cells).

The island doesn't have "lakes", meaning the water inside isn't connected to the water around the island. One cell is a square with side length 1. The grid is rectangular, width and height don't exceed 100. Determine the perimeter of the island.

**Example 1:**

![](../java/images/lc_0463_island_perimeter_img1.png)
    
    
    **Input:** grid = [[0,1,0,0],[1,1,1,0],[0,1,0,0],[1,1,0,0]]
    **Output:** 16
    **Explanation:** The perimeter is the 16 yellow stripes in the image above.
    

**Example 2:**
    
    
    **Input:** grid = [[1]]
    **Output:** 4
    

**Example 3:**
    
    
    **Input:** grid = [[1,0]]
    **Output:** 4
    

**Constraints:**

  * `row == grid.length`
  * `col == grid[i].length`
  * `1 <= row, col <= 100`
  * `grid[i][j]` is `0` or `1`.
  * There is exactly one island in `grid`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0463_IslandPerimeter_test.py`](../../../../../../test/python/matrix/lc_0463_island_perimeter/Solution0463_IslandPerimeter_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0463_IslandPerimeter.py`](./Solution0463_IslandPerimeter.py)

```python
class Solution0463_IslandPerimeter:
    def islandPerimeter(self, grid: List[List[int]]) -> int:
        visit = set()

        def dfs(i, j):
            if i >= len(grid) or j >= len(grid[0]) or i < 0 or j < 0 or grid[i][j] == 0:
                return 1
            if (i, j) in visit:
                return 0

            visit.add((i, j))
            perim = dfs(i, j + 1)
            perim += dfs(i + 1, j)
            perim += dfs(i, j - 1)
            perim += dfs(i - 1, j)
            return perim

        for i in range(len(grid)):
            for j in range(len(grid[0])):
                if grid[i][j]:
                    return dfs(i, j)
```
