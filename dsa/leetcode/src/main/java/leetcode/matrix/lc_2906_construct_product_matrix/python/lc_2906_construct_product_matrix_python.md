[← Back to Matrices & Grids](../../README.md)

# 🧩 #2906 — Construct Product Matrix (Python)

## 📖 Problem Statement

Given a **0-indexed** 2D integer matrix `grid` of size `n * m`, we define a **0-indexed** 2D matrix `p` of size `n * m` as the **product** matrix of `grid` if the following condition is met:

  * Each element `p[i][j]` is calculated as the product of all elements in `grid` except for the element `grid[i][j]`. This product is then taken modulo `12345`.



Return _the product matrix of_ `grid`.

**Example 1:**
    
    
    **Input:** grid = [[1,2],[3,4]]
    **Output:** [[24,12],[8,6]]
    **Explanation:** p[0][0] = grid[0][1] * grid[1][0] * grid[1][1] = 2 * 3 * 4 = 24
    p[0][1] = grid[0][0] * grid[1][0] * grid[1][1] = 1 * 3 * 4 = 12
    p[1][0] = grid[0][0] * grid[0][1] * grid[1][1] = 1 * 2 * 4 = 8
    p[1][1] = grid[0][0] * grid[0][1] * grid[1][0] = 1 * 2 * 3 = 6
    So the answer is [[24,12],[8,6]].

**Example 2:**
    
    
    **Input:** grid = [[12345],[2],[1]]
    **Output:** [[2],[0],[0]]
    **Explanation:** p[0][0] = grid[0][1] * grid[0][2] = 2 * 1 = 2.
    p[0][1] = grid[0][0] * grid[0][2] = 12345 * 1 = 12345. 12345 % 12345 = 0. So p[0][1] = 0.
    p[0][2] = grid[0][0] * grid[0][1] = 12345 * 2 = 24690. 24690 % 12345 = 0. So p[0][2] = 0.
    So the answer is [[2],[0],[0]].

**Constraints:**

  * `1 <= n == grid.length <= 10^5`
  * `1 <= m == grid[i].length <= 10^5`
  * `2 <= n * m <= 10^5`
  * `1 <= grid[i][j] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2906_ConstructProductMatrix_Approach1_test.py`](../../../../../../test/python/matrix/lc_2906_construct_product_matrix/Solution2906_ConstructProductMatrix_Approach1_test.py) · [`Solution2906_ConstructProductMatrix_Approach2_test.py`](../../../../../../test/python/matrix/lc_2906_construct_product_matrix/Solution2906_ConstructProductMatrix_Approach2_test.py) · [`Solution2906_ConstructProductMatrix_Approach3_test.py`](../../../../../../test/python/matrix/lc_2906_construct_product_matrix/Solution2906_ConstructProductMatrix_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2906_ConstructProductMatrix_Approach1.py`](./Solution2906_ConstructProductMatrix_Approach1.py)

```python
class Solution2906_ConstructProductMatrix_Approach1:
    def constructProductMatrix(self, grid: List[List[int]]) -> List[List[int]]:
        MOD = 12345
        n, m = len(grid), len(grid[0])
        p = [[0] * m for _ in range(n)]

        suffix = 1
        for i in range(n - 1, -1, -1):
            for j in range(m - 1, -1, -1):
                p[i][j] = suffix
                suffix = (suffix * grid[i][j]) % MOD

        prefix = 1
        for i in range(n):
            for j in range(m):
                p[i][j] = (p[i][j] * prefix) % MOD
                prefix = (prefix * grid[i][j]) % MOD

        return p
```

### 🐍 Python 2: solved using prefix and suffix | Space Optimized solution O(1) without answer space | video solution — [`Solution2906_ConstructProductMatrix_Approach2.py`](./Solution2906_ConstructProductMatrix_Approach2.py)

#### 📝 Explanation

**Intuition**

**With extra space of prefix and suffix arrays**

steps:
1. product_except_self = (product of elements before) * (product of elements after)
2. so compute prefix and compute suffix
3. ans[i] = prefix[i] * suffix[i]

**Without extra space**

steps:
1. in first iteration compute all the prefix and store in ans grid
2. in 2nd iteration from last, compute the suffix
3. ans[i][j] *= suffix which is same as prefix * suffix
4.

**upvote if you get the solution**

_Explanation source: [original post](https://leetcode.com/problems/construct-product-matrix/solutions/7686213/)_

```python
class Solution2906_ConstructProductMatrix_Approach2:
    def constructProductMatrix(self, grid):
        MOD = 12345
        n, m = len(grid), len(grid[0])

        # Flatten grid
        arr = []
        for row in grid:
            for x in row:
                arr.append(x % MOD)

        N = len(arr)

        # Prefix and suffix arrays
        prefix = [1] * N
        suffix = [1] * N

        # Build prefix
        for i in range(1, N):
            prefix[i] = (prefix[i - 1] * arr[i - 1]) % MOD

        # Build suffix
        for i in range(N - 2, -1, -1):
            suffix[i] = (suffix[i + 1] * arr[i + 1]) % MOD

        # Build result
        res = [[0] * m for _ in range(n)]
        idx = 0

        for i in range(n):
            for j in range(m):
                res[i][j] = (prefix[idx] * suffix[idx]) % MOD
                idx += 1

        return res
```

### 🐍 Python 3: Python 3   || flatten, solve, fold back up   ||   T/S: 99% / 45% — [`Solution2906_ConstructProductMatrix_Approach3.py`](./Solution2906_ConstructProductMatrix_Approach3.py)

#### 📝 Explanation

[https://leetcode.com/problems/construct-product-matrix/submissions/1957244416/](https://leetcode.com/problems/construct-product-matrix/submissions/1957244416/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ `m*n`.

_Explanation source: [original post](https://leetcode.com/problems/construct-product-matrix/solutions/4173067/)_

```python
mod = 12345

class Solution2906_ConstructProductMatrix_Approach3:
    def constructProductMatrix(self, grid: List[List[int]]) -> List[List[int]]:

        m, n = len(grid), len(grid[0])
        myMul = lambda x, y : (x*y) % mod

        arr = list(chain(*grid))                                    #  <-- flatten

        pref = list(accumulate(arr,       myMul, initial=1))        #
        suff = list(accumulate(arr[::-1], myMul, initial=1))[::-1]  #  <-- solve
        ans = [p*s %mod for p,s in zip(pref,suff[1:])]              #

        return list(zip(*[iter(ans)] * n))                          #  <-- fold back up
```
