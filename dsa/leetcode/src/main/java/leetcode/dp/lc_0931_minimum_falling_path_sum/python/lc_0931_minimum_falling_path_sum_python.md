[← Back to Dynamic Programming](../../README.md)

# 🧩 #931 — Minimum Falling Path Sum (Python)

## 📖 Problem Statement

Given an `n x n` array of integers `matrix`, return _the**minimum sum** of any **falling path** through_ `matrix`.

A **falling path** starts at any element in the first row and chooses the element in the next row that is either directly below or diagonally left/right. Specifically, the next element from position `(row, col)` will be `(row + 1, col - 1)`, `(row + 1, col)`, or `(row + 1, col + 1)`.

**Example 1:**

![](../java/images/lc_0931_minimum_falling_path_sum_img1.jpg)
    
    
    **Input:** matrix = [[2,1,3],[6,5,4],[7,8,9]]
    **Output:** 13
    **Explanation:** There are two falling paths with a minimum sum as shown.
    

**Example 2:**

![](../java/images/lc_0931_minimum_falling_path_sum_img2.jpg)
    
    
    **Input:** matrix = [[-19,57],[-40,-5]]
    **Output:** -59
    **Explanation:** The falling path with a minimum sum is shown.
    

**Constraints:**

  * `n == matrix.length == matrix[i].length`
  * `1 <= n <= 100`
  * `-100 <= matrix[i][j] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0931_MinimumFallingPathSum_test.py`](../../../../../../test/python/dp/lc_0931_minimum_falling_path_sum/Solution0931_MinimumFallingPathSum_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0931_MinimumFallingPathSum.py`](./Solution0931_MinimumFallingPathSum.py)

```python
class Solution0931_MinimumFallingPathSum:
    def minFallingPathSum(self, matrix: List[List[int]]) -> int:
        Memo = {}

        def Path(i, k, n):
            if (i, k) in Memo:
                return Memo[(i, k)]
            if i == n - 1:
                return matrix[i][k]
            if k > 0 and k < n - 1:
                Psx = matrix[i][k] + Path(i + 1, k - 1, n)
                Pst = matrix[i][k] + Path(i + 1, k, n)
                Pdx = matrix[i][k] + Path(i + 1, k + 1, n)
                Memo[(i, k)] = min(min(Pdx, Pst), Psx)
                return Memo[(i, k)]
            else:
                if k == 0:
                    Pst = matrix[i][k] + Path(i + 1, k, n)
                    Pdx = matrix[i][k] + Path(i + 1, k + 1, n)
                    Memo[(i, k)] = min(Pst, Pdx)
                    return Memo[(i, k)]
                else:
                    Psx = matrix[i][k] + Path(i + 1, k - 1, n)
                    Pst = matrix[i][k] + Path(i + 1, k, n)
                    Memo[(i, k)] = min(Pst, Psx)
                    return Memo[(i, k)]

        Min = 10**7
        for k in range(0, len(matrix[0])):
            CP = Path(0, k, len(matrix[0]))
            if CP < Min:
                Min = CP
        return Min
```
