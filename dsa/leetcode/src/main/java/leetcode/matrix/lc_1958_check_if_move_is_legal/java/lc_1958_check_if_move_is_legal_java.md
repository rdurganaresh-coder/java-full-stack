<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1958 — Check if Move is Legal

### *Matrices & Grids · Array, Matrix, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1958** | 🟡 Medium | Array, Matrix, Enumeration | [`Solution1958_CheckIfMoveIsLegal_Approach1.java`](./Solution1958_CheckIfMoveIsLegal_Approach1.java) · [`Solution1958_CheckIfMoveIsLegal_Approach2.java`](./Solution1958_CheckIfMoveIsLegal_Approach2.java) | [Open Problem](https://leetcode.com/problems/check-if-move-is-legal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** `8 x 8` grid `board`, where `board[r][c]` represents the cell `(r, c)` on a game board. On the board, free cells are represented by `'.'`, white cells are represented by `'W'`, and black cells are represented by `'B'`.

Each move in this game consists of choosing a free cell and changing it to the color you are playing as (either white or black). However, a move is only **legal** if, after changing it, the cell becomes the **endpoint of a good line** (horizontal, vertical, or diagonal).

A **good line** is a line of **three or more cells (including the endpoints)** where the endpoints of the line are **one color** , and the remaining cells in the middle are the **opposite color** (no cells in the line are free). You can find examples for good lines in the figure below:

![](./images/lc_1958_check_if_move_is_legal_img1.png)

Given two integers `rMove` and `cMove` and a character `color` representing the color you are playing as (white or black), return `true` _if changing cell_`(rMove, cMove)` _to color_ `color` _is a**legal** move, or _`false` _if it is not legal_.

**Example 1:**

![](./images/lc_1958_check_if_move_is_legal_img2.png)
    
    
    **Input:** board = [[".",".",".","B",".",".",".","."],[".",".",".","W",".",".",".","."],[".",".",".","W",".",".",".","."],[".",".",".","W",".",".",".","."],["W","B","B",".","W","W","W","B"],[".",".",".","B",".",".",".","."],[".",".",".","B",".",".",".","."],[".",".",".","W",".",".",".","."]], rMove = 4, cMove = 3, color = "B"
    **Output:** true
    **Explanation:** '.', 'W', and 'B' are represented by the colors blue, white, and black respectively, and cell (rMove, cMove) is marked with an 'X'.
    The two good lines with the chosen cell as an endpoint are annotated above with the red rectangles.
    

**Example 2:**

![](./images/lc_1958_check_if_move_is_legal_img3.png)
    
    
    **Input:** board = [[".",".",".",".",".",".",".","."],[".","B",".",".","W",".",".","."],[".",".","W",".",".",".",".","."],[".",".",".","W","B",".",".","."],[".",".",".",".",".",".",".","."],[".",".",".",".","B","W",".","."],[".",".",".",".",".",".","W","."],[".",".",".",".",".",".",".","B"]], rMove = 4, cMove = 4, color = "W"
    **Output:** false
    **Explanation:** While there are good lines with the chosen cell as a middle cell, there are no good lines with the chosen cell as an endpoint.
    

**Constraints:**

  * `board.length == board[r].length == 8`
  * `0 <= rMove, cMove < 8`
  * `board[rMove][cMove] == '.'`
  * `color` is either `'B'` or `'W'`.

---

## ☕ Java Solutions

### 💡 Approach 1: 1958. Check if Move is Legal — [`Solution1958_CheckIfMoveIsLegal_Approach1.java`](./Solution1958_CheckIfMoveIsLegal_Approach1.java)

#### 📝 Explanation

**1958. Check if Move is Legal**

**Problem Link**

https://leetcode.com/problems/check-if-move-is-legal/

---

**Problem Statement**

