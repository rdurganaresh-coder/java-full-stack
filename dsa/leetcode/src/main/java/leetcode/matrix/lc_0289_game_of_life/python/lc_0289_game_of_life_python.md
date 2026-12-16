[← Back to Matrices & Grids](../../README.md)

# 🧩 #289 — Game of Life (Python)

## 📖 Problem Statement

According to [Wikipedia's article](https://en.wikipedia.org/wiki/Conway%27s_Game_of_Life): "The **Game of Life** , also known simply as **Life** , is a cellular automaton devised by the British mathematician John Horton Conway in 1970."

The board is made up of an `m x n` grid of cells, where each cell has an initial state: **live** (represented by a `1`) or **dead** (represented by a `0`). Each cell interacts with its [eight neighbors](https://en.wikipedia.org/wiki/Moore_neighborhood) (horizontal, vertical, diagonal) using the following four rules (taken from the above Wikipedia article):

  1. Any live cell with fewer than two live neighbors dies as if caused by under-population.
  2. Any live cell with two or three live neighbors lives on to the next generation.
  3. Any live cell with more than three live neighbors dies, as if by over-population.
  4. Any dead cell with exactly three live neighbors becomes a live cell, as if by reproduction.



The next state of the board is determined by applying the above rules simultaneously to every cell in the current state of the `m x n` grid `board`. In this process, births and deaths occur **simultaneously**.

Given the current state of the `board`, **update** the `board` to reflect its next state.

**Note** that you do not need to return anything.

**Example 1:**

![](../java/images/lc_0289_game_of_life_img1.jpg)
    
    
    **Input:** board = [[0,1,0],[0,0,1],[1,1,1],[0,0,0]]
    **Output:** [[0,0,0],[1,0,1],[0,1,1],[0,1,0]]
    

**Example 2:**

![](../java/images/lc_0289_game_of_life_img2.jpg)
    
    
    **Input:** board = [[1,1],[1,0]]
    **Output:** [[1,1],[1,1]]
    

**Constraints:**

  * `m == board.length`
  * `n == board[i].length`
  * `1 <= m, n <= 25`
  * `board[i][j]` is `0` or `1`.



**Follow up:**

  * Could you solve it in-place? Remember that the board needs to be updated simultaneously: You cannot update some cells first and then use their updated values to update other cells.
  * In this question, we represent the board using a 2D array. In principle, the board is infinite, which would cause problems when the active area encroaches upon the border of the array (i.e., live cells reach the border). How would you address these problems?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0289_GameOfLife_Approach1_test.py`](../../../../../../test/python/matrix/lc_0289_game_of_life/Solution0289_GameOfLife_Approach1_test.py) · [`Solution0289_GameOfLife_Approach2_test.py`](../../../../../../test/python/matrix/lc_0289_game_of_life/Solution0289_GameOfLife_Approach2_test.py)

### 🐍 Python 1: [Beats 100%🔥] | In-place Constant Space🚀 | Java, C++, Python, JavaScript — [`Solution0289_GameOfLife_Approach1.py`](./Solution0289_GameOfLife_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

The core challenge is updating the board in-place without a second board. To solve this, we can encode state changes with temporary values. A live cell becoming dead can be marked as `2`, and a dead cell becoming live can be marked as `3`. This allows us to count neighbors based on original values (`1`s) while simultaneously marking changes. A second pass then finalizes the changes.

-----

**🚀 Approach**

1.  **First pass:** Iterate through the board. For each cell, count its live neighbors, considering both `1`s and `2`s as live. Based on the rules, mark cells that will change state with `2` (live to dead) or `3` (dead to live).
2.  **Second pass:** Iterate through the board again. Convert all `2`s to `0`s and `3`s to `1`s to reflect the final states.

-----

**📈 Complexity**

  - **Time complexity:** *`O(m * n)`* — We perform two passes over the `m x n` board.
  - **Space complexity:** *`O(1)`* — The modification is done in-place.

-----

**Please Upvote ⬆️ if it helped\!**

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/game-of-life/solutions/7161780/)_

```python
from typing import List

class Solution0289_GameOfLife_Approach1:
    def gameOfLife(self, board: List[List[int]]) -> None:
        n, m = len(board), len(board[0])

        # Directions for neighbors
        directions = [(-1, -1), (-1, 0), (-1, 1), (0, -1), (0, 1), (1, -1), (1, 0), (1, 1)]

        # First pass: **Mark** temporary state changes
        for i in range(n):
            for j in range(m):
                live_neighbors = 0
                for dx, dy in directions:
                    ni, nj = i + dx, j + dy

                    if 0 <= ni < n and 0 <= nj < m:
                        # Check if neighbor was originally live
                        if board[ni][nj] in [1, 2]:
                            live_neighbors += 1

                if board[i][j] == 1: # Current cell is live
                    if live_neighbors < 2 or live_neighbors > 3:
                        board[i][j] = 2 # live -> dead
                else: # Current cell is dead
                    if live_neighbors == 3:
                        board[i][j] = 3 # dead -> live

        # Second pass: **Finalize** state changes
        for i in range(n):
            for j in range(m):
                if board[i][j] == 2:
                    board[i][j] = 0 # Finalize live -> dead
                elif board[i][j] == 3:
                    board[i][j] = 1 # Finalize dead -> live
```

### 🐍 Python 2: Duplicate the Grid | Beats 100% | O(M · N) Time | Python + Java — [`Solution0289_GameOfLife_Approach2.py`](./Solution0289_GameOfLife_Approach2.py)

#### 📝 Explanation

**Intuition**

Every cell has to change at the same instant. So, if we overwrite a cell as soon as we work out its fate, every cell we visit afterwards reads the value it just became rather than the value it was, and so we end up counting a mixture of two generations, which changes the answer completely.

So the previous generation has to stay readable for as long as we are writing the next one, and the simplest way to guarantee that is to create a copy of the grid and never update a single value in it

---

**Approach**

- Every cell is copied into a second grid before any update happens, so every count is read from the copy and every result is written into the original grid
- Whether the row above and the row below exist is worked out once per row, and whether the column to the left and the column to the right exist is worked out once per cell
- The three cells on the row below are added first, then the three on the row above, then the two cells on either side of it
- A diagonal is only added when both its column and its row are in range, which is what stops a cell on an edge from counting neighbours that are not there
- A live cell stays alive if it has two or three live neighbours, otherwise it dies
- A dead cell becomes alive when it has exactly three live neighbours, otherwise it stays dead

---

**Complexity**

- Time complexity: $O(M \cdot N)$ — Every cell in the $M$ by $N$ grid is visited once
- Space complexity: $O(M \cdot N)$ — The snapshot is a second grid that has the same size as the input

---

**If this helped, please Upvote! 🙂**

---

_Explanation source: [original post](https://leetcode.com/problems/game-of-life/solutions/8444238/)_

```python
class Solution0289_GameOfLife_Approach2:
    def gameOfLife(self, board: List[List[int]]) -> None:
        r = len(board)
        c = len(board[0])
        curr_board = []


        for i in range(r):
            row = []


            for j in range(c):
                row.append(board[i][j])


            curr_board.append(row)


        for i in range(r):
            nxt_row = i + 1
            prev_row = i - 1


            is_nxt_row_in_range = nxt_row < r
            is_prev_row_in_range = prev_row >= 0


            for j in range(c):
                live_neighbors = 0
                nxt_col = j + 1
                prev_col = j - 1


                is_nxt_col_in_range = nxt_col < c
                is_prev_col_in_range = prev_col >= 0


                if is_nxt_row_in_range:
                    live_neighbors += curr_board[nxt_row][j]


                    if is_prev_col_in_range:
                        live_neighbors += curr_board[nxt_row][prev_col]


                    if is_nxt_col_in_range:
                        live_neighbors += curr_board[nxt_row][nxt_col]


                if is_prev_row_in_range:
                    live_neighbors += curr_board[prev_row][j]


                    if is_prev_col_in_range:
                        live_neighbors += curr_board[prev_row][prev_col]


                    if is_nxt_col_in_range:
                        live_neighbors += curr_board[prev_row][nxt_col]


                if is_prev_col_in_range:
                    live_neighbors += curr_board[i][prev_col]


                if is_nxt_col_in_range:
                    live_neighbors += curr_board[i][nxt_col]


                if curr_board[i][j] == 1:
                    board[i][j] = 1 if live_neighbors == 2 or live_neighbors == 3 else 0
                else:
                    board[i][j] = 1 if live_neighbors == 3 else 0
```
