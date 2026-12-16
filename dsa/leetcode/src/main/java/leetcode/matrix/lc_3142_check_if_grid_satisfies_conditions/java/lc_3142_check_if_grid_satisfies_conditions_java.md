<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3142 — Check if Grid Satisfies Conditions

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3142** | 🟢 Easy | Array, Matrix | [`Solution3142_CheckIfGridSatisfiesConditions_Approach1.java`](./Solution3142_CheckIfGridSatisfiesConditions_Approach1.java) · [`Solution3142_CheckIfGridSatisfiesConditions_Approach2.java`](./Solution3142_CheckIfGridSatisfiesConditions_Approach2.java) | [Open Problem](https://leetcode.com/problems/check-if-grid-satisfies-conditions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D matrix `grid` of size `m x n`. You need to check if each cell `grid[i][j]` is:

  * Equal to the cell below it, i.e. `grid[i][j] == grid[i + 1][j]` (if it exists).
  * Different from the cell to its right, i.e. `grid[i][j] != grid[i][j + 1]` (if it exists).



Return `true` if **all** the cells satisfy these conditions, otherwise, return `false`.

**Example 1:**

**Input:** grid = [[1,0,2],[1,0,2]]

**Output:** true

**Explanation:**

**![](./images/lc_3142_check_if_grid_satisfies_conditions_img1.png)**

All the cells in the grid satisfy the conditions.

**Example 2:**

**Input:** grid = [[1,1,1],[0,0,0]]

**Output:** false

**Explanation:**

**![](./images/lc_3142_check_if_grid_satisfies_conditions_img2.png)**

All cells in the first row are equal.

**Example 3:**

**Input:** grid = [[1],[2],[3]]

**Output:** false

**Explanation:**

![](./images/lc_3142_check_if_grid_satisfies_conditions_img3.png)

Cells in the first column have different values.

**Constraints:**

  * `1 <= n, m <= 10`
  * `0 <= grid[i][j] <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations — [`Solution3142_CheckIfGridSatisfiesConditions_Approach1.java`](./Solution3142_CheckIfGridSatisfiesConditions_Approach1.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

**Approach**

**The Core Idea (Simple Explanation):**

Imagine you have a grid (like a checkerboard) filled with numbers. This problem is all about making sure those numbers follow two simple rules:

1.  **Vertical Rule:** If a cell has a cell directly below it, their numbers must be the same. Think of it like matching pairs!
2.  **Horizontal Rule:** If a cell has a cell to its right, their numbers must be *different*.  No same-number buddies next door!

Our job is to check if *all* the cells in the grid are playing by these rules. If even one tiny cell breaks the rules, the whole grid fails.

**The Java Code:**

**Let's Walk Through an Example with a Grid**

Let's say our `grid` is:

| i | j | `grid[i][j]` | Checks (Explanation)                                                                                                        | Result     |
|---|---|---------------|------------------------------------------------------------------------------------------------------------------------------|------------|
| 0 | 0 | 1             | *Vertical:*  `grid[0][0]` (1) == `grid[1][0]` (1).  *Horizontal:* `grid[0][0]` (1) != `grid[0][1]` (1). Both rules satisfied! | Continue   |
| 0 | 1 | 1             | *Vertical:* `grid[0][1]` (1) != `grid[1][1]` (0). Returns *false* as this has broken condition 1!                                         | **Return False** |

Since condition 1 is broken we know the problem is wrong

**Time and Space Complexity:**

*   **Time Complexity: O(rows * cols)**  - The code loops through every cell in the grid once.
*   **Space Complexity: O(1)**  - The code uses a constant amount of extra space (just a few variables to store dimensions and loop counters), regardless of the grid's size.

**Architecture/Sequence of Solving the Problem:**

1.  **Get Dimensions:** Determine how many rows and columns the grid has.
2.  **Iterate Through Cells:** Use nested loops to go through each cell (`grid[i][j]`) in the grid.
3.  **Check Vertical Rule:** For each cell, check if there's a cell below it. If there is, see if their values are equal. If not, return `false`.
4.  **Check Horizontal Rule:** For each cell, check if there's a cell to its right. If there is, see if their values are different. If not, return `false`.
5.  **If No Violations:** If all cells pass both checks without triggering a `return false`, it means the grid satisfies the conditions. Return `true`.

_Explanation source: [original post](https://leetcode.com/problems/check-if-grid-satisfies-conditions/solutions/6803493/)_

```java
import java.util.*;

public class Solution3142_CheckIfGridSatisfiesConditions_Approach1 {
    public boolean satisfiesConditions(int[][] grid) {
        // 1. Get the dimensions of the grid.  We need to know how big it is. 📏
        int rows = grid.length;         // Get the number of rows.
        int cols = grid[0].length;      // Get the number of columns (assuming all rows have the same length).

        // 2. Loop through EVERY cell in the grid. We have to check them all! 🧐
        for (int i = 0; i < rows; i++) {         // Loop through each row (i is the row number).
            for (int j = 0; j < cols; j++) {    // Loop through each column in the current row (j is the column number).

                // 3. Check the Vertical Rule (if there's a cell below). 👇
                if (i + 1 < rows && grid[i][j] != grid[i + 1][j]) {
                    // If there's a cell below (i+1 is a valid row) AND the values are NOT equal...
                    return false;  // ...then the grid breaks the rules!  Return false immediately. 💔
                }

                // 4. Check the Horizontal Rule (if there's a cell to the right). ➡️
                if (j + 1 < cols && grid[i][j] == grid[i][j + 1]) {
                    // If there's a cell to the right (j+1 is a valid column) AND the values ARE equal...
                    return false;  // ...then the grid breaks the rules! Return false immediately. 💔
                }
            }
        }

        // 5. If we made it through all the cells without finding a problem... 🎉
        return true; // ...then the grid follows the rules! Return true. ✅
    }
}
```

### 💡 Approach 2: 1ms in java very easiest code 😊. — [`Solution3142_CheckIfGridSatisfiesConditions_Approach2.java`](./Solution3142_CheckIfGridSatisfiesConditions_Approach2.java)

```java
import java.util.*;

public class Solution3142_CheckIfGridSatisfiesConditions_Approach2 {
    public boolean satisfiesConditions(int[][] grid) {
    int m = grid.length;
    int n = grid[0].length;

    // Check vertical condition
    for (int i = 0; i < m - 1; i++) {
        for (int j = 0; j < n; j++) {
            if (grid[i][j] != grid[i + 1][j]) {
                return false;
            }
        }
    }
    // Check horizontal condition
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n - 1; j++) {
            if (grid[i][j] == grid[i][j + 1]) {
                return false;
            }
        }
    }

    return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3142_CheckIfGridSatisfiesConditions_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3142_check_if_grid_satisfies_conditions/java/Solution3142_CheckIfGridSatisfiesConditions_Approach1Test.java)
- [`Solution3142_CheckIfGridSatisfiesConditions_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3142_check_if_grid_satisfies_conditions/java/Solution3142_CheckIfGridSatisfiesConditions_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
