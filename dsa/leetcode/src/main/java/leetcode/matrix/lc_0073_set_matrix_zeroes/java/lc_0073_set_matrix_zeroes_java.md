<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #73 — Set Matrix Zeroes

### *Matrices & Grids · Array, Hash Table, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#73** | 🟡 Medium | Array, Hash Table, Matrix | [`Solution0073_SetMatrixZeroes_Approach1.java`](./Solution0073_SetMatrixZeroes_Approach1.java) · [`Solution0073_SetMatrixZeroes_Approach2.java`](./Solution0073_SetMatrixZeroes_Approach2.java) · [`Solution0073_SetMatrixZeroes_Approach3.java`](./Solution0073_SetMatrixZeroes_Approach3.java) | [Open Problem](https://leetcode.com/problems/set-matrix-zeroes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `m x n` integer matrix `matrix`, if an element is `0`, set its entire row and column to `0`'s.

You must do it [in place](https://en.wikipedia.org/wiki/In-place_algorithm).

**Example 1:**

![](./images/lc_0073_set_matrix_zeroes_img1.jpg)
    
    
    **Input:** matrix = [[1,1,1],[1,0,1],[1,1,1]]
    **Output:** [[1,0,1],[0,0,0],[1,0,1]]
    

**Example 2:**

![](./images/lc_0073_set_matrix_zeroes_img2.jpg)
    
    
    **Input:** matrix = [[0,1,2,0],[3,4,5,2],[1,3,1,5]]
    **Output:** [[0,0,0,0],[0,4,5,0],[0,3,1,0]]
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[0].length`
  * `1 <= m, n <= 200`
  * `-2^31 <= matrix[i][j] <= 2^31 - 1`



**Follow up:**

  * A straightforward solution using `O(mn)` space is probably a bad idea.
  * A simple improvement uses `O(m + n)` space, but still not the best solution.
  * Could you devise a constant space solution?

---

## ☕ Java Solutions

### 💡 Approach 1: Constant Space|✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution0073_SetMatrixZeroes_Approach1.java`](./Solution0073_SetMatrixZeroes_Approach1.java)

#### 📝 Explanation

**🚀 Using Constant Space**

- This solution is inspired from the clean approach by [@Mzchen](https://leetcode.com/u/mzchen/)
- Here we first maintain a bool `zeroinFirstCol` to check whether there is a **zero present in** the **first column**.
**1️⃣ Step 1 → Find Zeroes**

- We need `zeroinFirstCol` because the first column is used as a marker for other rows. Without a separate check, we wouldn’t know if the original first column had a zero or not.
- Our basic idea here is that whenever we meet a `0` in the matrix, we turn the first element of the row & column to `0`.
- Similarly, the **first row** acts as a marker for the columns and we don’t need a separate check for it because we traverse from **bottom to top** later.
---
**2️⃣ Step 2 → Updating the Matrix**

- We only mark the **first row and column** during traversal, but we **don’t zero them out yet**, they’re handled in the final step.

- Then while traversing again we can just check if the first element of the row or column is a `0`, then we set the cell to `0` (as we need to turn entire rows & columns to 0).
- This is how this looks like for let's say this matrix with only one `0`.

- Now, since a zero exists in **row 0** and **col 0**, we mark their first elements (top row and first column) as 0.

- Now while transforming the rows and columns, simply checking for the values of cells at `[row][0]` and `[0][col]` being 0 is much simpler to implement.
We **traverse from the end** to avoid overwriting markers in the first row/column before they’re used to update other cells.
---
**🚶‍♂️ Example Walkthrough**

- For `matrix = [[0,2,1,0], [3,4,5,2], [1,3,1,5]]`
- Here is how our matrix looks like initially:

- Now using our **Step 2**, we traverse through the elements and check does it have `[row][0]` or `[0][col]` set to 0 in the matrix?
- At `i = 2` & `j = 2`,
- Remember that we only need one of the conditions to be true inorder to make the transformation.

- At `i = 2` & `j = 1`,
- No updations will take place as neither of the conditions are true.

- At `i = 2` & `j = 3`,

- Since the first row and column markers are now set, we can use them (and `zeroinFirstCol`) to correctly update affected cells such as `(2, 3)`.
- Now At `i = 0` & `j = 3`,

- And so on... We do this throughout the matrix and the final result matrix that we obtain is :

---
**💻 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/set-matrix-zeroes/solutions/6764948/)_

