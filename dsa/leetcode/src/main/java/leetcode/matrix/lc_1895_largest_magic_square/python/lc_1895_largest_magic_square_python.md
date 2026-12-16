[← Back to Matrices & Grids](../../README.md)

# 🧩 #1895 — Largest Magic Square (Python)

## 📖 Problem Statement

A `k x k` **magic square** is a `k x k` grid filled with integers such that every row sum, every column sum, and both diagonal sums are **all equal**. The integers in the magic square **do not have to be distinct**. Every `1 x 1` grid is trivially a **magic square**.

Given an `m x n` integer `grid`, return _the**size** (i.e., the side length _`k` _) of the**largest magic square** that can be found within this grid_.

**Example 1:**

![](../java/images/lc_1895_largest_magic_square_img1.jpg)
    
    
    **Input:** grid = [[7,1,4,5,6],[2,5,1,6,4],[1,5,4,3,2],[1,2,7,3,4]]
    **Output:** 3
    **Explanation:** The largest magic square has a size of 3.
    Every row sum, column sum, and diagonal sum of this magic square is equal to 12.
    - Row sums: 5+1+6 = 5+4+3 = 2+7+3 = 12
    - Column sums: 5+5+2 = 1+4+7 = 6+3+3 = 12
    - Diagonal sums: 5+4+3 = 6+4+2 = 12
    

**Example 2:**

![](../java/images/lc_1895_largest_magic_square_img2.jpg)
    
    
    **Input:** grid = [[5,1,3,1],[9,3,3,1],[1,3,3,8]]
    **Output:** 2
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 50`
  * `1 <= grid[i][j] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1895_LargestMagicSquare_Approach1_test.py`](../../../../../../test/python/matrix/lc_1895_largest_magic_square/Solution1895_LargestMagicSquare_Approach1_test.py) · [`Solution1895_LargestMagicSquare_Approach2_test.py`](../../../../../../test/python/matrix/lc_1895_largest_magic_square/Solution1895_LargestMagicSquare_Approach2_test.py) · [`Solution1895_LargestMagicSquare_Approach3_test.py`](../../../../../../test/python/matrix/lc_1895_largest_magic_square/Solution1895_LargestMagicSquare_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1895_LargestMagicSquare_Approach1.py`](./Solution1895_LargestMagicSquare_Approach1.py)

```python
class Solution1895_LargestMagicSquare_Approach1:
    def largestMagicSquare(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])

        # prefix sum of each row
        rowsum = [[0] * n for _ in range(m)]
        for i in range(m):
            rowsum[i][0] = grid[i][0]
            for j in range(1, n):
                rowsum[i][j] = rowsum[i][j - 1] + grid[i][j]

        # prefix sum of each column
        colsum = [[0] * n for _ in range(m)]
        for j in range(n):
            colsum[0][j] = grid[0][j]
            for i in range(1, m):
                colsum[i][j] = colsum[i - 1][j] + grid[i][j]

        # enumerate edge lengths from largest to smallest
        for edge in range(min(m, n), 1, -1):
            # enumerate the top-left corner position (i,j) of the square
            for i in range(m - edge + 1):
                for j in range(n - edge + 1):
                    # the value for each row, column, and diagonal should be calculated (using the first row as a sample)
                    stdsum = rowsum[i][j + edge - 1] - (
                        0 if j == 0 else rowsum[i][j - 1]
                    )
                    check = True
                    # enumerate each row and directly compute the sum using prefix sums
                    # since we have already used the first line as a sample, we can skip the first line here.
                    for ii in range(i + 1, i + edge):
                        if (
                            rowsum[ii][j + edge - 1]
                            - (0 if j == 0 else rowsum[ii][j - 1])
                            != stdsum
                        ):
                            check = False
                            break
                    if not check:
                        continue

                    # enumerate each column and directly calculate the sum using prefix sums
                    for jj in range(j, j + edge):
                        if (
                            colsum[i + edge - 1][jj]
                            - (0 if i == 0 else colsum[i - 1][jj])
                            != stdsum
                        ):
                            check = False
                            break
                    if not check:
                        continue

                    # d1 and d2 represent the sums of the two diagonals respectively.
                    # here d denotes diagonal
                    d1 = d2 = 0
                    # sum directly by traversing without using the prefix sum.
                    for k in range(edge):
                        d1 += grid[i + k][j + k]
                        d2 += grid[i + k][j + edge - 1 - k]
                    if d1 == stdsum and d2 == stdsum:
                        return edge

        return 1
```

### 🐍 Python 2: ✅ SIMPLE SOLUTION ✅ ⚡ Time: O(m x n x min(m, n)²) Space: O(1) ⚡✅ EXPLAINED ✅ — [`Solution1895_LargestMagicSquare_Approach2.py`](./Solution1895_LargestMagicSquare_Approach2.py)

