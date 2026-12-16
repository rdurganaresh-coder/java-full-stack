[← Back to Matrices & Grids](../../README.md)

# 🧩 #1559 — Detect Cycles in 2D Grid (Python)

## 📖 Problem Statement

Given a 2D array of characters `grid` of size `m x n`, you need to find if there exists any cycle consisting of the **same value** in `grid`.

A cycle is a path of **length 4 or more** in the grid that starts and ends at the same cell. From a given cell, you can move to one of the cells adjacent to it - in one of the four directions (up, down, left, or right), if it has the **same value** of the current cell.

Also, you cannot move to the cell that you visited in your last move. For example, the cycle `(1, 1) -> (1, 2) -> (1, 1)` is invalid because from `(1, 2)` we visited `(1, 1)` which was the last visited cell.

Return `true` if any cycle of the same value exists in `grid`, otherwise, return `false`.

**Example 1:**

**![](../java/images/lc_1559_detect_cycles_in_2d_grid_img1.png)**
    
    
    **Input:** grid = [["a","a","a","a"],["a","b","b","a"],["a","b","b","a"],["a","a","a","a"]]
    **Output:** true
    **Explanation:** There are two valid cycles shown in different colors in the image below:
    ![](../java/images/lc_1559_detect_cycles_in_2d_grid_img2.png)
    

**Example 2:**

**![](../java/images/lc_1559_detect_cycles_in_2d_grid_img3.png)**
    
    
    **Input:** grid = [["c","c","c","a"],["c","d","c","c"],["c","c","e","c"],["f","c","c","c"]]
    **Output:** true
    **Explanation:** There is only one valid cycle highlighted in the image below:
    ![](../java/images/lc_1559_detect_cycles_in_2d_grid_img4.png)
    

**Example 3:**

**![](../java/images/lc_1559_detect_cycles_in_2d_grid_img5.png)**
    
    
    **Input:** grid = [["a","b","b"],["b","z","b"],["b","b","a"]]
    **Output:** false
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 500`
  * `grid` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1559_DetectCyclesIn2dGrid_Approach1_test.py`](../../../../../../test/python/matrix/lc_1559_detect_cycles_in_2d_grid/Solution1559_DetectCyclesIn2dGrid_Approach1_test.py) · [`Solution1559_DetectCyclesIn2dGrid_Approach2_test.py`](../../../../../../test/python/matrix/lc_1559_detect_cycles_in_2d_grid/Solution1559_DetectCyclesIn2dGrid_Approach2_test.py) · [`Solution1559_DetectCyclesIn2dGrid_Approach3_test.py`](../../../../../../test/python/matrix/lc_1559_detect_cycles_in_2d_grid/Solution1559_DetectCyclesIn2dGrid_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1559_DetectCyclesIn2dGrid_Approach1.py`](./Solution1559_DetectCyclesIn2dGrid_Approach1.py)

```python
class UnionFind:
    def __init__(self, n: int):
        self.n = n
        self.setCount = n
        self.parent = list(range(n))
        self.size = [1] * n

    def findset(self, x: int) -> int:
        if self.parent[x] == x:
            return x
        self.parent[x] = self.findset(self.parent[x])
        return self.parent[x]

    def unite(self, x: int, y: int):
        if self.size[x] < self.size[y]:
            x, y = y, x
        self.parent[y] = x
        self.size[x] += self.size[y]
        self.setCount -= 1

    def findAndUnite(self, x: int, y: int) -> bool:
        parentX, parentY = self.findset(x), self.findset(y)
        if parentX != parentY:
            self.unite(parentX, parentY)
            return True
        return False


class Solution1559_DetectCyclesIn2dGrid_Approach1:
    def containsCycle(self, grid: List[List[str]]) -> bool:
        m, n = len(grid), len(grid[0])
        uf = UnionFind(m * n)
        for i in range(m):
            for j in range(n):
                if i > 0 and grid[i][j] == grid[i - 1][j]:
                    if not uf.findAndUnite(i * n + j, (i - 1) * n + j):
                        return True
                if j > 0 and grid[i][j] == grid[i][j - 1]:
                    if not uf.findAndUnite(i * n + j, i * n + j - 1):
                        return True
        return False
```

### 🐍 Python 2: Python Elegant & Short | DFS vs DSU — [`Solution1559_DetectCyclesIn2dGrid_Approach2.py`](./Solution1559_DetectCyclesIn2dGrid_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n*m)$$
- Space complexity: $$O(n*m)$$

_Explanation source: [original post](https://leetcode.com/problems/detect-cycles-in-2d-grid/solutions/6379341/)_

```python
class Solution1559_DetectCyclesIn2dGrid_Approach2:
    MOVES = frozenset({
        (0, 1),
        (0, -1),
        (1, 0),
        (-1, 0),
    })

    def containsCycle(self, grid: list[list[str]]) -> bool:
        n, m = len(grid), len(grid[0])
        visited = set()

        def dfs(i: int, j: int, prev_i: int, prev_j: int) -> bool:
            if (i, j) in visited:
                return False

            visited.add((i, j))

            for di, dj in self.MOVES:
                next_i = i + di
                next_j = j + dj

                # Out of bounds case
                if not (0 <= next_i < n and 0 <= next_j < m):
                    continue

                # Different cell values case
                if grid[i][j] != grid[next_i][next_j]:
                    continue

                # Neighbor cells cycle case, not valid
                if prev_i == next_i and prev_j == next_j:
                    continue

                if (next_i, next_j) in visited:
                    return True

                if dfs(next_i, next_j, i, j):
                    return True

            return False

        for row in range(n):
            for col in range(m):
                if dfs(row, col, row, col):
                    return True

        return False
```

### 🐍 Python 3: 52ms | Beats 40.38% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1559_DetectCyclesIn2dGrid_Approach3.py`](./Solution1559_DetectCyclesIn2dGrid_Approach3.py)

