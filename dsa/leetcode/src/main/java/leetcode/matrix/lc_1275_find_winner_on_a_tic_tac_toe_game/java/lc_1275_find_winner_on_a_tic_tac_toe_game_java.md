<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1275 — Find Winner on a Tic Tac Toe Game

### *Matrices & Grids · Array, Hash Table, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1275** | 🟢 Easy | Array, Hash Table, Matrix, Simulation | [`Solution1275_FindWinnerOnATicTacToeGame_Approach1.java`](./Solution1275_FindWinnerOnATicTacToeGame_Approach1.java) · [`Solution1275_FindWinnerOnATicTacToeGame_Approach2.java`](./Solution1275_FindWinnerOnATicTacToeGame_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-winner-on-a-tic-tac-toe-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

![](./images/lc_1275_find_winner_on_a_tic_tac_toe_game_img1.jpg)
    
    
    **Input:** moves = [[0,0],[2,0],[1,1],[2,1],[2,2]]
    **Output:** "A"
    **Explanation:** A wins, they always play first.
    

**Example 2:**

![](./images/lc_1275_find_winner_on_a_tic_tac_toe_game_img2.jpg)
    
    
    **Input:** moves = [[0,0],[1,1],[0,1],[0,2],[1,0],[2,0]]
    **Output:** "B"
    **Explanation:** B wins.
    

**Example 3:**

![](./images/lc_1275_find_winner_on_a_tic_tac_toe_game_img3.jpg)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: 🔥SIMPLE💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution1275_FindWinnerOnATicTacToeGame_Approach1.java`](./Solution1275_FindWinnerOnATicTacToeGame_Approach1.java)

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

```java
import java.util.*;

public class Solution1275_FindWinnerOnATicTacToeGame_Approach1 {
    public String tictactoe(int[][] moves) {
        char[][] board = new char[3][3];

        // Fill the board
        boolean isA = true;
        for (int[] move : moves) {
            board[move[0]][move[1]] = isA ? 'X' : 'O';
            isA = !isA;
        }

        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != 0 && board[i][0] == board[i][1] && board[i][1] == board[i][2])
                return board[i][0] == 'X' ? "A" : "B";
            if (board[0][i] != 0 && board[0][i] == board[1][i] && board[1][i] == board[2][i])
                return board[0][i] == 'X' ? "A" : "B";
        }

        // Check diagonals
        if (board[1][1] != 0 &&
            ((board[0][0] == board[1][1] && board[1][1] == board[2][2]) ||
             (board[0][2] == board[1][1] && board[1][1] == board[2][0])))
            return board[1][1] == 'X' ? "A" : "B";

        return moves.length == 9 ? "Draw" : "Pending";
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1275_FindWinnerOnATicTacToeGame_Approach2.java`](./Solution1275_FindWinnerOnATicTacToeGame_Approach2.java)

```java
import java.util.*;

public class Solution1275_FindWinnerOnATicTacToeGame_Approach2 {

    public String tictactoe(int[][] moves) {
        int[][][] result = new int[2][2][3];
        int[][] diag1 = new int[2][1];
        int[][] diag2 = new int[2][1];

        int p = 0;
        for (int i = 0; i < moves.length; i++) {
            int r = moves[i][0];
            int c = moves[i][1];

            if (++result[p][0][r] == 3) return getWinner(p);
            if (++result[p][1][c] == 3) return getWinner(p);

            if (r == c) if (++diag1[p][0] == 3) return getWinner(p);

            if (
                (r == 1 && c == 1) || (r == 0 && c == 2) || (r == 2 && c == 0)
            ) if (++diag2[p][0] == 3) return getWinner(p);

            if (p == 0) p = 1; else p = 0;
        }

        return moves.length == 9 ? "Draw" : "Pending";
    }

    private String getWinner(int p) {
        return p == 0 ? "A" : "B";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1275_FindWinnerOnATicTacToeGame_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1275_find_winner_on_a_tic_tac_toe_game/java/Solution1275_FindWinnerOnATicTacToeGame_Approach1Test.java)
- [`Solution1275_FindWinnerOnATicTacToeGame_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1275_find_winner_on_a_tic_tac_toe_game/java/Solution1275_FindWinnerOnATicTacToeGame_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
