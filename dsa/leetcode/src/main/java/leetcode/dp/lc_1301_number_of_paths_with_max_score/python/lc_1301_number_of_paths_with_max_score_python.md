[← Back to Dynamic Programming](../../README.md)

# 🧩 #1301 — Number of Paths with Max Score (Python)

## 📖 Problem Statement

You are given a square `board` of characters. You can move on the board starting at the bottom right square marked with the character `'S'`.

You need to reach the top left square marked with the character `'E'`. The rest of the squares are labeled either with a numeric character `1, 2, ..., 9` or with an obstacle `'X'`. In one move you can go up, left or up-left (diagonally) only if there is no obstacle there.

Return a list of two integers: the first integer is the maximum sum of numeric characters you can collect, and the second is the number of such paths that you can take to get that maximum sum, **taken modulo`10^9 + 7`**.

In case there is no path, return `[0, 0]`.

**Example 1:**
    
    
    **Input:** board = ["E23","2X2","12S"]

    **Output:** [7,1]
    

**Example 2:**
    
    
    **Input:** board = ["E12","1X1","21S"]

    **Output:** [4,2]
    

**Example 3:**
    
    
    **Input:** board = ["E11","XXX","11S"]

    **Output:** [0,0]
    

**Constraints:**

  * `2 <= board.length == board[i].length <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1301_NumberOfPathsWithMaxScore_Approach1_test.py`](../../../../../../test/python/dp/lc_1301_number_of_paths_with_max_score/Solution1301_NumberOfPathsWithMaxScore_Approach1_test.py) · [`Solution1301_NumberOfPathsWithMaxScore_Approach2_test.py`](../../../../../../test/python/dp/lc_1301_number_of_paths_with_max_score/Solution1301_NumberOfPathsWithMaxScore_Approach2_test.py) · [`Solution1301_NumberOfPathsWithMaxScore_Approach3_test.py`](../../../../../../test/python/dp/lc_1301_number_of_paths_with_max_score/Solution1301_NumberOfPathsWithMaxScore_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1301_NumberOfPathsWithMaxScore_Approach1.py`](./Solution1301_NumberOfPathsWithMaxScore_Approach1.py)

```python
class Solution1301_NumberOfPathsWithMaxScore_Approach1:
    def pathsWithMaxScore(self, board: List[str]) -> List[int]:
        n = len(board)
        dp = [[[-1, 0]] * n for _ in range(n)]
        dp[n - 1][n - 1] = [0, 1]

        def update(x, y, u, v):
            if u >= n or v >= n or dp[u][v][0] == -1:
                return
            if dp[u][v][0] > dp[x][y][0]:
                dp[x][y] = dp[u][v][:]
            elif dp[u][v][0] == dp[x][y][0]:
                dp[x][y][1] += dp[u][v][1]

        for i in range(n - 1, -1, -1):
            for j in range(n - 1, -1, -1):
                if not (i == n - 1 and j == n - 1) and board[i][j] != "X":
                    update(i, j, i + 1, j)
                    update(i, j, i, j + 1)
                    update(i, j, i + 1, j + 1)
                    if dp[i][j][0] != -1:
                        dp[i][j][0] += (
                            0 if board[i][j] == "E" else ord(board[i][j]) - 48
                        )
        return (
            [dp[0][0][0], dp[0][0][1] % (10**9 + 7)]
            if dp[0][0][0] != -1
            else [0, 0]
        )
```

### 🐍 Python 2: 3ms | Beats 97.91% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1301_NumberOfPathsWithMaxScore_Approach2.py`](./Solution1301_NumberOfPathsWithMaxScore_Approach2.py)

#### 📝 Explanation

---

**Approach**

I use dynamic programming with two arrays for scores and two arrays for path counts.

`nextScore[j]` stores the best score from the cell in the row below at column `j` to `S`.

`nextWays[j]` stores how many paths achieve that score.

For the current row, I build:

* `currScore`
* `currWays`

I process rows from bottom to top.

Inside each row, I process columns from right to left.

This order is important because when I am at `(i, j)`:

