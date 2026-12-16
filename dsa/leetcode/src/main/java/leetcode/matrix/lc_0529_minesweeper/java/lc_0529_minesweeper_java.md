<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #529 — Minesweeper

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#529** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search, Matrix | [`Solution0529_Minesweeper.java`](./Solution0529_Minesweeper.java) | [Open Problem](https://leetcode.com/problems/minesweeper/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Let's play the minesweeper game ([Wikipedia](https://en.wikipedia.org/wiki/Minesweeper_\(video_game\)), [online game](http://minesweeperonline.com))!

You are given an `m x n` char matrix `board` representing the game board where:

  * `'M'` represents an unrevealed mine,
  * `'E'` represents an unrevealed empty square,
  * `'B'` represents a revealed blank square that has no adjacent mines (i.e., above, below, left, right, and all 4 diagonals),
  * digit (`'1'` to `'8'`) represents how many mines are adjacent to this revealed square, and
  * `'X'` represents a revealed mine.



You are also given an integer array `click` where `click = [click_r, click_c]` represents the next click position among all the unrevealed squares (`'M'` or `'E'`).

Return _the board after revealing this position according to the following rules_ :

  1. If a mine `'M'` is revealed, then the game is over. You should change it to `'X'`.
  2. If an empty square `'E'` with no adjacent mines is revealed, then change it to a revealed blank `'B'` and all of its adjacent unrevealed squares should be revealed recursively.
  3. If an empty square `'E'` with at least one adjacent mine is revealed, then change it to a digit (`'1'` to `'8'`) representing the number of adjacent mines.
  4. Return the board when no more squares will be revealed.



**Example 1:**

![](./images/lc_0529_minesweeper_img1.jpg)
    
    
    **Input:** board = [["E","E","E","E","E"],["E","E","M","E","E"],["E","E","E","E","E"],["E","E","E","E","E"]], click = [3,0]
    **Output:** [["B","1","E","1","B"],["B","1","M","1","B"],["B","1","1","1","B"],["B","B","B","B","B"]]
    

**Example 2:**

![](./images/lc_0529_minesweeper_img2.jpg)
    
    
    **Input:** board = [["B","1","E","1","B"],["B","1","M","1","B"],["B","1","1","1","B"],["B","B","B","B","B"]], click = [1,2]
    **Output:** [["B","1","E","1","B"],["B","1","X","1","B"],["B","1","1","1","B"],["B","B","B","B","B"]]
    

**Constraints:**

  * `m == board.length`
  * `n == board[i].length`
  * `1 <= m, n <= 50`
  * `board[i][j]` is either `'M'`, `'E'`, `'B'`, or a digit from `'1'` to `'8'`.
  * `click.length == 2`
  * `0 <= click_r < m`
  * `0 <= click_c < n`
  * `board[click_r][click_c]` is either `'M'` or `'E'`.

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 Clean DFS Minesweeper Solution | Intuitive & Beginner-Friendly 🧠 — [`Solution0529_Minesweeper.java`](./Solution0529_Minesweeper.java)

#### 📝 Explanation

*Just a heads up this is a nerd solution so feel free to leave if you want to.*

---
**💡 Intuition**

**This solution is just a combination of reasonable thoughts, give me two minutes and you will understand how to solve this question.**

In the classic game of Minesweeper, we are given a board containing mines ('M') and empty unrevealed cells ('E').

---

**If a mine is clicked, it's game over, and the mine becomes 'X'.**

If an empty cell is clicked:
- If it has adjacent mines, we reveal it with the number of adjacent mines.
- If it has no adjacent mines, we reveal it as 'B' (blank), and then recursively reveal its neighbors in all 8 directions.

The goal is to simulate this logic recursively starting from a click, and update the board accordingly.

**🧭 Approach**

Basically, all we need to do is break down the problem statement into multiple sub problems and solve them recursively, *first we check whether the box we have clicked(given in input) was a mine or not, if yes then game's over just return the board in this case*.
We use a simple recursive DFS (Depth First Search) strategy that follows these steps:

Step-by-step breakdown:
1. Initial Click Handling:
2. We extract the row and col from the click.
3. If the clicked cell is a mine ('M'), we update it to 'X' — game ends.

Recursive Reveal:

If the clicked cell is an empty cell ('E'), we run a recursive reveal() function.

Inside reveal():

- We count the number of adjacent mines around the current cell using numbermines().
- If the count is > 0, we update the cell to the character digit like '1', '2', etc.
- If the count is 0, we update the cell to 'B' and recursively explore all 8 neighboring directions (N, S, E, W, NE, NW, SE, SW).

Counting Mines:
*The numbermines() function checks all 8 adjacent cells and counts how many are mines ('M').*

**📦 Complexity**

- Time complexity:
O(m×n) in the worst case — when we recursively reveal all cells (if the board has no mines and the click is at a corner).

- Space complexity:
O(m×n) due to recursive call stack in the worst case (unbounded DFS). This can be optimized with BFS, but recursion is easier to implement and understand.

_Explanation source: [original post](https://leetcode.com/problems/minesweeper/solutions/7032931/)_

```java
import java.util.*;

public class Solution0529_Minesweeper {
    public char[][] updateBoard(char[][] board, int[] click) {
        int row=click[0];
        int col=click[1];
        if(board[row][col]=='M') board[row][col]='X';
        else reveal(row,col,board);
        return board;
    }
    public static void reveal(int i,int j,char[][] board){
        if(i<0 || i>=board.length || j<0 || j>=board[i].length || board[i][j] != 'E') return;
        int neigh=0;
        neigh=numbermines(i,j,board,neigh);
        if(neigh>0){
            board[i][j]=(char)(neigh+'0');
        }
        else{
            board[i][j]='B';
            reveal(i+1,j,board);
            reveal(i,j+1,board);
            reveal(i-1,j,board);
            reveal(i,j-1,board);
            reveal(i+1,j+1,board);
            reveal(i-1,j-1,board);
            reveal(i+1,j-1,board);
            reveal(i-1,j+1,board); 
        }
    }
    public static int numbermines(int row,int col,char[][] board,int c){
        if(row-1>=0 && board[row-1][col]=='M') c++;
        if(row+1<board.length && board[row+1][col]=='M') c++;
        if(col-1>=0 && board[row][col-1]=='M') c++;
        if(col+1<board[row].length &&board[row][col+1]=='M') c++;
        if (row - 1 >= 0 && col - 1 >= 0 && board[row - 1][col - 1] == 'M') c++;
        if (row - 1 >= 0 && col + 1 < board[0].length && board[row - 1][col + 1] == 'M') c++;
        if (row + 1 < board.length && col - 1 >= 0 && board[row + 1][col - 1] == 'M') c++;
        if (row + 1 < board.length && col + 1 < board[0].length && board[row + 1][col + 1] == 'M') c++;
        return c; 
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0529_MinesweeperTest.java`](../../../../../../test/java/leetcode/matrix/lc_0529_minesweeper/java/Solution0529_MinesweeperTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
