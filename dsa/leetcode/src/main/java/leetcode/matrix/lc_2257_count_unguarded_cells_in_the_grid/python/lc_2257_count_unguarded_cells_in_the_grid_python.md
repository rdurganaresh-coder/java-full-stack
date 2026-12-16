[← Back to Matrices & Grids](../../README.md)

# 🧩 #2257 — Count Unguarded Cells in the Grid (Python)

## 📖 Problem Statement

You are given two integers `m` and `n` representing a **0-indexed** `m x n` grid. You are also given two 2D integer arrays `guards` and `walls` where `guards[i] = [row_i, col_i]` and `walls[j] = [row_j, col_j]` represent the positions of the `i^th` guard and `j^th` wall respectively.

A guard can see **every** cell in the four cardinal directions (north, east, south, or west) starting from their position unless **obstructed** by a wall or another guard. A cell is **guarded** if there is **at least** one guard that can see it.

Return _the number of unoccupied cells that are**not** **guarded**._

**Example 1:**

![](../java/images/lc_2257_count_unguarded_cells_in_the_grid_img1.png)
    
    
    **Input:** m = 4, n = 6, guards = [[0,0],[1,1],[2,3]], walls = [[0,1],[2,2],[1,4]]
    **Output:** 7
    **Explanation:** The guarded and unguarded cells are shown in red and green respectively in the above diagram.
    There are a total of 7 unguarded cells, so we return 7.
    

**Example 2:**

![](../java/images/lc_2257_count_unguarded_cells_in_the_grid_img2.png)
    
    
    **Input:** m = 3, n = 3, guards = [[1,1]], walls = [[0,1],[1,0],[2,1],[1,2]]
    **Output:** 4
    **Explanation:** The unguarded cells are shown in green in the above diagram.
    There are a total of 4 unguarded cells, so we return 4.
    

**Constraints:**

  * `1 <= m, n <= 10^5`
  * `2 <= m * n <= 10^5`
  * `1 <= guards.length, walls.length <= 5 * 10^4`
  * `2 <= guards.length + walls.length <= m * n`
  * `guards[i].length == walls[j].length == 2`
  * `0 <= row_i, row_j < m`
  * `0 <= col_i, col_j < n`
  * All the positions in `guards` and `walls` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2257_CountUnguardedCellsInTheGrid_Approach1_test.py`](../../../../../../test/python/matrix/lc_2257_count_unguarded_cells_in_the_grid/Solution2257_CountUnguardedCellsInTheGrid_Approach1_test.py) · [`Solution2257_CountUnguardedCellsInTheGrid_Approach2_test.py`](../../../../../../test/python/matrix/lc_2257_count_unguarded_cells_in_the_grid/Solution2257_CountUnguardedCellsInTheGrid_Approach2_test.py) · [`Solution2257_CountUnguardedCellsInTheGrid_Approach3_test.py`](../../../../../../test/python/matrix/lc_2257_count_unguarded_cells_in_the_grid/Solution2257_CountUnguardedCellsInTheGrid_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2257_CountUnguardedCellsInTheGrid_Approach1.py`](./Solution2257_CountUnguardedCellsInTheGrid_Approach1.py)

```python
class Solution2257_CountUnguardedCellsInTheGrid_Approach1:
    UNGUARDED = 0
    GUARDED = 1
    GUARD = 2
    WALL = 3

    def _mark_guarded(self, row: int, col: int, grid: List[List[int]]) -> None:
        # Traverse upwards
        for r in range(row - 1, -1, -1):
            if grid[r][col] == self.WALL or grid[r][col] == self.GUARD:
                break
            grid[r][col] = self.GUARDED

        # Traverse downwards
        for r in range(row + 1, len(grid)):
            if grid[r][col] == self.WALL or grid[r][col] == self.GUARD:
                break
            grid[r][col] = self.GUARDED

        # Traverse leftwards
        for c in range(col - 1, -1, -1):
            if grid[row][c] == self.WALL or grid[row][c] == self.GUARD:
                break
            grid[row][c] = self.GUARDED

        # Traverse rightwards
        for c in range(col + 1, len(grid[0])):
            if grid[row][c] == self.WALL or grid[row][c] == self.GUARD:
                break
            grid[row][c] = self.GUARDED

    def countUnguarded(
        self, m: int, n: int, guards: List[List[int]], walls: List[List[int]]
    ) -> int:
        grid = [[self.UNGUARDED] * n for _ in range(m)]

        # Mark guards' positions
        for guard in guards:
            grid[guard[0]][guard[1]] = self.GUARD

        # Mark walls' positions
        for wall in walls:
            grid[wall[0]][wall[1]] = self.WALL

        # Mark cells as guarded by traversing from each guard
        for guard in guards:
            self._mark_guarded(guard[0], guard[1], grid)

        # Count unguarded cells
        count = 0
        for row in grid:
            for cell in row:
                if cell == self.UNGUARDED:
                    count += 1

        return count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2257_CountUnguardedCellsInTheGrid_Approach2.py`](./Solution2257_CountUnguardedCellsInTheGrid_Approach2.py)