#### 📝 Explanation

---

**Approach**

I solve the problem like this:

1. I create a `visited` array of the same size as the grid.
2. I go through every cell.
3. If a cell is not visited, I start a DFS from it.
4. During DFS, I only move to neighbors with the **same character**.
5. For each neighbor:

   * if it is the parent, I ignore it,
   * if it is already visited and not the parent, I return `true`,
   * otherwise, I mark it visited and continue.
6. If I finish checking all cells and never find such a case, I return `false`.

Why this works:

* The grid moves are undirected.
* The parent check stops me from treating the immediate back-edge as a cycle.
* Any other visited same-character cell means I have reached an already explored path, so a cycle exists.

I use an **iterative DFS** so the solution is safe even for a large grid.

---

_Explanation source: [original post](https://leetcode.com/problems/detect-cycles-in-2d-grid/solutions/8098274/)_

```python
from typing import List

class Solution1559_DetectCyclesIn2dGrid_Approach3:
    def containsCycle(self, grid: List[List[str]]) -> bool:
        m, n = len(grid), len(grid[0])
        visited = [[False] * n for _ in range(m)]

        dirs = [(1, 0), (-1, 0), (0, 1), (0, -1)]

        for r in range(m):
            for c in range(n):
                if visited[r][c]:
                    continue

                # stack item: (row, col, parent_row, parent_col)
                stack = [(r, c, -1, -1)]
                visited[r][c] = True

                while stack:
                    cr, cc, pr, pc = stack.pop()

                    for dr, dc in dirs:
                        nr, nc = cr + dr, cc + dc

                        if nr < 0 or nr >= m or nc < 0 or nc >= n:
                            continue
                        if grid[nr][nc] != grid[cr][cc]:
                            continue
                        if nr == pr and nc == pc:
                            continue

                        if visited[nr][nc]:
                            return True

                        visited[nr][nc] = True
                        stack.append((nr, nc, cr, cc))

        return False
```