You are given an 8x8 `board` where `'.'` is a free cell, `'W'` is white, and `'B'` is black. Placing a piece of `color` at `(rMove, cMove)` is **legal** if it creates a **good line**: a straight line of three or more cells where the placed piece and another same-color piece are the endpoints, with at least one opponent piece between them and no free cells in the line.

Return `true` if the move is legal, `false` otherwise.

- `checkMove(board, rMove, cMove, color)` returns a boolean.

---

**Example 1**

Input

Output

---

**Example 2**

Input

Output

Explanation: The placed cell is only in the middle of good lines, never at an endpoint.

---

**Constraints**

---

**Approach: Directional DFS Line Validity Check**

**Goal**

For each of the 8 directions, determine whether walking from `(rMove, cMove)` in that direction encounters at least one opponent piece followed immediately by a same-color piece, with no free cells interrupting.

---

**Core Idea**

A good line rooted at `(rMove, cMove)` requires:
1. One or more consecutive opponent-colored pieces immediately adjacent in some direction.
2. A same-color piece terminating the sequence.
3. No free cells (`'.'`) within the sequence.

For each direction, start one step from `(rMove, cMove)` and recurse:
- Opponent piece: continue walking and increment the opponent count.
- Same-color piece: check that at least one opponent piece was passed (`move >= 1`).
- Free cell or out of bounds: the line is broken; return `false`.

All 8 directions are checked independently. The move is legal if any direction yields a valid good line.

---

**Data Structures**

**`int[][] direction`**: Static constant defining all 8 unit directions (4 cardinal + 4 diagonal). Each direction is `{dr, dc}`. Declared `static final` so it is shared across all instances and allocated once.

---

**Algorithm Steps**

1. If `board[rMove][cMove] != '.'`: return `false` (guard; implied by constraints but safe to check).
2. For each `dir` in `direction`:
   - If `isGoodLine(board, rMove + dir[0], cMove + dir[1], color, dir, 0)`: return `true`.
3. Return `false`.

**`isGoodLine(board, row, col, color, dir, move)`**:
1. If out of bounds (`row < 0 || row >= 8 || col < 0 || col >= 8`): return `false`.
2. If `board[row][col] == '.'`: return `false` (free cell breaks the line).
3. If `board[row][col] == color`: return `move >= 1` (same color terminates; valid only if at least one opponent piece was passed).
4. Recurse: return `isGoodLine(board, row + dir[0], col + dir[1], color, dir, move + 1)`.

---

**Why It Works**

**Contiguous opponent requirement**: The recursion only continues when `board[row][col]` is neither the player's color nor a free cell (implicitly the opponent's color). This ensures only unbroken sequences of opponent pieces are traversed.

**`move >= 1` termination check**: When the walk reaches a same-color cell, `move` is the number of opponent pieces passed. `move >= 1` enforces that at least one opponent piece was sandwiched between the placed piece and the terminating piece, which is the minimum to form a good line of length 3.

**8 directions cover all valid lines**: The board supports horizontal, vertical, and four diagonal directions. Each direction is explored independently. The placed piece needs to be an endpoint in only one direction for the move to be legal.

**Recursion depth bounded by 7**: The board is 8x8 and walks start one step from the placed piece. At most 6 more steps can be taken before hitting the boundary, so the maximum call depth per direction is 7. Total work: O(8 * 7) = O(56) = O(1).

---

**Time Complexity**

The board is fixed at 8x8. Each of the 8 directions walks at most 7 cells. Total operations: O(56).

---

**Space Complexity**

The call stack per direction reaches at most depth 7. `direction` is a static constant. No auxiliary data structures are allocated.

---

**Java Implementation**

