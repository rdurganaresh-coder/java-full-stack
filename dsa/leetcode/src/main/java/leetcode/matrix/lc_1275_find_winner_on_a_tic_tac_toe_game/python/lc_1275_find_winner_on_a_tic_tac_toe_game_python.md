[← Back to Matrices & Grids](../../README.md)

# 🧩 #1275 — Find Winner on a Tic Tac Toe Game (Python)

## 📖 Problem Statement

**Tic-tac-toe** is played by two players `A` and `B` on a `3 x 3` grid. The rules of Tic-Tac-Toe are:

  * Players take turns placing characters into empty squares `' '`.
  * The first player `A` always places `'X'` characters, while the second player `B` always places `'O'` characters.
  * `'X'` and `'O'` characters are always placed into empty squares, never on filled ones.
  * The game ends when there are **three** of the same (non-empty) character filling any row, column, or diagonal.
  * The game also ends if all squares are non-empty.
  * No more moves can be played if the game is over.



Given a 2D integer array `moves` where `moves[i] = [row_i, col_i]` indicates that the `i^th` move will be played on `grid[row_i][col_i]`. return _the winner of the game if it exists_ (`A` or `B`). In case the game ends in a draw return `"Draw"`. If there are still movements to play return `"Pending"`.

You can assume that `moves` is valid (i.e., it follows the rules of **Tic-Tac-Toe**), the grid is initially empty, and `A` will play first.

**Example 1:**

![](../java/images/lc_1275_find_winner_on_a_tic_tac_toe_game_img1.jpg)
    
    
    **Input:** moves = [[0,0],[2,0],[1,1],[2,1],[2,2]]
    **Output:** "A"
    **Explanation:** A wins, they always play first.
    

**Example 2:**

![](../java/images/lc_1275_find_winner_on_a_tic_tac_toe_game_img2.jpg)
    
    
    **Input:** moves = [[0,0],[1,1],[0,1],[0,2],[1,0],[2,0]]
    **Output:** "B"
    **Explanation:** B wins.
    

**Example 3:**

![](../java/images/lc_1275_find_winner_on_a_tic_tac_toe_game_img3.jpg)
    
    
    **Input:** moves = [[0,0],[1,1],[2,0],[1,0],[1,2],[2,1],[0,1],[0,2],[2,2]]
    **Output:** "Draw"
    **Explanation:** The game ends in a draw since there are no moves to make.
    

**Constraints:**

  * `1 <= moves.length <= 9`
  * `moves[i].length == 2`
  * `0 <= row_i, col_i <= 2`
  * There are no repeated elements on `moves`.
  * `moves` follow the rules of tic tac toe.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1275_FindWinnerOnATicTacToeGame_test.py`](../../../../../../test/python/matrix/lc_1275_find_winner_on_a_tic_tac_toe_game/Solution1275_FindWinnerOnATicTacToeGame_test.py)

### 🐍 Python 1: 🔥SIMPLE💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution1275_FindWinnerOnATicTacToeGame.py`](./Solution1275_FindWinnerOnATicTacToeGame.py)

#### 📝 Explanation

---

**🚀 Intuition**

We are given a Tic-Tac-Toe board where players **A (X)** and **B (O)** take turns marking a **3x3 grid** based on the given move list.
The task is to determine the game outcome:
- **"A"** if Player A wins
- **"B"** if Player B wins
- **"Draw"** if all cells are filled without a winner
- **"Pending"** if the game is still ongoing

---

**💡 Approach**

**🔹 Steps to Solve 🔹**

1. **Simulate the board** using a `3x3` matrix and fill it based on the given moves list.
2. **Check rows, columns, and diagonals** for a winner.
3. If a winner is found, return `"A"` or `"B"`.
4. If all cells are filled and no winner, return `"Draw"`.
5. If empty cells remain, return `"Pending"`.

---

**📝 Complexity Analysis**

- **Time Complexity:**
  - **O(1)** → Since Tic-Tac-Toe is always **3x3**, checking rows, columns, and diagonals is constant time.
- **Space Complexity:**
  - **O(1)** → We use a fixed **3x3** grid, independent of input size.

---

---

**🔥 Summary**

| Language | Time Complexity | Space Complexity |
|----------|---------------|----------------|
| **Dart** | **O(1)** | **O(1)** |
| **Java** | **O(1)** | **O(1)** |
| **Python** | **O(1)** | **O(1)** |
| **C++** | **O(1)** | **O(1)** |

🚀 **Hope this helps! Happy Coding!** 🚀

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/find-winner-on-a-tic-tac-toe-game/solutions/6450107/)_

```python
class Solution1275_FindWinnerOnATicTacToeGame:
    def tictactoe(self, moves: List[List[int]]) -> str:
        board = [[""] * 3 for _ in range(3)]

        # Fill board
        is_A = True
        for r, c in moves:
            board[r][c] = "X" if is_A else "O"
            is_A = not is_A

        # Check rows and columns
        for i in range(3):
            if board[i][0] and board[i][0] == board[i][1] == board[i][2]:
                return "A" if board[i][0] == "X" else "B"
            if board[0][i] and board[0][i] == board[1][i] == board[2][i]:
                return "A" if board[0][i] == "X" else "B"

        # Check diagonals
        if board[1][1] and ((board[0][0] == board[1][1] == board[2][2]) or (board[0][2] == board[1][1] == board[2][0])):
            return "A" if board[1][1] == "X" else "B"

        return "Draw" if len(moves) == 9 else "Pending"
```
