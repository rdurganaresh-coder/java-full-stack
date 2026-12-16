[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3239 — Minimum Number of Flips to Make Binary Grid Palindromic I (Python)

## 📖 Problem Statement

You are given an `m x n` binary matrix `grid`.

A row or column is considered **palindromic** if its values read the same forward and backward.

You can **flip** any number of cells in `grid` from `0` to `1`, or from `1` to `0`.

Return the **minimum** number of cells that need to be flipped to make **either** all rows **palindromic** or all columns **palindromic**.

**Example 1:**

**Input:** grid = [[1,0,0],[0,0,0],[0,0,1]]

**Output:** 2

**Explanation:**

![](../java/images/lc_3239_minimum_number_of_flips_to_make_binary_grid_palindromic_i_img1.png)

Flipping the highlighted cells makes all the rows palindromic.

**Example 2:**

**Input:** grid = [[0,1],[0,1],[0,0]]

**Output:** 1

**Explanation:**

![](../java/images/lc_3239_minimum_number_of_flips_to_make_binary_grid_palindromic_i_img2.png)

Flipping the highlighted cell makes all the columns palindromic.

**Example 3:**

**Input:** grid = [[1],[0]]

**Output:** 0

**Explanation:**

All rows are already palindromic.

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m * n <= 2 * 10^5`
  * `0 <= grid[i][j] <= 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3239_minimum_number_of_flips_to_make_binary_grid_palindromic_i/Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach1_test.py) · [`Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3239_minimum_number_of_flips_to_make_binary_grid_palindromic_i/Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach2_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach1.py`](./Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach1.py)

```python
class Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach1:
    def minFlips(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        rowFlips = 0
        for i in range(m):
            for j in range(n//2):
                rowFlips += grid[i][j] ^ grid[i][n-1-j]
        colFlips = 0
        for j in range(n):
            for i in range(m//2):
                colFlips += grid[i][j] ^ grid[m-1-i][j]
        return min(rowFlips, colFlips)
```

### 🐍 Python 2: Easy Python Solution — [`Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach2.py`](./Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach2.py)

```python
class Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach2:
    def minFlips(self, grid: List[List[int]]) -> int:
        def minFlipsToPalindrome(arr):
            flips = 0
            left, right = 0, len(arr) - 1
            while left < right:
                if arr[left] != arr[right]:
                    flips += 1
                left += 1
                right -= 1
            return flips

        m, n = len(grid), len(grid[0])
        row_flips = sum(minFlipsToPalindrome(grid[i]) for i in range(m))
        col_flips = sum(minFlipsToPalindrome([grid[i][j] for i in range(m)]) for j in range(n))

        return min(row_flips, col_flips)
```
