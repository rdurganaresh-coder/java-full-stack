<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1706 — Where Will the Ball Fall

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1706** | 🟡 Medium | Array, Matrix, Simulation | [`Solution1706_WhereWillTheBallFall.java`](./Solution1706_WhereWillTheBallFall.java) | [Open Problem](https://leetcode.com/problems/where-will-the-ball-fall/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a 2-D `grid` of size `m x n` representing a box, and you have `n` balls. The box is open on the top and bottom sides.

Each cell in the box has a diagonal board spanning two corners of the cell that can redirect a ball to the right or to the left.

  * A board that redirects the ball to the right spans the top-left corner to the bottom-right corner and is represented in the grid as `1`.
  * A board that redirects the ball to the left spans the top-right corner to the bottom-left corner and is represented in the grid as `-1`.



We drop one ball at the top of each column of the box. Each ball can get stuck in the box or fall out of the bottom. A ball gets stuck if it hits a "V" shaped pattern between two boards or if a board redirects the ball into either wall of the box.

Return _an array_`answer` _of size_`n` _where_`answer[i]`_is the column that the ball falls out of at the bottom after dropping the ball from the_`i^th` _column at the top, or`-1` _if the ball gets stuck in the box_._

**Example 1:**

**![](./images/lc_1706_where_will_the_ball_fall_img1.jpg)**
    
    
    **Input:** grid = [[1,1,1,-1,-1],[1,1,1,-1,-1],[-1,-1,-1,1,1],[1,1,1,1,-1],[-1,-1,-1,-1,-1]]
    **Output:** [1,-1,-1,-1,-1]
    **Explanation:** This example is shown in the photo.
    Ball b0 is dropped at column 0 and falls out of the box at column 1.
    Ball b1 is dropped at column 1 and will get stuck in the box between column 2 and 3 and row 1.
    Ball b2 is dropped at column 2 and will get stuck on the box between column 2 and 3 and row 0.
    Ball b3 is dropped at column 3 and will get stuck on the box between column 2 and 3 and row 0.
    Ball b4 is dropped at column 4 and will get stuck on the box between column 2 and 3 and row 1.
    

**Example 2:**
    
    
    **Input:** grid = [[-1]]
    **Output:** [-1]
    **Explanation:** The ball gets stuck against the left wall.
    

**Example 3:**
    
    
    **Input:** grid = [[1,1,1,1,1,1],[-1,-1,-1,-1,-1,-1],[1,1,1,1,1,1],[-1,-1,-1,-1,-1,-1]]
    **Output:** [0,1,2,3,4,-1]
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 100`
  * `grid[i][j]` is `1` or `-1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1706_WhereWillTheBallFall.java`](./Solution1706_WhereWillTheBallFall.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

We drop the ball at `grid[0][i]`
and track ball position `i1`, which initlized as `i`.

An observation is that,
if the ball wants to move from `i1` to `i2`,
we must have the board direction `grid[j][i1] == grid[j][i2]`
<br>

**Complexity**

Time `O(mn)`
Space `O(n)`
<br>

**Java:**

**C++:**

**Python:**

_Explanation source: [original post](https://leetcode.com/problems/where-will-the-ball-fall/solutions/988576/)_

```java
import java.util.*;

public class Solution1706_WhereWillTheBallFall {
    public int[] findBall(int[][] grid) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1706_WhereWillTheBallFallTest.java`](../../../../../../test/java/leetcode/matrix/lc_1706_where_will_the_ball_fall/java/Solution1706_WhereWillTheBallFallTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
