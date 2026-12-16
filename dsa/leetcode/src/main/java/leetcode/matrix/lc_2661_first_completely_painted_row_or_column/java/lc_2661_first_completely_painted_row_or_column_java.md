<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2661 — First Completely Painted Row or Column

### *Matrices & Grids · Array, Hash Table, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2661** | 🟡 Medium | Array, Hash Table, Matrix | [`Solution2661_FirstCompletelyPaintedRowOrColumn_Approach1.java`](./Solution2661_FirstCompletelyPaintedRowOrColumn_Approach1.java) · [`Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2.java`](./Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2.java) · [`Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3.java`](./Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3.java) | [Open Problem](https://leetcode.com/problems/first-completely-painted-row-or-column/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `arr`, and an `m x n` integer **matrix** `mat`. `arr` and `mat` both contain **all** the integers in the range `[1, m * n]`.

Go through each index `i` in `arr` starting from index `0` and paint the cell in `mat` containing the integer `arr[i]`.

Return _the smallest index_ `i` _at which either a row or a column will be completely painted in_ `mat`.

**Example 1:**

![](image explanation for example 1)![image explanation for example 1](./images/lc_2661_first_completely_painted_row_or_column_img1.jpg)
    
    
    **Input:** arr = [1,3,4,2], mat = [[1,4],[2,3]]
    **Output:** 2
    **Explanation:** The moves are shown in order, and both the first row and second column of the matrix become fully painted at arr[2].
    

**Example 2:**

![image explanation for example 2](./images/lc_2661_first_completely_painted_row_or_column_img2.jpg)
    
    
    **Input:** arr = [2,8,7,4,1,3,5,6,9], mat = [[3,2,5],[1,4,6],[8,7,9]]
    **Output:** 3
    **Explanation:** The second column becomes fully painted at arr[3].
    

**Constraints:**

  * `m == mat.length`
  * `n = mat[i].length`
  * `arr.length == m * n`
  * `1 <= m, n <= 10^5`
  * `1 <= m * n <= 10^5`
  * `1 <= arr[i], mat[r][c] <= m * n`
  * All the integers of `arr` are **unique**.
  * All the integers of `mat` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2661_FirstCompletelyPaintedRowOrColumn_Approach1.java`](./Solution2661_FirstCompletelyPaintedRowOrColumn_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**🧠 Intuition**

The task requires finding the smallest index in `arr` where a row or column in the matrix `mat` becomes completely painted. The key idea is:
- Use a hash map to quickly locate the `(row, column)` of any number in `mat`.
- Maintain counts of uncolored cells for rows and columns.
- Stop processing as soon as any row or column's uncolored count becomes zero.

This ensures an efficient solution by minimizing redundant calculations.

---

**🚀 Approach**

**1️⃣ **Mapping Cell Values to Indices**

- Traverse the matrix `mat` and store the position of each number as `(row, column)` in a hash map.
  - **Reason**: This allows O(1) lookup for any number in `arr`.

**2️⃣ **Tracking Uncolored Cells**

- Initialize two arrays:
  - `rowCount`: An array of size `m` (number of rows), where each entry starts with `n` (number of columns).
  - `colCount`: An array of size `n` (number of columns), where each entry starts with `m` (number of rows).
- These arrays track the remaining uncolored cells for each row and column.

**3️⃣ **Processing the Painting Sequence**

- Iterate through `arr`:
  - For each number:
    - Use the hash map to get its position `(row, column)` in the matrix.
    - Decrement the uncolored counts in `rowCount` and `colCount`.
    - Check if either count becomes zero:
      - If yes, return the current index as the result.

**4️⃣ **Returning the Result**

- The logic ensures that a row or column will eventually be fully painted. If no row or column is found (unlikely with valid input), return `-1`.

---

**⏱ Complexity**

**Time Complexity**

- **Building the Hash Map**: $$O(m \times n)$$, where `m` is the number of rows and `n` is the number of columns in `mat`.
- **Processing `arr`**: $$O(k)$$, where `k` is the size of `arr`.
- **Overall**: $$O(m \times n + k)$$.

**Space Complexity**

- **Hash Map**: $$O(m \times n)$$ to store positions of all numbers in `mat`.
- **Row and Column Arrays**: $$O(m + n)$$.
- **Overall**: $$O(m \times n)$$.

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/first-completely-painted-row-or-column/solutions/6304385/)_

```java
import java.util.*;

