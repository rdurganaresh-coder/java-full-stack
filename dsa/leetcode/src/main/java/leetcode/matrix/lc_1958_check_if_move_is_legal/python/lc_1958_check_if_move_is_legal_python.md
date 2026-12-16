[← Back to Matrices & Grids](../../README.md)

# 🧩 #1958 — Check if Move is Legal (Python)

## 📖 Problem Statement

You are given a **0-indexed** `8 x 8` grid `board`, where `board[r][c]` represents the cell `(r, c)` on a game board. On the board, free cells are represented by `'.'`, white cells are represented by `'W'`, and black cells are represented by `'B'`.

Each move in this game consists of choosing a free cell and changing it to the color you are playing as (either white or black). However, a move is only **legal** if, after changing it, the cell becomes the **endpoint of a good line** (horizontal, vertical, or diagonal).

A **good line** is a line of **three or more cells (including the endpoints)** where the endpoints of the line are **one color** , and the remaining cells in the middle are the **opposite color** (no cells in the line are free). You can find examples for good lines in the figure below:

![](../java/images/lc_1958_check_if_move_is_legal_img1.png)

Given two integers `rMove` and `cMove` and a character `color` representing the color you are playing as (white or black), return `true` _if changing cell_`(rMove, cMove)` _to color_ `color` _is a**legal** move, or _`false` _if it is not legal_.

**Example 1:**

![](../java/images/lc_1958_check_if_move_is_legal_img2.png)
    
    
    **Input:** board = [[".",".",".","B",".",".",".","."],[".",".",".","W",".",".",".","."],[".",".",".","W",".",".",".","."],[".",".",".","W",".",".",".","."],["W","B","B",".","W","W","W","B"],[".",".",".","B",".",".",".","."],[".",".",".","B",".",".",".","."],[".",".",".","W",".",".",".","."]], rMove = 4, cMove = 3, color = "B"
    **Output:** true
    **Explanation:** '.', 'W', and 'B' are represented by the colors blue, white, and black respectively, and cell (rMove, cMove) is marked with an 'X'.
    The two good lines with the chosen cell as an endpoint are annotated above with the red rectangles.
    

**Example 2:**

![](../java/images/lc_1958_check_if_move_is_legal_img3.png)
    
    
    **Input:** board = [[".",".",".",".",".",".",".","."],[".","B",".",".","W",".",".","."],[".",".","W",".",".",".",".","."],[".",".",".","W","B",".",".","."],[".",".",".",".",".",".",".","."],[".",".",".",".","B","W",".","."],[".",".",".",".",".",".","W","."],[".",".",".",".",".",".",".","B"]], rMove = 4, cMove = 4, color = "W"
    **Output:** false
    **Explanation:** While there are good lines with the chosen cell as a middle cell, there are no good lines with the chosen cell as an endpoint.
    

**Constraints:**

  * `board.length == board[r].length == 8`
  * `0 <= rMove, cMove < 8`
  * `board[rMove][cMove] == '.'`
  * `color` is either `'B'` or `'W'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1958_CheckIfMoveIsLegal_Approach1_test.py`](../../../../../../test/python/matrix/lc_1958_check_if_move_is_legal/Solution1958_CheckIfMoveIsLegal_Approach1_test.py) · [`Solution1958_CheckIfMoveIsLegal_Approach2_test.py`](../../../../../../test/python/matrix/lc_1958_check_if_move_is_legal/Solution1958_CheckIfMoveIsLegal_Approach2_test.py)

### 🐍 Python 1: Python Medium — [`Solution1958_CheckIfMoveIsLegal_Approach1.py`](./Solution1958_CheckIfMoveIsLegal_Approach1.py)

```python
class Solution1958_CheckIfMoveIsLegal_Approach1:
    def checkMove(self, board: List[List[str]], ix: int, iy: int, c: str) -> bool:

        directions = [(0, 1),(0, -1),(1, 1),(-1, 1),(1, -1),(-1, -1), (-1,0), (1,0)]

        for dx, dy in directions:
            x=ix
            y=iy


            x+=dx
            y+=dy
            dist = 1

            while 0<=x<8 and 0<=y<8 and board[x][y]!="." and board[x][y]!=c:
                x+=dx
                y+=dy
                dist+=1

            if 0<=x<8 and 0<=y<8 and dist >= 2 and board[x][y]==c:
                return True

        return False
```

### 🐍 Python 2: NeetCode Python — [`Solution1958_CheckIfMoveIsLegal_Approach2.py`](./Solution1958_CheckIfMoveIsLegal_Approach2.py)

```python
class Solution1958_CheckIfMoveIsLegal_Approach2:
    def checkMove(self, board: List[List[str]], rMove: int, cMove: int, color: str) -> bool:
        ROWS, COLS = len(board), len(board[0])
        direction = [[1, 0], [-1, 0], [0, 1], [0, -1],
                     [1, 1], [-1, -1], [1, -1], [-1, 1]]
        board[rMove][cMove] = color
        
        def legal(row, col, color, direc):
            dr, dc = direc
            row, col = row + dr, col + dc
            length = 1
            
            while(0 <= row < ROWS and 0 <= col < COLS):
                length += 1
                if board[row][col] == '.': return False
                if board[row][col] == color:
                    return length >= 3
                row, col = row + dr, col + dc
            return False
        
        for d in direction:
            if legal(rMove, cMove, color, d): return True
        return False
```