```java
import java.util.*;

public class Solution0073_SetMatrixZeroes_Approach1 {
    public void setZeroes(int[][] matrix) {
        boolean zeroinFirstCol = false;
        for (int row = 0; row < matrix.length; row++) {
            if (matrix[row][0] == 0) zeroinFirstCol = true;
            for (int col = 1; col < matrix[0].length; col++) {
                if (matrix[row][col] == 0) {
                    matrix[row][0] = 0;
                    matrix[0][col] = 0;
                }
            }
        }

        for (int row = matrix.length - 1; row >= 0; row--) {
            for (int col = matrix[0].length - 1; col >= 1; col--) {
                if (matrix[row][0] == 0 || matrix[0][col] == 0) {
                    matrix[row][col] = 0;
                }
            }
            if (zeroinFirstCol) {
                matrix[row][0] = 0;
            }
        }
    }
}
```

### 💡 Approach 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0073_SetMatrixZeroes_Approach2.java`](./Solution0073_SetMatrixZeroes_Approach2.java)

#### 📝 Explanation

**Key Idea**

1. **Marking Rows and Columns**:
   - Use the first row and the first column of the matrix as markers:
     - If `matrix[i][j] == 0`, mark `matrix[i][0]` and `matrix[0][j]` as 0.
   - This avoids the need for extra space while still keeping track of which rows and columns should be zeroed out.

2. **Handle Zeroes in Place**:
   - First, traverse the matrix (excluding the first row and column) and use the markers to set appropriate elements to zero.
   - Then, handle the first row and first column separately.

3. **Edge Case**:
   - To prevent overwriting the markers prematurely, keep track of whether the first row and first column themselves need to be zeroed out.

---

**Steps**

1. Traverse the matrix to identify zero elements.
   - Mark the corresponding row and column in the first row and column.

2. Traverse the matrix again (excluding the first row and column) to zero out cells based on the markers.

3. Zero out the first row and first column if necessary.

---

**Code Implementation**

**C++**

---

**Java**

---

**Python**

---

**Complexity**

- **Time Complexity**:  O(m × n)
  - Traverse the matrix twice: once to mark rows/columns and once to zero out cells.
- **Space Complexity**:  O(1)
  - No additional space is used apart from the input matrix itself.

---

_Explanation source: [original post](https://leetcode.com/problems/set-matrix-zeroes/solutions/6096537/)_

```java
import java.util.*;

public class Solution0073_SetMatrixZeroes_Approach2 {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        boolean firstRowZero = false, firstColZero = false;

        // Check if the first row and first column need to be zero
        for (int i = 0; i < m; i++) {
            if (matrix[i][0] == 0) firstColZero = true;
        }
        for (int j = 0; j < n; j++) {
            if (matrix[0][j] == 0) firstRowZero = true;
        }

        // Mark zeros in the first row and column
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        // Set matrix cells to zero based on markers
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        // Zero out the first row if needed
        if (firstRowZero) {
            for (int j = 0; j < n; j++) {
                matrix[0][j] = 0;
            }
        }

        // Zero out the first column if needed
        if (firstColZero) {
            for (int i = 0; i < m; i++) {
                matrix[i][0] = 0;
            }
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0073_SetMatrixZeroes_Approach3.java`](./Solution0073_SetMatrixZeroes_Approach3.java)

```java
import java.util.*;

public class Solution0073_SetMatrixZeroes_Approach3 {

    public void setZeroes(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        boolean firstRow = false;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == 0) {
                    matrix[0][j] = 0;
                    if (i == 0) {
                        firstRow = true;
                    } else {
                        matrix[i][0] = 0;
                    }
                }
            }
        }

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols; j++) {
                if (matrix[0][j] == 0 || matrix[i][0] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        if (matrix[0][0] == 0) {
            for (int i = 0; i < rows; i++) {
                matrix[i][0] = 0;
            }
        }

        if (firstRow) {
            for (int j = 0; j < cols; j++) {
                matrix[0][j] = 0;
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0073_SetMatrixZeroes_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0073_set_matrix_zeroes/java/Solution0073_SetMatrixZeroes_Approach1Test.java)
- [`Solution0073_SetMatrixZeroes_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0073_set_matrix_zeroes/java/Solution0073_SetMatrixZeroes_Approach2Test.java)
- [`Solution0073_SetMatrixZeroes_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0073_set_matrix_zeroes/java/Solution0073_SetMatrixZeroes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
