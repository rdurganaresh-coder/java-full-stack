[← Back to Matrices & Grids](../../README.md)

# 🧩 #867 — Transpose Matrix (Python)

## 📖 Problem Statement

Given a 2D integer array `matrix`, return _the**transpose** of_ `matrix`.

The **transpose** of a matrix is the matrix flipped over its main diagonal, switching the matrix's row and column indices.

![](../java/images/lc_0867_transpose_matrix_img1.png)

**Example 1:**
    
    
    **Input:** matrix = [[1,2,3],[4,5,6],[7,8,9]]
    **Output:** [[1,4,7],[2,5,8],[3,6,9]]
    

**Example 2:**
    
    
    **Input:** matrix = [[1,2,3],[4,5,6]]
    **Output:** [[1,4],[2,5],[3,6]]
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 1000`
  * `1 <= m * n <= 10^5`
  * `-10^9 <= matrix[i][j] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0867_TransposeMatrix_Approach1_test.py`](../../../../../../test/python/matrix/lc_0867_transpose_matrix/Solution0867_TransposeMatrix_Approach1_test.py) · [`Solution0867_TransposeMatrix_Approach2_test.py`](../../../../../../test/python/matrix/lc_0867_transpose_matrix/Solution0867_TransposeMatrix_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0867_TransposeMatrix_Approach1.py`](./Solution0867_TransposeMatrix_Approach1.py)

```python
class Solution0867_TransposeMatrix_Approach1:
    def transpose(self, A: List[List[int]]) -> List[List[int]] :
        R, C = len(A), len(A[0])
        ans = [[None] * R for _ in range(C)]
        for r, row in enumerate(A):
            for c, val in enumerate(row):
                ans[c][r] = val
        return ans

        #Alternative Solution:
        #return list(zip(*A))
```

### 🐍 Python 2: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution0867_TransposeMatrix_Approach2.py`](./Solution0867_TransposeMatrix_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem asks us to transpose a matrix, which means converting rows into columns and columns into rows. For a matrix of size m×n, the transposed result will be n×m. We need to create a new matrix with swapped dimensions and copy elements with their row and column indices flipped.

**Approach**

We'll use a dimension-swapped copy strategy:
1. **Dimension extraction**: Get original matrix dimensions (row × col)
2. **New matrix creation**: Allocate transposed matrix with dimensions (col × row)
3. **Index-swapped copying**: For each position (i,j) in result, copy from (j,i) in original
4. **Nested iteration**: Outer loop for new rows, inner loop for new columns
5. **Return transposed**: The new matrix represents the transpose

This approach creates a fresh matrix to avoid overwriting issues and handles non-square matrices correctly.

**Complexity**

- Time complexity: $$O(m \times n)$$
  Where m and n are the matrix dimensions, as we copy each element exactly once.

- Space complexity: $$O(m \times n)$$
  We create a new matrix to store the transposed result.

_Explanation source: [original post](https://leetcode.com/problems/transpose-matrix/solutions/7484801/)_

```python
class Solution0867_TransposeMatrix_Approach2:
    def transpose(self, matrix):
        row = len(matrix)
        col = len(matrix[0])
        trans = [[0] * row for _ in range(col)]

        for i in range(col):
            for j in range(row):
                trans[i][j] = matrix[j][i]

        return trans
```
