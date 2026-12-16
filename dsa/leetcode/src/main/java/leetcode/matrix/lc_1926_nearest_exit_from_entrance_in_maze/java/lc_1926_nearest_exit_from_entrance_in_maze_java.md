<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1926 — Nearest Exit from Entrance in Maze

### *Matrices & Grids · Array, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1926** | 🟡 Medium | Array, Breadth-First Search, Matrix | [`Solution1926_NearestExitFromEntranceInMaze.java`](./Solution1926_NearestExitFromEntranceInMaze.java) | [Open Problem](https://leetcode.com/problems/nearest-exit-from-entrance-in-maze/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` matrix `maze` (**0-indexed**) with empty cells (represented as `'.'`) and walls (represented as `'+'`). You are also given the `entrance` of the maze, where `entrance = [entrance_row, entrance_col]` denotes the row and column of the cell you are initially standing at.

In one step, you can move one cell **up** , **down** , **left** , or **right**. You cannot step into a cell with a wall, and you cannot step outside the maze. Your goal is to find the **nearest exit** from the `entrance`. An **exit** is defined as an **empty cell** that is at the **border** of the `maze`. The `entrance` **does not count** as an exit.

Return _the**number of steps** in the shortest path from the _`entrance` _to the nearest exit, or_`-1` _if no such path exists_.

**Example 1:**

![](./images/lc_1926_nearest_exit_from_entrance_in_maze_img1.jpg)
    
    
    **Input:** maze = [["+","+",".","+"],[".",".",".","+"],["+","+","+","."]], entrance = [1,2]
    **Output:** 1
    **Explanation:** There are 3 exits in this maze at [1,0], [0,2], and [2,3].
    Initially, you are at the entrance cell [1,2].
    - You can reach [1,0] by moving 2 steps left.
    - You can reach [0,2] by moving 1 step up.
    It is impossible to reach [2,3] from the entrance.
    Thus, the nearest exit is [0,2], which is 1 step away.
    

**Example 2:**

![](./images/lc_1926_nearest_exit_from_entrance_in_maze_img2.jpg)
    
    
    **Input:** maze = [["+","+","+"],[".",".","."],["+","+","+"]], entrance = [1,0]
    **Output:** 2
    **Explanation:** There is 1 exit in this maze at [1,2].
    [1,0] does not count as an exit since it is the entrance cell.
    Initially, you are at the entrance cell [1,0].
    - You can reach [1,2] by moving 2 steps right.
    Thus, the nearest exit is [1,2], which is 2 steps away.
    

**Example 3:**

![](./images/lc_1926_nearest_exit_from_entrance_in_maze_img3.jpg)
    
    
    **Input:** maze = [[".","+"]], entrance = [0,0]
    **Output:** -1
    **Explanation:** There are no exits in this maze.
    

**Constraints:**

  * `maze.length == m`
  * `maze[i].length == n`
  * `1 <= m, n <= 100`
  * `maze[i][j]` is either `'.'` or `'+'`.
  * `entrance.length == 2`
  * `0 <= entrance_row < m`
  * `0 <= entrance_col < n`
  * `entrance` will always be an empty cell.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1926_NearestExitFromEntranceInMaze.java`](./Solution1926_NearestExitFromEntranceInMaze.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

I do my best everyday to give a clear explanation, so to help everyone improve their skills.

Thank you for reading! \uD83D\uDE04 Comment if you have any questions or feedback.

---

**Approach**

A classic breadth first search problem, we use slowly expanding from the starting node.

We can imagine every position in the \'maze\' as a node with the \'maze\' being a directional graph, since we cannot visit the same node twice to find the shortest path to the exit.

As such, we take one step at a time to all directions to a new valid position.

Note to check for invalid moves, either that direction is out of bound or towards a wall.

If that direction leads to a border space, it means it is the exit.
With breadth first search, we use Queue store the nodes for the next step.

To mark the visited node, we can either use an additional 2D boolean array to record, or mark the visited node as a wall \'+\' in \'maze\', latter which is implemented here.

**Complexity**

Time Complexity  : O(m * n),
where \'m\' is the number of rows, and \'n\' is the number of columns.
With the worst case being that we check every position in the \'maze\'.

Space Complexity : O(m + n),
where \'m\' is the number of rows, and \'n\' is the number of columns.
The queue grows linearly with the rows and columns of the matrix, as we are constantly removing nodes from the queue at each step, with the max queue size being the distance from the center to the edge of the \'maze\'.

If we use a 2D boolean array for the visited nodes, then the space complexity is O(m * n).

---
**Java - With Explanation**

**Java - Clean Code**

_Explanation source: [original post](https://leetcode.com/problems/nearest-exit-from-entrance-in-maze/solutions/2834640/)_

```java
import java.util.*;

public class Solution1926_NearestExitFromEntranceInMaze {
    public int nearestExit(char[][] maze, int[] entrance) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1926_NearestExitFromEntranceInMazeTest.java`](../../../../../../test/java/leetcode/matrix/lc_1926_nearest_exit_from_entrance_in_maze/java/Solution1926_NearestExitFromEntranceInMazeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
