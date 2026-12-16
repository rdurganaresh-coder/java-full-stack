[← Back to Matrices & Grids](../../README.md)

# 🧩 #1254 — Number of Closed Islands (Python)

## 📖 Problem Statement

Given a 2D `grid` consists of `0s` (land) and `1s` (water). An _island_ is a maximal 4-directionally connected group of `0s` and a _closed island_ is an island **totally** (all left, top, right, bottom) surrounded by `1s.`

Return the number of _closed islands_.

**Example 1:**

![](../java/images/lc_1254_number_of_closed_islands_img1.png)

**Input:** grid = [[1,1,1,1,1,1,1,0],[1,0,0,0,0,1,1,0],[1,0,1,0,1,1,1,0],[1,0,0,0,0,1,0,1],[1,1,1,1,1,1,1,0]]

**Output:** 2

**Explanation:**

  * The grid contains four islands of 0s.
  * The island spanning rows 1 to 3 and columns 1 to 4 is surrounded entirely by 1s. It also encloses the water cell at row 2, column 2. It is therefore closed.
  * The single 0 at row 3, column 6 has 1s on all four sides, so it is also closed.
  * The two remaining islands both lie in column 7, which is on the border of the grid, so neither of them is closed.
  * Two islands are closed, shown in gray, so the answer is 2.



**Example 2:**

![](../java/images/lc_1254_number_of_closed_islands_img2.png)

**Input:** grid = [[0,0,1,0,0],[0,1,0,1,0],[0,1,1,1,0]]

**Output:** 1

**Explanation:**

  * The grid contains three islands of 0s.
  * The single 0 at row 1, column 2 has 1s above it, below it, to its left and to its right, so it is closed. It is shown in gray.
  * The island formed by rows 0 to 2 of column 0 together with row 0, column 1 lies on the border, so it is not closed.
  * The island formed by rows 0 to 2 of column 4 together with row 0, column 3 also lies on the border, so it is not closed.
  * One island is closed, so the answer is 1.



**Example 3:**

**Input:** grid = [[1,1,1,1,1,1,1],[1,0,0,0,0,0,1],[1,0,1,1,1,0,1],[1,0,1,0,1,0,1],[1,0,1,1,1,0,1],[1,0,0,0,0,0,1],[1,1,1,1,1,1,1]]

**Output:** 2

**Explanation:**

  * The grid contains two islands of 0s, one nested inside the other.
  * The outer island is the ring of 0s occupying rows 1 to 5 and columns 1 to 5. It is enclosed by the outer border of 1s, so it is closed.
  * The inner island is the single 0 at row 3, column 3. It is enclosed by the inner ring of 1s, so it is also closed.
  * Both islands are closed, so the answer is 2.



