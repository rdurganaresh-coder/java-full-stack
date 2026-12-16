[← Back to Matrices & Grids](../../README.md)

# 🧩 #1072 — Flip Columns For Maximum Number of Equal Rows (Python)

## 📖 Problem Statement

You are given an `m x n` binary matrix `matrix`.

You can choose any number of columns in the matrix and flip every cell in that column (i.e., Change the value of the cell from `0` to `1` or vice versa).

Return _the maximum number of rows that have all values equal after some number of flips_.

**Example 1:**
    
    
    **Input:** matrix = [[0,1],[1,1]]
    **Output:** 1
    **Explanation:** After flipping no values, 1 row has all values equal.
    

**Example 2:**
    
    
    **Input:** matrix = [[0,1],[1,0]]
    **Output:** 2
    **Explanation:** After flipping values in the first column, both rows have equal values.
    

**Example 3:**
    
    
    **Input:** matrix = [[0,0,0],[0,0,1],[1,1,0]]
    **Output:** 2
    **Explanation:** After flipping values in the first two columns, the last two rows have equal values.
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 300`
  * `matrix[i][j]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1_test.py`](../../../../../../test/python/matrix/lc_1072_flip_columns_for_maximum_number_of_equal_rows/Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1_test.py) · [`Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2_test.py`](../../../../../../test/python/matrix/lc_1072_flip_columns_for_maximum_number_of_equal_rows/Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1.py`](./Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1.py)

```python
class Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1:
    def maxEqualRowsAfterFlips(self, matrix: List[List[int]]) -> int:
        num_cols = len(matrix[0])
        max_identical_rows = 0

        for current_row in matrix:
            # Create flipped version using list comprehension
            flipped_row = [1 - x for x in current_row]

            # Count matching rows using list comprehension and sum
            identical_row_count = sum(
                1
                for compare_row in matrix
                if compare_row == current_row or compare_row == flipped_row
            )

            max_identical_rows = max(max_identical_rows, identical_row_count)

        return max_identical_rows
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2.py`](./Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2.py)

```python
class Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2:
    def maxEqualRowsAfterFlips(self, matrix: List[List[int]]) -> int:
        # Dictionary to store frequency of each pattern
        pattern_frequency = {}

        for current_row in matrix:
            # Convert row to pattern using list comprehension and join
            # 'T' if element matches first element, 'F' otherwise
            row_pattern = "".join(
                "T" if num == current_row[0] else "F" for num in current_row
            )

            # Update pattern frequency using dict.get() with default value
            pattern_frequency[row_pattern] = (
                pattern_frequency.get(row_pattern, 0) + 1
            )

        # Return maximum frequency using max() with default of 0
        return max(pattern_frequency.values(), default=0)
```
