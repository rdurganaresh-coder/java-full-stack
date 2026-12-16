[← Back to Matrices & Grids](../../README.md)

# 🧩 #417 — Pacific Atlantic Water Flow (Python)

## 📖 Problem Statement

There is an `m x n` rectangular island that borders both the **Pacific Ocean** and **Atlantic Ocean**. The **Pacific Ocean** touches the island's left and top edges, and the **Atlantic Ocean** touches the island's right and bottom edges.

The island is partitioned into a grid of square cells. You are given an `m x n` integer matrix `heights` where `heights[r][c]` represents the **height above sea level** of the cell at coordinate `(r, c)`.

The island receives a lot of rain, and the rain water can flow to neighboring cells directly north, south, east, and west if the neighboring cell's height is **less than or equal to** the current cell's height. Water can flow from any cell adjacent to an ocean into the ocean.

Return _a**2D list** of grid coordinates _`result` _where_`result[i] = [r_i, c_i]`_denotes that rain water can flow from cell_`(r_i, c_i)`_to**both** the Pacific and Atlantic oceans_.

**Example 1:**

![](../java/images/lc_0417_pacific_atlantic_water_flow_img1.jpg)
    
    
    **Input:** heights = [[1,2,2,3,5],[3,2,3,4,4],[2,4,5,3,1],[6,7,1,4,5],[5,1,1,2,4]]
    **Output:** [[0,4],[1,3],[1,4],[2,2],[3,0],[3,1],[4,0]]
    **Explanation:** The following cells can flow to the Pacific and Atlantic oceans, as shown below:
    [0,4]: [0,4] -> Pacific Ocean 
           [0,4] -> Atlantic Ocean
    [1,3]: [1,3] -> [0,3] -> Pacific Ocean 
           [1,3] -> [1,4] -> Atlantic Ocean
    [1,4]: [1,4] -> [1,3] -> [0,3] -> Pacific Ocean 
           [1,4] -> Atlantic Ocean
    [2,2]: [2,2] -> [1,2] -> [0,2] -> Pacific Ocean 
           [2,2] -> [2,3] -> [2,4] -> Atlantic Ocean
    [3,0]: [3,0] -> Pacific Ocean 
           [3,0] -> [4,0] -> Atlantic Ocean
    [3,1]: [3,1] -> [3,0] -> Pacific Ocean 
           [3,1] -> [4,1] -> Atlantic Ocean
    [4,0]: [4,0] -> Pacific Ocean 
           [4,0] -> Atlantic Ocean
    Note that there are other possible paths for these cells to flow to the Pacific and Atlantic oceans.
    

**Example 2:**
    
    
    **Input:** heights = [[1]]
    **Output:** [[0,0]]
    **Explanation:** The water can flow from the only cell to the Pacific and Atlantic oceans.
    

**Constraints:**

  * `m == heights.length`
  * `n == heights[r].length`
  * `1 <= m, n <= 200`
  * `0 <= heights[r][c] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0417_PacificAtlanticWaterFlow_Approach1_test.py`](../../../../../../test/python/matrix/lc_0417_pacific_atlantic_water_flow/Solution0417_PacificAtlanticWaterFlow_Approach1_test.py) · [`Solution0417_PacificAtlanticWaterFlow_Approach2_test.py`](../../../../../../test/python/matrix/lc_0417_pacific_atlantic_water_flow/Solution0417_PacificAtlanticWaterFlow_Approach2_test.py) · [`Solution0417_PacificAtlanticWaterFlow_Approach3_test.py`](../../../../../../test/python/matrix/lc_0417_pacific_atlantic_water_flow/Solution0417_PacificAtlanticWaterFlow_Approach3_test.py)

### 🐍 Python 1: 💯 100% Beats | Pacific Atlantic Water Flow 🌊✨| C++ | Java | Python | JS — [`Solution0417_PacificAtlanticWaterFlow_Approach1.py`](./Solution0417_PacificAtlanticWaterFlow_Approach1.py)

#### 📝 Explanation

**Intuition**

The problem asks us to find cells in a grid of heights from which water can flow to both the Pacific Ocean (top/left edges) and the Atlantic Ocean (bottom/right edges).

Instead of simulating water flowing from each cell to the oceans (which would be slow ❌), we reverse the process ✅:

Start from the oceans’ borders and simulate water flowing inward (to higher or equal height cells).

Any cell visited by both Pacific and Atlantic flows can reach both oceans.
**Approach**

1. Use DFS (or BFS) from all border cells touching the Pacific and Atlantic oceans.

    - Pacific → top row + left column

    - Atlantic → bottom row + right column

2. During DFS/BFS, only move to neighbors with height ≥ current height.

    - This ensures water could have flowed down into the current cell.

3. Maintain two visited matrices (or sets): pacific and atlantic.

4. After traversal, the answer is the intersection of these two sets.
**Complexity**

- **Time complexity : O(m * n)**
Every cell is visited at most twice (once from each ocean).

- **Space complexity : O(m * n)**
For visited matrices + recursion/stack space.

