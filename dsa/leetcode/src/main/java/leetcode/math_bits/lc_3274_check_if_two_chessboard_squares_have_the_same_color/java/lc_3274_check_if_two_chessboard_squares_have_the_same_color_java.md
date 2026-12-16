<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3274 — Check if Two Chessboard Squares Have the Same Color

### *Bit Manipulation & Math · Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3274** | 🟢 Easy | Math, String | [`Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor.java`](./Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor.java) | [Open Problem](https://leetcode.com/problems/check-if-two-chessboard-squares-have-the-same-color/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings, `coordinate1` and `coordinate2`, representing the coordinates of a square on an `8 x 8` chessboard.

Below is the chessboard for reference.

![](./images/lc_3274_check_if_two_chessboard_squares_have_the_same_color_img1.png)

Return `true` if these two squares have the same color and `false` otherwise.

The coordinate will always represent a valid chessboard square. The coordinate will always have the letter first (indicating its column), and the number second (indicating its row).

**Example 1:**

**Input:** coordinate1 = "a1", coordinate2 = "c3"

**Output:** true

**Explanation:**

Both squares are black.

**Example 2:**

**Input:** coordinate1 = "a1", coordinate2 = "h3"

**Output:** false

**Explanation:**

Square `"a1"` is black and `"h3"` is white.

**Constraints:**

  * `coordinate1.length == coordinate2.length == 2`
  * `'a' <= coordinate1[0], coordinate2[0] <= 'h'`
  * `'1' <= coordinate1[1], coordinate2[1] <= '8'`

---

## ☕ Java Solutions

### 💡 Approach 1: 🧼 Clean & Simple 3-Line Code ✨ | 🧠 Easy to Understand 📘 | 🚀 Quick & Effective Solution ✅ — [`Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor.java`](./Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor.java)

#### 📝 Explanation

**Intuition**

This problem asks us to determine if two chessboard coordinates have the same color (both black or both white). The key insight is that chessboard colors follow a pattern: if we sum the ASCII value of the column letter and the row number, squares with even sums have one color and squares with odd sums have the opposite color.

**Approach**

We'll use the mathematical property of chessboard coloring:
1. Convert each coordinate to a numeric representation by adding:
   - ASCII value of the column letter (a=97, b=98, etc.)
   - The row number (1, 2, 3, etc.)
2. Check the parity (even/odd) of each sum
3. Two squares have the same color if both sums are even OR both sums are odd
4. Return true if parities match, false otherwise

This approach leverages the alternating color pattern inherent in chessboard design where adjacent squares always have different colors.

**Complexity**

- Time complexity: $$O(1)$$
  We perform only constant-time operations: ASCII conversion, addition, and modulo operations.

- Space complexity: $$O(1)$$
  We use only a few variables to store intermediate calculations.

_Explanation source: [original post](https://leetcode.com/problems/check-if-two-chessboard-squares-have-the-same-color/solutions/7136955/)_

```java
import java.util.*;

public class Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor {
    public boolean checkTwoChessboards(String coordinate1, String coordinate2) {
        int c1 = coordinate1.charAt(0) + (coordinate1.charAt(1) - '0');
        int c2 = coordinate2.charAt(0) + (coordinate2.charAt(1) - '0');
        return c1 % 2 == c2 % 2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColorTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3274_check_if_two_chessboard_squares_have_the_same_color/java/Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColorTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
