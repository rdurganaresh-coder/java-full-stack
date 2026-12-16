<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #999 — Available Captures for Rook

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#999** | 🟢 Easy | Array, Matrix, Simulation | [`Solution0999_AvailableCapturesForRook.java`](./Solution0999_AvailableCapturesForRook.java) | [Open Problem](https://leetcode.com/problems/available-captures-for-rook/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `8 x 8` **matrix** representing a chessboard. There is **exactly one** white rook represented by `'R'`, some number of white bishops `'B'`, and some number of black pawns `'p'`. Empty squares are represented by `'.'`.

A rook can move any number of squares horizontally or vertically (up, down, left, right) until it reaches another piece _or_ the edge of the board. A rook is **attacking** a pawn if it can move to the pawn's square in one move.

Note: A rook cannot move through other pieces, such as bishops or pawns. This means a rook cannot attack a pawn if there is another piece blocking the path.

Return the **number of pawns** the white rook is **attacking**.

**Example 1:**

![](./images/lc_0999_available_captures_for_rook_img1.png)

**Input:** board = [[".",".",".",".",".",".",".","."],[".",".",".","p",".",".",".","."],[".",".",".","R",".",".",".","p"],[".",".",".",".",".",".",".","."],[".",".",".",".",".",".",".","."],[".",".",".","p",".",".",".","."],[".",".",".",".",".",".",".","."],[".",".",".",".",".",".",".","."]]

**Output:** 3

**Explanation:**

In this example, the rook is attacking all the pawns.

**Example 2:**

![](./images/lc_0999_available_captures_for_rook_img2.png)

**Input:** board = [[".",".",".",".",".",".","."],[".","p","p","p","p","p",".","."],[".","p","p","B","p","p",".","."],[".","p","B","R","B","p",".","."],[".","p","p","B","p","p",".","."],[".","p","p","p","p","p",".","."],[".",".",".",".",".",".",".","."],[".",".",".",".",".",".",".","."]]

**Output:** 0

**Explanation:**

The bishops are blocking the rook from attacking any of the pawns.

**Example 3:**

![](./images/lc_0999_available_captures_for_rook_img3.png)

**Input:** board = [[".",".",".",".",".",".",".","."],[".",".",".","p",".",".",".","."],[".",".",".","p",".",".",".","."],["p","p",".","R",".","p","B","."],[".",".",".",".",".",".",".","."],[".",".",".","B",".",".",".","."],[".",".",".","p",".",".",".","."],[".",".",".",".",".",".",".","."]]

**Output:** 3

**Explanation:**

The rook is attacking the pawns at positions b5, d6, and f5.

**Constraints:**

  * `board.length == 8`
  * `board[i].length == 8`
  * `board[i][j]` is either `'R'`, `'.'`, `'B'`, or `'p'`
  * There is exactly one cell with `board[i][j] == 'R'`

---

## ☕ Java Solutions

### 💡 Approach 1: Available Captures For Rook | DFS Solution | O(1) Time & Space |💯% Efficient C++/Java Solution — [`Solution0999_AvailableCapturesForRook.java`](./Solution0999_AvailableCapturesForRook.java)

#### 📝 Explanation

**🧠 Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**The **rook** moves **horizontally** and **vertically** until it hits a **blocker/bishop ('B')** or the **edge** of the board. We need to **count** how many **pawns ('p')** it can capture in these directions. Since the board is fixed at **8 × 8**, we can scan in **four** directions from the **rook's** position.**

**🚀 Approach**

<!-- Describe your approach to solving the problem. -->
1. **Locate the rook:** Traverse the **board** to find the cell containing **'R'**.
2. **Directional scan:** From the rook's position, **scan** in **four** directions **(up, down, left, right)**.
    - **Stop** scanning in a direction if a *blocker 'B'* is encountered.
    - If a *pawn 'p'* is found **before** a **blocker**, **increment** the capture **count** and **stop** scanning in that direction.
3. Return the **total** captures.

**🕛 Complexity**

- Time complexity: **O(1)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(1)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**If you understood my code & the approach, please give an upvote as it will really motivate me:)**

_Explanation source: [original post](https://leetcode.com/problems/available-captures-for-rook/solutions/7341681/)_

```java
import java.util.*;

public class Solution0999_AvailableCapturesForRook {
    public int dfs(char[][] board  , int x , int y) {
        int cnt = 0;
        for (int i = x - 1; i >= 0; i--) {
            if (board[i][y] == 'p') {
                cnt++;
                break;
            }
            if (board[i][y] == 'B') break;
        }
        for (int i = x + 1; i < 8; i++) {
            if (board[i][y] == 'p') {
                cnt++;
                break;
            }
            if (board[i][y] == 'B') break;
        }
        for (int j = y - 1; j >= 0; j--) {
            if (board[x][j] == 'p') {
                cnt++;
                break;
            }
            if (board[x][j] == 'B') break;
        }
        for (int j = y + 1; j < 8; j++) {
            if (board[x][j] == 'p') {
                cnt++;
                break;
            }
            if (board[x][j] == 'B') break;
        }
        return cnt;
    }

    public int numRookCaptures(char[][] board) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (board[i][j] == 'R') {
                    return dfs(board , i , j);
                }
            }
        }
        return 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0999_AvailableCapturesForRookTest.java`](../../../../../../test/java/leetcode/matrix/lc_0999_available_captures_for_rook/java/Solution0999_AvailableCapturesForRookTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
