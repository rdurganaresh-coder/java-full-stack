[← Back to Matrices & Grids](../../README.md)

# 🧩 #1572 — Matrix Diagonal Sum (Python)

## 📖 Problem Statement

Given a square matrix `mat`, return the sum of the matrix diagonals.

Only include the sum of all the elements on the primary diagonal and all the elements on the secondary diagonal that are not part of the primary diagonal.

**Example 1:**

![](../java/images/lc_1572_matrix_diagonal_sum_img1.png)
    
    
    **Input:** mat = [[**1** ,2,**3**],
                  [4,**5** ,6],
                  [**7** ,8,**9**]]
    **Output:** 25
    **Explanation:** Diagonals sum: 1 + 5 + 9 + 3 + 7 = 25
    Notice that element mat[1][1] = 5 is counted only once.
    

**Example 2:**
    
    
    **Input:** mat = [[**1** ,1,1,**1**],
                  [1,**1** ,**1** ,1],
                  [1,**1** ,**1** ,1],
                  [**1** ,1,1,**1**]]
    **Output:** 8
    

**Example 3:**
    
    
    **Input:** mat = [[**5**]]
    **Output:** 5
    

**Constraints:**

  * `n == mat.length == mat[i].length`
  * `1 <= n <= 100`
  * `1 <= mat[i][j] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1572_MatrixDiagonalSum_Approach1_test.py`](../../../../../../test/python/matrix/lc_1572_matrix_diagonal_sum/Solution1572_MatrixDiagonalSum_Approach1_test.py) · [`Solution1572_MatrixDiagonalSum_Approach2_test.py`](../../../../../../test/python/matrix/lc_1572_matrix_diagonal_sum/Solution1572_MatrixDiagonalSum_Approach2_test.py) · [`Solution1572_MatrixDiagonalSum_Approach3_test.py`](../../../../../../test/python/matrix/lc_1572_matrix_diagonal_sum/Solution1572_MatrixDiagonalSum_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1572_MatrixDiagonalSum_Approach1.py`](./Solution1572_MatrixDiagonalSum_Approach1.py)

```python
class Solution1572_MatrixDiagonalSum_Approach1:
    def diagonalSum(self, mat: List[List[int]]) -> int:
        n = len(mat)
        ans = 0

        for i in range(n):
            # Add elements from primary diagonal.
            ans += mat[i][i]
            # Add elements from secondary diagonal.
            ans += mat[n - 1 - i][i]
        # If n is odd, subtract the middle element as its added twice.
        if n % 2 != 0:
             ans -= mat[n // 2][n // 2]

        return ans
```

### 🐍 Python 2: 🔥 Diagonal Sum of Matrix | Beats 100% 🚀 — [`Solution1572_MatrixDiagonalSum_Approach2.py`](./Solution1572_MatrixDiagonalSum_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
When thinking about summing both diagonals of a square matrix, my first thought was to iterate once through the matrix and collect both the primary and secondary diagonal values in a single pass.

**Approach**

<!-- Describe your approach to solving the problem. -->
We traverse the matrix once using a loop from `0` to `n - 1` (where `n` is the matrix size). For each row `i`, we add `mat[i][i]` (primary diagonal) and `mat[i][n - i - 1]` (secondary diagonal) to the sum.

If the matrix has an odd dimension (e.g., 3x3, 5x5), the center element gets added twice (once for each diagonal), so we subtract it once at the end.

**Complexity**

- Time complexity: `O(n)`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
We only traverse the matrix once.

- Space complexity: `O(1)`
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
We're using constant space regardless of the input size.

_Explanation source: [original post](https://leetcode.com/problems/matrix-diagonal-sum/solutions/6566334/)_

```python
class Solution1572_MatrixDiagonalSum_Approach2:
    def diagonalSum(self, mat: List[List[int]]) -> int:
        n = len(mat)
        total = 0
        for i in range(n):
            total += mat[i][i] + mat[i][n - i - 1]
        if n % 2 == 1:
            total -= mat[n // 2][n // 2]
        return total
```

### 🐍 Python 3: NeetCode Python — [`Solution1572_MatrixDiagonalSum_Approach3.py`](./Solution1572_MatrixDiagonalSum_Approach3.py)

```python
class Solution1572_MatrixDiagonalSum_Approach3:
    def PrimeSum(self,mat):
        cnt = 0
        for i in range(len(mat)):
            cnt += mat[i][i]
        return cnt

    def CrossSum(self,mat):
        cnt = 0
        for i in range(len(mat)):
            cnt += mat[i][len(mat) - i - 1]
        return cnt

    def diagonalSum(self, mat: List[List[int]]) -> int:
        prime = self.PrimeSum(mat)
        cross = self.CrossSum(mat)

        if len(mat) % 2 == 0:
            return prime + cross
        else:
            mid = len(mat) // 2
            mid_ele = mat[mid][mid]
            return prime + cross - mid_ele
```
