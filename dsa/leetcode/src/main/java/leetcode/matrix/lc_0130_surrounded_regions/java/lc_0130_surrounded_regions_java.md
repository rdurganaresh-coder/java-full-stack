<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #130 — Surrounded Regions

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#130** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix | [`Solution0130_SurroundedRegions_Approach1.java`](./Solution0130_SurroundedRegions_Approach1.java) · [`Solution0130_SurroundedRegions_Approach2.java`](./Solution0130_SurroundedRegions_Approach2.java) | [Open Problem](https://leetcode.com/problems/surrounded-regions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` matrix `board` containing **letters** `'X'` and `'O'`, **capture regions** that are **surrounded** :

  * **Connect** : A cell is connected to adjacent cells horizontally or vertically.
  * **Region** : To form a region **connect every** `'O'` cell.
  * **Surround** : A region is surrounded if none of the `'O'` cells in that region are on the edge of the board. Such regions are **completely enclosed** by `'X'` cells.



To capture a **surrounded region** , replace all `'O'`s with `'X'`s **in-place** within the original board. You do not need to return anything.

**Example 1:**

**Input:** board = [["X","X","X","X"],["X","O","O","X"],["X","X","O","X"],["X","O","X","X"]]

**Output:** [["X","X","X","X"],["X","X","X","X"],["X","X","X","X"],["X","O","X","X"]]

**Explanation:**

![](./images/lc_0130_surrounded_regions_img1.jpg)

In the above diagram, the bottom region is not captured because it is on the edge of the board and cannot be surrounded.

**Example 2:**

**Input:** board = [["X"]]

**Output:** [["X"]]

**Constraints:**

  * `m == board.length`
  * `n == board[i].length`
  * `1 <= m, n <= 200`
  * `board[i][j]` is `'X'` or `'O'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Graph Traversal DFS 🎯| Optimised Approach 🧠| Java, Javascript, C++, Python Code — [`Solution0130_SurroundedRegions_Approach1.java`](./Solution0130_SurroundedRegions_Approach1.java)

#### 📝 Explanation

**🏰 Surrounded Regions**

**Intuition**

A group of 'O's is **not** surrounded if it is connected to an 'O' on the board's **border**. Any 'O's that *are* connected to the border cannot be flipped to 'X'. All other 'O's must be surrounded and should be flipped.

The most straightforward way to identify all 'O's connected to the border is to start a graph traversal (either **DFS** or **BFS**) from all 'O' cells located on the four boundaries and mark every reachable 'O' cell.

-----

**Approach**

We'll use **Depth-First Search (DFS)** to mark all 'O' regions connected to the border.

1.  **Identify Boundary 'O's:** Iterate through the four borders of the matrix (first row, last row, first column, last column).
2.  **Mark Unflippable Regions:** If an 'O' is found on a border and hasn't been visited, start a DFS from that cell. The DFS function will recursively traverse and mark all connected 'O' cells (including the starting one) in a separate `visited` matrix. These marked cells represent 'O's that should **not** be flipped.
3.  **Flip Surrounded Regions:** After the border DFS is complete, iterate through the entire board. If a cell contains an 'O' **and** it was *not* marked as visited, it means this 'O' is completely surrounded. Flip this cell from 'O' to 'X'.

-----

**Complexity**

  * Time complexity: $$O(M \cdot N)$$
      * We traverse the entire $M \times N$ grid four times (once for the four borders, and once for the final flip) and the DFS itself visits each cell at most once.
  * Space complexity: $$O(M \cdot N)$$
      * For the `visited` boolean matrix and for the recursion stack used by DFS in the worst case.

-----

-----

_Explanation source: [original post](https://leetcode.com/problems/surrounded-regions/solutions/7286083/)_

```java
import java.util.*;

public class Solution0130_SurroundedRegions_Approach1 {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        // visited matrix to mark all 'O's connected to the boundary
        boolean[][] vis = new boolean[m][n];

        // 1. DFS from first/last columns
        for(int i =0;i<m;i++){
            if(board[i][0] == 'O' && vis[i][0] == false){
                dfs(i,0,board,vis);
            }
            if(board[i][n-1] == 'O' && vis[i][n-1] == false){
                dfs(i,n-1,board,vis);
            }
        }
        // 2. DFS from first/last rows
        for(int j = 0;j<n;j++){
            if(board[0][j] == 'O' && vis[0][j] == false){
                dfs(0,j,board,vis);
            }
            if(board[m-1][j] == 'O' && vis[m-1][j] == false){
                dfs(m-1,j,board,vis);
            }
        }

        // 3. Flip surrounded 'O's
        for(int i =0;i<m;i++){
            for(int j =0;j<n;j++){
                // Flip 'O' if it's not marked as visited (i.e., not connected to border)
                if(board[i][j] == 'O' && vis[i][j] == false){
                    board[i][j] = 'X';
                }
            }
        }
    }
    
    public void dfs(int i, int j, char[][] board, boolean[][] vis){
        int m = board.length;
        int n = board[0].length;

        // Base case: out of bounds, already visited, or 'X'
        if(i<0 || j<0 || i>=m || j>=n || vis[i][j] == true || board[i][j] == 'X'){
            return;
        }
        
        vis[i][j] = true;

        // DFS in all 4 directions
        dfs(i+1,j,board,vis);
        dfs(i,j+1,board,vis);
        dfs(i-1,j,board,vis);
        dfs(i,j-1,board,vis);
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0130_SurroundedRegions_Approach2.java`](./Solution0130_SurroundedRegions_Approach2.java)

```java
import java.util.*;

public class Solution0130_SurroundedRegions_Approach2 {

    public void solve(char[][] board) {
        int nRows = board.length;
        int nCols = board[0].length;

        // 1a) Capture unsurrounded regions - top and bottom row (O -> T)
        for (int i = 0; i < nCols; i++) {
            if (board[0][i] == 'O') dfs(board, 0, i);
            if (board[nRows - 1][i] == 'O') dfs(board, nRows - 1, i);
        }

        // 1b) Capture unsurrounded regions - Left and right columns (O -> T)
        for (int i = 0; i < nRows; i++) {
            if (board[i][0] == 'O') dfs(board, i, 0);
            if (board[i][nCols - 1] == 'O') dfs(board, i, nCols - 1);
        }

        for (int r = 0; r < nRows; r++) {
            for (int c = 0; c < nCols; c++) {
                if (board[r][c] == 'O') board[r][c] = 'X'; // 2) Capture surrounded regions (O -> X)
                if (board[r][c] == 'T') board[r][c] = 'O'; // 3) Uncapture unsurrounded regions (T- O)
            }
        }
    }

    private void dfs(char[][] board, int r, int c) {
        int nRows = board.length;
        int nCols = board[0].length;
        if (
            r < 0 || c < 0 || r >= nRows || c >= nCols || board[r][c] != 'O'
        ) return;

        board[r][c] = 'T';
        dfs(board, r + 1, c);
        dfs(board, r - 1, c);
        dfs(board, r, c + 1);
        dfs(board, r, c - 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0130_SurroundedRegions_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0130_surrounded_regions/java/Solution0130_SurroundedRegions_Approach1Test.java)
- [`Solution0130_SurroundedRegions_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0130_surrounded_regions/java/Solution0130_SurroundedRegions_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
