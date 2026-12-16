[← Back to Matrices & Grids](../../README.md)

# 🧩 #1091 — Shortest Path in Binary Matrix (Python)

## 📖 Problem Statement

Given an `n x n` binary matrix `grid`, return _the length of the shortest**clear path** in the matrix_. If there is no clear path, return `-1`.

A **clear path** in a binary matrix is a path from the **top-left** cell (i.e., `(0, 0)`) to the **bottom-right** cell (i.e., `(n - 1, n - 1)`) such that:

  * All the visited cells of the path are `0`.
  * All the adjacent cells of the path are **8-directionally** connected (i.e., they are different and they share an edge or a corner).



The **length of a clear path** is the number of visited cells of this path.

**Example 1:**

![](../java/images/lc_1091_shortest_path_in_binary_matrix_img1.png)
    
    
    **Input:** grid = [[0,1],[1,0]]
    **Output:** 2
    

**Example 2:**

![](../java/images/lc_1091_shortest_path_in_binary_matrix_img2.png)
    
    
    **Input:** grid = [[0,0,0],[1,1,0],[1,1,0]]
    **Output:** 4
    

**Example 3:**
    
    
    **Input:** grid = [[1,0,0],[1,1,0],[1,1,0]]
    **Output:** -1
    

**Constraints:**

  * `n == grid.length`
  * `n == grid[i].length`
  * `1 <= n <= 100`
  * `grid[i][j] is 0 or 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1091_ShortestPathInBinaryMatrix_Approach1_test.py`](../../../../../../test/python/matrix/lc_1091_shortest_path_in_binary_matrix/Solution1091_ShortestPathInBinaryMatrix_Approach1_test.py) · [`Solution1091_ShortestPathInBinaryMatrix_Approach2_test.py`](../../../../../../test/python/matrix/lc_1091_shortest_path_in_binary_matrix/Solution1091_ShortestPathInBinaryMatrix_Approach2_test.py) · [`Solution1091_ShortestPathInBinaryMatrix_Approach3_test.py`](../../../../../../test/python/matrix/lc_1091_shortest_path_in_binary_matrix/Solution1091_ShortestPathInBinaryMatrix_Approach3_test.py)

### 🐍 Python 1: [Super Easy🔥] | 8-Directional BFS Explanation🚀 | Java, C++, Python, JavaScript — [`Solution1091_ShortestPathInBinaryMatrix_Approach1.py`](./Solution1091_ShortestPathInBinaryMatrix_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

The problem asks for the shortest path from the top-left cell to the bottom-right cell in a binary matrix. Since the edges between adjacent cells (including diagonals) all have an equal weight of 1, this is a **Shortest Path in an unweighted graph** problem. **Breadth-First Search (BFS)** is the optimal algorithm for this scenario. BFS explores all possible paths layer by layer—first visiting all cells at distance 2, then distance 3, and so on. This guarantees that the first time we reach the destination, the path taken is the shortest possible.

---

**🚀 Approach**

1. **Sanity Check:** If the starting cell `(0,0)` or the target cell `(n-1, n-1)` is blocked (contains a `1`), a path is impossible. Return -1 immediately.
2. **Initialize BFS:**
* Create a **Queue** and add the starting coordinate `(0,0)`.
* Maintain a `visited` 2D array (or modify the grid in-place) to avoid processing the same cell twice.
* Use a `dist` array or store the current path length within the queue elements.

3. **8-Directional Movement:** Unlike standard grid problems, this allows movement in **8 directions** (horizontal, vertical, and diagonal). Define a `directions` array to represent these offsets.
4. **Process Queue:**
* While the queue is not empty, poll the current cell.
* If the current cell is the bottom-right target, return the accumulated distance.
* Check all 8 neighbors. If a neighbor is within bounds, is a `0` (clear path), and hasn't been visited:
* Mark it as visited.
* Update its distance as `current_dist + 1`.
* Add it to the queue.

5. **Termination:** If the queue becomes empty and the target wasn't reached, return -1.

---

**📈 Complexity**

* **Time complexity:** *`O(n * n)`* — In the worst case, we visit every cell in the  matrix once.
* **Space complexity:** *`O(n * n)`* — To store the `visited` array and the BFS queue.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/shortest-path-in-binary-matrix/solutions/7505103/)_

