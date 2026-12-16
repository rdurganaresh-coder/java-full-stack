[← Back to Matrices & Grids](../../README.md)

# 🧩 #1074 — Number of Submatrices That Sum to Target (Python)

## 📖 Problem Statement

Given a `matrix` and a `target`, return the number of non-empty submatrices that sum to target.

A submatrix `x1, y1, x2, y2` is the set of all cells `matrix[x][y]` with `x1 <= x <= x2` and `y1 <= y <= y2`.

Two submatrices `(x1, y1, x2, y2)` and `(x1', y1', x2', y2')` are different if they have some coordinate that is different: for example, if `x1 != x1'`.

**Example 1:**

![](../java/images/lc_1074_number_of_submatrices_that_sum_to_target_img1.jpg)
    
    
    **Input:** matrix = [[0,1,0],[1,1,1],[0,1,0]], target = 0
    **Output:** 4
    **Explanation:** The four 1x1 submatrices that only contain 0.
    

**Example 2:**
    
    
    **Input:** matrix = [[1,-1],[-1,1]], target = 0
    **Output:** 5
    **Explanation:** The two 1x2 submatrices, plus the two 2x1 submatrices, plus the 2x2 submatrix.
    

**Example 3:**
    
    
    **Input:** matrix = [[904]], target = 0
    **Output:** 0
    

**Constraints:**

  * `1 <= matrix.length <= 100`
  * `1 <= matrix[0].length <= 100`
  * `-1000 <= matrix[i][j] <= 1000`
  * `-10^8 <= target <= 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1074_NumberOfSubmatricesThatSumToTarget_test.py`](../../../../../../test/python/matrix/lc_1074_number_of_submatrices_that_sum_to_target/Solution1074_NumberOfSubmatricesThatSumToTarget_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution1074_NumberOfSubmatricesThatSumToTarget.py`](./Solution1074_NumberOfSubmatricesThatSumToTarget.py)

```python
class Solution1074_NumberOfSubmatricesThatSumToTarget:
    def numSubmatrixSumTarget(self, matrix: List[List[int]], target: int) -> int:
        ROWS, COLS = len(matrix), len(matrix[0])
        sub_sum = [[0 for i in range(COLS)] for j in range(ROWS)]

        for r in range(ROWS):
            for c in range(COLS):
                top = sub_sum[r - 1][c] if r > 0 else 0
                left = sub_sum[r][c - 1] if c > 0 else 0
                top_left = sub_sum[r - 1][c - 1] if min(r, c) > 0 else 0
                sub_sum[r][c] = matrix[r][c] + top + left - top_left
        
        res = 0
        for r1 in range(ROWS):
            for r2 in range(r1, ROWS):
                count = defaultdict(int) # prefix_sum -> count
                count[0] = 1
                for c in range(COLS):
                    cur_sum = sub_sum[r2][c] - (
                        sub_sum[r1 - 1][c] if r1 > 0 else 0
                    )
                    diff = cur_sum - target
                    res += count[diff]
                    count[cur_sum] += 1

        return res
```
