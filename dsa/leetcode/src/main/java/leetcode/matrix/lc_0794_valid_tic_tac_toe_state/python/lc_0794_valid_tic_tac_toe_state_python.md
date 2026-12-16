[← Back to Matrices & Grids](../../README.md)

# 🧩 #794 — Valid Tic-Tac-Toe State (Python)

## 📖 Problem Statement

Given a Tic-Tac-Toe board as a string array `board`, return `true` if and only if it is possible to reach this board position during the course of a valid tic-tac-toe game.

The board is a `3 x 3` array that consists of characters `' '`, `'X'`, and `'O'`. The `' '` character represents an empty square.

Here are the rules of Tic-Tac-Toe:

  * Players take turns placing characters into empty squares `' '`.
  * The first player always places `'X'` characters, while the second player always places `'O'` characters.
  * `'X'` and `'O'` characters are always placed into empty squares, never filled ones.
  * The game ends when there are three of the same (non-empty) character filling any row, column, or diagonal.
  * The game also ends if all squares are non-empty.
  * No more moves can be played if the game is over.



**Example 1:**

![](../java/images/lc_0794_valid_tic_tac_toe_state_img1.jpg)
    
    
    **Input:** board = ["O  ","   ","   "]
    **Output:** false
    **Explanation:** The first player always plays "X".
    

**Example 2:**

![](../java/images/lc_0794_valid_tic_tac_toe_state_img2.jpg)
    
    
    **Input:** board = ["XOX"," X ","   "]
    **Output:** false
    **Explanation:** Players take turns making moves.
    

**Example 3:**

![](../java/images/lc_0794_valid_tic_tac_toe_state_img3.jpg)
    
    
    **Input:** board = ["XOX","O O","XOX"]
    **Output:** true
    

**Constraints:**

  * `board.length == 3`
  * `board[i].length == 3`
  * `board[i][j]` is either `'X'`, `'O'`, or `' '`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0794_ValidTicTacToeState_test.py`](../../../../../../test/python/matrix/lc_0794_valid_tic_tac_toe_state/Solution0794_ValidTicTacToeState_test.py)

### 🐍 Python 1: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0794_ValidTicTacToeState.py`](./Solution0794_ValidTicTacToeState.py)

#### 📝 Explanation

---

**Intuition**

The problem requires us to validate a Tic-Tac-Toe board state. The key observations are:
1. The number of 'X's must be equal to or one more than 'O's.
2. If a player has won, the board must reflect a valid move count (i.e., if 'X' wins, it should have one more move than 'O').
3. Both players cannot win simultaneously.

**Approach**

1. **Count 'X' and 'O'**: Ensure 'X' is either equal to or one more than 'O'.
2. **Check for winners**: Identify if 'X' or 'O' has won using row, column, and diagonal checks.
3. **Validate the board state**:
   - If both 'X' and 'O' are winners, return `false`.
   - If 'X' wins, it must have one more move than 'O'.
   - If 'O' wins, both players must have the same move count.
4. **Return true if all conditions are satisfied**.

**Complexity**

- **Time Complexity**: \(O(1)\) since we only perform a constant number of operations.
- **Space Complexity**: \(O(1)\) since we use only a few integer variables.

-----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/valid-tic-tac-toe-state/solutions/6450722/)_

```python
class Solution0794_ValidTicTacToeState:
    def validTicTacToe(self, board: List[str]) -> bool:
        count_x = sum(row.count('X') for row in board)
        count_o = sum(row.count('O') for row in board)

        if count_o > count_x or count_x > count_o + 1:
            return False

        def is_winner(player: str) -> bool:
            return any(
                all(board[r][c] == player for c in range(3)) or
                all(board[r][c] == player for r in range(3))
                for r in range(3)
            ) or (
                board[0][0] == board[1][1] == board[2][2] == player or
                board[0][2] == board[1][1] == board[2][0] == player
            )

        x_wins, o_wins = is_winner('X'), is_winner('O')

        if x_wins and o_wins:
            return False
        if x_wins and count_x != count_o + 1:
            return False
        if o_wins and count_x != count_o:
            return False

        return True
```
