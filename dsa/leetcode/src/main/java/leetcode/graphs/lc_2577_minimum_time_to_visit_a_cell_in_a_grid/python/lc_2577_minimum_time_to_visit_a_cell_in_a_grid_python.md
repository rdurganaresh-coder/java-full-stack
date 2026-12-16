[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #2577 — Minimum Time to Visit a Cell In a Grid (Python)

## 📖 Problem Statement

You are given a `m x n` matrix `grid` consisting of **non-negative** integers where `grid[row][col]` represents the **minimum** time required to be able to visit the cell `(row, col)`, which means you can visit the cell `(row, col)` only when the time you visit it is greater than or equal to `grid[row][col]`.

You are standing in the **top-left** cell of the matrix in the `0^th` second, and you must move to **any** adjacent cell in the four directions: up, down, left, and right. Each move you make takes 1 second.

Return _the**minimum** time required in which you can visit the bottom-right cell of the matrix_. If you cannot visit the bottom-right cell, then return `-1`.

**Example 1:**

![](../java/images/lc_2577_minimum_time_to_visit_a_cell_in_a_grid_img1.png)
    
    
    **Input:** grid = [[0,1,3,2],[5,1,2,5],[4,3,8,6]]
    **Output:** 7
    **Explanation:** One of the paths that we can take is the following:
    - at t = 0, we are on the cell (0,0).
    - at t = 1, we move to the cell (0,1). It is possible because grid[0][1] <= 1.
    - at t = 2, we move to the cell (1,1). It is possible because grid[1][1] <= 2.
    - at t = 3, we move to the cell (1,2). It is possible because grid[1][2] <= 3.
    - at t = 4, we move to the cell (1,1). It is possible because grid[1][1] <= 4.
    - at t = 5, we move to the cell (1,2). It is possible because grid[1][2] <= 5.
    - at t = 6, we move to the cell (1,3). It is possible because grid[1][3] <= 6.
    - at t = 7, we move to the cell (2,3). It is possible because grid[2][3] <= 7.
    The final time is 7. It can be shown that it is the minimum time possible.
    

**Example 2:**

![](../java/images/lc_2577_minimum_time_to_visit_a_cell_in_a_grid_img2.png)
    
    
    **Input:** grid = [[0,2,4],[3,2,1],[1,0,4]]
    **Output:** -1
    **Explanation:** There is no path from the top left to the bottom-right cell.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `2 <= m, n <= 1000`
  * `4 <= m * n <= 10^5`
  * `0 <= grid[i][j] <= 10^5`
  * `grid[0][0] == 0`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2577_MinimumTimeToVisitACellInAGrid_Approach1_test.py`](../../../../../../test/python/graphs/lc_2577_minimum_time_to_visit_a_cell_in_a_grid/Solution2577_MinimumTimeToVisitACellInAGrid_Approach1_test.py) · [`Solution2577_MinimumTimeToVisitACellInAGrid_Approach2_test.py`](../../../../../../test/python/graphs/lc_2577_minimum_time_to_visit_a_cell_in_a_grid/Solution2577_MinimumTimeToVisitACellInAGrid_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2577_MinimumTimeToVisitACellInAGrid_Approach1.py`](./Solution2577_MinimumTimeToVisitACellInAGrid_Approach1.py)

```python
class Solution2577_MinimumTimeToVisitACellInAGrid_Approach1:
    def minimumTime(self, grid: List[List[int]]) -> int:
        # If both initial moves require more than 1 second, impossible to proceed
        if grid[0][1] > 1 and grid[1][0] > 1:
            return -1

        rows, cols = len(grid), len(grid[0])
        # Possible movements: down, up, right, left
        directions = [(1, 0), (-1, 0), (0, 1), (0, -1)]
        visited = set()

        # Priority queue stores (time, row, col)
        # Ordered by minimum time to reach each cell
        pq = [(grid[0][0], 0, 0)]

        while pq:
            time, row, col = heapq.heappop(pq)

            # Check if reached target
            if (row, col) == (rows - 1, cols - 1):
                return time

            # Skip if cell already visited
            if (row, col) in visited:
                continue
            visited.add((row, col))

            # Try all four directions
            for dx, dy in directions:
                next_row, next_col = row + dx, col + dy

                if not self._is_valid(visited, next_row, next_col, rows, cols):
                    continue

                # Calculate the wait time needed to move to next cell
                wait_time = (
                    1 if (grid[next_row][next_col] - time) % 2 == 0 else 0
                )
                next_time = max(grid[next_row][next_col] + wait_time, time + 1)
                heapq.heappush(pq, (next_time, next_row, next_col))

        return -1

    # Checks if given cell coordinates are valid and unvisited
    def _is_valid(self, visited, row, col, rows, cols):
        return 0 <= row < rows and 0 <= col < cols and (row, col) not in visited
```

