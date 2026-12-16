<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1020 — Number of Enclaves

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1020** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix | [`Solution1020_NumberOfEnclaves.java`](./Solution1020_NumberOfEnclaves.java) | [Open Problem](https://leetcode.com/problems/number-of-enclaves/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` binary matrix `grid`, where `0` represents a sea cell and `1` represents a land cell.

A **move** consists of walking from one land cell to another adjacent (**4-directionally**) land cell or walking off the boundary of the `grid`.

Return _the number of land cells in_ `grid` _for which we cannot walk off the boundary of the grid in any number of**moves**_.

**Example 1:**

![](./images/lc_1020_number_of_enclaves_img1.jpg)
    
    
    **Input:** grid = [[0,0,0,0],[1,0,1,0],[0,1,1,0],[0,0,0,0]]
    **Output:** 3
    **Explanation:** There are three 1s that are enclosed by 0s, and one 1 that is not enclosed because its on the boundary.
    

**Example 2:**

![](./images/lc_1020_number_of_enclaves_img2.jpg)
    
    
    **Input:** grid = [[0,1,1,0],[0,0,1,0],[0,0,1,0],[0,0,0,0]]
    **Output:** 0
    **Explanation:** All 1s are either on the boundary or can reach the boundary.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 500`
  * `grid[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1020_NumberOfEnclaves.java`](./Solution1020_NumberOfEnclaves.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please UPVOTE \uD83D\uDC4D**

**!! BIG ANNOUNCEMENT !!**

**OR**

Happy Learning, Cheers Guys \uD83D\uDE0A

**Approach**

We can solve this problem using a depth-first search (DFS) algorithm. We start by iterating over the edges of the grid (i.e., the first and last row and column), and for each 1 we find, we perform a DFS starting from that cell. During the DFS, we mark each visited cell as 0 (to indicate that it\'s no longer part of the enclave), and we continue exploring neighboring cells that are also part of the enclave. Finally, we count the number of remaining 1s in the grid (which correspond to cells that are part of enclaves that are not connected to the edges).

**Intuition**

The problem asks us to count the number of enclaves in a given grid. An enclave is a group of 1s that is surrounded by 0s, either on the edges of the grid or by other 1s. Therefore, we can start by looking at the edges of the grid (i.e., the first and last row and column), since any 1 that is found on these edges cannot be part of an enclave (since it\'s not fully surrounded by 0s). For any 1 that we find on the edges, we perform a DFS starting from that cell, marking all visited cells as 0. The remaining 1s in the grid correspond to cells that are part of enclaves that are not connected to the edges, and we can count them to get the final answer.

**Please UPVOTE \uD83D\uDC4D**

_Explanation source: [original post](https://leetcode.com/problems/number-of-enclaves/solutions/3388131/)_

```java
import java.util.*;

/*
The basic idea is to iterate through the boundary
If we encounter any island i.e. 1 then we will run DFS
And update all those islands as 2

Then check for the number of 1s remaining in the board 
Since those are the ones that have not been visited and return
*/

public class Solution1020_NumberOfEnclaves {
    public int count(int [][]board){
        int c = 0;
        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[0].length; j++){
                if(board[i][j] == 1){
                    c++;
                }
            }
        }
        return c;
    }
    public void dfs(int r, int c, int[][] board){
        if(r<0 || c<0 || r>board.length-1 || c>board[0].length-1 || board[r][c] != 1) return;

        board[r][c] = 2;

        dfs(r+1, c, board);
        dfs(r-1, c, board);
        dfs(r, c+1, board);
        dfs(r, c-1, board);
    }
    public int numEnclaves(int[][] board) {
        int n=board.length, m=board[0].length;

        for(int i=0; i<n; i++){
            if(board[i][0] == 1) dfs(i, 0, board);
            if(board[i][m-1] == 1) dfs(i, m-1, board);
        }

        for(int i=1; i<m-1; i++){
            if(board[0][i] == 1) dfs(0, i, board);
            if(board[n-1][i] == 1) dfs(n-1, i, board);
        }
        return count(board);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1020_NumberOfEnclavesTest.java`](../../../../../../test/java/leetcode/matrix/lc_1020_number_of_enclaves/java/Solution1020_NumberOfEnclavesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
