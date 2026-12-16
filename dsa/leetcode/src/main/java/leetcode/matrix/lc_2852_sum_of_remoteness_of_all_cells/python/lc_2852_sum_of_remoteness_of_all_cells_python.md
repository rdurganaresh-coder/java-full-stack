[← Back to Matrices & Grids](../../README.md)

# 🧩 #2852 — Sum of Remoteness of All Cells (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/sum-of-remoteness-of-all-cells/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution2852_SumOfRemotenessOfAllCells_Approach1_test.py`](../../../../../../test/python/matrix/lc_2852_sum_of_remoteness_of_all_cells/Solution2852_SumOfRemotenessOfAllCells_Approach1_test.py) · [`Solution2852_SumOfRemotenessOfAllCells_Approach2_test.py`](../../../../../../test/python/matrix/lc_2852_sum_of_remoteness_of_all_cells/Solution2852_SumOfRemotenessOfAllCells_Approach2_test.py) · [`Solution2852_SumOfRemotenessOfAllCells_Approach3_test.py`](../../../../../../test/python/matrix/lc_2852_sum_of_remoteness_of_all_cells/Solution2852_SumOfRemotenessOfAllCells_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2852_SumOfRemotenessOfAllCells_Approach1.py`](./Solution2852_SumOfRemotenessOfAllCells_Approach1.py)

```python
class Solution2852_SumOfRemotenessOfAllCells_Approach1:
    def sumRemoteness(self, grid: list[list[int]]) -> int:
        # Direction arrays for moving up, down, left, right
        self.dir = [(0, 1), (0, -1), (1, 0), (-1, 0)]
        n = len(grid)

        # Calculate total sum of all non-blocked cells
        total_sum = sum(val for row in grid for val in row if val != -1)

        # Calculate remoteness for each non-blocked cell
        result = 0
        for row in range(n):
            for col in range(n):
                if grid[row][col] > 0:
                    # arr[0] = sum of reachable cells
                    # arr[1] = count of reachable cells
                    arr = [0, 0]
                    self._dfs(grid, row, col, arr)
                    result += (total_sum - arr[0]) * arr[1]

        return result

    # DFS to find sum and count of all cells reachable from (row, col)
    def _dfs(
        self, grid: list[list[int]], row: int, col: int, arr: list
    ) -> None:
        arr[0] += grid[row][col]  # Add current cell value to sum
        arr[1] += 1  # Increment reachable cells count
        grid[row][col] = -1  # Mark as visited

        # Explore all 4 directions
        for di, dj in self.dir:
            new_row, new_col = row + di, col + dj
            if self._is_valid(grid, new_row, new_col):
                self._dfs(grid, new_row, new_col, arr)

    # Checks if cell (row, col) is within grid bounds and not blocked/visited
    def _is_valid(self, grid: list[list[int]], row: int, col: int) -> bool:
        n = len(grid)
        return 0 <= row < n and 0 <= col < n and grid[row][col] > 0
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2852_SumOfRemotenessOfAllCells_Approach2.py`](./Solution2852_SumOfRemotenessOfAllCells_Approach2.py)

