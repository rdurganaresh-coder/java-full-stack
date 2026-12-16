[← Back to Matrices & Grids](../../README.md)

# 🧩 #1926 — Nearest Exit from Entrance in Maze (Python)

## 📖 Problem Statement

You are given an `m x n` matrix `maze` (**0-indexed**) with empty cells (represented as `'.'`) and walls (represented as `'+'`). You are also given the `entrance` of the maze, where `entrance = [entrance_row, entrance_col]` denotes the row and column of the cell you are initially standing at.

In one step, you can move one cell **up** , **down** , **left** , or **right**. You cannot step into a cell with a wall, and you cannot step outside the maze. Your goal is to find the **nearest exit** from the `entrance`. An **exit** is defined as an **empty cell** that is at the **border** of the `maze`. The `entrance` **does not count** as an exit.

Return _the**number of steps** in the shortest path from the _`entrance` _to the nearest exit, or_`-1` _if no such path exists_.

**Example 1:**

![](../java/images/lc_1926_nearest_exit_from_entrance_in_maze_img1.jpg)
    
    
    **Input:** maze = [["+","+",".","+"],[".",".",".","+"],["+","+","+","."]], entrance = [1,2]
    **Output:** 1
    **Explanation:** There are 3 exits in this maze at [1,0], [0,2], and [2,3].
    Initially, you are at the entrance cell [1,2].
    - You can reach [1,0] by moving 2 steps left.
    - You can reach [0,2] by moving 1 step up.
    It is impossible to reach [2,3] from the entrance.
    Thus, the nearest exit is [0,2], which is 1 step away.
    

**Example 2:**

![](../java/images/lc_1926_nearest_exit_from_entrance_in_maze_img2.jpg)
    
    
    **Input:** maze = [["+","+","+"],[".",".","."],["+","+","+"]], entrance = [1,0]
    **Output:** 2
    **Explanation:** There is 1 exit in this maze at [1,2].
    [1,0] does not count as an exit since it is the entrance cell.
    Initially, you are at the entrance cell [1,0].
    - You can reach [1,2] by moving 2 steps right.
    Thus, the nearest exit is [1,2], which is 2 steps away.
    

**Example 3:**

![](../java/images/lc_1926_nearest_exit_from_entrance_in_maze_img3.jpg)
    
    
    **Input:** maze = [[".","+"]], entrance = [0,0]
    **Output:** -1
    **Explanation:** There are no exits in this maze.
    

**Constraints:**

  * `maze.length == m`
  * `maze[i].length == n`
  * `1 <= m, n <= 100`
  * `maze[i][j]` is either `'.'` or `'+'`.
  * `entrance.length == 2`
  * `0 <= entrance_row < m`
  * `0 <= entrance_col < n`
  * `entrance` will always be an empty cell.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1926_NearestExitFromEntranceInMaze_test.py`](../../../../../../test/python/matrix/lc_1926_nearest_exit_from_entrance_in_maze/Solution1926_NearestExitFromEntranceInMaze_test.py)

### 🐍 Python 1: Beats 100% BFS Solution in Python with Explanation! — [`Solution1926_NearestExitFromEntranceInMaze.py`](./Solution1926_NearestExitFromEntranceInMaze.py)

#### 📝 Explanation

**`Approach: Breadth-First Search (BFS)`**

**`Problem Breakdown`**

- Given a `maze` represented as a 2D grid, where:
  - `.` represents open paths.
  - `+` represents walls.
- We start at a given `entrance` and must find the shortest path to the nearest exit.
- An exit is any open cell `.` on the boundary of the grid, except for the entrance itself.

---

**`Approach & Optimization`**

1. `Use Breadth-First Search (BFS) for Shortest Path`
   - BFS is optimal for finding the shortest distance in unweighted graphs like this maze.
   - A `queue` is used to explore all possible moves level by level.

2. `Mark Cells as Visited In-Place`
   - Instead of using a `visited` set, mark visited cells directly in `maze` with `+`.
   - This saves `O(n * m)` space, making it more memory-efficient.

3. `Exit Detection`
   - If a new cell `(new_x, new_y)` is on the boundary and not the entrance, return the current `steps + 1`.

---

**`Time and Space Complexity`**

- `Time Complexity: O(n * m)`
  - Each cell is processed at most once.
- `Space Complexity: O(n * m)`
  - The worst-case queue size stores all cells in the maze.

---

_Explanation source: [original post](https://leetcode.com/problems/nearest-exit-from-entrance-in-maze/solutions/6443886/)_

```python
from collections import deque
from typing import List

class Solution1926_NearestExitFromEntranceInMaze:
    def nearestExit(self, maze: List[List[str]], entrance: List[int]) -> int:
        # Directions for moving in 4 possible ways (down, right, up, left)
        directions = [(1, 0), (0, 1), (-1, 0), (0, -1)]

        rows, cols = len(maze), len(maze[0])
        x0, y0 = entrance

        # Use a queue for BFS with (row, col, steps)
        queue = deque([(x0, y0, 0)])
        maze[x0][y0] = '+'  # Mark entrance as visited to prevent re-visiting

        while queue:
            x, y, steps = queue.popleft()

            # Explore all four directions
            for dx, dy in directions:
                new_x, new_y = x + dx, y + dy

                if 0 <= new_x < rows and 0 <= new_y < cols and maze[new_x][new_y] == '.':
                    # If we reach an exit that is not the entrance
                    if new_x in [0, rows - 1] or new_y in [0, cols - 1]:
                        return steps + 1  

                    # Mark cell as visited and add to queue
                    maze[new_x][new_y] = '+'
                    queue.append((new_x, new_y, steps + 1))

        return -1  # No exit found
```
