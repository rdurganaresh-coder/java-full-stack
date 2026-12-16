<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3001 — Minimum Moves to Capture The Queen

### *Bit Manipulation & Math · Math, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3001** | 🟡 Medium | Math, Enumeration | [`Solution3001_MinimumMovesToCaptureTheQueen.java`](./Solution3001_MinimumMovesToCaptureTheQueen.java) | [Open Problem](https://leetcode.com/problems/minimum-moves-to-capture-the-queen/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a **1-indexed** `8 x 8` chessboard containing `3` pieces.

You are given `6` integers `a`, `b`, `c`, `d`, `e`, and `f` where:

  * `(a, b)` denotes the position of the white rook.
  * `(c, d)` denotes the position of the white bishop.
  * `(e, f)` denotes the position of the black queen.



Given that you can only move the white pieces, return _the**minimum** number of moves required to capture the black queen_.

**Note** that:

  * Rooks can move any number of squares either vertically or horizontally, but cannot jump over other pieces.
  * Bishops can move any number of squares diagonally, but cannot jump over other pieces.
  * A rook or a bishop can capture the queen if it is located in a square that they can move to.
  * The queen does not move.



**Example 1:**

![](https://assets.leetcode.com/uploads/2023/12/21/ex1.png)
    
    
    **Input:** a = 1, b = 1, c = 8, d = 8, e = 2, f = 3
    **Output:** 2
    **Explanation:** We can capture the black queen in two moves by moving the white rook to (1, 3) then to (2, 3).
    It is impossible to capture the black queen in less than two moves since it is not being attacked by any of the pieces at the beginning.
    

**Example 2:**

![](./images/lc_3001_minimum_moves_to_capture_the_queen_img1.png)
    
    
    **Input:** a = 5, b = 3, c = 3, d = 4, e = 5, f = 2
    **Output:** 1
    **Explanation:** We can capture the black queen in a single move by doing one of the following: 
    - Move the white rook to (5, 2).
    - Move the white bishop to (5, 2).
    

**Constraints:**

  * `1 <= a, b, c, d, e, f <= 8`
  * No two pieces are on the same square.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3001_MinimumMovesToCaptureTheQueen.java`](./Solution3001_MinimumMovesToCaptureTheQueen.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

- Max possilbe move is 2. What ever is the configuration, queen can be captured in 2 moves
- Now when ever the two pieces are head to head and the third pice is not in between them then we can capture queen in 1 step. This can be possible in 4 different ways :
    1. rook and queen in same row
    2. rook and queen in the same column
    3. bishop and queen in the same anti- diagonal
    4. bishop and queen in the same diagonal
- Only check for above four cases along with the check that the 3rd piece is not in between two direct capture.

**Complexity**

- Time complexity: O(1)

- Space complexity: O(1)

**C++**

**Java**

---

<b>Here is an article of my last interview experience - A Journey to FAANG Company, I recomand you to go through this to know which all resources I have used & how I cracked interview at Amazon:
https://leetcode.com/discuss/interview-experience/3171859/Journey-to-a-FAANG-Company-Amazon-or-SDE2-(L5)-or-Bangalore-or-Oct-2022-Accepted

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-capture-the-queen/solutions/4520734/)_

```java
import java.util.*;

public class Solution3001_MinimumMovesToCaptureTheQueen {
    public int minMovesToCaptureTheQueen(int a, int b, int c, int d, int e, int f) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3001_MinimumMovesToCaptureTheQueenTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3001_minimum_moves_to_capture_the_queen/java/Solution3001_MinimumMovesToCaptureTheQueenTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