_Explanation source: [original post](https://leetcode.com/problems/pacific-atlantic-water-flow/solutions/7249348/)_

```python
class Solution0417_PacificAtlanticWaterFlow_Approach1:
    def pacificAtlantic(self, heights):
        if not heights:
            return []
        m, n = len(heights), len(heights[0])
        directions = [(1,0), (-1,0), (0,1), (0,-1)]

        def dfs(i, j, visited):
            visited.add((i, j))
            for dx, dy in directions:
                x, y = i + dx, j + dy
                if 0 <= x < m and 0 <= y < n:
                    if (x, y) not in visited and heights[x][y] >= heights[i][j]:
                        dfs(x, y, visited)

        pacific, atlantic = set(), set()
        for j in range(n): dfs(0, j, pacific)
        for i in range(m): dfs(i, 0, pacific)
        for j in range(n): dfs(m-1, j, atlantic)
        for i in range(m): dfs(i, n-1, atlantic)
        return list(pacific & atlantic)
```

### 🐍 Python 2: Simple and best intutive solution using BFS || Beats 100% || JAVA,C++,PYTHON — [`Solution0417_PacificAtlanticWaterFlow_Approach2.py`](./Solution0417_PacificAtlanticWaterFlow_Approach2.py)

#### 📝 Explanation

**🌊 Pacific Atlantic Water Flow — BFS Approach**

**🧠 Intuition**

We have a grid of heights.
Water can flow **from a cell to its neighbor** if the neighbor’s height ≤ current cell’s height.
We need cells from which water can reach **both** the **Pacific Ocean** (top/left edges) and **Atlantic Ocean** (bottom/right edges).

Instead of starting from every cell,
we **reverse the flow direction**:
- Start BFS **from the oceans**.
- Mark all cells that can reach each ocean by moving **to equal or higher height**.
- Intersection of both reachable sets → cells where water can reach both oceans.

---

**⚙️ Approach**

1. Maintain two boolean matrices: `po` (Pacific reachable) and `ao` (Atlantic reachable).
2. Run BFS from:
   - Pacific edges → top row & left column
   - Atlantic edges → bottom row & right column
3. From each ocean cell, flow to adjacent cells that have **height ≥ current**.
4. Finally, add all cells where both `po[i][j]` and `ao[i][j]` are `true`.

---

**⏱️ Complexity**

- **Time:** `O(n * m)` → each cell visited at most twice.
- **Space:** `O(n * m)` → for visited arrays and queues.

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/pacific-atlantic-water-flow/solutions/7250391/)_

```python
from collections import deque

class Solution0417_PacificAtlanticWaterFlow_Approach2:
    def pacificAtlantic(self, heights: List[List[int]]) -> List[List[int]]:
        n, m = len(heights), len(heights[0])
        dirs = [(-1,0),(1,0),(0,1),(0,-1)]

        def bfs(starts):
            vis = [[False]*m for _ in range(n)]
            q = deque(starts)
            for x, y in starts:
                vis[x][y] = True

            while q:
                x, y = q.popleft()
                for dx, dy in dirs:
                    nx, ny = x+dx, y+dy
                    if 0 <= nx < n and 0 <= ny < m and not vis[nx][ny] and heights[nx][ny] >= heights[x][y]:
                        vis[nx][ny] = True
                        q.append((nx, ny))
            return vis

        pacific = bfs([(i,0) for i in range(n)] + [(0,j) for j in range(m)])
        atlantic = bfs([(i,m-1) for i in range(n)] + [(n-1,j) for j in range(m)])

        return [[i,j] for i in range(n) for j in range(m) if pacific[i][j] and atlantic[i][j]]
```

### 🐍 Python 3: NeetCode Python — [`Solution0417_PacificAtlanticWaterFlow_Approach3.py`](./Solution0417_PacificAtlanticWaterFlow_Approach3.py)

```python
class Solution0417_PacificAtlanticWaterFlow_Approach3:
    def pacificAtlantic(self, heights: List[List[int]]) -> List[List[int]]:
        ROWS, COLS = len(heights), len(heights[0])
        pac, atl = set(), set()

        def dfs(r, c, visit, prevHeight):
            if (
                (r, c) in visit
                or r < 0
                or c < 0
                or r == ROWS
                or c == COLS
                or heights[r][c] < prevHeight
            ):
                return
            visit.add((r, c))
            dfs(r + 1, c, visit, heights[r][c])
            dfs(r - 1, c, visit, heights[r][c])
            dfs(r, c + 1, visit, heights[r][c])
            dfs(r, c - 1, visit, heights[r][c])

        for c in range(COLS):
            dfs(0, c, pac, heights[0][c])
            dfs(ROWS - 1, c, atl, heights[ROWS - 1][c])

        for r in range(ROWS):
            dfs(r, 0, pac, heights[r][0])
            dfs(r, COLS - 1, atl, heights[r][COLS - 1])

        res = []
        for r in range(ROWS):
            for c in range(COLS):
                if (r, c) in pac and (r, c) in atl:
                    res.append([r, c])
        return res
```
