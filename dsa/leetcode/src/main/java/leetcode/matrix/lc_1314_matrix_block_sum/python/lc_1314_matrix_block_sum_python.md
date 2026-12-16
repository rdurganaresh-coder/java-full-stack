[← Back to Matrices & Grids](../../README.md)

# 🧩 #1314 — Matrix Block Sum (Python)

## 📖 Problem Statement

Given a `m x n` matrix `mat` and an integer `k`, return _a matrix_ `answer` _where each_ `answer[i][j]` _is the sum of all elements_ `mat[r][c]` _for_ :

  * `i - k <= r <= i + k,`
  * `j - k <= c <= j + k`, and
  * `(r, c)` is a valid position in the matrix.



**Example 1:**
    
    
    **Input:** mat = [[1,2,3],[4,5,6],[7,8,9]], k = 1
    **Output:** [[12,21,16],[27,45,33],[24,39,28]]
    

**Example 2:**
    
    
    **Input:** mat = [[1,2,3],[4,5,6],[7,8,9]], k = 2
    **Output:** [[45,45,45],[45,45,45],[45,45,45]]
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n, k <= 100`
  * `1 <= mat[i][j] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1314_MatrixBlockSum_test.py`](../../../../../../test/python/matrix/lc_1314_matrix_block_sum/Solution1314_MatrixBlockSum_test.py)

### 🐍 Python 1: python3 — [`Solution1314_MatrixBlockSum.py`](./Solution1314_MatrixBlockSum.py)

```python
class Solution1314_MatrixBlockSum:
    def matrixBlockSum(self, mat: List[List[int]], K: int) -> List[List[int]]:

        h, w = len(mat), len( mat[0])
        integral_image = [ [ 0 for y in range(w) ] for x in range(h) ]


        # building integral image to speed up block sum computation
        for y in range(0, h):
            summation = 0

            for x in range(0, w):
                summation += mat[y][x]
                integral_image[y][x] = summation

                if y > 0:
                    integral_image[y][x] += integral_image[y-1][x]



        # compute block sum by looking-up integral image
        output_image = [ [ 0 for y in range(w) ] for x in range(h) ]

        for y in range(h):
            for x in range(w):

                min_row, max_row = max( 0, y-K), min( h-1, y+K)
                min_col, max_col = max( 0, x-K), min( w-1, x+K)

                output_image[y][x] = integral_image[max_row][max_col]

                if min_row > 0:
                    output_image[y][x] -= integral_image[min_row-1][max_col]

                if min_col > 0:
                    output_image[y][x] -= integral_image[max_row][min_col-1]

                if min_col > 0 and min_row > 0:
                    output_image[y][x] += integral_image[min_row-1][min_col-1]

        return output_image
```