* the cell below is already stored in `nextScore[j]`
* the cell to the right is already stored in `currScore[j + 1]`
* the diagonal cell is already stored in `nextScore[j + 1]`

I use `-1` as the score for an unreachable cell. This works because every real path score is at least `0`.

For the `S` cell, I directly set:

* score = `0`
* ways = `1`

For an obstacle, I leave the cell unreachable.

For every other cell:

1. I check the three possible next cells.
2. I find the maximum reachable score.
3. I add the path counts of every next cell having that score.
4. I add the current digit to the score.
5. I take the path count modulo `10^9 + 7`.

After processing a row, I make it the new `next` row.

At the end, the answer is stored for cell `(0, 0)`.

If `(0, 0)` is unreachable, I return `[0, 0]`.

---

_Explanation source: [original post](https://leetcode.com/problems/number-of-paths-with-max-score/solutions/8376648/)_

```python
class Solution1301_NumberOfPathsWithMaxScore_Approach2:
    def pathsWithMaxScore(self, board: List[str]) -> List[int]:
        MOD = 10**9 + 7
        n = len(board)

        next_score = [-1] * (n + 1)
        next_ways = [0] * (n + 1)

        for i in range(n - 1, -1, -1):
            # Fresh arrays store the current row.
            curr_score = [-1] * (n + 1)
            curr_ways = [0] * (n + 1)

            for j in range(n - 1, -1, -1):
                cell = board[i][j]

                if cell == 'X':
                    continue

                if cell == 'S':
                    curr_score[j] = 0
                    curr_ways[j] = 1
                    continue

                best = max(
                    next_score[j],
                    curr_score[j + 1],
                    next_score[j + 1]
                )

                if best == -1:
                    continue

                ways = 0

                if next_score[j] == best:
                    ways += next_ways[j]
                if curr_score[j + 1] == best:
                    ways += curr_ways[j + 1]
                if next_score[j + 1] == best:
                    ways += next_ways[j + 1]

                value = 0 if cell == 'E' else int(cell)

                curr_score[j] = best + value
                curr_ways[j] = ways % MOD

            next_score = curr_score
            next_ways = curr_ways

        if next_score[0] == -1:
            return [0, 0]

        return [next_score[0], next_ways[0]]
```

### 🐍 Python 3: God is Great 388+4 =392 days — [`Solution1301_NumberOfPathsWithMaxScore_Approach3.py`](./Solution1301_NumberOfPathsWithMaxScore_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-paths-with-max-score/solutions/8376758/)_

```python
class Solution1301_NumberOfPathsWithMaxScore_Approach3:
    def pathsWithMaxScore(self, board: List[str]) -> List[int]:
        grid = []
        self.dp = {}
        for i in range(len(board)) :
            row = list(board[i])
            for k in range(len(row)) :
                row[k] = -1 if row[k] == 'X' else int(row[k]) if row[k] >= '1' and row[k] <= '9' else 0
            grid.append(row)

        def dfsUtil(i, j) :
            if i >= len(grid) or j >= len(grid[0]) or grid[i][j] == -1 :
                return (float(-inf), float(-inf))

            if i == len(grid)-1 and j == len(grid)-1 :
                return (0, 1)

            if (i, j) in self.dp :
                return self.dp[(i, j)]

            down = dfsUtil(i+1, j)
            right = dfsUtil(i, j+1)
            diagonal = dfsUtil(i+1, j+1)

            max_sum = max(down[0], max(right[0], diagonal[0]))
            total_paths = 0

            total_paths += down[-1] if down[0] == max_sum else 0
            total_paths += right[-1] if right[0] == max_sum else 0
            total_paths += diagonal[-1] if diagonal[0] == max_sum else 0

            self.dp[(i, j)] = [max_sum+grid[i][j], total_paths]
            return [max_sum+grid[i][j], total_paths] 

        max_sum, paths = dfsUtil(0, 0)
        return [max_sum % ((10 ** 9) + 7), paths % ((10 ** 9) + 7)] if max_sum != float(-inf) else (0, 0)
```
