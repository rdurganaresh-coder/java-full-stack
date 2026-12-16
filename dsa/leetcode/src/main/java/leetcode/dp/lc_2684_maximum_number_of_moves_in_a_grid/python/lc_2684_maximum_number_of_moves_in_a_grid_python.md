[← Back to Dynamic Programming](../../README.md)

# 🧩 #2684 — Maximum Number of Moves in a Grid (Python)

## 📖 Problem Statement

You are given a **0-indexed** `m x n` matrix `grid` consisting of **positive** integers.

You can start at **any** cell in the first column of the matrix, and traverse the grid in the following way:

  * From a cell `(row, col)`, you can move to any of the cells: `(row - 1, col + 1)`, `(row, col + 1)` and `(row + 1, col + 1)` such that the value of the cell you move to, should be **strictly** bigger than the value of the current cell.



Return _the**maximum** number of **moves** that you can perform._

**Example 1:**

![](../java/images/lc_2684_maximum_number_of_moves_in_a_grid_img1.png)
    
    
    **Input:** grid = [[2,4,3,5],[5,4,9,3],[3,4,2,11],[10,9,13,15]]
    **Output:** 3
    **Explanation:** We can start at the cell (0, 0) and make the following moves:
    - (0, 0) -> (0, 1).
    - (0, 1) -> (1, 2).
    - (1, 2) -> (2, 3).
    It can be shown that it is the maximum number of moves that can be made.

**Example 2:**
    
    
    ![](../java/images/lc_2684_maximum_number_of_moves_in_a_grid_img2.png)
    **Input:** grid = [[3,2,4],[2,1,9],[1,1,7]]
    **Output:** 0
    **Explanation:** Starting from any cell in the first column we cannot perform any moves.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `2 <= m, n <= 1000`
  * `4 <= m * n <= 10^5`
  * `1 <= grid[i][j] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2684_MaximumNumberOfMovesInAGrid_Approach1_test.py`](../../../../../../test/python/dp/lc_2684_maximum_number_of_moves_in_a_grid/Solution2684_MaximumNumberOfMovesInAGrid_Approach1_test.py) · [`Solution2684_MaximumNumberOfMovesInAGrid_Approach2_test.py`](../../../../../../test/python/dp/lc_2684_maximum_number_of_moves_in_a_grid/Solution2684_MaximumNumberOfMovesInAGrid_Approach2_test.py) · [`Solution2684_MaximumNumberOfMovesInAGrid_Approach3_test.py`](../../../../../../test/python/dp/lc_2684_maximum_number_of_moves_in_a_grid/Solution2684_MaximumNumberOfMovesInAGrid_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2684_MaximumNumberOfMovesInAGrid_Approach1.py`](./Solution2684_MaximumNumberOfMovesInAGrid_Approach1.py)

```python
class Solution2684_MaximumNumberOfMovesInAGrid_Approach1:
    # The three possible directions for the next column.
    dirs = [-1, 0, 1]

    def maxMoves(self, grid):
        M, N = len(grid), len(grid[0])

        q = deque()
        vis = [[False] * N for _ in range(M)]

        # Enqueue the cells in the first column.
        for i in range(M):
            vis[i][0] = True
            q.append((i, 0, 0))

        max_moves = 0
        while q:
            sz = len(q)

            for _ in range(sz):
                row, col, count = q.popleft()

                # Update the maximum moves made so far.
                max_moves = max(max_moves, count)

                for dir in self.dirs:
                    # Next cell after the move.
                    new_row, new_col = row + dir, col + 1

                    # If the next cell isn't visited yet and is greater than
                    # the current cell value, add it to the queue with the
                    # incremented move count.
                    if (
                        0 <= new_row < M
                        and 0 <= new_col < N
                        and not vis[new_row][new_col]
                        and grid[row][col] < grid[new_row][new_col]
                    ):
                        vis[new_row][new_col] = True
                        q.append((new_row, new_col, count + 1))

        return max_moves
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2684_MaximumNumberOfMovesInAGrid_Approach2.py`](./Solution2684_MaximumNumberOfMovesInAGrid_Approach2.py)

```python
class Solution2684_MaximumNumberOfMovesInAGrid_Approach2:
    # The three possible directions for the next column.
    dirs = [-1, 0, 1]

    def DFS(self, row, col, grid, dp):
        M, N = len(grid), len(grid[0])

        # If we have already calculated the moves required for this cell, return the answer.
        if dp[row][col] != -1:
            return dp[row][col]

        max_moves = 0
        for dir in self.dirs:
            # Next cell after the move.
            new_row, new_col = row + dir, col + 1

            # If the next cell is valid and greater than the current cell value,
            # perform recursion to that cell with updated value of moves.
            if (
                0 <= new_row < M
                and 0 <= new_col < N
                and grid[row][col] < grid[new_row][new_col]
            ):
                max_moves = max(
                    max_moves, 1 + self.DFS(new_row, new_col, grid, dp)
                )

        dp[row][col] = max_moves
        return max_moves

    def maxMoves(self, grid):
        M, N = len(grid), len(grid[0])

        # Initialize the dp array with -1 indicating uncomputed cells.
        dp = [[-1] * N for _ in range(M)]

        max_moves = 0
        # Start DFS from each cell in the first column.
        for i in range(M):
            moves_required = self.DFS(i, 0, grid, dp)
            max_moves = max(max_moves, moves_required)

        return max_moves
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2684_MaximumNumberOfMovesInAGrid_Approach3.py`](./Solution2684_MaximumNumberOfMovesInAGrid_Approach3.py)

```python
class Solution2684_MaximumNumberOfMovesInAGrid_Approach3:
    def maxMoves(self, grid):
        M, N = len(grid), len(grid[0])

        # Create a 2D list for dp, initialized to 0.
        dp = [[0] * N for _ in range(M)]

        # Initialize the first column with moves as 1.
        for i in range(M):
            dp[i][0] = 1

        max_moves = 0
        for j in range(1, N):
            for i in range(M):
                # Check all three possible previous cells:
                # (i, j-1), (i-1, j-1), (i+1, j-1)
                if grid[i][j] > grid[i][j - 1] and dp[i][j - 1] > 0:
                    dp[i][j] = max(dp[i][j], dp[i][j - 1] + 1)
                if (
                    i - 1 >= 0
                    and grid[i][j] > grid[i - 1][j - 1]
                    and dp[i - 1][j - 1] > 0
                ):
                    dp[i][j] = max(dp[i][j], dp[i - 1][j - 1] + 1)
                if (
                    i + 1 < M
                    and grid[i][j] > grid[i + 1][j - 1]
                    and dp[i + 1][j - 1] > 0
                ):
                    dp[i][j] = max(dp[i][j], dp[i + 1][j - 1] + 1)

                max_moves = max(max_moves, dp[i][j] - 1)

        return max_moves
```
