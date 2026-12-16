<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1861 — Rotating the Box

### *Sliding Window & Two Pointers · Array, Two Pointers, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1861** | 🟡 Medium | Array, Two Pointers, Matrix | [`Solution1861_RotatingTheBox_Approach1.java`](./Solution1861_RotatingTheBox_Approach1.java) · [`Solution1861_RotatingTheBox_Approach2.java`](./Solution1861_RotatingTheBox_Approach2.java) · [`Solution1861_RotatingTheBox_Approach3.java`](./Solution1861_RotatingTheBox_Approach3.java) | [Open Problem](https://leetcode.com/problems/rotating-the-box/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` matrix of characters `boxGrid` representing a side-view of a box. Each cell of the box is one of the following:

  * A stone `'#'`
  * A stationary obstacle `'*'`
  * Empty `'.'`



The box is rotated **90 degrees clockwise** , causing some of the stones to fall due to gravity. Each stone falls down until it lands on an obstacle, another stone, or the bottom of the box. Gravity **does not** affect the obstacles' positions, and the inertia from the box's rotation **does not** affect the stones' horizontal positions.

It is **guaranteed** that each stone in `boxGrid` rests on an obstacle, another stone, or the bottom of the box.

Return _an_`n x m` _matrix representing the box after the rotation described above_.

**Example 1:**

![](./images/lc_1861_rotating_the_box_img1.png)
    
    
    **Input:** boxGrid = [["#",".","#"]]
    **Output:** [["."],
             ["#"],
             ["#"]]
    

**Example 2:**

![](./images/lc_1861_rotating_the_box_img2.png)
    
    
    **Input:** boxGrid = [["#",".","*","."],
                  ["#","#","*","."]]
    **Output:** [["#","."],
             ["#","#"],
             ["*","*"],
             [".","."]]
    

**Example 3:**

![](./images/lc_1861_rotating_the_box_img3.png)
    
    
    **Input:** boxGrid = [["#","#","*",".","*","."],
                  ["#","#","#","*",".","."],
                  ["#","#","#",".","#","."]]
    **Output:** [[".","#","#"],
             [".","#","#"],
             ["#","#","*"],
             ["#","*","."],
             ["#",".","*"],
             ["#",".","."]]
    

**Constraints:**

  * `m == boxGrid.length`
  * `n == boxGrid[i].length`
  * `1 <= m, n <= 500`
  * `boxGrid[i][j]` is either `'#'`, `'*'`, or `'.'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1861_RotatingTheBox_Approach1.java`](./Solution1861_RotatingTheBox_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

We can use two pointers to simulate gravity for each row (or column after the rotation).

**C++ (204 ms)**

**Java (8 ms)**

_Explanation source: [original post](https://leetcode.com/problems/rotating-the-box/solutions/1210134/)_

```java
import java.util.*;

public class Solution1861_RotatingTheBox_Approach1 {

    public char[][] rotateTheBox(char[][] box) {
        int m = box.length;
        int n = box[0].length;
        char[][] result = new char[n][m];

        // Create the transpose of the input grid in `result`
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                result[i][j] = box[j][i];
            }
        }

        // Reverse each row in the transpose grid to complete the 90° rotation
        for (int i = 0; i < n; i++) {
            reverse(result[i]);
        }

        // Apply gravity to let stones fall to the lowest possible empty cell in each column
        for (int j = 0; j < m; j++) {
            // Process each cell in column `j` from bottom to top
            for (int i = n - 1; i >= 0; i--) {
                if (result[i][j] == '.') { // Found an empty cell; check if a stone can fall into it
                    int nextRowWithStone = -1;

                    // Look for a stone directly above the empty cell `result[i][j]`
                    for (int k = i - 1; k >= 0; k--) {
                        if (result[k][j] == '*') break; // Obstacle blocks any stones above
                        if (result[k][j] == '#') { // Stone found with no obstacles in between
                            nextRowWithStone = k;
                            break;
                        }
                    }

                    // If a stone was found above, let it fall into the empty cell `result[i][j]`
                    if (nextRowWithStone != -1) {
                        result[nextRowWithStone][j] = '.';
                        result[i][j] = '#';
                    }
                }
            }
        }
        return result;
    }

    // Helper function to reverse an array
    private void reverse(char[] row) {
        int left = 0;
        int right = row.length - 1;
        while (left < right) {
            char temp = row[left];
            row[left] = row[right];
            row[right] = temp;
            left++;
            right--;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1861_RotatingTheBox_Approach2.java`](./Solution1861_RotatingTheBox_Approach2.java)

```java
import java.util.*;

public class Solution1861_RotatingTheBox_Approach2 {

    public char[][] rotateTheBox(char[][] box) {
        int m = box.length;
        int n = box[0].length;
        char[][] result = new char[n][m];

        // Create the transpose of the input grid in `result`
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                result[i][j] = box[j][i];
            }
        }

        // Reverse each row in the transpose grid to complete the 90° rotation
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m / 2; j++) {
                char temp = result[i][j];
                result[i][j] = result[i][m - 1 - j];
                result[i][m - 1 - j] = temp;
            }
        }

        // Apply gravity to let stones fall to the lowest possible empty cell in each column
        for (int j = 0; j < m; j++) {
            int lowestRowWithEmptyCell = n - 1;
            // Process each cell in column `j` from bottom to top
            for (int i = n - 1; i >= 0; i--) {
                // Found a stone - let it fall to the lowest empty cell
                if (result[i][j] == '#') {
                    result[i][j] = '.';
                    result[lowestRowWithEmptyCell][j] = '#';
                    lowestRowWithEmptyCell--;
                }
                // Found an obstacle - reset `lowestRowWithEmptyCell` to the row directly above it
                if (result[i][j] == '*') {
                    lowestRowWithEmptyCell = i - 1;
                }
            }
        }
        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1861_RotatingTheBox_Approach3.java`](./Solution1861_RotatingTheBox_Approach3.java)

```java
import java.util.*;

public class Solution1861_RotatingTheBox_Approach3 {

    public char[][] rotateTheBox(char[][] box) {
        int m = box.length;
        int n = box[0].length;
        char[][] result = new char[n][m];

        // Initialize the result grid with '.'
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                result[i][j] = '.';
            }
        }

        // Apply gravity to let stones fall to the lowest possible empty cell in each column
        for (int i = 0; i < m; i++) {
            int lowestRowWithEmptyCell = n - 1;
            // Process each cell in row `i` in reversed order
            for (int j = n - 1; j >= 0; j--) {
                // Found a stone - let it fall to the lowest empty cell
                if (box[i][j] == '#') {
                    // Place it in the correct position in the rotated grid
                    result[lowestRowWithEmptyCell][m - i - 1] = '#';
                    lowestRowWithEmptyCell--;
                }
                // Found an obstacle - reset `lowestRowWithEmptyCell` to the row directly above it
                if (box[i][j] == '*') {
                    // Place the obstacle in the correct position in the rotated grid
                    result[j][m - i - 1] = '*';
                    lowestRowWithEmptyCell = j - 1;
                }
            }
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1861_RotatingTheBox_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1861_rotating_the_box/java/Solution1861_RotatingTheBox_Approach1Test.java)
- [`Solution1861_RotatingTheBox_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1861_rotating_the_box/java/Solution1861_RotatingTheBox_Approach2Test.java)
- [`Solution1861_RotatingTheBox_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1861_rotating_the_box/java/Solution1861_RotatingTheBox_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