**Constraints:**

  * `1 <= grid.length, grid[0].length <= 100`
  * `0 <= grid[i][j] <=1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1254_NumberOfClosedIslands_Approach1_test.py`](../../../../../../test/python/matrix/lc_1254_number_of_closed_islands/Solution1254_NumberOfClosedIslands_Approach1_test.py) · [`Solution1254_NumberOfClosedIslands_Approach2_test.py`](../../../../../../test/python/matrix/lc_1254_number_of_closed_islands/Solution1254_NumberOfClosedIslands_Approach2_test.py) · [`Solution1254_NumberOfClosedIslands_Approach3_test.py`](../../../../../../test/python/matrix/lc_1254_number_of_closed_islands/Solution1254_NumberOfClosedIslands_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1254_NumberOfClosedIslands_Approach1.py`](./Solution1254_NumberOfClosedIslands_Approach1.py)

```python
class Solution1254_NumberOfClosedIslands_Approach1:
    def closedIsland(self, grid: List[List[int]]) -> int:
        m = len(grid)
        n = len(grid[0])
        visit = [[False] * n for _ in range(m)]
        count = 0

        for i in range(m):
            for j in range(n):
                if grid[i][j] == 0 and not visit[i][j] and self.bfs(i, j, m, n, grid, visit):
                    count += 1

        return count

    def bfs(self, x: int, y: int, m: int, n: int, grid: List[List[int]], visit: List[List[bool]]) -> bool:
        q = deque([(x, y)])
        visit[x][y] = True
        is_closed = True

        dirx = [0, 1, 0, -1]
        diry = [-1, 0, 1, 0]

        while q:
            x, y = q.popleft()

            for i in range(4):
                r, c = x + dirx[i], y + diry[i]
                if r < 0 or r >= m or c < 0 or c >= n:
                    # (x, y) is a boundary cell.
                    is_closed = False
                elif grid[r][c] == 0 and not visit[r][c]:
                    q.append((r, c))
                    visit[r][c] = True

        return is_closed
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1254_NumberOfClosedIslands_Approach2.py`](./Solution1254_NumberOfClosedIslands_Approach2.py)

```python
class Solution1254_NumberOfClosedIslands_Approach2:
    def closedIsland(self, grid: List[List[int]]) -> int:
        m = len(grid)
        n = len(grid[0])
        visit = [[False] * n for _ in range(m)]
        count = 0

        for i in range(m):
            for j in range(n):
                if grid[i][j] == 0 and not visit[i][j] and self.dfs(i, j, m, n, grid, visit):
                    count += 1
        return count

    def dfs(self, x: int, y: int, m: int, n: int, grid: List[List[int]], visit: List[List[bool]]) -> bool:
        if x < 0 or x >= m or y < 0 or y >= n:
            return False
        if grid[x][y] == 1 or visit[x][y]:
            return True

        visit[x][y] = True
        is_closed = True
        dirx = [0, 1, 0, -1]
        diry = [-1, 0, 1, 0]

        for i in range(4):
            r = x + dirx[i]
            c = y + diry[i]
            if not self.dfs(r, c, m, n, grid, visit):
                is_closed = False

        return is_closed
```

### 🐍 Python 3: ✅ Did the Flood Escape? | One-Pass DFS | Bonus: Wrap in Land — [`Solution1254_NumberOfClosedIslands_Approach3.py`](./Solution1254_NumberOfClosedIslands_Approach3.py)

#### 📝 Explanation

**Intuition**

An island is closed unless it touches the border. In Example 2, the two islands along the edges touch the border, and only the  in the middle is walled in by water:

So flood each island from any of its cells and watch for one thing: **does the flood ever step off the grid?** If it never does, the island is closed.

**Approach: One-Pass DFS | O(mn)**

- **Flood each island once.** For every  not flooded yet,  spreads to all 4 neighbors and turns each land cell into , so the island is never counted twice.
- **The answer is an AND.** Off the grid: , the flood escaped. Water: , a wall. Land:  only if all 4 neighbors are . One escape anywhere makes the whole island .
- **, not .**  stops at the first  and leaves the rest of the island unflooded; its leftover s would later be counted as extra islands.  always makes all 4 calls.

**Complexity:**
- Time: $O(mn)$: each cell is flooded at most once, and each call checks 4 neighbors.
- Space: $O(mn)$: the recursion can go as deep as the island is big ( for a grid of all land).

**Bonus: Wrap in Land | No Recursion**

Put a ring of land around the grid. Every island that touches the border now touches the ring and merges with it into one big island, while closed islands stay separate:

So the answer is the number of islands minus 1 (the ring), with no border checks at all. Here each island is flooded one wave at a time:  holds the cells reached last, and their neighbors still in  form the next wave. Cells are complex numbers , so the 4 neighbors of  are  and . Same $O(mn)$, and no recursion.

_Explanation source: [original post](https://leetcode.com/problems/number-of-closed-islands/solutions/8587361/)_

```python
class Solution1254_NumberOfClosedIslands_Approach3:
    def closedIsland(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])

        def closed(i, j):  # flood the island through (i, j); True if it never reaches the border
            if not (0 <= i < m and 0 <= j < n):
                return False  # stepped off the grid: the island touches the border
            if grid[i][j]:
                return True  # water, or land we already flooded
            grid[i][j] = 1  # visited: turn it into water
            return closed(i + 1, j) & closed(i - 1, j) & closed(i, j + 1) & closed(i, j - 1)  # & (not and) floods all 4 sides

        return sum(closed(i, j) for i, j in product(range(m), range(n)) if not grid[i][j])
```
