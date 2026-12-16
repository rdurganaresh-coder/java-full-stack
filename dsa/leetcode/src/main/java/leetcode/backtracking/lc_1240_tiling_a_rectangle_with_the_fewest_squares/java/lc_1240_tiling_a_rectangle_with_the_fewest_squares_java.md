<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #1240 — Tiling a Rectangle with the Fewest Squares

### *Backtracking · Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1240** | 🔴 Hard | Backtracking | [`Solution1240_TilingARectangleWithTheFewestSquares.java`](./Solution1240_TilingARectangleWithTheFewestSquares.java) | [Open Problem](https://leetcode.com/problems/tiling-a-rectangle-with-the-fewest-squares/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a rectangle of size `n` x `m`, return _the minimum number of integer-sided squares that tile the rectangle_.

**Example 1:**

![](./images/lc_1240_tiling_a_rectangle_with_the_fewest_squares_img1.png)
    
    
    **Input:** n = 2, m = 3
    **Output:** 3
    **Explanation:** 3 squares are necessary to cover the rectangle.
    2 (squares of 1x1)
    1 (square of 2x2)

**Example 2:**

![](./images/lc_1240_tiling_a_rectangle_with_the_fewest_squares_img2.png)
    
    
    **Input:** n = 5, m = 8
    **Output:** 5
    

**Example 3:**

![](./images/lc_1240_tiling_a_rectangle_with_the_fewest_squares_img3.png)
    
    
    **Input:** n = 11, m = 13
    **Output:** 6
    

**Constraints:**

  * `1 <= n, m <= 13`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1240_TilingARectangleWithTheFewestSquares.java`](./Solution1240_TilingARectangleWithTheFewestSquares.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Always find the **leftmost and topmost** position to cut a new square, until no such position found.

As illustrated as the graph, during any state in the backtrack, we found out a postion called **(x, y)**, then use **findWidth** to find out what the max width can a square can be cut, continue the backtrack for the next level. When the backtrack into the next position complete, the **curLen** will be **curLen - 1** and backtrack again until **curLen** is 1.

**Optimization**

**Pruning**: If now we already have 10 squares during the backtracking, but due to the previous update, we know that the square can be cut by only 9 squares in total, we stop the current backtracking.

**Implementation**

_Explanation source: [original post](https://leetcode.com/problems/tiling-a-rectangle-with-the-fewest-squares/solutions/417654/)_

```java
import java.util.*;

public class Solution1240_TilingARectangleWithTheFewestSquares {
    public int tilingRectangle(int n, int m) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1240_TilingARectangleWithTheFewestSquaresTest.java`](../../../../../../test/java/leetcode/backtracking/lc_1240_tiling_a_rectangle_with_the_fewest_squares/java/Solution1240_TilingARectangleWithTheFewestSquaresTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
