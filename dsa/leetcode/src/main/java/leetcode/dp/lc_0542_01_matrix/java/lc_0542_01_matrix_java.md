<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #542 — 01 Matrix

### *Dynamic Programming · Array, Dynamic Programming, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#542** | 🟡 Medium | Array, Dynamic Programming, Breadth-First Search, Matrix | [`Solution0542_Problem01Matrix.java`](./Solution0542_Problem01Matrix.java) | [Open Problem](https://leetcode.com/problems/01-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `m x n` binary matrix `mat`, return _the distance of the nearest_`0` _for each cell_.

The distance between two cells sharing a common edge is `1`.

**Example 1:**

![](./images/lc_0542_01_matrix_img1.jpg)
    
    
    **Input:** mat = [[0,0,0],[0,1,0],[0,0,0]]
    **Output:** [[0,0,0],[0,1,0],[0,0,0]]
    

**Example 2:**

![](./images/lc_0542_01_matrix_img2.jpg)
    
    
    **Input:** mat = [[0,0,0],[0,1,0],[1,1,1]]
    **Output:** [[0,0,0],[0,1,0],[1,2,1]]
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 10^4`
  * `1 <= m * n <= 10^4`
  * `mat[i][j]` is either `0` or `1`.
  * There is at least one `0` in `mat`.



**Note:** This question is the same as 1765: [https://leetcode.com/problems/map-of-highest-peak/](https://leetcode.com/problems/map-of-highest-peak/description/)

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Using Queue solution — [`Solution0542_Problem01Matrix.java`](./Solution0542_Problem01Matrix.java)

#### 📝 Explanation

**Intuition**

Change non-zero cells to infinity and enqueue zero cells at first and we will update only non-zero cells.

**Solution Video**

 In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!

Thank you for your support!

---

**Approach**

This is based on Python. Other might be differnt a bit.

1. **Initialize Variables**:
   - Get the number of rows and columns in the matrix `mat`.
   - Create a list `directions` containing tuples representing the four possible directions to move (up, down, left, right).
   - Create an empty queue using the `deque()` function.

2. **Initialization Loop**:
   - Iterate through each cell in the matrix using nested loops.
   - If the current cell's value is 0:
     - Append the cell coordinates `(i, j)` to the queue to mark it as a starting point for BFS.
   - Otherwise, if the cell's value is not 0:
     - Assign the value `float('inf')` (positive infinity) to the current cell. This initializes all non-zero cells with an initial distance of infinity.

3. **Breadth-First Search (BFS)**:
   - Enter a while loop that continues until the queue is empty:
     - Pop the front element from the queue. This element contains the row and column coordinates of the cell under consideration.
     - Iterate through each direction `(dr, dc)` in the `directions` list:
       - Calculate the new row and column coordinates `new_row` and `new_col` by adding `dr` and `dc` to the current row and column.
       - Check if the new coordinates are within the bounds of the matrix:
         - If the coordinates are valid (`0 <= new_row < rows` and `0 <= new_col < cols`):
           - Check if the value of the `mat` matrix at `new_row` and `new_col` is greater than the value at the current cell `(row, col)` plus 1. This checks if updating the distance from the current cell is beneficial.
             - If the condition is met, update the value of the `mat` matrix at `new_row` and `new_col` to the value of the current cell `(row, col)` plus 1.
             - Append the new cell coordinates `(new_row, new_col)` to the queue. This will make sure the neighbors of this cell are visited in the next BFS iteration.

4. **Return Result**:
   - After the BFS process completes, return the updated matrix `mat`.

In summary, the code uses Breadth-First Search (BFS) to traverse through the matrix while maintaining a queue of cells to visit. It updates the distance of each cell from the nearest 0 cell in the matrix. This process ensures that the minimum distance of each cell to the nearest 0 is calculated efficiently.

---

---

**Complexity**

- Time complexity: O(rows * cols)
    - Initialization Loop: The nested loops iterate through each cell in the matrix once, so they contribute O(rows * cols) time complexity.
    - BFS Loop: The while loop iterates through cells in the matrix at most once. For each cell, it explores its neighboring cells. In the worst case, each cell is explored along with its neighbors, contributing O(rows * cols) iterations.

- Space complexity: O(rows * cols)
    - The space occupied by the queue is directly proportional to the maximum number of cells that can be in the queue at a given time. In the worst case, all cells in the matrix are visited, and each cell is enqueued once. So, the space complexity due to the queue is O(rows * cols).

_Explanation source: [original post](https://leetcode.com/problems/01-matrix/solutions/6750388/)_

```java
import java.util.*;

public class Solution0542_Problem01Matrix {
    public int[][] updateMatrix(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        Queue<int[]> queue = new ArrayDeque<>();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (mat[i][j] == 0) {
                    queue.add(new int[]{i, j});
                } else {
                    mat[i][j] = Integer.MAX_VALUE;
                }
            }
        }

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int row = cell[0];
            int col = cell[1];

            for (int[] direction : directions) {
                int newRow = row + direction[0];
                int newCol = col + direction[1];

                if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols && mat[newRow][newCol] > mat[row][col] + 1) {
                    mat[newRow][newCol] = mat[row][col] + 1;
                    queue.add(new int[]{newRow, newCol});
                }
            }
        }

        return mat;        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0542_Problem01MatrixTest.java`](../../../../../../test/java/leetcode/dp/lc_0542_01_matrix/java/Solution0542_Problem01MatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
