[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2812 — Find the Safest Path in a Grid (Python)

## 📖 Problem Statement

You are given a **0-indexed** 2D matrix `grid` of size `n x n`, where `(r, c)` represents:

  * A cell containing a thief if `grid[r][c] = 1`
  * An empty cell if `grid[r][c] = 0`



You are initially positioned at cell `(0, 0)`. In one move, you can move to any adjacent cell in the grid, including cells containing thieves.

The **safeness factor** of a path on the grid is defined as the **minimum** manhattan distance from any cell in the path to any thief in the grid.

Return _the**maximum safeness factor** of all paths leading to cell _`(n - 1, n - 1)`_._

An **adjacent** cell of cell `(r, c)`, is one of the cells `(r, c + 1)`, `(r, c - 1)`, `(r + 1, c)` and `(r - 1, c)` if it exists.

The **Manhattan distance** between two cells `(a, b)` and `(x, y)` is equal to `|a - x| + |b - y|`, where `|val|` denotes the absolute value of val.

**Example 1:**

![](../java/images/lc_2812_find_the_safest_path_in_a_grid_img1.png)
    
    
    **Input:** grid = [[1,0,0],[0,0,0],[0,0,1]]
    **Output:** 0
    **Explanation:** All paths from (0, 0) to (n - 1, n - 1) go through the thieves in cells (0, 0) and (n - 1, n - 1).
    

**Example 2:**

![](../java/images/lc_2812_find_the_safest_path_in_a_grid_img2.png)
    
    
    **Input:** grid = [[0,0,1],[0,0,0],[0,0,0]]
    **Output:** 2
    **Explanation:** The path depicted in the picture above has a safeness factor of 2 since:
    - The closest cell of the path to the thief at cell (0, 2) is cell (0, 0). The distance between them is | 0 - 0 | + | 0 - 2 | = 2.
    It can be shown that there are no other paths with a higher safeness factor.
    

**Example 3:**

![](../java/images/lc_2812_find_the_safest_path_in_a_grid_img3.png)
    
    
    **Input:** grid = [[0,0,0,1],[0,0,0,0],[0,0,0,0],[1,0,0,0]]
    **Output:** 2
    **Explanation:** The path depicted in the picture above has a safeness factor of 2 since:
    - The closest cell of the path to the thief at cell (0, 3) is cell (1, 2). The distance between them is | 0 - 1 | + | 3 - 2 | = 2.
    - The closest cell of the path to the thief at cell (3, 0) is cell (3, 2). The distance between them is | 3 - 3 | + | 0 - 2 | = 2.
    It can be shown that there are no other paths with a higher safeness factor.
    

**Constraints:**

  * `1 <= grid.length == n <= 400`
  * `grid[i].length == n`
  * `grid[i][j]` is either `0` or `1`.
  * There is at least one thief in the `grid`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2812_FindTheSafestPathInAGrid_Approach1_test.py`](../../../../../../test/python/heaps/lc_2812_find_the_safest_path_in_a_grid/Solution2812_FindTheSafestPathInAGrid_Approach1_test.py) · [`Solution2812_FindTheSafestPathInAGrid_Approach2_test.py`](../../../../../../test/python/heaps/lc_2812_find_the_safest_path_in_a_grid/Solution2812_FindTheSafestPathInAGrid_Approach2_test.py) · [`Solution2812_FindTheSafestPathInAGrid_Approach3_test.py`](../../../../../../test/python/heaps/lc_2812_find_the_safest_path_in_a_grid/Solution2812_FindTheSafestPathInAGrid_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2812_FindTheSafestPathInAGrid_Approach1.py`](./Solution2812_FindTheSafestPathInAGrid_Approach1.py)

