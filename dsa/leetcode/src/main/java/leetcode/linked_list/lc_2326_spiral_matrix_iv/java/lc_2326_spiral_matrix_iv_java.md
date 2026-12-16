<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #2326 — Spiral Matrix IV

### *Linked Lists · Array, Linked List, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2326** | 🟡 Medium | Array, Linked List, Matrix, Simulation | [`Solution2326_SpiralMatrixIv.java`](./Solution2326_SpiralMatrixIv.java) | [Open Problem](https://leetcode.com/problems/spiral-matrix-iv/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers `m` and `n`, which represent the dimensions of a matrix.

You are also given the `head` of a linked list of integers.

Generate an `m x n` matrix that contains the integers in the linked list presented in **spiral** order **(clockwise)** , starting from the **top-left** of the matrix. If there are remaining empty spaces, fill them with `-1`.

Return _the generated matrix_.

**Example 1:**

![](./images/lc_2326_spiral_matrix_iv_img1.jpg)
    
    
    **Input:** m = 3, n = 5, head = [3,0,2,6,8,1,7,9,4,2,5,5,0]
    **Output:** [[3,0,2,6,8],[5,0,-1,-1,1],[5,2,4,9,7]]
    **Explanation:** The diagram above shows how the values are printed in the matrix.
    Note that the remaining spaces in the matrix are filled with -1.
    

**Example 2:**

![](./images/lc_2326_spiral_matrix_iv_img2.jpg)
    
    
    **Input:** m = 1, n = 4, head = [0,1,2]
    **Output:** [[0,1,2,-1]]
    **Explanation:** The diagram above shows how the values are printed from left to right in the matrix.
    The last space in the matrix is set to -1.