```python
class Solution2852_SumOfRemotenessOfAllCells_Approach2:
    def sumRemoteness(self, grid: list[list[int]]) -> int:
        # Direction arrays for moving up, down, left, right
        self.dir = [(0, 1), (0, -1), (1, 0), (-1, 0)]
        n = len(grid)

        # Calculate total sum of all non-blocked cells
        total_sum = sum(val for row in grid for val in row if val != -1)

        # Calculate remoteness for each non-blocked cell
        result = 0
        for row in range(n):
            for col in range(n):
                if grid[row][col] > 0:
                    result += self._bfs(grid, row, col, total_sum)

        return result

    # BFS to find sum and count of all cells reachable from (row, col)
    def _bfs(
        self, grid: list[list[int]], row: int, col: int, total_sum: int
    ) -> int:
        comp_sum = grid[row][col]  # Sum of values in current component
        comp_size = 1  # Number of cells in component
        grid[row][col] = -1  # Mark as visited

        queue = deque([(row, col)])
        while queue:
            curr_row, curr_col = queue.popleft()

            # Explore all 4 directions
            for di, dj in self.dir:
                new_row, new_col = curr_row + di, curr_col + dj
                if self._is_valid(grid, new_row, new_col):
                    queue.append((new_row, new_col))
                    comp_sum += grid[new_row][new_col]
                    comp_size += 1
                    grid[new_row][new_col] = -1  # Mark as visited

        # Return remoteness value for this component
        return (total_sum - comp_sum) * comp_size

    # Checks if cell (row, col) is within grid bounds and not blocked/visited
    def _is_valid(self, grid: list[list[int]], row: int, col: int) -> bool:
        n = len(grid)
        return 0 <= row < n and 0 <= col < n and grid[row][col] > 0
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2852_SumOfRemotenessOfAllCells_Approach3.py`](./Solution2852_SumOfRemotenessOfAllCells_Approach3.py)

```python
class Solution2852_SumOfRemotenessOfAllCells_Approach3:
    def sumRemoteness(self, grid: list[list[int]]) -> int:
        # Direction arrays for moving up, down, left, right
        self.dir = [(0, 1), (0, -1), (1, 0), (-1, 0)]
        n = len(grid)

        # Initialize Union-Find data structure with size n*n
        uf = self._UnionFind(n)

        # First pass: Connect all adjacent non-blocked cells into components
        for row in range(n):
            for col in range(n):
                # Skip blocked cells
                if grid[row][col] == -1:
                    continue

                # For each valid cell, check all 4 adjacent cells
                for di, dj in self.dir:
                    new_row, new_col = row + di, col + dj
                    # If adjacent cell is valid, connect it to current cell
                    if self._is_valid(grid, new_row, new_col):
                        # Convert 2D coordinates to 1D index and union them
                        uf.union(
                            self._get_index(n, row, col),
                            self._get_index(n, new_row, new_col),
                        )

        # Second pass: Calculate sum of values in each connected component
        comp_sum = {}  # Maps component root to its sum
        total_sum = 0

        for row in range(n):
            for col in range(n):
                if grid[row][col] == -1:
                    continue

                # Find the root of current cell's component
                parent = uf.find(self._get_index(n, row, col))
                # Add current cell's value to its component sum
                comp_sum[parent] = comp_sum.get(parent, 0) + grid[row][col]
                total_sum += grid[row][col]

        # Third pass: Calculate remoteness sum
        # For each cell, remoteness = (total_sum - sum of its component)
        result = sum(
            total_sum - comp_sum[uf.find(self._get_index(n, row, col))]
            for row in range(n)
            for col in range(n)
            if grid[row][col] != -1
        )

        return result

    class _UnionFind:
        def __init__(self, n: int):
            # Initialize all cells as individual components
            self.parent = [-1] * (n * n)
            self.rank = [1] * (n * n)

        def find(self, index: int) -> int:
            # Find with path compression for better performance
            if self.parent[index] == -1:
                return index
            self.parent[index] = self.find(self.parent[index])
            return self.parent[index]

        def union(self, idx1: int, idx2: int):
            # Union by linking roots directly
            root1 = self.find(idx1)
            root2 = self.find(idx2)

            if root1 == root2:  # Already in same component
                return

            # Make the root with the higher rank the parent of the other root
            if self.rank[root1] < self.rank[root2]:
                self.parent[root1] = root2
            elif self.rank[root1] > self.rank[root2]:
                self.parent[root2] = root1
            else:
                self.parent[root2] = root1
                self.rank[root1] += 1

    def _get_index(self, n: int, row: int, col: int) -> int:
        # Converts 2D coordinates to 1D index
        return row * n + col

    def _is_valid(self, grid: list[list[int]], row: int, col: int) -> bool:
        # Checks if cell (row, col) is within grid bounds and not blocked
        n = len(grid)
        return 0 <= row < n and 0 <= col < n and grid[row][col] != -1
```