_Explanation source: [original post](https://leetcode.com/problems/check-if-move-is-legal/solutions/8538186/)_

```java
import java.util.*;

package Graphs.Medium;

// Solution Class
public class Solution1958_CheckIfMoveIsLegal_Approach1 {
  // All 8 directions: 4 cardinal + 4 diagonal
  private static final int[][] direction = {
      { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 },
      { 1, 1 }, { 1, -1 }, { -1, 1 }, { -1, -1 }
  };

  // Method to determine if placing color at (rMove, cMove) is a legal move
  public boolean checkMove(char[][] board, int rMove, int cMove, char color) {
    // Guard: placed cell must be free (implied by constraints)
    if (board[rMove][cMove] != '.') {
      return false;
    }

    // Check all 8 directions for at least one valid good line
    for (int[] dir : direction) {
      if (this.isGoodLine(board, rMove + dir[0], cMove + dir[1], color, dir, 0)) {
        return true;
      }
    }

    return false;
  }

  // Walk in direction dir; return true if a good line is found
  // move = number of opponent pieces passed so far
  private boolean isGoodLine(char[][] board, int row, int col, char color, int[] dir, int move) {
    // Out of bounds: line is broken
    if (row < 0 || row >= 8 || col < 0 || col >= 8) {
      return false;
    }

    // Free cell: line is broken
    if (board[row][col] == '.') {
      return false;
    }

    // Same-color terminator: valid only if at least one opponent piece was passed
    if (board[row][col] == color) {
      return move >= 1;
    }

    // Opponent piece: continue walking
    return this.isGoodLine(board, row + dir[0], col + dir[1], color, dir, move + 1);
  }
}

// Main Class
public class _1958_Check_if_Move_is_Legal {
  // Main method to test checkMove
  public static void main(String[] args) {
    char[][] board = new char[][] {
        { '.', '.', '.', 'B', '.', '.', '.', '.' },
        { '.', '.', '.', 'W', '.', '.', '.', '.' },
        { '.', '.', '.', 'W', '.', '.', '.', '.' },
        { '.', '.', '.', 'W', '.', '.', '.', '.' },
        { 'W', 'B', 'B', '.', 'W', 'W', 'W', 'B' },
        { '.', '.', '.', 'B', '.', '.', '.', '.' },
        { '.', '.', '.', 'B', '.', '.', '.', '.' },
        { '.', '.', '.', 'W', '.', '.', '.', '.' }
    };
    int rMove = 4;
    int cMove = 3;
    char color = 'B';

    boolean result = new Solution1958_CheckIfMoveIsLegal_Approach1().checkMove(board, rMove, cMove, color);

    System.out.println("There is" + (result ? " " : " not ") + "a good line in the board.");
  }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1958_CheckIfMoveIsLegal_Approach2.java`](./Solution1958_CheckIfMoveIsLegal_Approach2.java)

```java
import java.util.*;

public class Solution1958_CheckIfMoveIsLegal_Approach2 {
    public boolean checkMove(char[][] board, int rMove, int cMove, char color) {
        int[][] direction = {{1, 0}, {-1, 0}, {0, 1}, {0, -1},
                             {1, 1}, {-1, -1}, {1, -1}, {-1, 1}};
        board[rMove][cMove] = color;
        
        for(int[] d: direction)
            if(legal(board, rMove, cMove, color, d)) return true;
        return false;
    }
    
    boolean legal(char[][] board, int row, int col, char color, int[] direc) {
        int ROWS = board.length, COLS = board[0].length;
        int dr = direc[0], dc = direc[1];
        row = row + dr;
        col = col + dc;
        int length = 1;
        
        while(0 <= row && row < ROWS && 0 <= col && col < COLS) {
            length += 1;
            if(board[row][col] == '.') return false;
            if(board[row][col] == color)
                return length >= 3;
            row = row + dr;
            col = col + dc;
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1958_CheckIfMoveIsLegal_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1958_check_if_move_is_legal/java/Solution1958_CheckIfMoveIsLegal_Approach1Test.java)
- [`Solution1958_CheckIfMoveIsLegal_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1958_check_if_move_is_legal/java/Solution1958_CheckIfMoveIsLegal_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
