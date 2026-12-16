<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #794 — Valid Tic-Tac-Toe State

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#794** | 🟡 Medium | Array, Matrix | [`Solution0794_ValidTicTacToeState_Approach1.java`](./Solution0794_ValidTicTacToeState_Approach1.java) · [`Solution0794_ValidTicTacToeState_Approach2.java`](./Solution0794_ValidTicTacToeState_Approach2.java) | [Open Problem](https://leetcode.com/problems/valid-tic-tac-toe-state/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

![](./images/lc_0794_valid_tic_tac_toe_state_img1.jpg)
    
    
    **Input:** board = ["O  ","   ","   "]
    **Output:** false
    **Explanation:** The first player always plays "X".
    

**Example 2:**

![](./images/lc_0794_valid_tic_tac_toe_state_img2.jpg)
    
    
    **Input:** board = ["XOX"," X ","   "]
    **Output:** false
    **Explanation:** Players take turns making moves.
    

**Example 3:**

![](./images/lc_0794_valid_tic_tac_toe_state_img3.jpg)
    
    
    **Input:** board = ["XOX","O O","XOX"]
    **Output:** true
    

**Constraints:**

  * `board.length == 3`
  * `board[i].length == 3`
  * `board[i][j]` is either `'X'`, `'O'`, or `' '`.

---

## ☕ Java Solutions

### 💡 Approach 1: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0794_ValidTicTacToeState_Approach1.java`](./Solution0794_ValidTicTacToeState_Approach1.java)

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

```java
import java.util.*;

public class Solution0794_ValidTicTacToeState_Approach1 {
    public boolean validTicTacToe(String[] board) {
        int countX = 0, countO = 0;
        
        for (String row : board) {
            for (char cell : row.toCharArray()) {
                if (cell == 'X') countX++;
                if (cell == 'O') countO++;
            }
        }
        
        if (countO > countX || countX > countO + 1) return false;
        
        boolean xWins = isWinner(board, 'X');
        boolean oWins = isWinner(board, 'O');

        if (xWins && oWins) return false;
        if (xWins && countX != countO + 1) return false;
        if (oWins && countX != countO) return false;
        
        return true;
    }
    
    private boolean isWinner(String[] board, char player) {
        for (int i = 0; i < 3; i++) {
            if (board[i].equals("" + player + player + player) || 
                (board[0].charAt(i) == player &&
                 board[1].charAt(i) == player &&
                 board[2].charAt(i) == player)) {
                return true;
            }
        }
        return (board[0].charAt(0) == player &&
                board[1].charAt(1) == player &&
                board[2].charAt(2) == player) ||
               (board[0].charAt(2) == player &&
                board[1].charAt(1) == player &&
                board[2].charAt(0) == player);
    }
}
```

### 💡 Approach 2: Solution ✅ JAVA🔥Beats 100% |🔥0 ms |🔥O(1) |🔥O(1) — [`Solution0794_ValidTicTacToeState_Approach2.java`](./Solution0794_ValidTicTacToeState_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/valid-tic-tac-toe-state/solutions/7141677/)_

```java
import java.util.*;

public class Solution0794_ValidTicTacToeState_Approach2 {
    private String[] board;
    private int xMoves = 0, oMoves = 0;

    public boolean validTicTacToe(String[] board) {
        this.board = board;

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++) {
                char ch = board[i].charAt(j);
                if (ch == 'X')
                    ++xMoves; // count player moves
                else if (ch == 'O')
                    ++oMoves;
            }

        return boardValidation();
    }

    private boolean boardValidation() {
        //X goes first means X-Moves will always >= O-Moves
        if (oMoves > xMoves)
            return false;

        //players take turns means the difference will always 0 or 1
        if (xMoves > oMoves + 1)
            return false;

        boolean xWin = winner('X');
        boolean oWin = winner('O');

        //both players can't win
        if (xWin && oWin)
            return false;

        //game ends when one player wins
        if (xWin && xMoves == oMoves) // if player X wins the X moves will be more than O
            return false;

        //game ends when one player wins
        if (oWin && xMoves > oMoves) // if player O wins the X Moves will be equal to O
            return false;

        return true;
    }

    private boolean winner(char player) {
        if (board[0].charAt(0) == player && board[1].charAt(1) == player && board[2].charAt(2) == player)
            return true;
        if (board[0].charAt(2) == player && board[1].charAt(1) == player && board[2].charAt(0) == player)
            return true;

        for (int i = 0; i < 3; i++) {
            if (board[i].charAt(0) == player && board[i].charAt(1) == player && board[i].charAt(2) == player)
                return true;
            if (board[0].charAt(i) == player && board[1].charAt(i) == player && board[2].charAt(i) == player)
                return true;
        }

        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0794_ValidTicTacToeState_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0794_valid_tic_tac_toe_state/java/Solution0794_ValidTicTacToeState_Approach1Test.java)
- [`Solution0794_ValidTicTacToeState_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0794_valid_tic_tac_toe_state/java/Solution0794_ValidTicTacToeState_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
