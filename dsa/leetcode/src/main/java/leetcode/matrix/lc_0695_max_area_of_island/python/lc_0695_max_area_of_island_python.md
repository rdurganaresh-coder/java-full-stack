[← Back to Matrices & Grids](../../README.md)

# 🧩 #695 — Max Area of Island (Python)

## 📖 Problem Statement

You are given an `m x n` binary matrix `grid`. An island is a group of `1`'s (representing land) connected **4-directionally** (horizontal or vertical.) You may assume all four edges of the grid are surrounded by water.

The **area** of an island is the number of cells with a value `1` in the island.

Return _the maximum**area** of an island in _`grid`. If there is no island, return `0`.

**Example 1:**

![](../java/images/lc_0695_max_area_of_island_img1.jpg)
    
    
    **Input:** grid = [[0,0,1,0,0,0,0,1,0,0,0,0,0],[0,0,0,0,0,0,0,1,1,1,0,0,0],[0,1,1,0,1,0,0,0,0,0,0,0,0],[0,1,0,0,1,1,0,0,1,0,1,0,0],[0,1,0,0,1,1,0,0,1,1,1,0,0],[0,0,0,0,0,0,0,0,0,0,1,0,0],[0,0,0,0,0,0,0,1,1,1,0,0,0],[0,0,0,0,0,0,0,1,1,0,0,0,0]]
    **Output:** 6
    **Explanation:** The answer is not 11, because the island must be connected 4-directionally.
    

**Example 2:**
    
    
    **Input:** grid = [[0,0,0,0,0,0,0,0]]
    **Output:** 0
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 50`
  * `grid[i][j]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0695_MaxAreaOfIsland_Approach1_test.py`](../../../../../../test/python/matrix/lc_0695_max_area_of_island/Solution0695_MaxAreaOfIsland_Approach1_test.py) · [`Solution0695_MaxAreaOfIsland_Approach2_test.py`](../../../../../../test/python/matrix/lc_0695_max_area_of_island/Solution0695_MaxAreaOfIsland_Approach2_test.py) · [`Solution0695_MaxAreaOfIsland_Approach3_test.py`](../../../../../../test/python/matrix/lc_0695_max_area_of_island/Solution0695_MaxAreaOfIsland_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0695_MaxAreaOfIsland_Approach1.py`](./Solution0695_MaxAreaOfIsland_Approach1.py)

```python
class Solution0695_MaxAreaOfIsland_Approach1(object):
    def maxAreaOfIsland(self, grid):
        seen = set()
        def area(r, c):
            if not (0 <= r < len(grid) and 0 <= c < len(grid[0])
                    and (r, c) not in seen and grid[r][c]):
                return 0
            seen.add((r, c))
            return (1 + area(r+1, c) + area(r-1, c) +
                    area(r, c-1) + area(r, c+1))

        return max(area(r, c)
                   for r in range(len(grid))
                   for c in range(len(grid[0])))
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0695_MaxAreaOfIsland_Approach2.py`](./Solution0695_MaxAreaOfIsland_Approach2.py)

```python
class Solution0695_MaxAreaOfIsland_Approach2(object):
    def maxAreaOfIsland(self, grid):
        seen = set()
        ans = 0
        for r0, row in enumerate(grid):
            for c0, val in enumerate(row):
                if val and (r0, c0) not in seen:
                    shape = 0
                    stack = [(r0, c0)]
                    seen.add((r0, c0))
                    while stack:
                        r, c = stack.pop()
                        shape += 1
                        for nr, nc in ((r-1, c), (r+1, c), (r, c-1), (r, c+1)):
                            if (0 <= nr < len(grid) and 0 <= nc < len(grid[0])
                                    and grid[nr][nc] and (nr, nc) not in seen):
                                stack.append((nr, nc))
                                seen.add((nr, nc))
                    ans = max(ans, shape)
        return ans
```

### 🐍 Python 3: 【Video】Check 4 directions with DFS — [`Solution0695_MaxAreaOfIsland_Approach3.py`](./Solution0695_MaxAreaOfIsland_Approach3.py)

#### 📝 Explanation

**Intuition**

Check 4 directions

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

There isn't much to explain, actually. There are two important points:

1. **Check all four directions at every position**
   The four directions are up, down, left, and right. If you find a `1`, check all four directions again from that position.

2. **Keep track of visited positions**
   When checking in four directions, you may revisit a previously visited position. However, that would be a waste of time, so use a data structure like a set to store the row and column of already visited positions.

**Complexity**

- Time complexity: $$O(row * col)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(row * col)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

⭐️ related video

_Explanation source: [original post](https://leetcode.com/problems/max-area-of-island/solutions/6756624/)_

```python
class Solution0695_MaxAreaOfIsland_Approach3:
    def maxAreaOfIsland(self, grid: List[List[int]]) -> int:

        rows, cols = len(grid), len(grid[0])
        visited = set()
        max_island = 0

        def dfs(r, c):
            if r not in range(rows) or c not in range(cols) or (r, c) in visited or grid[r][c] == 0:
                return 0

            visited.add((r, c))

            return 1 + dfs(r+1, c) + dfs(r-1, c) + dfs(r, c+1) + dfs(r, c-1)

        for r in range(rows):
            for c in range(cols):
                if grid[r][c] == 1 and (r, c) not in visited:
                    max_island = max(max_island, dfs(r, c))

        return max_island
```
