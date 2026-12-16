[← Back to Matrices & Grids](../../README.md)

# 🧩 #2245 — Maximum Trailing Zeros in a Cornered Path (Python)

## 📖 Problem Statement

You are given a 2D integer array `grid` of size `m x n`, where each cell contains a positive integer.

A **cornered path** is defined as a set of adjacent cells with **at most** one turn. More specifically, the path should exclusively move either **horizontally** or **vertically** up to the turn (if there is one), without returning to a previously visited cell. After the turn, the path will then move exclusively in the **alternate** direction: move vertically if it moved horizontally, and vice versa, also without returning to a previously visited cell.

The **product** of a path is defined as the product of all the values in the path.

Return _the**maximum** number of **trailing zeros** in the product of a cornered path found in _`grid`.

Note:

  * **Horizontal** movement means moving in either the left or right direction.
  * **Vertical** movement means moving in either the up or down direction.



**Example 1:**

![](../java/images/lc_2245_maximum_trailing_zeros_in_a_cornered_path_img1.jpg)
    
    
    **Input:** grid = [[23,17,15,3,20],[8,1,20,27,11],[9,4,6,2,21],[40,9,1,10,6],[22,7,4,5,3]]
    **Output:** 3
    **Explanation:** The grid on the left shows a valid cornered path.
    It has a product of 15 * 20 * 6 * 1 * 10 = 18000 which has 3 trailing zeros.
    It can be shown that this is the maximum trailing zeros in the product of a cornered path.
    
    The grid in the middle is not a cornered path as it has more than one turn.
    The grid on the right is not a cornered path as it requires a return to a previously visited cell.
    

**Example 2:**

![](../java/images/lc_2245_maximum_trailing_zeros_in_a_cornered_path_img2.jpg)
    
    
    **Input:** grid = [[4,3,2],[7,6,1],[8,8,8]]
    **Output:** 0
    **Explanation:** The grid is shown in the figure above.
    There are no cornered paths in the grid that result in a product with a trailing zero.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 10^5`
  * `1 <= m * n <= 10^5`
  * `1 <= grid[i][j] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2245_MaximumTrailingZerosInACorneredPath_test.py`](../../../../../../test/python/matrix/lc_2245_maximum_trailing_zeros_in_a_cornered_path/Solution2245_MaximumTrailingZerosInACorneredPath_test.py)

### 🐍 Python 1: Factorization to support large values; O(mn) after factorization — [`Solution2245_MaximumTrailingZerosInACorneredPath.py`](./Solution2245_MaximumTrailingZerosInACorneredPath.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-trailing-zeros-in-a-cornered-path/solutions/8521964/)_

```python
class Solution2245_MaximumTrailingZerosInACorneredPath:
    def maxTrailingZeros(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])

        two_five_factors = []
        for row in grid:
            factors_row = []
            for num in row:
                twos = fives = 0
                while num % 2 == 0:
                    num //= 2
                    twos += 1
                while num % 5 == 0:
                    num //= 5
                    fives += 1
                factors_row.append((twos, fives))
            two_five_factors.append(factors_row)

        def cum_dir(start: tuple[int, int], major_len: int, major_dir: tuple[int, int], minor_len: int, minor_dir: tuple[int, int]) -> list[list[tuple[int, int]]]:
            cum = [[0] * n for _ in range(m)]
            row_start, col_start = start
            for _ in range(major_len):
                row, col = row_start, col_start
                cum_twos = cum_fives = 0
                for __ in range(minor_len):
                    cum_twos += two_five_factors[row][col][0]
                    cum_fives += two_five_factors[row][col][1]
                    cum[row][col] = (cum_twos, cum_fives)
                    row += minor_dir[0]
                    col += minor_dir[1]
                row_start += major_dir[0]
                col_start += major_dir[1]
            return cum

        right = cum_dir((0, 0), m, (1, 0), n, (0, 1))
        left = cum_dir((0, n-1), m, (1, 0), n, (0, -1))
        down = cum_dir((0, 0), n, (0, 1), m, (1, 0))
        up = cum_dir((m-1, 0), n, (0, 1), m, (-1, 0))

        max_zeros = 0
        for row in range(m):
            for col in range(n):
                for horizontal, vertical in ((right, down), (right, up), (left, down), (left, up)):
                    max_zeros = max(
                        min(
                            horizontal[row][col][0] + vertical[row][col][0] - two_five_factors[row][col][0],
                            horizontal[row][col][1] + vertical[row][col][1] - two_five_factors[row][col][1],
                        ),
                        max_zeros,
                    )

        return max_zeros
```
