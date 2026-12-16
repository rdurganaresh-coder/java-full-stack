[← Back to Matrices & Grids](../../README.md)

# 🧩 #1391 — Check if There is a Valid Path in a Grid (Python)

## 📖 Problem Statement

You are given an `m x n` `grid`. Each cell of `grid` represents a street. The street of `grid[i][j]` can be:

  * `1` which means a street connecting the left cell and the right cell.
  * `2` which means a street connecting the upper cell and the lower cell.
  * `3` which means a street connecting the left cell and the lower cell.
  * `4` which means a street connecting the right cell and the lower cell.
  * `5` which means a street connecting the left cell and the upper cell.
  * `6` which means a street connecting the right cell and the upper cell.

![](../java/images/lc_1391_check_if_there_is_a_valid_path_in_a_grid_img1.png)

You will initially start at the street of the upper-left cell `(0, 0)`. A valid path in the grid is a path that starts from the upper left cell `(0, 0)` and ends at the bottom-right cell `(m - 1, n - 1)`. **The path should only follow the streets**.

**Notice** that you are **not allowed** to change any street.

Return `true` _if there is a valid path in the grid or_`false` _otherwise_.

**Example 1:**

![](../java/images/lc_1391_check_if_there_is_a_valid_path_in_a_grid_img2.png)
    
    
    **Input:** grid = [[2,4,3],[6,5,2]]
    **Output:** true
    **Explanation:** As shown you can start at cell (0, 0) and visit all the cells of the grid to reach (m - 1, n - 1).
    

**Example 2:**

![](../java/images/lc_1391_check_if_there_is_a_valid_path_in_a_grid_img3.png)
    
    
    **Input:** grid = [[1,2,1],[1,2,1]]
    **Output:** false
    **Explanation:** As shown you the street at cell (0, 0) is not connected with any street of any other cell and you will get stuck at cell (0, 0)
    

**Example 3:**
    
    
    **Input:** grid = [[1,1,2]]
    **Output:** false
    **Explanation:** You will get stuck at cell (0, 1) and you cannot reach cell (0, 2).
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 300`
  * `1 <= grid[i][j] <= 6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1_test.py`](../../../../../../test/python/matrix/lc_1391_check_if_there_is_a_valid_path_in_a_grid/Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1_test.py) · [`Solution1391_CheckIfThereIsAValidPathInAGrid_Approach2_test.py`](../../../../../../test/python/matrix/lc_1391_check_if_there_is_a_valid_path_in_a_grid/Solution1391_CheckIfThereIsAValidPathInAGrid_Approach2_test.py) · [`Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3_test.py`](../../../../../../test/python/matrix/lc_1391_check_if_there_is_a_valid_path_in_a_grid/Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1.py`](./Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1.py)

```python
class Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1:
    class DisjointSet:
        def __init__(self, n):
            self.f = list(range(n))

        def find(self, x):
            if x == self.f[x]:
                return x
            self.f[x] = self.find(self.f[x])
            return self.f[x]

        def merge(self, x, y):
            self.f[self.find(x)] = self.find(y)

    def hasValidPath(self, grid: List[List[int]]) -> bool:
        m, n = len(grid), len(grid[0])
        ds = Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1.DisjointSet(m * n)

        def getId(x, y):
            return x * n + y

        def detectL(x, y):
            if y - 1 >= 0 and grid[x][y - 1] in [1, 4, 6]:
                ds.merge(getId(x, y), getId(x, y - 1))

        def detectR(x, y):
            if y + 1 < n and grid[x][y + 1] in [1, 3, 5]:
                ds.merge(getId(x, y), getId(x, y + 1))

        def detectU(x, y):
            if x - 1 >= 0 and grid[x - 1][y] in [2, 3, 4]:
                ds.merge(getId(x, y), getId(x - 1, y))

        def detectD(x, y):
            if x + 1 < m and grid[x + 1][y] in [2, 5, 6]:
                ds.merge(getId(x, y), getId(x + 1, y))

        def handler(x, y):
            if grid[x][y] == 1:
                detectL(x, y)
                detectR(x, y)
            elif grid[x][y] == 2:
                detectU(x, y)
                detectD(x, y)
            elif grid[x][y] == 3:
                detectL(x, y)
                detectD(x, y)
            elif grid[x][y] == 4:
                detectR(x, y)
                detectD(x, y)
            elif grid[x][y] == 5:
                detectL(x, y)
                detectU(x, y)
            else:
                detectR(x, y)
                detectU(x, y)

        for i in range(m):
            for j in range(n):
                handler(i, j)

        return ds.find(getId(0, 0)) == ds.find(getId(m - 1, n - 1))
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1391_CheckIfThereIsAValidPathInAGrid_Approach2.py`](./Solution1391_CheckIfThereIsAValidPathInAGrid_Approach2.py)

