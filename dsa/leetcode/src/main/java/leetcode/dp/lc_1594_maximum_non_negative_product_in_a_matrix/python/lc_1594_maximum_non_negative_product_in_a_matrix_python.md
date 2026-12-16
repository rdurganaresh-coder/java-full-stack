[← Back to Dynamic Programming](../../README.md)

# 🧩 #1594 — Maximum Non Negative Product in a Matrix (Python)

## 📖 Problem Statement

You are given a `m x n` matrix `grid`. Initially, you are located at the top-left corner `(0, 0)`, and in each step, you can only **move right or down** in the matrix.

Among all possible paths starting from the top-left corner `(0, 0)` and ending in the bottom-right corner `(m - 1, n - 1)`, find the path with the **maximum non-negative product**. The product of a path is the product of all integers in the grid cells visited along the path.

Return the _maximum non-negative product**modulo** _`10^9 + 7`. _If the maximum product is**negative** , return _`-1`.

Notice that the modulo is performed after getting the maximum product.

**Example 1:**

![](../java/images/lc_1594_maximum_non_negative_product_in_a_matrix_img1.jpg)
    
    
    **Input:** grid = [[-1,-2,-3],[-2,-3,-3],[-3,-3,-2]]
    **Output:** -1
    **Explanation:** It is not possible to get non-negative product in the path from (0, 0) to (2, 2), so return -1.
    

**Example 2:**

![](../java/images/lc_1594_maximum_non_negative_product_in_a_matrix_img2.jpg)
    
    
    **Input:** grid = [[1,-2,1],[1,-2,1],[3,-4,1]]
    **Output:** 8
    **Explanation:** Maximum non-negative product is shown (1 * 1 * -2 * -4 * 1 = 8).
    

**Example 3:**

![](../java/images/lc_1594_maximum_non_negative_product_in_a_matrix_img3.jpg)
    
    
    **Input:** grid = [[1,3],[0,-4]]
    **Output:** 0
    **Explanation:** Maximum non-negative product is shown (1 * 0 * -4 = 0).
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 15`
  * `-4 <= grid[i][j] <= 4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1594_MaximumNonNegativeProductInAMatrix_Approach1_test.py`](../../../../../../test/python/dp/lc_1594_maximum_non_negative_product_in_a_matrix/Solution1594_MaximumNonNegativeProductInAMatrix_Approach1_test.py) · [`Solution1594_MaximumNonNegativeProductInAMatrix_Approach2_test.py`](../../../../../../test/python/dp/lc_1594_maximum_non_negative_product_in_a_matrix/Solution1594_MaximumNonNegativeProductInAMatrix_Approach2_test.py) · [`Solution1594_MaximumNonNegativeProductInAMatrix_Approach3_test.py`](../../../../../../test/python/dp/lc_1594_maximum_non_negative_product_in_a_matrix/Solution1594_MaximumNonNegativeProductInAMatrix_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1594_MaximumNonNegativeProductInAMatrix_Approach1.py`](./Solution1594_MaximumNonNegativeProductInAMatrix_Approach1.py)

```python
class Solution1594_MaximumNonNegativeProductInAMatrix_Approach1:
    def maxProductPath(self, grid: List[List[int]]) -> int:
        mod = 10**9 + 7
        m, n = len(grid), len(grid[0])
        maxgt = [[0] * n for _ in range(m)]
        minlt = [[0] * n for _ in range(m)]

        maxgt[0][0] = minlt[0][0] = grid[0][0]
        for i in range(1, n):
            maxgt[0][i] = minlt[0][i] = maxgt[0][i - 1] * grid[0][i]
        for i in range(1, m):
            maxgt[i][0] = minlt[i][0] = maxgt[i - 1][0] * grid[i][0]

        for i in range(1, m):
            for j in range(1, n):
                if grid[i][j] >= 0:
                    maxgt[i][j] = (
                        max(maxgt[i][j - 1], maxgt[i - 1][j]) * grid[i][j]
                    )
                    minlt[i][j] = (
                        min(minlt[i][j - 1], minlt[i - 1][j]) * grid[i][j]
                    )
                else:
                    maxgt[i][j] = (
                        min(minlt[i][j - 1], minlt[i - 1][j]) * grid[i][j]
                    )
                    minlt[i][j] = (
                        max(maxgt[i][j - 1], maxgt[i - 1][j]) * grid[i][j]
                    )

        if maxgt[m - 1][n - 1] < 0:
            return -1
        return maxgt[m - 1][n - 1] % mod
```

