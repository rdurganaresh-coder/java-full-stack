<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3248 — Snake in Matrix

### *Strings · Array, String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3248** | 🟢 Easy | Array, String, Simulation | [`Solution3248_SnakeInMatrix.java`](./Solution3248_SnakeInMatrix.java) | [Open Problem](https://leetcode.com/problems/snake-in-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a snake in an `n x n` matrix `grid` and can move in **four possible directions**. Each cell in the `grid` is identified by the position: `grid[i][j] = (i * n) + j`.

The snake starts at cell 0 and follows a sequence of commands.

You are given an integer `n` representing the size of the `grid` and an array of strings `commands` where each `command[i]` is either `"UP"`, `"RIGHT"`, `"DOWN"`, and `"LEFT"`. It's guaranteed that the snake will remain within the `grid` boundaries throughout its movement.

Return the position of the final cell where the snake ends up after executing `commands`.

**Example 1:**

**Input:** n = 2, commands = ["RIGHT","DOWN"]

**Output:** 3

**Explanation:**

0 | 1  
---|---  
2 | 3  
0 | 1  
---|---  
2 | 3  
0 | 1  
---|---  
2 | 3  
  
**Example 2:**

**Input:** n = 3, commands = ["DOWN","RIGHT","UP"]

**Output:** 1

**Explanation:**

0 | 1 | 2  
---|---|---  
3 | 4 | 5  
6 | 7 | 8  
0 | 1 | 2  
---|---|---  
3 | 4 | 5  
6 | 7 | 8  
0 | 1 | 2  
---|---|---  
3 | 4 | 5  
6 | 7 | 8  
0 | 1 | 2  
---|---|---  
3 | 4 | 5  
6 | 7 | 8  
  
**Constraints:**

  * `2 <= n <= 10`
  * `1 <= commands.length <= 100`
  * `commands` consists only of `"UP"`, `"RIGHT"`, `"DOWN"`, and `"LEFT"`.
  * The input is generated such the snake will not move outside of the boundaries.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3248_SnakeInMatrix.java`](./Solution3248_SnakeInMatrix.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<!-- # Intuition -->
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

Follow the commands and update the coordinates accordingly starting $$from$$ (0, 0).

{:style=\'width:400px\'}

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/snake-in-matrix/solutions/5619418/)_

```java
import java.util.*;

public class Solution3248_SnakeInMatrix {
    public int finalPositionOfSnake(int n, List<String> commands) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3248_SnakeInMatrixTest.java`](../../../../../../test/java/leetcode/strings/lc_3248_snake_in_matrix/java/Solution3248_SnakeInMatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