```python
class Solution2812_FindTheSafestPathInAGrid_Approach1:

    # Directions for moving to neighboring cells: right, left, down, up
    dir = [(0, 1), (0, -1), (1, 0), (-1, 0)]

    def maximumSafenessFactor(self, grid: List[List[int]]) -> int:
        n = len(grid)

        multi_source_queue = deque()
        # Mark thieves as 0 and empty cells as -1, and push thieves to the queue
        for i in range(n):
            for j in range(n):
                if grid[i][j] == 1:
                    # Push thief coordinates to the queue
                    multi_source_queue.append((i, j))
                    # Mark thief cell with 0
                    grid[i][j] = 0
                else:
                    # Mark empty cell with -1
                    grid[i][j] = -1

        # Calculate safeness factor for each cell using BFS
        while multi_source_queue:
            size = len(multi_source_queue)
            while size > 0:
                curr = multi_source_queue.popleft()
                # Check neighboring cells
                for d in self.dir:
                    di, dj = curr[0] + d[0], curr[1] + d[1]
                    val = grid[curr[0]][curr[1]]
                    # Check if the cell is valid and unvisited
                    if self.isValidCell(grid, di, dj) and grid[di][dj] == -1:
                        # Update safeness factor and push to the queue
                        grid[di][dj] = val + 1
                        multi_source_queue.append((di, dj))
                size -= 1

        # Binary search for maximum safeness factor
        start, end, res = 0, 0, -1
        for i in range(n):
            for j in range(n):
                # Set end as the maximum safeness factor possible
                end = max(end, grid[i][j])

        while start <= end:
            mid = start + (end - start) // 2
            if self.isValidSafeness(grid, mid):
                # Store valid safeness and search for larger ones
                res = mid
                start = mid + 1
            else:
                end = mid - 1

        return res

    # Check if a given cell lies within the grid
    def isValidCell(self, grid, i, j) -> bool:
        n = len(grid)
        return 0 <= i < n and 0 <= j < n

    # Check if a path exists with given minimum safeness value
    def isValidSafeness(self, grid, min_safeness) -> bool:
        n = len(grid)

        # Check if the source and destination cells satisfy minimum safeness
        if grid[0][0] < min_safeness or grid[n - 1][n - 1] < min_safeness:
            return False

        traversal_queue = deque([(0, 0)])
        visited = [[False] * n for _ in range(n)]
        visited[0][0] = True

        # Breadth-first search to find a valid path
        while traversal_queue:
            curr = traversal_queue.popleft()
            if curr[0] == n - 1 and curr[1] == n - 1:
                return True  # Valid path found

            # Check neighboring cells
            for d in self.dir:
                di, dj = curr[0] + d[0], curr[1] + d[1]
                # Check if the neighboring cell is valid and unvisited
                if self.isValidCell(grid, di, dj) and not visited[di][dj] and grid[di][dj] >= min_safeness:
                    visited[di][dj] = True
                    traversal_queue.append((di, dj))

        return False  # No valid path found
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2812_FindTheSafestPathInAGrid_Approach2.py`](./Solution2812_FindTheSafestPathInAGrid_Approach2.py)

```python
class Solution2812_FindTheSafestPathInAGrid_Approach2:

    # Directions for moving to neighboring cells: right, left, down, up
    dir = [(0, 1), (0, -1), (1, 0), (-1, 0)]

    def maximumSafenessFactor(self, grid: List[List[int]]) -> int:
        n = len(grid)

        multi_source_queue = deque()
        # Mark thieves as 0 and empty cells as -1, and push thieves to the queue
        for i in range(n):
            for j in range(n):
                if grid[i][j] == 1:
                    # Push thief coordinates to the queue
                    multi_source_queue.append((i, j))
                    # Mark thief cell with 0
                    grid[i][j] = 0
                else:
                    # Mark empty cell with -1
                    grid[i][j] = -1

        # Calculate safeness factor for each cell using BFS
        while multi_source_queue:
            size = len(multi_source_queue)
            while size > 0:
                curr = multi_source_queue.popleft()
                # Check neighboring cells
                for d in self.dir:
                    di, dj = curr[0] + d[0], curr[1] + d[1]
                    val = grid[curr[0]][curr[1]]
                    # Check if the cell is valid and unvisited
                    if self.isValidCell(grid, di, dj) and grid[di][dj] == -1:
                        # Update safeness factor and push to the queue
                        grid[di][dj] = val + 1
                        multi_source_queue.append((di, dj))
                size -= 1

        # Priority queue to prioritize cells with higher safeness factor
        pq = [[-grid[0][0], 0, 0]] # [maximum_safeness_till_now, x-coordinate, y-coordinate]
        grid[0][0] = -1 # Mark the source cell as visited

        # BFS to find the path with maximum safeness factor
        while pq:
            safeness, i, j = heapq.heappop(pq)

            # If reached the destination, return safeness factor
            if i == n - 1 and j == n - 1:
                return -safeness

            # Check neighboring cells
            for d in self.dir:
                di, dj = i + d[0], j + d[1]
                # Check if the neighboring cell is valid and unvisited
                if self.isValidCell(grid, di, dj) and grid[di][dj] != -1:
                    heapq.heappush(pq, [-min(-safeness, grid[di][dj]), di, dj])
                    grid[di][dj] = -1

        return -1

    # Check if a given cell lies within the grid
    def isValidCell(self, grid, i, j) -> bool:
        n = len(grid)
        return 0 <= i < n and 0 <= j < n
```

