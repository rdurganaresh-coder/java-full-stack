[← Back to Matrices & Grids](../../README.md)

# 🧩 #2133 — Check if Every Row and Column Contains All Numbers (Python)

## 📖 Problem Statement

An `n x n` matrix is **valid** if every row and every column contains **all** the integers from `1` to `n` (**inclusive**).

Given an `n x n` integer matrix `matrix`, return `true` _if the matrix is**valid**._ Otherwise, return `false`.

**Example 1:**

![](../java/images/lc_2133_check_if_every_row_and_column_contains_all_numbers_img1.png)
    
    
    **Input:** matrix = [[1,2,3],[3,1,2],[2,3,1]]
    **Output:** true
    **Explanation:** In this case, n = 3, and every row and column contains the numbers 1, 2, and 3.
    Hence, we return true.
    

**Example 2:**

![](../java/images/lc_2133_check_if_every_row_and_column_contains_all_numbers_img2.png)
    
    
    **Input:** matrix = [[1,1,1],[1,2,3],[1,2,3]]
    **Output:** false
    **Explanation:** In this case, n = 3, but the first row and the first column do not contain the numbers 2 or 3.
    Hence, we return false.
    

**Constraints:**

  * `n == matrix.length == matrix[i].length`
  * `1 <= n <= 100`
  * `1 <= matrix[i][j] <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers_test.py`](../../../../../../test/python/matrix/lc_2133_check_if_every_row_and_column_contains_all_numbers/Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers_test.py)

### 🐍 Python 1: 2133. Check if Every Row and Column Conta..., Time complexity: O(m + n), Space complexity: O(m + n) — [`Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers.py`](./Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(m + n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(m + n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-every-row-and-column-contains-all-numbers/solutions/6166685/)_

```python
class Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers:
    def checkValid(self, matrix):
        m = len(matrix)
        n = len(matrix[0])

        for i in range(0, m):
            row = matrix[i]
            if (set(range(1, n+1)).difference(set(row)) != set()):
                return False

        for j in range(0, n):
            col = [matrix[i][j] for i in range(0, m)]
            if (set(range(1, n+1)).difference(set(col)) != set()):
                return False

        return True
```
