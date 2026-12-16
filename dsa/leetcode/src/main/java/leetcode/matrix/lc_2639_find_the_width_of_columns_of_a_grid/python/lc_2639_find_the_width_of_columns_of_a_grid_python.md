[← Back to Matrices & Grids](../../README.md)

# 🧩 #2639 — Find the Width of Columns of a Grid (Python)

## 📖 Problem Statement

You are given a **0-indexed** `m x n` integer matrix `grid`. The width of a column is the maximum **length** of its integers.

  * For example, if `grid = [[-10], [3], [12]]`, the width of the only column is `3` since `-10` is of length `3`.



Return _an integer array_ `ans` _of size_ `n` _where_ `ans[i]` _is the width of the_ `i^th` _column_.

The **length** of an integer `x` with `len` digits is equal to `len` if `x` is non-negative, and `len + 1` otherwise.

**Example 1:**
    
    
    **Input:** grid = [[1],[22],[333]]
    **Output:** [3]
    **Explanation:** In the 0^th column, 333 is of length 3.
    

**Example 2:**
    
    
    **Input:** grid = [[-15,1,3],[15,7,12],[5,6,-2]]
    **Output:** [3,1,2]
    **Explanation:** 
    In the 0^th column, only -15 is of length 3.
    In the 1^st column, all integers are of length 1. 
    In the 2^nd column, both 12 and -2 are of length 2.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 100 `
  * `-10^9 <= grid[r][c] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2639_FindTheWidthOfColumnsOfAGrid_test.py`](../../../../../../test/python/matrix/lc_2639_find_the_width_of_columns_of_a_grid/Solution2639_FindTheWidthOfColumnsOfAGrid_test.py)

### 🐍 Python 1: leetcodedaybyday - Beats 62.27% C++ -  95.05% Python3 - 83.64% Java - 20.64% JS - 36.00% TS — [`Solution2639_FindTheWidthOfColumnsOfAGrid.py`](./Solution2639_FindTheWidthOfColumnsOfAGrid.py)

#### 📝 Explanation

**Intuition**

- The goal of this problem is to find the maximum width (i.e., the number of digits) of each column in a given 2D array (or grid). Each element in the column represents an integer, and the task is to determine the maximum number of digits any number in that column occupies.
- We need to consider both positive and negative integers, as well as zero, and we need to account for the size of each number as represented in the string format.

**Approach**

1. **Iterate through each column**: We need to iterate through each column in the 2D array. For each column, we check all the elements in that column.
2. **Find the length of each element**: For each element, we find the number of digits it occupies (i.e., the string length of the number).
3. **Track the maximum length**: For each column, keep track of the maximum length of the numbers.
4. **Return the result**: Once all columns are processed, we return the list of maximum column widths.

In this approach, the key point is converting each number to a string to determine its length. We will use a loop to process each element in the column and keep track of the maximum length for that column.

**Complexity**

- **Time complexity**: O(m * n), where:
  - `m` is the number of rows in the grid.
  - `n` is the number of columns in the grid.
  - We traverse each element of the grid once and compute its length, making this operation O(m * n).
- **Space complexity**: O(n), because we only store the result array with a size equal to the number of columns, which is `n`.

_Explanation source: [original post](https://leetcode.com/problems/find-the-width-of-columns-of-a-grid/solutions/6550717/)_

```python
class Solution2639_FindTheWidthOfColumnsOfAGrid:
    def findColumnWidth(self, grid: List[List[int]]) -> List[int]:
        col = len(grid[0])
        res = []
        for i in range(col):
            temp = []
            for row in grid:
                temp.append(len(str(row[i])))
            res.append(max(temp))
        return res
```
