[← Back to Matrices & Grids](../../README.md)

# 🧩 #2661 — First Completely Painted Row or Column (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `arr`, and an `m x n` integer **matrix** `mat`. `arr` and `mat` both contain **all** the integers in the range `[1, m * n]`.

Go through each index `i` in `arr` starting from index `0` and paint the cell in `mat` containing the integer `arr[i]`.

Return _the smallest index_ `i` _at which either a row or a column will be completely painted in_ `mat`.

**Example 1:**

![](image explanation for example 1)![image explanation for example 1](../java/images/lc_2661_first_completely_painted_row_or_column_img1.jpg)
    
    
    **Input:** arr = [1,3,4,2], mat = [[1,4],[2,3]]
    **Output:** 2
    **Explanation:** The moves are shown in order, and both the first row and second column of the matrix become fully painted at arr[2].
    

**Example 2:**

![image explanation for example 2](../java/images/lc_2661_first_completely_painted_row_or_column_img2.jpg)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution2661_FirstCompletelyPaintedRowOrColumn_Approach1_test.py`](../../../../../../test/python/matrix/lc_2661_first_completely_painted_row_or_column/Solution2661_FirstCompletelyPaintedRowOrColumn_Approach1_test.py) · [`Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2_test.py`](../../../../../../test/python/matrix/lc_2661_first_completely_painted_row_or_column/Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2_test.py) · [`Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3_test.py`](../../../../../../test/python/matrix/lc_2661_first_completely_painted_row_or_column/Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2661_FirstCompletelyPaintedRowOrColumn_Approach1.py`](./Solution2661_FirstCompletelyPaintedRowOrColumn_Approach1.py)

```python
class Solution2661_FirstCompletelyPaintedRowOrColumn_Approach1:
    def firstCompleteIndex(self, arr, mat):
        num_rows, num_cols = len(mat), len(mat[0])
        num_to_pos = {}
        # Populate the num_to_pos map by iterating over the matrix
        for row in range(num_rows):
            for col in range(num_cols):
                value = mat[row][col]
                num_to_pos[value] = (row, col)

        for i in range(len(arr)):
            num = arr[i]
            row, col = num_to_pos[num]
            mat[row][col] = -mat[row][col]  # mark as seen

            # Check if the row or column is completely painted
            if self._check_row(row, mat) or self._check_column(col, mat):
                return i

        # This line will never be reached as per the problem statement
        return -1

    def _check_row(self, row, mat):
        # Return true if row is completely seen
        for col in range(len(mat[0])):
            if mat[row][col] > 0:
                return False
        return True

    def _check_column(self, col, mat):
        # Return true if col is completely seen
        for row in range(len(mat)):
            if mat[row][col] > 0:
                return False
        return True
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2.py`](./Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2.py)

```python
class Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2:
    def firstCompleteIndex(self, arr: List[int], mat: List[List[int]]) -> int:
        num_rows, num_cols = len(mat), len(mat[0])
        row_count, col_count = [0] * num_rows, [0] * num_cols
        num_to_pos = {}

        # Create a map to store the position of each number in the matrix
        for row in range(num_rows):
            for col in range(num_cols):
                num_to_pos[mat[row][col]] = [row, col]

        for i in range(len(arr)):
            num = arr[i]
            row, col = num_to_pos[num]

            # Increment the count for the corresponding row and column
            row_count[row] += 1
            col_count[col] += 1

            # Check if the row or column is completely painted
            if row_count[row] == num_cols or col_count[col] == num_rows:
                return i

        # This line will never be reached as per the problem statement
        return -1
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3.py`](./Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3.py)

```python
class Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3:
    def firstCompleteIndex(self, arr, mat):
        # Map to store the index of each number in the arr
        num_to_index = {}
        for i in range(len(arr)):
            num_to_index[arr[i]] = i

        result = float("inf")
        num_rows, num_cols = len(mat), len(mat[0])

        # Check for the earliest row to be completely painted
        for row in range(num_rows):
            # Tracks the greatest index in this row
            last_element_index = float("-inf")
            for col in range(num_cols):
                index_val = num_to_index[mat[row][col]]
                last_element_index = max(last_element_index, index_val)

            # Update result with the minimum index where this row is fully painted
            result = min(result, last_element_index)

        # Check for the earliest column to be completely painted
        for col in range(num_cols):
            last_element_index = float("-inf")
            for row in range(num_rows):
                index_val = num_to_index[mat[row][col]]
                last_element_index = max(last_element_index, index_val)

            # Update result with the minimum index where this column is fully painted
            result = min(result, last_element_index)

        return result
```
