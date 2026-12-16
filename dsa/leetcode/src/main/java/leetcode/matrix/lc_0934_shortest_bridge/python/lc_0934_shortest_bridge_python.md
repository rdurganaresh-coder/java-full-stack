[← Back to Matrices & Grids](../../README.md)

# 🧩 #934 — Shortest Bridge (Python)

## 📖 Problem Statement

You are given an `n x n` binary matrix `grid` where `1` represents land and `0` represents water.

An **island** is a 4-directionally connected group of `1`'s not connected to any other `1`'s. There are **exactly two islands** in `grid`.

You may change `0`'s to `1`'s to connect the two islands to form **one island**.

Return _the smallest number of_`0` _'s you must flip to connect the two islands_.

**Example 1:**
    
    
    **Input:** grid = [[0,1],[1,0]]
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** grid = [[0,1,0],[0,0,0],[0,0,1]]
    **Output:** 2
    

**Example 3:**
    
    
    **Input:** grid = [[1,1,1,1,1],[1,0,0,0,1],[1,0,1,0,1],[1,0,0,0,1],[1,1,1,1,1]]
    **Output:** 1
    

**Constraints:**

  * `n == grid.length == grid[i].length`
  * `2 <= n <= 100`
  * `grid[i][j]` is either `0` or `1`.
  * There are exactly two islands in `grid`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0934_ShortestBridge_Approach1_test.py`](../../../../../../test/python/matrix/lc_0934_shortest_bridge/Solution0934_ShortestBridge_Approach1_test.py) · [`Solution0934_ShortestBridge_Approach2_test.py`](../../../../../../test/python/matrix/lc_0934_shortest_bridge/Solution0934_ShortestBridge_Approach2_test.py) · [`Solution0934_ShortestBridge_Approach3_test.py`](../../../../../../test/python/matrix/lc_0934_shortest_bridge/Solution0934_ShortestBridge_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0934_ShortestBridge_Approach1.py`](./Solution0934_ShortestBridge_Approach1.py)

```python
class Solution0934_ShortestBridge_Approach1:
    def shortestBridge(self, grid: List[List[int]]) -> int:
        n = len(grid)
        first_x, first_y = -1, -1
        # Find any land cell, and we treat it as a cell of island A.
        for i in range(n):
            for j in range(n):
                if grid[i][j] == 1:
                    first_x, first_y = i, j
                    break

        # Recursively check the neighboring land cell of current cell grid[x][y] and add all
        # land cells of island A to bfs_queue.
        def dfs(x, y):
            grid[x][y] = 2
            bfs_queue.append((x, y))
            for cur_x, cur_y in [
                (x + 1, y),
                (x - 1, y),
                (x, y + 1),
                (x, y - 1),
            ]:
                if (
                    0 <= cur_x < n
                    and 0 <= cur_y < n
                    and grid[cur_x][cur_y] == 1
                ):
                    dfs(cur_x, cur_y)

        # Add all land cells of island A to bfs_queue.
        bfs_queue = []
        dfs(first_x, first_y)

        distance = 0
        while bfs_queue:
            new_bfs = []
            for x, y in bfs_queue:
                for cur_x, cur_y in [
                    (x + 1, y),
                    (x - 1, y),
                    (x, y + 1),
                    (x, y - 1),
                ]:
                    if 0 <= cur_x < n and 0 <= cur_y < n:
                        if grid[cur_x][cur_y] == 1:
                            return distance
                        elif grid[cur_x][cur_y] == 0:
                            new_bfs.append((cur_x, cur_y))
                            grid[cur_x][cur_y] = -1

            # Once we finish one round without finding land cells of island B, we will
            # start the next round on all water cells that are 1 cell further away from
            # island A and increment the distance by 1.
            bfs_queue = new_bfs
            distance += 1

        return distance
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0934_ShortestBridge_Approach2.py`](./Solution0934_ShortestBridge_Approach2.py)

