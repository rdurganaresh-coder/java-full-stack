[← Back to Dynamic Programming](../../README.md)

# 🧩 #221 — Maximal Square (Python)

## 📖 Problem Statement

Given an `m x n` binary `matrix` filled with `0`'s and `1`'s, _find the largest square containing only_ `1`'s _and return its area_.

**Example 1:**

![](../java/images/lc_0221_maximal_square_img1.jpg)
    
    
    **Input:** matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
    **Output:** 4
    

**Example 2:**

![](../java/images/lc_0221_maximal_square_img2.jpg)
    
    
    **Input:** matrix = [["0","1"],["1","0"]]
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** matrix = [["0"]]
    **Output:** 0
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 300`
  * `matrix[i][j]` is `'0'` or `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0221_MaximalSquare_Approach1_test.py`](../../../../../../test/python/dp/lc_0221_maximal_square/Solution0221_MaximalSquare_Approach1_test.py) · [`Solution0221_MaximalSquare_Approach2_test.py`](../../../../../../test/python/dp/lc_0221_maximal_square/Solution0221_MaximalSquare_Approach2_test.py) · [`Solution0221_MaximalSquare_Approach3_test.py`](../../../../../../test/python/dp/lc_0221_maximal_square/Solution0221_MaximalSquare_Approach3_test.py)

### 🐍 Python 1: Bottom-Up DP - short explanation & diagram — [`Solution0221_MaximalSquare_Approach1.py`](./Solution0221_MaximalSquare_Approach1.py)

#### 📝 Explanation

Approach: O(m\*n) runtime, O(1) extra space - 216ms(40.97%), 17.4MB (8.59%)
Bottom-Up Dynamic programming - dp[i][j] depends on left, top, top-left values.
A bigger square of dimension K+1 is formed when the previous 3 values are all squares of dimension K.
Note that we don't return the last value at the end, but keep track of the maximum square throughout the iteration; this is sort of like using Kadane's algorithm.

_Explanation source: [original post](https://leetcode.com/problems/maximal-square/solutions/1062538/)_

```python
class Solution0221_MaximalSquare_Approach1:
    def maximalSquare(self, matrix: List[List[str]]) -> int:
        m = len(matrix)
        n = len(matrix[0])
        # dp = [[0] * n for _ in range(m)]

        # dp[i][j] looks at topleft, top, left values
        # Since there's no rules about modifying input matrix, 
        # we can use our input matrix as our dp matrix to be memory efficient

        # Initialize maxSquareSide to be 0 (or 1 if there's a 1 in first row or col)
        maxSquareSide = 0 #our current max square side length
        for val in matrix[0]:
            # First row
            if val == "1":
                maxSquareSide = 1
                break
        if maxSquareSide == 0:
            for i in range(m):
                # First col
                if matrix[i][0] == "1":
                    maxSquareSide = 1
                    break

        for i in range(1,m):
            for j in range(1,n):
                if matrix[i][j] == "1":
                    matrix[i][j] = str(min(int(matrix[i-1][j-1]),int(matrix[i-1][j]),int(matrix[i][j-1])) + 1)
                if int(matrix[i][j]) > maxSquareSide:
                    maxSquareSide = int(matrix[i][j])
        #print(matrix)
        return maxSquareSide**2
```

### 🐍 Python 2: Bottom up DP - Clean & Concise - TC: O(M*N) - SC: O(N) — [`Solution0221_MaximalSquare_Approach2.py`](./Solution0221_MaximalSquare_Approach2.py)

#### 📝 Explanation

**Solution 1:** Bottom up DP
- Let `dp[r][c]` denote the side length of the maximum square whose bottom right corner is the at cell `(r, c)`.

Complexity:
- Time: `O(M*N)`, where `M <= 300` is number of rows, `N <= 300` is number of columns in the matrix.
- Space: `O(M*N)`

---
**Solution 2:** Bottom up DP (space optimized)
- In each row, we only need to store the current row `dp[r]` and the previous row `dp[r-1]`, so we only need 2 rows.
- Let `dp[r-1]` be named `dpPrev`, and `dp[r]` be named `dp`. This way, we can easily update the code to optimize our space complexity to `O(N)`.

Complexity:
- Time: `O(M*N)`, where `M <= 300` is number of rows, `N <= 300` is number of columns in the matrix.
- Space: `O(N)`

_Explanation source: [original post](https://leetcode.com/problems/maximal-square/solutions/1467253/)_

```python
class Solution0221_MaximalSquare_Approach2:
    def maximalSquare(self, matrix: List[List[str]]) -> int:
        m, n = len(matrix), len(matrix[0])
        dp = [[0] * n for _ in range(m)]
        ans = 0
        for r in range(m):
            for c in range(n):
                if matrix[r][c] == "0": continue
                if r == 0 or c == 0:
                    dp[r][c] = 1
                else:
                    dp[r][c] = min(dp[r-1][c], dp[r][c-1], dp[r-1][c-1]) + 1
                ans = max(ans, dp[r][c])
        return ans * ans
```

### 🐍 Python 3: NeetCode Python — [`Solution0221_MaximalSquare_Approach3.py`](./Solution0221_MaximalSquare_Approach3.py)

```python
class Solution0221_MaximalSquare_Approach3:
    def maximalSquare(self, matrix: List[List[str]]) -> int:
        ROWS, COLS = len(matrix), len(matrix[0])
        cache = {}  # map each (r, c) -> maxLength of square

        def helper(r, c):
            if r >= ROWS or c >= COLS:
                return 0

            if (r, c) not in cache:
                down = helper(r + 1, c)
                right = helper(r, c + 1)
                diag = helper(r + 1, c + 1)

                cache[(r, c)] = 0
                if matrix[r][c] == "1":
                    cache[(r, c)] = 1 + min(down, right, diag)
            return cache[(r, c)]

        helper(0, 0)
        return max(cache.values()) ** 2
```
