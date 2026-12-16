[← Back to Matrices & Grids](../../README.md)

# 🧩 #2596 — Check Knight Tour Configuration (Python)

## 📖 Problem Statement

There is a knight on an `n x n` chessboard. In a valid configuration, the knight starts **at the top-left cell** of the board and visits every cell on the board **exactly once**.

You are given an `n x n` integer matrix `grid` consisting of distinct integers from the range `[0, n * n - 1]` where `grid[row][col]` indicates that the cell `(row, col)` is the `grid[row][col]^th` cell that the knight visited. The moves are **0-indexed**.

Return `true` _if_ `grid` _represents a valid configuration of the knight's movements or_ `false` _otherwise_.

**Note** that a valid knight move consists of moving two squares vertically and one square horizontally, or two squares horizontally and one square vertically. The figure below illustrates all the possible eight moves of a knight from some cell.

![](../java/images/lc_2596_check_knight_tour_configuration_img1.png)

**Example 1:**

![](../java/images/lc_2596_check_knight_tour_configuration_img2.png)
    
    
    **Input:** grid = [[0,11,16,5,20],[17,4,19,10,15],[12,1,8,21,6],[3,18,23,14,9],[24,13,2,7,22]]
    **Output:** true
    **Explanation:** The above diagram represents the grid. It can be shown that it is a valid configuration.
    

**Example 2:**

![](../java/images/lc_2596_check_knight_tour_configuration_img3.png)
    
    
    **Input:** grid = [[0,3,6],[5,8,1],[2,7,4]]
    **Output:** false
    **Explanation:** The above diagram represents the grid. The 8^th move of the knight is not valid considering its position after the 7^th move.
    

**Constraints:**

  * `n == grid.length == grid[i].length`
  * `3 <= n <= 7`
  * `0 <= grid[row][col] < n * n`
  * All integers in `grid` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2596_CheckKnightTourConfiguration_test.py`](../../../../../../test/python/matrix/lc_2596_check_knight_tour_configuration/Solution2596_CheckKnightTourConfiguration_test.py)

### 🐍 Python 1: 2 ms Beats 74.08% || with Indian Tadka || [CPP/JAVA/PY]   --code — [`Solution2596_CheckKnightTourConfiguration.py`](./Solution2596_CheckKnightTourConfiguration.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We just need to check consecutive cells in the visiting order.

If` 0 → (x0, y0)` and `1 → (x1, y1)`, check if `(x1, y1)` is a valid knight move from (x0, y0).

Repeat for all    $$ 0 ... n*n-2$$.

If any step breaks the knight move rule, answer is false.

**Approach**

<!-- Describe your approach to solving the problem. -->
1.  First check if `grid[0][0] == 0` (knight must start from top-left).

 2. Store coordinates of each number in an array pos[] such that ` pos[val] = {row, col}`.

3.  Iterate from i=0 to n*n-2:

    - Get (x, y) = pos[i] and (nx, ny) = pos[i+1].

    - Check if `abs(x - nx)` and `abs(y - ny)` forms a knight move:

    - `(abs(x - nx), abs(y - ny))` must be either (2, 1) or (1, 2).

4.  If all consecutive pairs satisfy knight move condition → return true, else false.

**Complexity**

- Time complexity:$$O(n^2)$$ → We scan the grid once to store positions and once to verify moves.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n^2)$$ → Extra array to store positions.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**INDIAN tADka :)**

- Soch lo aapke paas ek knight horse hai aur aapko usko poore chessboard pe ghumana hai.
grid matrix batata hai ki horse kis order me ghooma — 0 matlab pehla step (0,0) par, 1 dusra step, and so on till n*n-1.

- Aapka kaam hai check karna ki yeh sequence valid knight moves ka hai ya nahi.
- Knight ke moves yaad hai? "L-shape":

- 2 step ek direction me, phir 1 step doosre me.

- Agar har consecutive step ek valid knight move hai → return true, warna false.

_Explanation source: [original post](https://leetcode.com/problems/check-knight-tour-configuration/solutions/7177799/)_

```python
class Solution2596_CheckKnightTourConfiguration:
    def checkValidGrid(self, grid: List[List[int]]) -> bool:
        n = len(grid)
        if grid[0][0] != 0:
            return False

        # Store positions
        pos = [None] * (n*n)
        for i in range(n):
            for j in range(n):
                pos[grid[i][j]] = (i, j)

        # Validate moves
        for k in range(n*n - 1):
            x1, y1 = pos[k]
            x2, y2 = pos[k+1]
            dx, dy = abs(x1 - x2), abs(y1 - y2)
            if not ((dx == 2 and dy == 1) or (dx == 1 and dy == 2)):
                return False
        return True
```
