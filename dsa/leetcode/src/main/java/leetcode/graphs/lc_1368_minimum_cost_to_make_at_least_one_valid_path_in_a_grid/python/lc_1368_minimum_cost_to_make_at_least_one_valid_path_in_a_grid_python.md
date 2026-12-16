[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #1368 — Minimum Cost to Make at Least One Valid Path in a Grid (Python)

## 📖 Problem Statement

Given an `m x n` grid. Each cell of the grid has a sign pointing to the next cell you should visit if you are currently in this cell. The sign of `grid[i][j]` can be:

  * `1` which means go to the cell to the right. (i.e go from `grid[i][j]` to `grid[i][j + 1]`)
  * `2` which means go to the cell to the left. (i.e go from `grid[i][j]` to `grid[i][j - 1]`)
  * `3` which means go to the lower cell. (i.e go from `grid[i][j]` to `grid[i + 1][j]`)
  * `4` which means go to the upper cell. (i.e go from `grid[i][j]` to `grid[i - 1][j]`)



Notice that there could be some signs on the cells of the grid that point outside the grid.

You will initially start at the upper left cell `(0, 0)`. A valid path in the grid is a path that starts from the upper left cell `(0, 0)` and ends at the bottom-right cell `(m - 1, n - 1)` following the signs on the grid. The valid path does not have to be the shortest.

You can modify the sign on a cell with `cost = 1`. You can modify the sign on a cell **one time only**.

Return _the minimum cost to make the grid have at least one valid path_.

**Example 1:**

![](../java/images/lc_1368_minimum_cost_to_make_at_least_one_valid_path_in_a_grid_img1.png)
    
    
    **Input:** grid = [[1,1,1,1],[2,2,2,2],[1,1,1,1],[2,2,2,2]]
    **Output:** 3
    **Explanation:** You will start at point (0, 0).
    The path to (3, 3) is as follows. (0, 0) --> (0, 1) --> (0, 2) --> (0, 3) change the arrow to down with cost = 1 --> (1, 3) --> (1, 2) --> (1, 1) --> (1, 0) change the arrow to down with cost = 1 --> (2, 0) --> (2, 1) --> (2, 2) --> (2, 3) change the arrow to down with cost = 1 --> (3, 3)
    The total cost = 3.
    

**Example 2:**

![](../java/images/lc_1368_minimum_cost_to_make_at_least_one_valid_path_in_a_grid_img2.png)
    
    
    **Input:** grid = [[1,1,3],[3,2,2],[1,1,4]]
    **Output:** 0
    **Explanation:** You can follow the path from (0, 0) to (2, 2).
    

**Example 3:**

![](../java/images/lc_1368_minimum_cost_to_make_at_least_one_valid_path_in_a_grid_img3.png)
    
    
    **Input:** grid = [[1,2],[4,3]]
    **Output:** 1
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 100`
  * `1 <= grid[i][j] <= 4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach1_test.py`](../../../../../../test/python/graphs/lc_1368_minimum_cost_to_make_at_least_one_valid_path_in_a_grid/Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach1_test.py) · [`Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2_test.py`](../../../../../../test/python/graphs/lc_1368_minimum_cost_to_make_at_least_one_valid_path_in_a_grid/Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2_test.py) · [`Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3_test.py`](../../../../../../test/python/graphs/lc_1368_minimum_cost_to_make_at_least_one_valid_path_in_a_grid/Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach1.py`](./Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach1.py)

