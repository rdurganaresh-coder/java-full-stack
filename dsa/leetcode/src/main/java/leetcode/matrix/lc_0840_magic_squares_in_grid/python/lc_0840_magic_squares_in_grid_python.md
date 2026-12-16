[← Back to Matrices & Grids](../../README.md)

# 🧩 #840 — Magic Squares In Grid (Python)

## 📖 Problem Statement

A `3 x 3` **magic square** is a `3 x 3` grid filled with distinct numbers **from** 1**to** 9 such that each row, column, and both diagonals all have the same sum.

Given a `row x col` `grid` of integers, how many `3 x 3` magic square subgrids are there?

Note: while a magic square can only contain numbers from 1 to 9, `grid` may contain numbers up to 15.

**Example 1:**

![](../java/images/lc_0840_magic_squares_in_grid_img1.jpg)
    
    
    **Input:** grid = [[4,3,8,4],[9,5,1,9],[2,7,6,2]]
    **Output:** 1
    **Explanation:**
    The following subgrid is a 3 x 3 magic square:
    ![](../java/images/lc_0840_magic_squares_in_grid_img2.jpg)
    while this one is not:
    ![](../java/images/lc_0840_magic_squares_in_grid_img3.jpg)
    In total, there is only one magic square inside the given grid.
    

**Example 2:**
    
    
    **Input:** grid = [[8]]
    **Output:** 0
    

**Constraints:**

  * `row == grid.length`
  * `col == grid[i].length`
  * `1 <= row, col <= 10`
  * `0 <= grid[i][j] <= 15`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0840_MagicSquaresInGrid_Approach1_test.py`](../../../../../../test/python/matrix/lc_0840_magic_squares_in_grid/Solution0840_MagicSquaresInGrid_Approach1_test.py) · [`Solution0840_MagicSquaresInGrid_Approach2_test.py`](../../../../../../test/python/matrix/lc_0840_magic_squares_in_grid/Solution0840_MagicSquaresInGrid_Approach2_test.py) · [`Solution0840_MagicSquaresInGrid_Approach3_test.py`](../../../../../../test/python/matrix/lc_0840_magic_squares_in_grid/Solution0840_MagicSquaresInGrid_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0840_MagicSquaresInGrid_Approach1.py`](./Solution0840_MagicSquaresInGrid_Approach1.py)

```python
class Solution0840_MagicSquaresInGrid_Approach1:
    def numMagicSquaresInside(self, grid: List[List[int]]) -> int:
        ans = 0
        m = len(grid)
        n = len(grid[0])
        for row in range(m - 2):
            for col in range(n - 2):
                if self._isMagicSquare(grid, row, col):
                    ans += 1
        return ans

    def _isMagicSquare(self, grid, row, col):
        seen = [False] * 10
        for i in range(3):
            for j in range(3):
                num = grid[row + i][col + j]
                if num < 1 or num > 9:
                    return False
                if seen[num]:
                    return False
                seen[num] = True

        # Check if diagonal sums are the same
        diagonal1 = (
            grid[row][col] + grid[row + 1][col + 1] + grid[row + 2][col + 2]
        )
        diagonal2 = (
            grid[row + 2][col] + grid[row + 1][col + 1] + grid[row][col + 2]
        )

        if diagonal1 != diagonal2:
            return False

        # Check if all row sums are the same as the diagonal sums
        row1 = grid[row][col] + grid[row][col + 1] + grid[row][col + 2]
        row2 = (
            grid[row + 1][col] + grid[row + 1][col + 1] + grid[row + 1][col + 2]
        )
        row3 = (
            grid[row + 2][col] + grid[row + 2][col + 1] + grid[row + 2][col + 2]
        )

        if not (row1 == diagonal1 and row2 == diagonal1 and row3 == diagonal1):
            return False

        # Check if all column sums are the same as the diagonal sums
        col1 = grid[row][col] + grid[row + 1][col] + grid[row + 2][col]
        col2 = (
            grid[row][col + 1] + grid[row + 1][col + 1] + grid[row + 2][col + 1]
        )
        col3 = (
            grid[row][col + 2] + grid[row + 1][col + 2] + grid[row + 2][col + 2]
        )

        if not (col1 == diagonal1 and col2 == diagonal1 and col3 == diagonal1):
            return False

        return True
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0840_MagicSquaresInGrid_Approach2.py`](./Solution0840_MagicSquaresInGrid_Approach2.py)

```python
class Solution0840_MagicSquaresInGrid_Approach2:
    def numMagicSquaresInside(self, grid: List[List[int]]) -> int:
        ans = 0
        m = len(grid)
        n = len(grid[0])
        for row in range(m - 2):
            for col in range(n - 2):
                if self._isMagicSquare(grid, row, col):
                    ans += 1
        return ans

    def _isMagicSquare(self, grid, row, col):
        # The sequences are each repeated twice to account for
        # the different possible starting points of the sequence
        # in the magic square
        sequence = "2943816729438167"
        sequenceReversed = "7618349276183492"

        border = []
        # Flattened indices for bordering elements of 3x3 grid
        borderIndices = [0, 1, 2, 5, 8, 7, 6, 3]
        for i in borderIndices:
            num = grid[row + i // 3][col + (i % 3)]
            border.append(str(num))

        borderConverted = "".join(border)

        # Make sure the sequence starts at one of the corners
        return (
            grid[row][col] % 2 == 0
            and (
                sequence.find(borderConverted) != -1
                or sequenceReversed.find(borderConverted) != -1
            )
            and grid[row + 1][col + 1] == 5
        )
```

### 🐍 Python 3: || ALL LANGUAGE SOLUTION || C++ / Java / Python / Rust / Go / JS / TS / C / C# / kotlin / Swift || — [`Solution0840_MagicSquaresInGrid_Approach3.py`](./Solution0840_MagicSquaresInGrid_Approach3.py)

#### 📝 Explanation

**If this solution helped you, please consider upvoting.**

**Have a nice day.**

_Explanation source: [original post](https://leetcode.com/problems/magic-squares-in-grid/solutions/7449417/)_

```python
class Solution0840_MagicSquaresInGrid_Approach3(object):
    def numMagicSquaresInside(self, grid):
        r, c = len(grid), len(grid[0])
        if r < 3 or c < 3:
            return 0

        ans = 0
        for i in range(r - 2):
            for j in range(c - 2):
                used = [False] * 10
                ok = True

                for x in range(3):
                    for y in range(3):
                        v = grid[i + x][j + y]
                        if v < 1 or v > 9 or used[v]:
                            ok = False
                            break
                        used[v] = True
                    if not ok:
                        break
                if not ok:
                    continue

                s = grid[i][j] + grid[i][j+1] + grid[i][j+2]
                for x in range(3):
                    if grid[i+x][j] + grid[i+x][j+1] + grid[i+x][j+2] != s:
                        ok = False
                for y in range(3):
                    if grid[i][j+y] + grid[i+1][j+y] + grid[i+2][j+y] != s:
                        ok = False
                if grid[i][j] + grid[i+1][j+1] + grid[i+2][j+2] != s:
                    ok = False
                if grid[i][j+2] + grid[i+1][j+1] + grid[i+2][j] != s:
                    ok = False

                if ok:
                    ans += 1

        return ans
```
