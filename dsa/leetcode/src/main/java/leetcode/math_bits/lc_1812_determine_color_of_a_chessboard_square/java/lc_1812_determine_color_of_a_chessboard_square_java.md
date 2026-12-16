<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1812 — Determine Color of a Chessboard Square

### *Bit Manipulation & Math · Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1812** | 🟢 Easy | Math, String | [`Solution1812_DetermineColorOfAChessboardSquare_Approach1.java`](./Solution1812_DetermineColorOfAChessboardSquare_Approach1.java) · [`Solution1812_DetermineColorOfAChessboardSquare_Approach2.java`](./Solution1812_DetermineColorOfAChessboardSquare_Approach2.java) · [`Solution1812_DetermineColorOfAChessboardSquare_Approach3.java`](./Solution1812_DetermineColorOfAChessboardSquare_Approach3.java) | [Open Problem](https://leetcode.com/problems/determine-color-of-a-chessboard-square/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given `coordinates`, a string that represents the coordinates of a square of the chessboard. Below is a chessboard for your reference.

![](./images/lc_1812_determine_color_of_a_chessboard_square_img1.png)

Return `true` _if the square is white, and_`false` _if the square is black_.

The coordinate will always represent a valid chessboard square. The coordinate will always have the letter first, and the number second.

**Example 1:**
    
    
    **Input:** coordinates = "a1"
    **Output:** false
    **Explanation:** From the chessboard above, the square with coordinates "a1" is black, so return false.
    

**Example 2:**
    
    
    **Input:** coordinates = "h3"
    **Output:** true
    **Explanation:** From the chessboard above, the square with coordinates "h3" is white, so return true.
    

**Example 3:**
    
    
    **Input:** coordinates = "c7"
    **Output:** false
    

**Constraints:**

  * `coordinates.length == 2`
  * `'a' <= coordinates[0] <= 'h'`
  * `'1' <= coordinates[1] <= '8'`

---

## ☕ Java Solutions

### 💡 Approach 1: 🧼 Simple & Clean Solution | 🧠 Easy Explanation | ☝️ One-Liner | 🥇 Beats 100% | ⚡ Efficient — [`Solution1812_DetermineColorOfAChessboardSquare_Approach1.java`](./Solution1812_DetermineColorOfAChessboardSquare_Approach1.java)

#### 📝 Explanation

**Intuition**

This problem asks us to determine if a chess square is white or black based on its algebraic notation (like "a1", "h8"). The key insight is that chess squares follow a checkerboard pattern where the color alternates. We can use the mathematical relationship between the column letter and row number to determine the color without needing to memorize the board layout.

**Approach**

We'll use the coordinate sum parity method:
1. **Extract coordinates**: Get the column letter and row number from the input string
2. **Convert to numbers**: Use ASCII value of the letter and the integer value of the row
3. **Calculate difference**: Subtract row number from column's ASCII value
4. **Parity check**: If the difference is even, the square is black; if odd, the square is white
5. **Return result**: True for white squares, False for black squares

This approach leverages the mathematical pattern that adjacent squares always have different colors, creating a predictable alternating pattern.

**Complexity**

- Time complexity: $$O(1)$$
  We perform only constant-time operations: ASCII conversion, subtraction, and modulo.

- Space complexity: $$O(1)$$
  We use only a few variables for intermediate calculations.

**One Liner Solution**

_Explanation source: [original post](https://leetcode.com/problems/determine-color-of-a-chessboard-square/solutions/7143339/)_

```java
import java.util.*;

public class Solution1812_DetermineColorOfAChessboardSquare_Approach1 {
    public boolean squareIsWhite(String coordinates) {
        char column = coordinates.charAt(0);
        int row = coordinates.charAt(1) - '0';
        
        return ((column - 'a') + row) % 2 == 1;
    }
}
```

### 💡 Approach 2: 🔥Don't fear with this fire Solution🔥100% beats 0 ms — [`Solution1812_DetermineColorOfAChessboardSquare_Approach2.java`](./Solution1812_DetermineColorOfAChessboardSquare_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/determine-color-of-a-chessboard-square/solutions/6322746/)_

```java
import java.util.*;

public class Solution1812_DetermineColorOfAChessboardSquare_Approach2 {
    public boolean squareIsWhite(String s) {
        return (s.charAt(0) - 'a' + 1 + s.charAt(1) - '0') % 2 != 0;
    }
}
```

### 💡 Approach 3: 😼 O(1) 1 Liner; Beats 💯%; Java | Python | JavaScript | TypeScript | C++ — [`Solution1812_DetermineColorOfAChessboardSquare_Approach3.java`](./Solution1812_DetermineColorOfAChessboardSquare_Approach3.java)

#### 📝 Explanation

**Contents**

- [#1 Column Row Parity](#1-column-row-parity)
- [#2 One Liner](#2-one-liner)

**1 Column Row Parity**

A square is white if `col + row` is odd, black if it's even. `col` comes from the letter, `row` comes from the digit. Try it out! It's true for all squares:

Here's the Code for the approach:

- **Time Complexity:** O(1)
- **Space Complexity:** O(1)

**Optimization Idea**

Expanding `col + row` gives `(letter - 'a' + 1) + (digit - '0')`, which is `(letter + digit) - 144`. `144` is even, so subtracting it never flips whether the sum is odd or even. The offset can be dropped entirely, and the parity of the raw character codes can be checked directly.

**2 One Liner**

- **Time Complexity:** O(1)
- **Space Complexity:** O(1)

---

**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/determine-color-of-a-chessboard-square/solutions/8480198/)_

```java
import java.util.*;

public class Solution1812_DetermineColorOfAChessboardSquare_Approach3 {
    public boolean squareIsWhite(String coordinates) {
        // Intuition: color depends on parity of col+row
        int col = coordinates.charAt(0) - 'a' + 1;
        int row = coordinates.charAt(1) - '0';
        return (col + row) % 2 == 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1812_DetermineColorOfAChessboardSquare_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1812_determine_color_of_a_chessboard_square/java/Solution1812_DetermineColorOfAChessboardSquare_Approach1Test.java)
- [`Solution1812_DetermineColorOfAChessboardSquare_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1812_determine_color_of_a_chessboard_square/java/Solution1812_DetermineColorOfAChessboardSquare_Approach2Test.java)
- [`Solution1812_DetermineColorOfAChessboardSquare_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1812_determine_color_of_a_chessboard_square/java/Solution1812_DetermineColorOfAChessboardSquare_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