### 🐍 Python 2: 3D DP uses minmax->space optimized|beats 100% — [`Solution1594_MaximumNonNegativeProductInAMatrix_Approach2.py`](./Solution1594_MaximumNonNegativeProductInAMatrix_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
[This video explains how to use 3D DP to solve this question with std::minmax. It has Eniglish subtitles. Please turn on if necessary]
It contains both negative & postive integers. Compute the minmax products of paths for the grid.

Let `dp[i][j][0]` denote the min product to `(i, j)`, & `dp[i][j][1]` denote the max product to `(i, j)`
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare `int64_t dp[15][15][2]` as global variable
2. Let `r=|grid|`, `c=|grid[0]|` , `MOD=1e9+7`
3. Initialize `p=dp[0][0][0]=dp[0][0][1]=grid[0][0]` as type `int64_t`
4. Compute the 0th row:

5. Reset `p=grid[0][0]`
6. Proceed the nested loop as follows:

7. let `ans=dp[r-1][c-1][1]`
8. return `ans<0?-1: ans%MOD`
9. Add a Python code
10. Use `&1` trick to optimize the space need.
11.  in fact, the 3D array can be reduced to a 2D array furthermore. Just  to record `dp[j][0/1]` for each `(i,j)`
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(rc)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(|dp|)=O(rc)\to O(c)$
**Code|C++ 0ms**

**Python**

**C++ with space O(c)|0ms**

_Explanation source: [original post](https://leetcode.com/problems/maximum-non-negative-product-in-a-matrix/solutions/7681843/)_

```python
class Solution1594_MaximumNonNegativeProductInAMatrix_Approach2:
    def maxProductPath(self, grid: List[List[int]]) -> int:
        r, c, MOD=len(grid), len(grid[0]), 10**9+7
        dp=[[[0]*2 for _ in range(c)] for _ in range(r)]

        p=dp[0][0][0]=dp[0][0][1]=grid[0][0]
        for j in range(1, c):
            p*=grid[0][j]
            dp[0][j][0]=dp[0][j][1]=p

        p=grid[0][0]
        for i in range(1, r):
            p*=grid[i][0]
            dp[i][0][0]=dp[i][0][1]=p
            for j in range(1, c):
                x=grid[i][j]
                xx=(x*dp[i][j-1][0], x*dp[i][j-1][1], x*dp[i-1][j][0], x*dp[i-1][j][1])
                dp[i][j][0], dp[i][j][1]=min(xx), max(xx)
        ans=dp[r-1][c-1][1]
        return -1 if ans<0 else ans%MOD
```

### 🐍 Python 3: beats 100% | using Dynamic programming | Video solution — [`Solution1594_MaximumNonNegativeProductInAMatrix_Approach3.py`](./Solution1594_MaximumNonNegativeProductInAMatrix_Approach3.py)

#### 📝 Explanation

**Intuition**

Steps:
1. store max and min product at each point
2. mx[i][j] is the maximum product from (0,0) to (i,j) and mn[i][j] is the minimum product from (0,0) to (i,j)
3. we can reach to (i,j) from (i-1,j) and (i,j-1)
4. so let's say x = grid[i][j] then
mx[i][j] = max({mx[i-1][j]*x, mn[i-1][j] *x, mx[i][j-1] *x , mn[i][j-1] *x})
mn[i][j] = min({mx[i-1][j]*x, mn[i-1][j] *x, mx[i][j-1] *x , mn[i][j-1] *x})
5. if mx[m-1][n-1]<0 return -1, else return mx[m-1][n-1] % 1000000007

**Please upvote and watch the video for better understanding**

_Explanation source: [original post](https://leetcode.com/problems/maximum-non-negative-product-in-a-matrix/solutions/7682006/)_

```python
class Solution1594_MaximumNonNegativeProductInAMatrix_Approach3:
    def maxProductPath(self, grid):
        m, n = len(grid), len(grid[0])
        MOD = 10**9 + 7

        mx = [[0] * n for _ in range(m)]
        mn = [[0] * n for _ in range(m)]

        mx[0][0] = mn[0][0] = grid[0][0]

        # first row
        for j in range(1, n):
            mx[0][j] = mn[0][j] = mx[0][j - 1] * grid[0][j]

        # first column
        for i in range(1, m):
            mx[i][0] = mn[i][0] = mx[i - 1][0] * grid[i][0]

        for i in range(1, m):
            for j in range(1, n):
                x = grid[i][j]

                a = mx[i - 1][j] * x
                b = mn[i - 1][j] * x
                c = mx[i][j - 1] * x
                d = mn[i][j - 1] * x

                mx[i][j] = max(a, b, c, d)
                mn[i][j] = min(a, b, c, d)

        ans = mx[m - 1][n - 1]
        return -1 if ans < 0 else ans % MOD
```