```python
class Solution2257_CountUnguardedCellsInTheGrid_Approach2:
    UNGUARDED = 0
    GUARDED = 1
    GUARD = 2
    WALL = 3

    # Depth-First Search to mark guarded cells
    def _recurse(
        self, row: int, col: int, grid: List[List[int]], direction: str
    ) -> None:
        if (
            row < 0
            or row >= len(grid)
            or col < 0
            or col >= len(grid[0])
            or grid[row][col] == self.GUARD
            or grid[row][col] == self.WALL
        ):
            return

        grid[row][col] = self.GUARDED  # Mark cell as guarded
        if direction == "U":
            self._recurse(row - 1, col, grid, "U")  # Up
        if direction == "D":
            self._recurse(row + 1, col, grid, "D")  # Down
        if direction == "L":
            self._recurse(row, col - 1, grid, "L")  # Left
        if direction == "R":
            self._recurse(row, col + 1, grid, "R")  # Right

    def countUnguarded(
        self, m: int, n: int, guards: List[List[int]], walls: List[List[int]]
    ) -> int:
        grid = [[self.UNGUARDED] * n for _ in range(m)]

        # Mark guards' positions
        for guard in guards:
            grid[guard[0]][guard[1]] = self.GUARD

        # Mark walls' positions
        for wall in walls:
            grid[wall[0]][wall[1]] = self.WALL

        # Mark cells as guarded by traversing from each guard
        for guard in guards:
            self._recurse(guard[0] - 1, guard[1], grid, "U")  # Up
            self._recurse(guard[0] + 1, guard[1], grid, "D")  # Down
            self._recurse(guard[0], guard[1] - 1, grid, "L")  # Left
            self._recurse(guard[0], guard[1] + 1, grid, "R")  # Right

        # Count unguarded cells
        count = sum(row.count(self.UNGUARDED) for row in grid)
        return count
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2257_CountUnguardedCellsInTheGrid_Approach3.py`](./Solution2257_CountUnguardedCellsInTheGrid_Approach3.py)

```python
class Solution2257_CountUnguardedCellsInTheGrid_Approach3:
    UNGUARDED = 0
    GUARDED = 1
    GUARD = 2
    WALL = 3

    def countUnguarded(
        self, m: int, n: int, guards: List[List[int]], walls: List[List[int]]
    ) -> int:
        grid = [[self.UNGUARDED] * n for _ in range(m)]

        # Mark guards' positions
        for row, col in guards:
            grid[row][col] = self.GUARD

        # Mark walls' positions
        for row, col in walls:
            grid[row][col] = self.WALL

        # Updates the visibility of a cell based on the current guard line state.
        def _updatecell_visibility(row, col, is_guard_line_active):
            # If current cell is a guard, reactivate the guard line
            if grid[row][col] == self.GUARD:
                return True

            # If current cell is a wall, deactivate the guard line
            if grid[row][col] == self.WALL:
                return False

            # If guard line is active, mark cell as guarded
            if is_guard_line_active:
                grid[row][col] = self.GUARDED
            return is_guard_line_active

        # Horizontal passes
        for row in range(m):
            is_guard_line_active = grid[row][0] == self.GUARD
            for col in range(1, n):
                is_guard_line_active = _updatecell_visibility(
                    row, col, is_guard_line_active
                )
            is_guard_line_active = grid[row][n - 1] == self.GUARD
            for col in range(n - 2, -1, -1):
                is_guard_line_active = _updatecell_visibility(
                    row, col, is_guard_line_active
                )

        # Vertical passes
        for col in range(n):
            is_guard_line_active = grid[0][col] == self.GUARD
            for row in range(1, m):
                is_guard_line_active = _updatecell_visibility(
                    row, col, is_guard_line_active
                )
            is_guard_line_active = grid[m - 1][col] == self.GUARD
            for row in range(m - 2, -1, -1):
                is_guard_line_active = _updatecell_visibility(
                    row, col, is_guard_line_active
                )

        # Count unguarded cells
        count = 0
        for row in range(m):
            for col in range(n):
                if grid[row][col] == self.UNGUARDED:
                    count += 1
        return count
```