#### 📝 Explanation

Primarily coded in `Java`. Time/Space complexity for other codes may vary.

**What this code does?**

> 1. Checks whether a `side × side` subgrid starting at `(i, j)` can be a magic square.
> 1. Computes the sum of the first row and treats it as the reference sum.
> 1. Verifies that every row in the subgrid has the same sum.
> 1. Verifies that every column in the subgrid has the same sum.
> 1. Computes the main diagonal sum (top-left → bottom-right) and compares it with the reference sum.
> 1. Computes the anti-diagonal sum (top-right → bottom-left) and compares it with the reference sum.
> 1. Returns `false` immediately if any row, column, or diagonal sum differs.
> 1. Returns `true` only if all sums match exactly.
> 1. Uses only constant extra space and does not modify the grid.

_Explanation source: [original post](https://leetcode.com/problems/largest-magic-square/solutions/7503429/)_

```python
class Solution1895_LargestMagicSquare_Approach2(object):
    def largestMagicSquare(self, grid):
        m, n = len(grid), len(grid[0])
        res = 1

        def isValid(i, j, k):
            s = None
            for x in range(i, i + k):
                row = sum(grid[x][j:j + k])
                if s is None: s = row
                elif s != row: return False

            for y in range(j, j + k):
                if sum(grid[x][y] for x in range(i, i + k)) != s:
                    return False

            if sum(grid[i + d][j + d] for d in range(k)) != s:
                return False

            if sum(grid[i + d][j + k - 1 - d] for d in range(k)) != s:
                return False

            return True

        for k in range(2, min(m, n) + 1):
            for i in range(m - k + 1):
                for j in range(n - k + 1):
                    if isValid(i, j, k):
                        res = k
        return res
```

### 🐍 Python 3: Prefix Sum for Array|C++100% Py3 99.43% — [`Solution1895_LargestMagicSquare_Approach3.py`](./Solution1895_LargestMagicSquare_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Find the largest magic square; use prefix sum to solve.
C++ & Python codes are done. The Python code has more tricks to implement.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare global variables `N = 51;
int rowSum[N][N], colSum[N][N], diag[N][N], antidiag[N][N];`
2. let `r, c` be member variables
3. define the function `bool isMagic(int k)` to check whether `grid` has a magic square as follows:

4. let `r=|grid|, c=|grid[0]|`
5. Reset `rowSum[0][0] = colSum[0][0] = diag[0][0] = antidiag[0][0] = 0`
6. Use a double loop to compute the prefix sums `rowSum, colSum, diag, antidiag`
7. Use a reverse loop to find the answer `k`

8. Python code is done with care on the efficiency.
9. Use `accumulate` to compute 1-indexed prefix sums `rowSum` & `colSum` where `zip(*grid)` the tranpose matrix trick is used.
10. The rest of Python code is similar to C++ code.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(rc \min(r,c)^2)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(rc)$
**Code|C++ 0ms**

**Python|39ms Beats 99.43%**

**Python Transpose matrix trick is well explained for solving [867. Transpose Matrix](https://leetcode.com/problems/transpose-matrix/solutions/4383965/easy-transpose-ccpython-zip-1-line-by-an-dozn/)**

[Please turn on the English subtitles if neccessary]

_Explanation source: [original post](https://leetcode.com/problems/largest-magic-square/solutions/7503404/)_

```python
class Solution1895_LargestMagicSquare_Approach3:
    def largestMagicSquare(self, grid: List[List[int]]) -> int:
        r, c= len(grid), len(grid[0])

        rowSum=[list(accumulate(row, initial=0)) for row in grid]
        # use tranpose matrix trick
        colSum=[list(accumulate(col, initial=0)) for col in zip(*grid)]

        diag, antidiag=([[0]*(c+1) for _ in range(r+1)] for _ in range(2))

        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                diag[i+1][j+1]=diag[i][j]+x
                antidiag[i+1][j]=antidiag[i][j+1]+x

        def isMagic(k):
            for i in range(r-k+1):
                for j in range(c-k+1):
                    Sum=diag[i+k][j+k]-diag[i][j]
                    antiD=antidiag[i+k][j]-antidiag[i][j+k]
                    match=(Sum==antiD)

                    for m in range(k):
                        if not match: break
                        match=(
                            Sum==rowSum[i+m][j+k]-rowSum[i+m][j]
                            and Sum==colSum[j+m][i+k]-colSum[j+m][i]
                        )

                    if match:
                        return True
            return False

        for k in range(min(r, c), 1, -1):
            if isMagic(k): return k
        return 1
```
