<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #419 — Battleships in a Board

### *Matrices & Grids · Array, Depth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#419** | 🟡 Medium | Array, Depth-First Search, Matrix | [`Solution0419_BattleshipsInABoard.java`](./Solution0419_BattleshipsInABoard.java) | [Open Problem](https://leetcode.com/problems/battleships-in-a-board/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` matrix `board` where each cell is part of a battleship `'X'` or empty `'.'`, return the number of the **battleships** on `board`.

**Battleships** can only be placed horizontally or vertically on `board`. In other words, they can only be made of the shape `1 x k` (`1` row, `k` columns) or `k x 1` (`k` rows, `1` column), where `k` can be of any size. At least one horizontal or vertical cell separates between two battleships (i.e., there are no adjacent battleships).

**Example 1:**

![](./images/lc_0419_battleships_in_a_board_img1.png)
    
    
    **Input:** board = [["X",".",".","X"],[".",".",".","X"],[".",".",".","X"]]
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** board = [["."]]
    **Output:** 0
    

**Constraints:**

  * `m == board.length`
  * `n == board[i].length`
  * `1 <= m, n <= 200`
  * `board[i][j]` is either `'.'` or `'X'`.



**Follow up:** Could you do it in one-pass, using only `O(1)` extra memory and without modifying the values `board`?

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0419_BattleshipsInABoard.java`](./Solution0419_BattleshipsInABoard.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Just count amount of left-top corners of battleships.

_Explanation source: [original post](https://leetcode.com/problems/battleships-in-a-board/solutions/1204405/)_

```java
import java.util.*;

public class Solution0419_BattleshipsInABoard {
    public int countBattleships(char[][] board) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0419_BattleshipsInABoardTest.java`](../../../../../../test/java/leetcode/matrix/lc_0419_battleships_in_a_board/java/Solution0419_BattleshipsInABoardTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
