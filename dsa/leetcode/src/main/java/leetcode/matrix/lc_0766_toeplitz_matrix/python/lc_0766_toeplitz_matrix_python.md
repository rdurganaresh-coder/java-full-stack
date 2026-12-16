[← Back to Matrices & Grids](../../README.md)

# 🧩 #766 — Toeplitz Matrix (Python)

## 📖 Problem Statement

Given an `m x n` `matrix`, return  _`true` if the matrix is Toeplitz. Otherwise, return `false`._

A matrix is **Toeplitz** if every diagonal from top-left to bottom-right has the same elements.

**Example 1:**

![](../java/images/lc_0766_toeplitz_matrix_img1.jpg)
    
    
    **Input:** matrix = [[1,2,3,4],[5,1,2,3],[9,5,1,2]]
    **Output:** true
    **Explanation:**
    In the above grid, the diagonals are:
    "[9]", "[5, 5]", "[1, 1, 1]", "[2, 2, 2]", "[3, 3]", "[4]".
    In each diagonal all elements are the same, so the answer is True.
    

**Example 2:**

![](../java/images/lc_0766_toeplitz_matrix_img2.jpg)
    
    
    **Input:** matrix = [[1,2],[2,2]]
    **Output:** false
    **Explanation:**
    The diagonal "[1, 2]" has different elements.
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 20`
  * `0 <= matrix[i][j] <= 99`



**Follow up:**

  * What if the `matrix` is stored on disk, and the memory is limited such that you can only load at most one row of the matrix into the memory at once?
  * What if the `matrix` is so large that you can only load up a partial row into the memory at once?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0766_ToeplitzMatrix_test.py`](../../../../../../test/python/matrix/lc_0766_toeplitz_matrix/Solution0766_ToeplitzMatrix_test.py)

### 🐍 Python 1: Beats 100% | Checking row by row | Python 3 — [`Solution0766_ToeplitzMatrix.py`](./Solution0766_ToeplitzMatrix.py)

```python
class Solution0766_ToeplitzMatrix:
    def isToeplitzMatrix(self, matrix: List[List[int]]) -> bool:
        M = len(matrix)
        N = len(matrix[0])
        row = matrix[0]
        for i in range(1,M):
            temp = matrix[i]
            for j in range(1,N):
                if row[j-1]!=temp[j]:
                    return False
            row = temp
        return True
```