```python
class Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach1:
    def minCost(self, grid: List[List[int]]) -> int:
        num_rows, num_cols = len(grid), len(grid[0])

        # Initialize all cells with max value
        min_changes = [[float("inf")] * num_cols for _ in range(num_rows)]
        min_changes[0][0] = 0

        while True:
            # Store previous state to check for convergence
            prev_state = [row[:] for row in min_changes]

            # Forward pass: check cells coming from left and top
            for row in range(num_rows):
                for col in range(num_cols):
                    # Check cell above
                    if row > 0:
                        min_changes[row][col] = min(
                            min_changes[row][col],
                            min_changes[row - 1][col]
                            + (0 if grid[row - 1][col] == 3 else 1),
                        )
                    # Check cell to the left
                    if col > 0:
                        min_changes[row][col] = min(
                            min_changes[row][col],
                            min_changes[row][col - 1]
                            + (0 if grid[row][col - 1] == 1 else 1),
                        )

            # Backward pass: check cells coming from right and bottom
            for row in range(num_rows - 1, -1, -1):
                for col in range(num_cols - 1, -1, -1):
                    # Check cell below
                    if row < num_rows - 1:
                        min_changes[row][col] = min(
                            min_changes[row][col],
                            min_changes[row + 1][col]
                            + (0 if grid[row + 1][col] == 4 else 1),
                        )
                    # Check cell to the right
                    if col < num_cols - 1:
                        min_changes[row][col] = min(
                            min_changes[row][col],
                            min_changes[row][col + 1]
                            + (0 if grid[row][col + 1] == 2 else 1),
                        )
            # If no changes were made in this iteration, we've found optimal solution
            if min_changes == prev_state:
                break

        return min_changes[num_rows - 1][num_cols - 1]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2.py`](./Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2.py)

```python
class Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2:
    # Direction vectors: right, left, down, up (matching grid values 1,2,3,4)
    _dirs = [(0, 1), (0, -1), (1, 0), (-1, 0)]

    def minCost(self, grid: List[List[int]]) -> int:
        num_rows, num_cols = len(grid), len(grid[0])

        # Min-heap ordered by cost. Each element is (cost, row, col)
        pq = [(0, 0, 0)]  # Using list as heap, elements are tuples
        min_cost = [[float("inf")] * num_cols for _ in range(num_rows)]
        min_cost[0][0] = 0

        while pq:
            cost, row, col = heapq.heappop(pq)

            # Skip if we've found a better path to this cell
            if min_cost[row][col] != cost:
                continue

            # Try all four directions
            for d, (dx, dy) in enumerate(self._dirs):
                new_row, new_col = row + dx, col + dy

                # Check if new position is valid
                if 0 <= new_row < num_rows and 0 <= new_col < num_cols:
                    # Add cost=1 if we need to change direction
                    new_cost = cost + (d != (grid[row][col] - 1))

                    # Update if we found a better path
                    if min_cost[new_row][new_col] > new_cost:
                        min_cost[new_row][new_col] = new_cost
                        heapq.heappush(pq, (new_cost, new_row, new_col))

        return min_cost[num_rows - 1][num_cols - 1]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3.py`](./Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3.py)

```python
class Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3:
    # Direction vectors: right, left, down, up (matching grid values 1,2,3,4)
    _dirs = [(0, 1), (0, -1), (1, 0), (-1, 0)]

    def minCost(self, grid: List[List[int]]) -> int:
        num_rows, num_cols = len(grid), len(grid[0])

        # Track minimum cost to reach each cell
        min_cost = [[float("inf")] * num_cols for _ in range(num_rows)]
        min_cost[0][0] = 0

        # Use deque for 0-1 BFS - add zero cost moves to front, cost=1 to back
        deque = collections.deque([(0, 0)])

        while deque:
            row, col = deque.popleft()

            # Try all four directions
            for dir_idx, (dx, dy) in enumerate(self._dirs):
                new_row, new_col = row + dx, col + dy
                cost = 0 if grid[row][col] == dir_idx + 1 else 1

                # If position is valid and we found a better path
                if (
                    self._is_valid(new_row, new_col, num_rows, num_cols)
                    and min_cost[row][col] + cost < min_cost[new_row][new_col]
                ):

                    min_cost[new_row][new_col] = min_cost[row][col] + cost

                    # Add to back if cost=1, front if cost=0
                    if cost == 1:
                        deque.append((new_row, new_col))
                    else:
                        deque.appendleft((new_row, new_col))

        return min_cost[num_rows - 1][num_cols - 1]

    # Check if coordinates are within grid bounds
    def _is_valid(
        self, row: int, col: int, num_rows: int, num_cols: int
    ) -> bool:
        return 0 <= row < num_rows and 0 <= col < num_cols
```