```python
class Solution1391_CheckIfThereIsAValidPathInAGrid_Approach2:
    class DisjointSet:
        def __init__(self, n):
            self.f = list(range(n))

        def find(self, x):
            if x == self.f[x]:
                return x
            self.f[x] = self.find(self.f[x])
            return self.f[x]

        def merge(self, x, y):
            self.f[self.find(x)] = self.find(y)

    def hasValidPath(self, grid: List[List[int]]) -> bool:
        m, n = len(grid), len(grid[0])
        patterns = [0, 0b1010, 0b0101, 0b1100, 0b0110, 0b1001, 0b0011]
        dirs = [(-1, 0), (0, 1), (1, 0), (0, -1)]
        ds = Solution1391_CheckIfThereIsAValidPathInAGrid_Approach2.DisjointSet(m * n)

        def getId(x, y):
            return x * n + y

        def handler(x, y):
            pattern = patterns[grid[x][y]]
            for i, (dx, dy) in enumerate(dirs):
                if (pattern & (1 << i)) > 0:
                    sx, sy = x + dx, y + dy
                    if (
                        0 <= sx < m
                        and 0 <= sy < n
                        and (patterns[grid[sx][sy]] & (1 << ((i + 2) % 4))) > 0
                    ):
                        ds.merge(getId(x, y), getId(sx, sy))

        for i in range(m):
            for j in range(n):
                handler(i, j)

        return ds.find(getId(0, 0)) == ds.find(getId(m - 1, n - 1))
```

### 🐍 Python 3: BFS | video solution available — [`Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3.py`](./Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3.py)

#### 📝 Explanation

**Intuition**

steps:
1. start with (0,0) and push it in the queue and mark it visited
2. apply BFS, take out the front co-ordinates from the queue and check if it is (m-1,n-1), if yes return true
3. take the direction and find the new allowed cells
4. check if the new allowed cell is present in the grid, also they are not already visited
5. check reverse connection between the new cell and current cell
6. if the new cell in grid, not visited and reverse connected then put that cell in the queue and mark visited
7. keep doing until the queue do not become empty

_Explanation source: [original post](https://leetcode.com/problems/check-if-there-is-a-valid-path-in-a-grid/solutions/8100772/)_

```python
class Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3:
    def hasValidPath(self, grid: List[List[int]]) -> bool:
        m, n = len(grid), len(grid[0])

        dir = {
            1: [(0,-1),(0,1)],
            2: [(-1,0),(1,0)],
            3: [(0,-1),(1,0)],
            4: [(0,1),(1,0)],
            5: [(0,-1),(-1,0)],
            6: [(0,1),(-1,0)]
        }

        vis = [[False]*n for _ in range(m)]
        q = deque([(0,0)])
        vis[0][0] = True

        while q:
            r,c = q.popleft()

            if r == m-1 and c == n-1:
                return True

            for dr,dc in dir[grid[r][c]]:
                nr, nc = r+dr, c+dc

                if nr<0 or nc<0 or nr>=m or nc>=n or vis[nr][nc]:
                    continue

                for bdr,bdc in dir[grid[nr][nc]]:
                    if nr+bdr == r and nc+bdc == c:
                        vis[nr][nc] = True
                        q.append((nr,nc))

        return False
```