```python
class Solution1091_ShortestPathInBinaryMatrix_Approach1:
    def shortestPathBinaryMatrix(self, grid: List[List[int]]) -> int:
        n = len(grid)
        if grid[0][0] == 1 or grid[n-1][n-1] == 1:
            return -1

        queue = collections.deque([(0, 0, 1)]) # (row, col, distance)
        grid[0][0] = 1 # Mark as visited

        while queue:
            r, c, d = queue.popleft()
            if r == n - 1 and c == n - 1:
                return d

            # Explore all **8 neighbors**
            for dr in range(-1, 2):
                for dc in range(-1, 2):
                    if dr == 0 and dc == 0: continue
                    nr, nc = r + dr, c + dc
                    if 0 <= nr < n and 0 <= nc < n and grid[nr][nc] == 0:
                        grid[nr][nc] = 1
                        queue.append((nr, nc, d + 1))
        return -1
```

### 🐍 Python 2: BFS solution || Explanation || complexities Explained || Java || Python || Cpp — [`Solution1091_ShortestPathInBinaryMatrix_Approach2.py`](./Solution1091_ShortestPathInBinaryMatrix_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem involves finding the shortest path in a grid where movement is allowed in 8 directions, similar to a Breadth-First Search (BFS) in an unweighted graph. The BFS algorithm ensures that we explore the shortest path first, making it a suitable choice.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Check Edge Cases**:
   - If the start or end cell is blocked (`grid[0][0] != 0` or `grid[n-1][n-1] != 0`), return `-1` immediately as no path is possible.

2. **Initialize BFS**:
   - Use a queue to keep track of the current cell and the path length.
   - Create a visited array to avoid re-visiting cells.

3. **Directions**:
   - Define all 8 possible directions to move (up, down, left, right, and diagonals).

4. **Perform BFS**:
   - For the current cell, explore all possible moves.
   - If a move is valid (within bounds, unvisited, and not blocked), mark the cell as visited, and push it into the queue with an incremented path length.

5. **End Condition**:
   - If the destination cell (`grid[n-1][n-1]`) is reached, return the current path length.

6. **No Path**:
   - If the queue is empty and the destination is not reached, return `-1`.

**Complexity**

- Time complexity:
  $$O(N^2)$$
  - Each cell is visited at most once, and checking the 8 neighbors takes constant time.

- Space complexity:
  $$O(N^2)$$
  - The queue and visited array both require space proportional to the grid size.

_Explanation source: [original post](https://leetcode.com/problems/shortest-path-in-binary-matrix/solutions/6271487/)_

```python
class Solution1091_ShortestPathInBinaryMatrix_Approach2:
    def shortestPathBinaryMatrix(self, grid):
        n = len(grid)

        # Check if start or end cell is blocked
        if grid[0][0] != 0 or grid[n - 1][n - 1] != 0:
            return -1

        # Directions for 8 possible moves
        directions = [
            (0, -1), (0, 1), (1, 0), (-1, 0), 
            (-1, -1), (1, 1), (-1, 1), (1, -1)
        ]

        # BFS queue: (row, col, distance)
        q = deque([(0, 0, 1)])

        # Visited array
        vis = [[False] * n for _ in range(n)]
        vis[0][0] = True

        while q:
            row, col, dist = q.popleft()

            # If we reach the bottom-right cell, return the distance
            if row == n - 1 and col == n - 1:
                return dist

            # Explore all 8 directions
            for dr, dc in directions:
                newRow, newCol = row + dr, col + dc

                # Check if the new cell is valid and unvisited
                if 0 <= newRow < n and 0 <= newCol < n and grid[newRow][newCol] == 0 and not vis[newRow][newCol]:
                    vis[newRow][newCol] = True  # Mark as visited
                    q.append((newRow, newCol, dist + 1))

        # If no path is found, return -1
        return -1
```

### 🐍 Python 3: NeetCode Python — [`Solution1091_ShortestPathInBinaryMatrix_Approach3.py`](./Solution1091_ShortestPathInBinaryMatrix_Approach3.py)

```python
class Solution1091_ShortestPathInBinaryMatrix_Approach3:
    def shortestPathBinaryMatrix(self, grid: List[List[int]]) -> int:
        N = len(grid)
        q = deque([(0, 0, 1)]) # r, c, length
        visit = set((0, 0))
        direct = [[0, 1], [1, 0], [0, -1], [-1, 0],
                  [1, 1], [-1, -1], [1, -1], [-1, 1]]
        while q:
            r, c, length = q.popleft()
            if (min(r, c) < 0 or max(r, c) >= N or
                grid[r][c]):
                continue
            if r == N - 1 and c == N - 1:
                return length
            for dr, dc in direct:
                if (r + dr, c + dc) not in visit:
                    q.append((r + dr, c + dc, length + 1))
                    visit.add((r + dr, c + dc))
        return -1
```
