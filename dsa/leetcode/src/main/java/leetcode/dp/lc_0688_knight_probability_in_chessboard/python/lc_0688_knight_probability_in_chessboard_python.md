[← Back to Dynamic Programming](../../README.md)

# 🧩 #688 — Knight Probability in Chessboard (Python)

## 📖 Problem Statement

On an `n x n` chessboard, a knight starts at the cell `(row, column)` and attempts to make exactly `k` moves. The rows and columns are **0-indexed** , so the top-left cell is `(0, 0)`, and the bottom-right cell is `(n - 1, n - 1)`.

A chess knight has eight possible moves it can make, as illustrated below. Each move is two cells in a cardinal direction, then one cell in an orthogonal direction.

![](../java/images/lc_0688_knight_probability_in_chessboard_img1.png)

Each time the knight is to move, it chooses one of eight possible moves uniformly at random (even if the piece would go off the chessboard) and moves there.

The knight continues moving until it has made exactly `k` moves or has moved off the chessboard.

Return _the probability that the knight remains on the board after it has stopped moving_.

**Example 1:**
    
    
    **Input:** n = 3, k = 2, row = 0, column = 0
    **Output:** 0.06250
    **Explanation:** There are two moves (to (1,2), (2,1)) that will keep the knight on the board.
    From each of those positions, there are also two moves that will keep the knight on the board.
    The total probability the knight stays on the board is 0.0625.
    

**Example 2:**
    
    
    **Input:** n = 1, k = 0, row = 0, column = 0
    **Output:** 1.00000
    

**Constraints:**

  * `1 <= n <= 25`
  * `0 <= k <= 100`
  * `0 <= row, column <= n - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0688_KnightProbabilityInChessboard_Approach1_test.py`](../../../../../../test/python/dp/lc_0688_knight_probability_in_chessboard/Solution0688_KnightProbabilityInChessboard_Approach1_test.py) · [`Solution0688_KnightProbabilityInChessboard_Approach2_test.py`](../../../../../../test/python/dp/lc_0688_knight_probability_in_chessboard/Solution0688_KnightProbabilityInChessboard_Approach2_test.py) · [`Solution0688_KnightProbabilityInChessboard_Approach3_test.py`](../../../../../../test/python/dp/lc_0688_knight_probability_in_chessboard/Solution0688_KnightProbabilityInChessboard_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0688_KnightProbabilityInChessboard_Approach1.py`](./Solution0688_KnightProbabilityInChessboard_Approach1.py)

```python
class Solution0688_KnightProbabilityInChessboard_Approach1:
    def knightProbability(self, n: int, k: int, row: int, column: int) -> float:
        # Define possible directions for the knight's moves
        directions = [(1, 2), (1, -2), (-1, 2), (-1, -2),
                      (2, 1), (2, -1), (-2, 1), (-2, -1)]

        # Initialize the dynamic programming table
        dp = [[[0] * n for _ in range(n)] for _ in range(k + 1)]
        dp[0][row][column] = 1

        # Iterate over the number of moves
        for moves in range(1, k + 1):
            # Iterate over the cells on the chessboard
            for i in range(n):
                for j in range(n):
                    # Iterate over possible directions
                    for direction in directions:
                        prev_i, prev_j = i - direction[0], j - direction[1]
                        # Check if the previous cell is within the chessboard
                        if 0 <= prev_i < n and 0 <= prev_j < n:
                            # Add the previous probability
                            dp[moves][i][j] += dp[moves - 1][prev_i][prev_j]
                    # Divide by 8
                    dp[moves][i][j] /= 8

        # Calculate total probability by summing probabilities for all cells
        total_probability = sum(
            dp[k][i][j]
            for i in range(n)
            for j in range(n)
        )
        return total_probability
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0688_KnightProbabilityInChessboard_Approach2.py`](./Solution0688_KnightProbabilityInChessboard_Approach2.py)

```python
class Solution0688_KnightProbabilityInChessboard_Approach2:
    def knightProbability(self, n: int, k: int, row: int, column: int) -> float:
        # Define possible directions for the knight's moves
        directions = [(1, 2), (1, -2), (-1, 2), (-1, -2),
                      (2, 1), (2, -1), (-2, 1), (-2, -1)]

        # Initialize the previous and current DP arrays
        prev_dp = [[0] * n for _ in range(n)]
        curr_dp = [[0] * n for _ in range(n)]

        # Set the probability of the starting position to 1
        prev_dp[row][column] = 1

        # Iterate over the number of moves
        for moves in range(1, k + 1):
            # Iterate over the cells on the chessboard
            for i in range(n):
                for j in range(n):
                    # Reset the probability for the current cell
                    curr_dp[i][j] = 0

                    # Iterate over possible directions
                    for direction in directions:
                        prev_i, prev_j = i - direction[0], j - direction[1]
                        # Check if the previous cell is within the chessboard
                        if 0 <= prev_i < n and 0 <= prev_j < n:
                            # Update the probability for the current cell
                            curr_dp[i][j] += prev_dp[prev_i][prev_j] / 8

            # Swap the previous and current DP arrays
            prev_dp, curr_dp = curr_dp, prev_dp

        # Calculate the total probability
        total_probability = sum(
            prev_dp[i][j]
            for i in range(n)
            for j in range(n)
        )
        return total_probability
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0688_KnightProbabilityInChessboard_Approach3.py`](./Solution0688_KnightProbabilityInChessboard_Approach3.py)

```python
class Solution0688_KnightProbabilityInChessboard_Approach3:
    def knightProbability(self, n: int, k: int, row: int, column: int) -> float:
        directions = [(1, 2), (1, -2), (-1, 2), (-1, -2),
                      (2, 1), (2, -1), (-2, 1), (-2, -1)]
        dp = [[[-1] * n for _ in range(n)] for _ in range(k + 1)]

        def calculate_dp(moves, i, j):
            # Base case
            if moves == 0:
                if i == row and j == column:
                    return 1
                else:
                    return 0

            # Check if the value has already been calculated
            if dp[moves][i][j] != -1:
                return dp[moves][i][j]

            dp[moves][i][j] = 0

            # Iterate over possible directions
            for direction in directions:
                prev_i = i - direction[0]
                prev_j = j - direction[1]

                # Boundary check
                if 0 <= prev_i < n and 0 <= prev_j < n:
                    dp[moves][i][j] += calculate_dp(moves - 1, prev_i, prev_j)
            dp[moves][i][j] /= 8

            return dp[moves][i][j]

        # Calculate the total probability
        total_probability = sum(
            calculate_dp(k, i, j)
            for i in range(n)
            for j in range(n)
        )

        return total_probability
```
