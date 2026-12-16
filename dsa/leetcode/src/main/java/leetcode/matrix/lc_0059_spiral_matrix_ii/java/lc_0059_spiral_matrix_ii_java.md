<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #59 — Spiral Matrix II

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#59** | 🟡 Medium | Array, Matrix, Simulation | [`Solution0059_SpiralMatrixIi_Approach1.java`](./Solution0059_SpiralMatrixIi_Approach1.java) · [`Solution0059_SpiralMatrixIi_Approach2.java`](./Solution0059_SpiralMatrixIi_Approach2.java) · [`Solution0059_SpiralMatrixIi_Approach3.java`](./Solution0059_SpiralMatrixIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/spiral-matrix-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a positive integer `n`, generate an `n x n` `matrix` filled with elements from `1` to `n^2` in spiral order.

**Example 1:**

![](./images/lc_0059_spiral_matrix_ii_img1.jpg)
    
    
    **Input:** n = 3
    **Output:** [[1,2,3],[8,9,4],[7,6,5]]
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** [[1]]
    

**Constraints:**

  * `1 <= n <= 20`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0059_SpiralMatrixIi_Approach1.java`](./Solution0059_SpiralMatrixIi_Approach1.java)

```java
import java.util.*;

public class Solution0059_SpiralMatrixIi_Approach1 {
    public int[][] generateMatrix(int n) {
        int[][] result = new int[n][n];
        int cnt = 1;
        for (int layer = 0; layer < (n + 1) / 2; layer++) {
            // direction 1 - traverse from left to right
            for (int ptr = layer; ptr < n - layer; ptr++) {
                result[layer][ptr] = cnt++;
            }
            // direction 2 - traverse from top to bottom
            for (int ptr = layer + 1; ptr < n - layer; ptr++) {
                result[ptr][n - layer - 1] = cnt++;
            }
            // direction 3 - traverse from right to left
            for (int ptr = layer + 1; ptr < n - layer; ptr++) {
                result[n - layer - 1][n - ptr - 1] = cnt++;
            }
            // direction 4 - traverse from bottom to top
            for (int ptr = layer + 1; ptr < n - layer - 1; ptr++) {
                result[n - ptr - 1][layer] = cnt++;
            }
        }
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0059_SpiralMatrixIi_Approach2.java`](./Solution0059_SpiralMatrixIi_Approach2.java)

```java
import java.util.*;

public class Solution0059_SpiralMatrixIi_Approach2 {
    public int[][] generateMatrix(int n) {
        int[][] result = new int[n][n];
        int cnt = 1;
        int dir[][] = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };
        int d = 0;
        int row = 0;
        int col = 0;
        while (cnt <= n * n) {
            result[row][col] = cnt++;
            int r = Math.floorMod(row + dir[d][0], n);
            int c = Math.floorMod(col + dir[d][1], n);

            // change direction if next cell is non zero
            if (result[r][c] != 0) d = (d + 1) % 4;

            row += dir[d][0];
            col += dir[d][1];
        }
        return result;
    }
}
```

### 💡 Approach 3: Video Explanation — [`Solution0059_SpiralMatrixIi_Approach3.java`](./Solution0059_SpiralMatrixIi_Approach3.java)

#### 📝 Explanation

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

This is based on Python code. Other languages might be different.

1. Initialize the variables x, y, dx, and dy to 0, 0, 1, and 0 respectively.

2. Create a 2D list res of size n x n and initialize all its elements to 0.

3. For i in the range of n x n, do the following:
    -   Set the element at res[y][x] to i+1.
    -   Check if the next element in the current direction is outside the matrix or has already been visited. If so, change the direction by swapping dx and dy and negating one of them.
    -   Update x and y by adding dx and dy respectively.

4. Return the resulting matrix res.

---

I have related question and use the same logic

---

**Complexity**

This is based on Python code. Other languages might be different.

- Time complexity: O(n^2)
it visits every cell in the n * n matrix exactly once

- Space complexity: O(n^2)
We create n * n matrix

---

Thank you for reading my post.

**⭐️ Subscribe URL**

**⭐️ My recent video**

**56 Merge Intervals**

_Explanation source: [original post](https://leetcode.com/problems/spiral-matrix-ii/solutions/6174635/)_

```java
import java.util.*;

public class Solution0059_SpiralMatrixIi_Approach3 {
    public int[][] generateMatrix(int n) {
        int x = 0, y = 0, dx = 1, dy = 0;
        int[][] res = new int[n][n];

        for (int i = 0; i < n * n; i++) {
            res[y][x] = i + 1;

            if (!(0 <= x + dx && x + dx < n && 0 <= y + dy && y + dy < n && res[y+dy][x+dx] == 0)) {
                int temp = dx;
                dx = -dy;
                dy = temp;
            }
            
            x += dx;
            y += dy;
        }

        return res;        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0059_SpiralMatrixIi_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0059_spiral_matrix_ii/java/Solution0059_SpiralMatrixIi_Approach1Test.java)
- [`Solution0059_SpiralMatrixIi_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0059_spiral_matrix_ii/java/Solution0059_SpiralMatrixIi_Approach2Test.java)
- [`Solution0059_SpiralMatrixIi_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0059_spiral_matrix_ii/java/Solution0059_SpiralMatrixIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
