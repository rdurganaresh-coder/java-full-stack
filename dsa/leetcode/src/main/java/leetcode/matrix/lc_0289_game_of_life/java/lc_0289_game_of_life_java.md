<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #289 — Game of Life

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#289** | 🟡 Medium | Array, Matrix, Simulation | [`Solution0289_GameOfLife.java`](./Solution0289_GameOfLife.java) | [Open Problem](https://leetcode.com/problems/game-of-life/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

![](./images/lc_0289_game_of_life_img1.jpg)
    
    
    **Input:** board = [[0,1,0],[0,0,1],[1,1,1],[0,0,0]]
    **Output:** [[0,0,0],[1,0,1],[0,1,1],[0,1,0]]
    

**Example 2:**

![](./images/lc_0289_game_of_life_img2.jpg)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: [Beats 100%🔥] | In-place Constant Space🚀 | Java, C++, Python, JavaScript — [`Solution0289_GameOfLife.java`](./Solution0289_GameOfLife.java)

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

```java
import java.util.*;

public class Solution0289_GameOfLife {
    public void gameOfLife(int[][] board) {
        int n = board.length;
        int m = board[0].length;

        // First pass: **Mark** temporary state changes
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int liveNeighbors = countLiveNeighbors(board, i, j);

                if (board[i][j] == 1) { // Current cell is live
                    if (liveNeighbors < 2 || liveNeighbors > 3) {
                        board[i][j] = 2; // live -> dead
                    }
                } else { // Current cell is dead
                    if (liveNeighbors == 3) {
                        board[i][j] = 3; // dead -> live
                    }
                }
            }
        }

        // Second pass: **Finalize** state changes
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] == 2) {
                    board[i][j] = 0; // Finalize live -> dead
                } else if (board[i][j] == 3) {
                    board[i][j] = 1; // Finalize dead -> live
                }
            }
        }
    }

    private int countLiveNeighbors(int[][] board, int i, int j) {
        int count = 0;
        int n = board.length;
        int m = board[0].length;

        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int d = 0; d < 8; d++) {
            int ni = i + dx[d];
            int nj = j + dy[d];

            if (ni >= 0 && ni < n && nj >= 0 && nj < m) {
                // Neighbors that were originally live
                if (board[ni][nj] == 1 || board[ni][nj] == 2) {
                    count++;
                }
            }
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0289_GameOfLifeTest.java`](../../../../../../test/java/leetcode/matrix/lc_0289_game_of_life/java/Solution0289_GameOfLifeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
