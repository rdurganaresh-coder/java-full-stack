<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #2056 — Number of Valid Move Combinations On Chessboard

### *Backtracking · Array, String, Backtracking, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2056** | 🔴 Hard | Array, String, Backtracking, Simulation | [`Solution2056_NumberOfValidMoveCombinationsOnChessboard.java`](./Solution2056_NumberOfValidMoveCombinationsOnChessboard.java) | [Open Problem](https://leetcode.com/problems/number-of-valid-move-combinations-on-chessboard/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an `8 x 8` chessboard containing `n` pieces (rooks, queens, or bishops). You are given a string array `pieces` of length `n`, where `pieces[i]` describes the type (rook, queen, or bishop) of the `i^th` piece. In addition, you are given a 2D integer array `positions` also of length `n`, where `positions[i] = [r_i, c_i]` indicates that the `i^th` piece is currently at the **1-based** coordinate `(r_i, c_i)` on the chessboard.

When making a **move** for a piece, you choose a **destination** square that the piece will travel toward and stop on.

  * A rook can only travel **horizontally or vertically** from `(r, c)` to the direction of `(r+1, c)`, `(r-1, c)`, `(r, c+1)`, or `(r, c-1)`.
  * A queen can only travel **horizontally, vertically, or diagonally** from `(r, c)` to the direction of `(r+1, c)`, `(r-1, c)`, `(r, c+1)`, `(r, c-1)`, `(r+1, c+1)`, `(r+1, c-1)`, `(r-1, c+1)`, `(r-1, c-1)`.
  * A bishop can only travel **diagonally** from `(r, c)` to the direction of `(r+1, c+1)`, `(r+1, c-1)`, `(r-1, c+1)`, `(r-1, c-1)`.



You must make a **move** for every piece on the board simultaneously. A **move combination** consists of all the **moves** performed on all the given pieces. Every second, each piece will instantaneously travel **one square** towards their destination if they are not already at it. All pieces start traveling at the `0^th` second. A move combination is **invalid** if, at a given time, **two or more** pieces occupy the same square.

Return _the number of**valid** move combinations_​​​​​.

**Notes:**

  * **No two pieces** will start in the**same** square.
  * You may choose the square a piece is already on as its **destination**.
  * If two pieces are **directly adjacent** to each other, it is valid for them to **move past each other** and swap positions in one second.



**Example 1:**

![](./images/lc_2056_number_of_valid_move_combinations_on_chessboard_img1.png)
    
    
    **Input:** pieces = ["rook"], positions = [[1,1]]
    **Output:** 15
    **Explanation:** The image above shows the possible squares the piece can move to.
    

**Example 2:**

![](./images/lc_2056_number_of_valid_move_combinations_on_chessboard_img2.png)
    
    
    **Input:** pieces = ["queen"], positions = [[1,1]]
    **Output:** 22
    **Explanation:** The image above shows the possible squares the piece can move to.
    

**Example 3:**

![](./images/lc_2056_number_of_valid_move_combinations_on_chessboard_img3.png)
    
    
    **Input:** pieces = ["bishop"], positions = [[4,3]]
    **Output:** 12
    **Explanation:** The image above shows the possible squares the piece can move to.
    

**Constraints:**

  * `n == pieces.length `
  * `n == positions.length`
  * `1 <= n <= 4`
  * `pieces` only contains the strings `"rook"`, `"queen"`, and `"bishop"`.
  * There will be at most one queen on the chessboard.
  * `1 <= r_i, c_i <= 8`
  * Each `positions[i]` is distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2056_NumberOfValidMoveCombinationsOnChessboard.java`](./Solution2056_NumberOfValidMoveCombinationsOnChessboard.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Bad Problem Statement**

Very confusing problem statement because I don\'t know if
`{Rook A, Rook B} = {[1, 1], [2, 2]}`
`{Rook A, Rook B} = {[2, 2], [1, 1]}`
are considered the same or not?
Judging from the example photos they give us, these 2 combinations look exactly the same, so do they count as 1 or 2?

**Outline**

Each piece has all the moves specifies by the problem + `{0, 0}`, meaning not move at all.
so, what we can do is, generate all destinations for each piece first, and then simulate the process to make sure no piece collides in the process.
We don\'t need the board because we already have the positions give to us.
In order to simulate the process properly, we will also track its direction.

**In Summary**

1. Generate all destinations and the direction needed for each piece to move there.
2. Simulate the process and check for each piece after it moves that it doesn\'t run into previous pieces.
3. If we can reach the destinations for all pieces, then add 1 to answer.

`Runtime 60 ms (Beat 90%)`
`Memory 40.1 MB (Beat 100%)`

_Explanation source: [original post](https://leetcode.com/problems/number-of-valid-move-combinations-on-chessboard/solutions/2451262/)_

```java
import java.util.*;

public class Solution2056_NumberOfValidMoveCombinationsOnChessboard {
    public int countCombinations(String[] pieces, int[][] positions) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2056_NumberOfValidMoveCombinationsOnChessboardTest.java`](../../../../../../test/java/leetcode/backtracking/lc_2056_number_of_valid_move_combinations_on_chessboard/java/Solution2056_NumberOfValidMoveCombinationsOnChessboardTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