### 🐍 Python 3: BFS + Modified Dijkstra's Algorithm | video solution available — [`Solution2812_FindTheSafestPathInAGrid_Approach3.py`](./Solution2812_FindTheSafestPathInAGrid_Approach3.py)

#### 📝 Explanation

**Intuition**

steps:
1. first of all we need minimum distance of each cell from every thief, so for this we will apply multi source bfs.
- we find all the thiefs and store in a queue.
- then we apply bfs from every thief.
-

2. so after BFS, we will get a score matrix in which every cell store the distance from its nearest thief.
3. next we need to find the path with the maximum safeness value or we can say path whose minimum score is maximum.
4.

5. so then we use modified dijkstra algorithm to find the path from (0,0) to (n-1,n-1) with maximum safeness value.
- we use a priority queue that stores {score,{x,y}} where x and y is the coordinates and score is the safeness value.
- initially we put {score[0][0],{0,0}} in pq
- then when we take an element from pq, we check if it (n-1,n-1)
- if yes, we get our safeness value
- else we find the path to the neighbours and calculate the new safeness value as min(current_safeness, score of neighbour)

_Explanation source: [original post](https://leetcode.com/problems/find-the-safest-path-in-a-grid/solutions/8368689/)_

```python
class Solution2812_FindTheSafestPathInAGrid_Approach3:
    def maximumSafenessFactor(self, grid: List[List[int]]) -> int:
        n = len(grid)

        if grid[0][0] == 1 or grid[n - 1][n - 1] == 1:
            return 0

        directions = [(0, -1), (0, 1), (-1, 0), (1, 0)]

        score = [[float('inf')] * n for _ in range(n)]

        q = deque()

        # Finding all thieves
        for i in range(n):
            for j in range(n):
                if grid[i][j] == 1:
                    score[i][j] = 0
                    q.append((i, j))

        # Multi-source BFS
        while q:
            x, y = q.popleft()

            for dx, dy in directions:
                nx, ny = x + dx, y + dy

                if (0 <= nx < n and 0 <= ny < n and
                        score[nx][ny] > score[x][y] + 1):
                    score[nx][ny] = score[x][y] + 1
                    q.append((nx, ny))

        visited = [[False] * n for _ in range(n)]

        # Max Heap using negative values
        pq = [(-score[0][0], 0, 0)]

        while pq:
            neg_safe, x, y = heapq.heappop(pq)
            safe = -neg_safe

            if x == n - 1 and y == n - 1:
                return safe

            if visited[x][y]:
                continue

            visited[x][y] = True

            for dx, dy in directions:
                nx, ny = x + dx, y + dy

                if (0 <= nx < n and 0 <= ny < n and
                        not visited[nx][ny]):

                    new_safe = min(safe, score[nx][ny])
                    heapq.heappush(pq, (-new_safe, nx, ny))

        return -1
```