### 🐍 Python 2: Dijkstra's Algorithm||87ms Beats 100% — [`Solution2577_MinimumTimeToVisitACellInAGrid_Approach2.py`](./Solution2577_MinimumTimeToVisitACellInAGrid_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It's again a question on shortest path.
So, Dijkstra's Algorithm is applied again.
The solution is almost the same in solving [3341. Find Minimum Time to Reach Last Room I](https://leetcode.com/problems/find-minimum-time-to-reach-last-room-i/solutions/6721588/dijkstra-s-algorithm-c-beats-99-38-py3/). Instead of waiting til the time comes, just make a back and forth movement when necessary, the number of such steps can be any multiple of 2.

Python code is made.
A* search solution is added.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. The only edge case is when `grid[1][0]>1 && grid[0][1]>1`, just return -1.
2. Use matrix convention $n \times m$ matrix `grid`
3. Set min heap `pq` to hold the info tuple `(time, i, j)`; this part  can be slightly modified for the speed.
4.  The distance matrix is 2d array `time`; this part can be modified.
4. Push info tuple at (0, 0) with time=0 to pq; set `time[0][0]=0`
5. As long as `pq` is not empty, proceed the BFS over `pq`
6. Get the info tuple from the top, say `[t, i, j] = pq.top()` then pop
7. If reaching the destination return `t`
8. Traverse all four directions, check the adjacent cell `isOutside(r, s, n, m)`, if yes skip it
9. Compute minimum time to reach (r, s)

11. update if this path having quicker time

12. End of the loop, put `return -1;` that will never reach.
13. Version 2 & Version 3 are so made that 2D arrays are converted into 1D ones, & possibly use C-arrays.
14. The 3rd C++ version `pq` holds the 64-bit int `((uint64_t)time<<32)+idx(i, j))` which is a C-array.
15. The pop, push in 1st version is replaced by `pop_heap, push_heap` in the 3rd version.
**Why no visited array?**

Dijkstra's Algorithm is in fact a Greedy Algorithm finding the shortest path with ****non-negative weights****. In the codes `if (nextTime < time[r][s]){...}` eliminates the possiblity for revisiting the cell `(r,s)`. By several times of praticing Dijsktra's Algorithm, it makes me to figure out this fact.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(nm \log(nm))$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(nm)$$
**Code||C++ v1 131ms Beats 96.32%||C++ v3 87ms Beats 100%**

**Dijkstra's algorithm is suitible to find the shortest path in a weighted Graph**

[Please turn on English subtitles if necessary. 1631  Path With Minimum Effort]
Many questions can be solved by using variants of Dijkstra's algorithm.
[1631. Path With Minimum Effort](https://leetcode.com/problems/path-with-minimum-effort/solutions/4049711/c-dijkstra-s-algorithm-vs-dfs-binary-search-vs-union-find-pseudo-metric-91-ms-beats-98-93/)
[2699. Modify Graph Edge Weights](https://leetcode.com/problems/modify-graph-edge-weights/solutions/5709135/dijkstras-algo-finds-min-distance-by-adding-wildcard-edges477ms-beats-9485/)
[2290. Minimum Obstacle Removal to Reach Corner](https://leetcode.com/problems/minimum-obstacle-removal-to-reach-corner/solutions/6090250/dijkstra-algorithm-with-weights-same-as-grid-vs-bfs-over-circular-deque-beats-100/)
[3341. Find Minimum Time to Reach Last Room I](https://leetcode.com/problems/find-minimum-time-to-reach-last-room-i/solutions/6000622/dijkstra-shortest-path18ms-beats-100/)
[2699. Modify Graph Edge Weights](https://leetcode.com/problems/modify-graph-edge-weights/solutions/5709135/dijkstras-algo-finds-min-distance-by-adding-wildcard-edges477ms-beats-9485/)<--Hardest one ever solved
**Python code**

**A* search**

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-visit-a-cell-in-a-grid/solutions/6093154/)_

```python
class Solution2577_MinimumTimeToVisitACellInAGrid_Approach2:
    def minimumTime(self, grid: List[List[int]]) -> int:
        if grid[1][0] > 1 and grid[0][1] > 1:
            return -1
        R, C = len(grid), len(grid[0])

        def isOutside(i, j):
            return i < 0 or i >= R or j < 0 or j >= C

        def idx(i, j):
            return i * C + j

        N = R * C
        time = [2**31] * N
        pq = [0]

        time[0] = 0
        while len(pq):
            tij = heappop(pq)
            t, ij = tij >> 32, tij & ((1 << 30) - 1)
            i, j = divmod(ij, C)
            if i == R - 1 and j == C - 1:
                return t

            for di, dj in [(0, 1), (1, 0), (0, -1), (-1, 0)]:
                r, s = i + di, j + dj
                if isOutside(r, s):
                    continue

                w = 0 if (grid[r][s] - t) & 1 else 1
                nextTime = max(t + 1, grid[r][s] + w)

                rs = idx(r, s)
                if nextTime < time[rs]:
                    time[rs] = nextTime
                    heappush(pq, (nextTime << 32) + rs)
        return -1
```