public class Solution2661_FirstCompletelyPaintedRowOrColumn_Approach1 {

    public int firstCompleteIndex(int[] arr, int[][] mat) {
        int numRows = mat.length, numCols = mat[0].length;
        Map<Integer, Pair<Integer, Integer>> numToPos = new HashMap<>();
        // Populate the numToPos map by iterating over the matrix
        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < numCols; col++) {
                int value = mat[row][col];
                numToPos.put(value, new Pair(row, col));
            }
        }

        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            Pair<Integer, Integer> pos = numToPos.get(num);
            int row = pos.getKey();
            int col = pos.getValue();
            mat[row][col] = -mat[row][col]; // mark as seen

            // Check if the row or column is completely painted
            if (checkRow(row, mat) || checkColumn(col, mat)) {
                return i;
            }
        }

        return -1; // This line will never be reached as per the problem statement
    }

    private boolean checkRow(int row, int[][] mat) {
        // Return true if row is completely seen
        for (int col = 0; col < mat[0].length; col++) {
            if (mat[row][col] > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean checkColumn(int col, int[][] mat) {
        // Return true if col is completely seen
        for (int row = 0; row < mat.length; row++) {
            if (mat[row][col] > 0) {
                return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2.java`](./Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2.java)

```java
import java.util.*;

public class Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2 {

    public int firstCompleteIndex(int[] arr, int[][] mat) {
        int numRows = mat.length;
        int numCols = mat[0].length;
        int[] rowCount = new int[numRows];
        int[] colCount = new int[numCols];
        Map<Integer, int[]> numToPos = new HashMap<>();

        // Create a map to store the position of each number in the matrix
        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < numCols; col++) {
                int value = mat[row][col];
                numToPos.put(value, new int[] { row, col });
            }
        }

        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            int[] pos = numToPos.get(num);
            int row = pos[0];
            int col = pos[1];

            // Increment the count for the corresponding row and column
            rowCount[row]++;
            colCount[col]++;

            // Check if the row or column is completely painted
            if (rowCount[row] == numCols || colCount[col] == numRows) {
                return i;
            }
        }

        return -1; // This line will never be reached as per the problem statement
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3.java`](./Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3.java)

```java
import java.util.*;

public class Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3 {

    public int firstCompleteIndex(int[] arr, int[][] mat) {
        // Map to store the index of each number in the arr
        Map<Integer, Integer> numToIndex = new HashMap<Integer, Integer>();
        for (int i = 0; i < arr.length; i++) {
            numToIndex.put(arr[i], i);
        }

        int result = Integer.MAX_VALUE;
        int numRows = mat.length;
        int numCols = mat[0].length;

        // Check for the earliest row to be completely painted
        for (int row = 0; row < numRows; row++) {
            // Tracks the greatest index in this row
            int lastElementIndex = Integer.MIN_VALUE;
            for (int col = 0; col < numCols; col++) {
                int indexVal = numToIndex.get(mat[row][col]);
                lastElementIndex = Math.max(lastElementIndex, indexVal);
            }
            // Update result with the minimum index where this row is fully painted
            result = Math.min(result, lastElementIndex);
        }

        // Check for the earliest column to be completely painted
        for (int col = 0; col < numCols; col++) {
            int lastElementIndex = Integer.MIN_VALUE;
            for (int row = 0; row < numRows; row++) {
                int indexVal = numToIndex.get(mat[row][col]);
                lastElementIndex = Math.max(lastElementIndex, indexVal);
            }
            // Update result with the minimum index where this column is fully painted
            result = Math.min(result, lastElementIndex);
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2661_FirstCompletelyPaintedRowOrColumn_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2661_first_completely_painted_row_or_column/java/Solution2661_FirstCompletelyPaintedRowOrColumn_Approach1Test.java)
- [`Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2661_first_completely_painted_row_or_column/java/Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2Test.java)
- [`Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_2661_first_completely_painted_row_or_column/java/Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