```python
class Solution0934_ShortestBridge_Approach2:
    def shortestBridge(self, grid: List[List[int]]) -> int:
        n = len(grid)
        first_x, first_y = -1, -1

        # Find any land cell, and we treat it as a cell of island A.
        for i in range(n):
            for j in range(n):
                if grid[i][j] == 1:
                    first_x, first_y = i, j
                    break

        # bfsQueue for BFS on land cells of island A; secondBfsQueue for BFS on water cells.
        bfs_queue = [(first_x, first_y)]
        second_bfs_queue = [(first_x, first_y)]
        grid[first_x][first_y] = 2

        # BFS for all land cells of island A and add them to second_bfs_queue.
        while bfs_queue:
            new_bfs = []
            for x, y in bfs_queue:
                for cur_x, cur_y in [(x + 1, y), (x - 1, y), (x, y + 1), (x, y - 1)]:
                    if 0 <= cur_x < n and 0 <= cur_y < n and grid[cur_x][cur_y] == 1:
                        new_bfs.append((cur_x, cur_y))
                        second_bfs_queue.append((cur_x, cur_y))
                        grid[cur_x][cur_y] = 2
            bfs_queue = new_bfs

        distance = 0
        while second_bfs_queue:
            new_bfs = []
            for x, y in second_bfs_queue:
                for cur_x, cur_y in [(x + 1, y), (x - 1, y), (x, y + 1), (x, y - 1)]:
                    if 0 <= cur_x < n and 0 <= cur_y < n:
                        if grid[cur_x][cur_y] == 1:
                            return distance
                        elif grid[cur_x][cur_y] == 0:
                            new_bfs.append((cur_x, cur_y))
                            grid[cur_x][cur_y] = -1

            # Once we finish one round without finding land cells of island B, we will
            # start the next round on all water cells that are 1 cell further away from
            # island A and increment the distance by 1.
            second_bfs_queue = new_bfs
            distance += 1

        return distance
```

### 🐍 Python 3: [Beats 100%🔥] | DFS + Multi-Source BFS , Easy Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0934_ShortestBridge_Approach3.py`](./Solution0934_ShortestBridge_Approach3.py)

#### 📝 Explanation

**🧠 Intuition**

The problem asks for the minimum number of 0s we need to flip to connect two separate islands. This is essentially finding the **shortest distance** between two components in a grid. Since there are only two islands, we can:

1. **Isolate** the first island entirely.
2. **Expand** from that island layer by layer (BFS) until we hit the second island.
The first time our BFS "touches" the second island, the distance traveled represents the minimum bridge length.

---

**🚀 Approach**

1. **Find and Label the First Island (DFS):**
* Traverse the grid to find the first cell containing a `1`.
* Use **DFS** to explore the entire island. Mark these cells as visited.
* While performing DFS, identify the "boundary" cells (or simply all island cells) and add them to a **Queue** for the next step.

2. **Multi-Source BFS to Find the Second Island:**
* The queue now contains all starting points for our bridge expansion.
* Perform a **BFS**. In each step, explore the four neighbors.
* If a neighbor is `0` and unvisited:
* Mark it visited and add it to the queue with an incremented distance.

* If a neighbor is `1` and unvisited:
* We have reached the second island! The current distance is our answer.

3. **Refined logic:** Your specific code increments `grid[i][j]` and uses a `val` starting at 3. The logic `return val - 2` effectively calculates the number of steps (0s flipped) between the two islands.

---

**📈 Complexity**

* **Time complexity:** *`O(n * n)`* — We visit each cell at most a constant number of times (once for DFS, once for BFS).
* **Space complexity:** *`O(n * n)`* — In the worst case, the `visited` array and the queue store all cells in the grid.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/shortest-bridge/solutions/7496104/)_

```python
class Solution0934_ShortestBridge_Approach3:
    def shortestBridge(self, grid: List[List[int]]) -> int:
        n = len(grid)
        directions = [(-1, 0), (1, 0), (0, 1), (0, -1)]
        visited = set()
        q = collections.deque()

        def dfs(r, c):
            visited.add((r, c))
            for dr, dc in directions:
                nr, nc = r + dr, c + dc
                if 0 <= nr < n and 0 <= nc < n and (nr, nc) not in visited:
                    if grid[nr][nc] == 0:
                        visited.add((nr, nc))
                        q.append((nr, nc, 1))
                    else:
                        dfs(nr, nc)

        found = False
        for i in range(n):
            for j in range(n):
                if grid[i][j] == 1:
                    dfs(i, j)
                    found = True
                    break
            if found: break

        while q:
            r, c, dist = q.popleft()
            for dr, dc in directions:
                nr, nc = r + dr, c + dc
                if 0 <= nr < n and 0 <= nc < n and (nr, nc) not in visited:
                    if grid[nr][nc] == 1:
                        return dist
                    visited.add((nr, nc))
                    q.append((nr, nc, dist + 1))
        return 0
```
