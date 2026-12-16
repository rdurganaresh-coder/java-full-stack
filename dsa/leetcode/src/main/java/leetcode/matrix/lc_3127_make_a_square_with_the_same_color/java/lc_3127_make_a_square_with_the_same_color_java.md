<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3127 — Make a Square with the Same Color

### *Matrices & Grids · Array, Matrix, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3127** | 🟢 Easy | Array, Matrix, Enumeration | [`Solution3127_MakeASquareWithTheSameColor.java`](./Solution3127_MakeASquareWithTheSameColor.java) | [Open Problem](https://leetcode.com/problems/make-a-square-with-the-same-color/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D matrix `grid` of size `3 x 3` consisting only of characters `'B'` and `'W'`. Character `'W'` represents the white color, and character `'B'` represents the black color.

Your task is to change the color of **at most one** cell so that the matrix has a `2 x 2` square where all cells are of the same color.

Return `true` if it is possible to create a `2 x 2` square of the same color, otherwise, return `false`.

**Example 1:**

**Input:** grid = [["B","W","B"],["B","W","W"],["B","W","B"]]

**Output:** true

**Explanation:**

It can be done by changing the color of the `grid[0][2]`.

**Example 2:**

**Input:** grid = [["B","W","B"],["W","B","W"],["B","W","B"]]

**Output:** false

**Explanation:**

It cannot be done by changing at most one cell.

**Example 3:**

**Input:** grid = [["B","W","B"],["B","W","W"],["B","W","W"]]

**Output:** true

**Explanation:**

The `grid` already contains a `2 x 2` square of the same color.

**Constraints:**

  * `grid.length == 3`
  * `grid[i].length == 3`
  * `grid[i][j]` is either `'W'` or `'B'`.

---

## ☕ Java Solutions

### 💡 Approach 1: EASY JAVA CODE — [`Solution3127_MakeASquareWithTheSameColor.java`](./Solution3127_MakeASquareWithTheSameColor.java)

#### 📝 Explanation

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(R*C)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(1)

_Explanation source: [original post](https://leetcode.com/problems/make-a-square-with-the-same-color/solutions/6771939/)_

```java
import java.util.*;

public class Solution3127_MakeASquareWithTheSameColor {
    public boolean canMakeSquare(char[][] grid) {
        for(int i = 0 ; i < grid.length-1 ; i++){
            for(int j = 0 ; j < grid[0].length-1; j++){
                int black = 0;
                if(grid[i][j]  == 'B'){
                    black++;
                }
                if(grid[i+1][j]  == 'B'){
                    black++;
                }
                if(grid[i][j+1]  == 'B'){
                    black++;
                }
                if(grid[i+1][j+1]  == 'B'){
                    black++;
                }
                if(black >=3 || black<=1){
                    return true;
                }
            }
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3127_MakeASquareWithTheSameColorTest.java`](../../../../../../test/java/leetcode/matrix/lc_3127_make_a_square_with_the_same_color/java/Solution3127_MakeASquareWithTheSameColorTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
