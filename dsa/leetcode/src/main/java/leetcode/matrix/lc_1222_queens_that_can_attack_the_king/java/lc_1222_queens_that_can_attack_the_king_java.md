<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1222 — Queens That Can Attack the King

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1222** | 🟡 Medium | Array, Matrix, Simulation | [`Solution1222_QueensThatCanAttackTheKing.java`](./Solution1222_QueensThatCanAttackTheKing.java) | [Open Problem](https://leetcode.com/problems/queens-that-can-attack-the-king/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

On a **0-indexed** `8 x 8` chessboard, there can be multiple black queens and one white king.

You are given a 2D integer array `queens` where `queens[i] = [xQueen_i, yQueen_i]` represents the position of the `i^th` black queen on the chessboard. You are also given an integer array `king` of length `2` where `king = [xKing, yKing]` represents the position of the white king.

Return _the coordinates of the black queens that can directly attack the king_. You may return the answer in **any order**.

**Example 1:**

![](./images/lc_1222_queens_that_can_attack_the_king_img1.jpg)
    
    
    **Input:** queens = [[0,1],[1,0],[4,0],[0,4],[3,3],[2,4]], king = [0,0]
    **Output:** [[0,1],[1,0],[3,3]]
    **Explanation:** The diagram above shows the three queens that can directly attack the king and the three queens that cannot attack the king (i.e., marked with red dashes).
    

**Example 2:**

![](./images/lc_1222_queens_that_can_attack_the_king_img2.jpg)
    
    
    **Input:** queens = [[0,0],[1,1],[2,2],[3,4],[3,5],[4,4],[4,5]], king = [3,3]
    **Output:** [[2,2],[3,4],[4,4]]
    **Explanation:** The diagram above shows the three queens that can directly attack the king and the three queens that cannot attack the king (i.e., marked with red dashes).
    

**Constraints:**

  * `1 <= queens.length < 64`
  * `queens[i].length == king.length == 2`
  * `0 <= xQueen_i, yQueen_i, xKing, yKing < 8`
  * All the given positions are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: 0 ms 🚀 | Beats 100% 🔥| JAVA | O(n) Time | O(1) Space | Directional Scan + Board Simulation — [`Solution1222_QueensThatCanAttackTheKing.java`](./Solution1222_QueensThatCanAttackTheKing.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
A queen can attack the king only if they lie on the same row, column, or diagonal. Since the chessboard is only 8 * 8, instead of checking every queen against the king, we can mark all queen positions on the board and explore the 8 possible directions from the king.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Create a 8*8 board and mark all the positions of the queens.
2. From the king's position move to all the 8 directions and stop when you find a queen. Store the positions of the queens.
3. Return the positions.

**Complexity**

- Time complexity: O(Q)
Marking all the Queens takes Q time, where Q is the number of queens.
Moving to all the 8 directions is constant, as the maximum it can get is 56.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/queens-that-can-attack-the-king/solutions/8358945/)_

```java
import java.util.*;

public class Solution1222_QueensThatCanAttackTheKing {
    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
        List<List<Integer>> ans = new ArrayList<>();
        int[][] board = new int[8][8];
        for(int[] rows: queens){
            board[rows[0]][rows[1]] = 1;
        }
        
        int x = king[0], y = king[1];
        for(int dx = -1;dx<=1;dx++){
            for(int dy=-1;dy<=1;dy++){
                if(dx == 0 && dy == 0) continue;
                x = king[0];
                y = king[1];
                while(x+dx >= 0 && y+dy >= 0 && x+dx <= 7 && y+dy <= 7){
                    x += dx;
                    y += dy;
                    if(board[x][y] == 1){
                        List<Integer> a = new ArrayList<>();
                        a.add(x);
                        a.add(y);
                        ans.add(a);
                        break;
                    }
                }
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1222_QueensThatCanAttackTheKingTest.java`](../../../../../../test/java/leetcode/matrix/lc_1222_queens_that_can_attack_the_king/java/Solution1222_QueensThatCanAttackTheKingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