**Constraints:**

  * `1 <= m, n <= 10^5`
  * `1 <= m * n <= 10^5`
  * The number of nodes in the list is in the range `[1, m * n]`.
  * `0 <= Node.val <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2326_SpiralMatrixIv.java`](./Solution2326_SpiralMatrixIv.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

**To watch the video please click on "Watch On Youtube" option  available the left bottom corner of the thumbnail.**

<!-- **If you want a video for this question please write in the comments** -->

Follow me on Instagram : https://www.instagram.com/divyansh.nishad/

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To solve the problem of filling an m x n matrix with values from a linked list in a spiral order, we need to simulate the process of filling the matrix in a spiral manner starting from the top-left corner and moving clockwise. The remaining cells that are not filled with values from the linked list should be filled with -1.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Matrix Initialization:**
   - Create a 2D matrix of size `m x n` and initialize all elements to -1, which will be used to fill any remaining spaces after placing values from the linked list.

2. **Spiral Filling Logic:**
   - Define boundaries for the spiral traversal: `topRow`, `bottomRow`, `leftColumn`, and `rightColumn`.
   - Use a `while` loop to traverse and fill the matrix in a spiral order as long as there are still values left in the linked list.
   - Within the loop:
     - **Fill Top Row:** Traverse from `leftColumn` to `rightColumn` in the current `topRow` and place the linked list values.
     - **Fill Right Column:** Traverse from `topRow` to `bottomRow` in the current `rightColumn` and place the linked list values.
     - **Fill Bottom Row:** Traverse from `rightColumn` to `leftColumn` in the current `bottomRow` and place the linked list values.
     - **Fill Left Column:** Traverse from `bottomRow` to `topRow` in the current `leftColumn` and place the linked list values.
   - Update the boundaries after each traversal: increment `topRow` and `leftColumn`, and decrement `bottomRow` and `rightColumn`.

3. **Edge Handling:**
   - Continue this process until either the matrix is completely filled or there are no more values left in the linked list.

**Complexity**

<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- Time complexity:
   - The time complexity is `(O(m x n))`. This is because every cell in the matrix is processed exactly once, either by filling it with a value from the linked list or leaving it as -1 if the linked list runs out of values.

- Space complexity:
   - The space complexity is also `(O(m x n))`. This includes the space required for the output matrix, which is of size `m x n`.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step By STep Explanation**

**Example**

Let\'s say we have a linked list with the following values: `[1, 2, 3, 4, 5, 6, 7, 8, 9]`, and we want to fill a `3 x 3` matrix in a spiral order.

**Initial Setup**

- **Matrix Size:** 3 rows x 3 columns
- **Linked List Values:** `[1, 2, 3, 4, 5, 6, 7, 8, 9]`

**Step-by-Step Spiral Filling**

1. **Initialize the Matrix:**

   - **Boundaries:** `topRow = 0`, `bottomRow = 2`, `leftColumn = 0`, `rightColumn = 2`

2. **Fill Top Row:**

   - Traverse from `leftColumn` to `rightColumn` in the `topRow`.

   - **Update Boundaries:** `topRow = 1`

3. **Fill Right Column:**

   - Traverse from `topRow` to `bottomRow` in the `rightColumn`.

   - **Update Boundaries:** `rightColumn = 1`

4. **Fill Bottom Row:**

   - Traverse from `rightColumn` to `leftColumn` in the `bottomRow`.

   - **Update Boundaries:** `bottomRow = 1`

5. **Fill Left Column:**

   - Traverse from `bottomRow` to `topRow` in the `leftColumn`.

   - **Update Boundaries:** `leftColumn = 1`

6. **Next Iteration:**

   - **Top Row:** Only one position (`matrix[1][1]`) left to fill.

   - **Boundaries:** `topRow = 2`, `bottomRow = 1`, `leftColumn = 2`, `rightColumn = 1`

**Final Matrix**

After the above steps, the matrix filled in spiral order looks like this:

**Explanation**

1. **Initialize the Matrix:** Start by creating a matrix filled with a default value (e.g., `-1`).

2. **Define Boundaries:** Keep track of the boundaries for the spiral filling:
   - `topRow`: the current top boundary
   - `bottomRow`: the current bottom boundary
   - `leftColumn`: the current left boundary
   - `rightColumn`: the current right boundary

3. **Fill the Matrix in Spiral Order:**
   - **Top Row:** Fill from left to right along the top boundary.
   - **Right Column:** Fill from top to bottom along the right boundary.
   - **Bottom Row:** Fill from right to left along the bottom boundary.
   - **Left Column:** Fill from bottom to top along the left boundary.

4. **Update Boundaries:** After filling each part of the matrix, adjust the boundaries to move inward.

5. **Repeat:** Continue filling in the spiral order until all values from the linked list are used or the matrix is completely filled.

This approach ensures that all values are placed in the matrix in a spiral order, and any remaining cells are filled with the default value (`-1`).

_Explanation source: [original post](https://leetcode.com/problems/spiral-matrix-iv/solutions/5758107/)_

```java
import java.util.*;

public class Solution2326_SpiralMatrixIv {

    public int[][] spiralMatrix(int m, int n, ListNode head) {
        // Store the east, south, west, north movements in a matrix.
        int i = 0, j = 0, cur_d = 0, movement[][] = {
            { 0, 1 },
            { 1, 0 },
            { 0, -1 },
            { -1, 0 },
        };
        int[][] res = new int[m][n];
        for (int[] row : res) {
            Arrays.fill(row, -1);
        }

        while (head != null) {
            res[i][j] = head.val;
            int newi = i + movement[cur_d][0], newj = j + movement[cur_d][1];

            // If we bump into an edge or an already filled cell, change the
            // direction.
            if (
                Math.min(newi, newj) < 0 ||
                newi >= m ||
                newj >= n ||
                res[newi][newj] != -1
            ) cur_d = (cur_d + 1) % 4;
            i += movement[cur_d][0];
            j += movement[cur_d][1];

            head = head.next;
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2326_SpiralMatrixIvTest.java`](../../../../../../test/java/leetcode/linked_list/lc_2326_spiral_matrix_iv/java/Solution2326_SpiralMatrixIvTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
