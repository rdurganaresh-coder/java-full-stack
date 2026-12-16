[← Back to Matrices & Grids](../../README.md)

# 🧩 #2132 — Stamping the Grid (Python)

## 📖 Problem Statement

You are given an `m x n` binary matrix `grid` where each cell is either `0` (empty) or `1` (occupied).

You are then given stamps of size `stampHeight x stampWidth`. We want to fit the stamps such that they follow the given **restrictions** and **requirements** :

  1. Cover all the **empty** cells.
  2. Do not cover any of the **occupied** cells.
  3. We can put as **many** stamps as we want.
  4. Stamps can **overlap** with each other.
  5. Stamps are not allowed to be **rotated**.
  6. Stamps must stay completely **inside** the grid.



Return `true` _if it is possible to fit the stamps while following the given restrictions and requirements. Otherwise, return_ `false`.

**Example 1:**

![](../java/images/lc_2132_stamping_the_grid_img1.png)
    
    
    **Input:** grid = [[1,0,0,0],[1,0,0,0],[1,0,0,0],[1,0,0,0],[1,0,0,0]], stampHeight = 4, stampWidth = 3
    **Output:** true
    **Explanation:** We have two overlapping stamps (labeled 1 and 2 in the image) that are able to cover all the empty cells.
    

**Example 2:**

![](../java/images/lc_2132_stamping_the_grid_img2.png)
    
    
    **Input:** grid = [[1,0,0,0],[0,1,0,0],[0,0,1,0],[0,0,0,1]], stampHeight = 2, stampWidth = 2 
    **Output:** false 
    **Explanation:** There is no way to fit the stamps onto all the empty cells without the stamps going outside the grid.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[r].length`
  * `1 <= m, n <= 10^5`
  * `1 <= m * n <= 2 * 10^5`
  * `grid[r][c]` is either `0` or `1`.
  * `1 <= stampHeight, stampWidth <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2132_StampingTheGrid_Approach1_test.py`](../../../../../../test/python/matrix/lc_2132_stamping_the_grid/Solution2132_StampingTheGrid_Approach1_test.py) · [`Solution2132_StampingTheGrid_Approach2_test.py`](../../../../../../test/python/matrix/lc_2132_stamping_the_grid/Solution2132_StampingTheGrid_Approach2_test.py) · [`Solution2132_StampingTheGrid_Approach3_test.py`](../../../../../../test/python/matrix/lc_2132_stamping_the_grid/Solution2132_StampingTheGrid_Approach3_test.py)

### 🐍 Python 1: Stamping the Grid — Prefix Sum & Grid Coverage Validation Optimization. — [`Solution2132_StampingTheGrid_Approach1.py`](./Solution2132_StampingTheGrid_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/stamping-the-grid/solutions/8157185/)_

```python
class Solution2132_StampingTheGrid_Approach1:
    def possibleToStamp(self, grid: List[List[int]], stampHeight: int, stampWidth: int) -> bool:
        m, n = len(grid),len(grid[0])
        H,W = stampHeight,stampWidth

        # Build Prefix sums
        ps = [[0] * (n+1) for _ in range(m+1)]
        for i in range(m):
            for j in range(n):
                ps[i+1][j+1] = ps[i][j+1] + ps[i+1][j] - ps[i][j] + grid[i][j]

                # Difference Array
        diff = [[0] * (n+1) for _ in range(m+1)]
        for i in range(m - H + 1):
            for j in range(n - W + 1):
                total = ps[i+H][j + W] - ps[i][j + W] - ps[i + H][j] + ps[i][j]
                if total == 0:
                    diff[i][j] += 1
                    diff[i+H][j] -= 1
                    diff[i][j+W] -= 1
                    diff[i+H][j+W] += 1
        #  Reconstruct coverage
        for i in range(m):
            for j in range(n):
                if i > 0: diff[i][j] += diff[i-1][j]
                if j > 0: diff[i][j] += diff[i][j-1]
                if i > 0 and j > 0: diff[i][j] -= diff[i-1][j-1]

        #  Check validity
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 0 and diff[i][j] <= 0:
                    return False
        return True
```

### 🐍 Python 2: Efficient Grid Stamping Using Monotonic Stack + Prefix Zeros | O(m·n) | Python — [`Solution2132_StampingTheGrid_Approach2.py`](./Solution2132_StampingTheGrid_Approach2.py)

#### 📝 Explanation

**Intuition**

The key observation is that a stamp can only be placed on a rectangle that is **entirely composed of zeros**.
So instead of trying all possible stamp placements directly, we want an efficient way to detect, for every cell, whether there exists a valid `stampHeight × stampWidth` all-zero rectangle that *covers* it.

To do this, we decompose the problem:
- Horizontally: track how many consecutive zeros extend to the left of each cell.
- Vertically: track how many consecutive zero rows can form a valid height.
- Combine both using a monotonic stack to efficiently validate rectangles.

Finally, once we mark all cells where a stamp **can end**, we propagate this information backward to ensure that every zero cell is actually covered by some stamp.

---

**Approach**

1. **Precompute consecutive zeros to the left**
   Build a matrix `left_zeros[i][j]` that stores how many consecutive zeros end at `(i, j)` horizontally.

2. **Scan column by column using a monotonic stack**
   For each column `j` (starting from `stampWidth - 1`):
   - Traverse rows top to bottom.
   - Maintain a stack of row indices with increasing `left_zeros` values.
   - Track consecutive vertical zeros (`height_zeros`).
   - When `height_zeros >= stampHeight`, check if the smallest width in the last `stampHeight` rows is at least `stampWidth`.
   - If so, mark `stamps[i][j] = True`, meaning a stamp can end at `(i, j)`.

3. **Vertical propagation**
   A stamp ending at row `i` also covers rows above it.
   Sweep each column bottom-up and mark cells as covered if they fall within a valid stamp height.

4. **Horizontal validation**
   For each row, sweep right-to-left to ensure every zero cell is covered by at least one valid stamp width.
   If any zero cell is not covered, return `False`.

5. **If all zero cells are covered**, return `True`.

---

**Complexity**

- **Time complexity:**
  $$O(m \cdot n)$$
  Each cell is processed a constant number of times, and stack operations are amortized \(O(1)\).

- **Space complexity:**
  $$O(m \cdot n)$$
  For the `left_zeros` and `stamps` matrices, plus auxiliary stacks.

---

_Explanation source: [original post](https://leetcode.com/problems/stamping-the-grid/solutions/7448560/)_

```python
class Solution2132_StampingTheGrid_Approach2:
    def get_left_zeros(self, grid: List[List[int]]) -> List[int]:
        m, n = len(grid), len(grid[0])
        left_zeros = [[0] * n for _ in range(m)]

        for i in range(m):
            left_zeros[i][0] = grid[i][0] ^ 1

        for i in range(m):
            for j in range(1, n):
                left_zeros[i][j] = (left_zeros[i][j-1] + 1) * (not grid[i][j])

        return left_zeros

    def insert_to_stack(self, stack: deque, left_zeros: List[List[int]], col: int, i: int) -> None:
        while len(stack) > 0 and left_zeros[stack[-1]][col] >= left_zeros[i][col]:
            stack.pop()
        stack.append(i)

    def fill_last_stamps_col(self, stamps: List[List[bool]], stampHeight: int) -> None:
        m, n = len(stamps), len(stamps[0])

        for j in range(n):
            last_start = m * stampHeight
            for i in range(m - 1, -1, -1):
                if stamps[i][j]:
                    last_start = i
                elif last_start - i < stampHeight:
                    stamps[i][j] = True

    def possibleToStamp(self, grid: List[List[int]], stampHeight: int, stampWidth: int) -> bool:
        m, n = len(grid), len(grid[0])
        left_zeros = self.get_left_zeros(grid)

        stack = deque()
        height_zeros = 0
        stamps = [[False] * n for _ in range(m)]
        for j in range(stampWidth - 1, n):
            for i in range(m):
                self.insert_to_stack(stack, left_zeros, j, i)
                height_zeros = (height_zeros + 1) * (grid[i][j] ^ 1)
                if height_zeros < stampHeight:
                    continue

                while stack[0] <= i - stampHeight:
                    stack.popleft()
                if left_zeros[stack[0]][j] >= stampWidth:
                    stamps[i][j] = True

            height_zeros = 0
            stack = deque()

        self.fill_last_stamps_col(stamps, stampHeight)

        for i in range(m):
            last_start = n * stampWidth
            for j in range(n - 1, -1, -1):
                if stamps[i][j]:
                    last_start = j
                elif last_start - j >= stampWidth and not grid[i][j]:
                    return False

        return True
```

### 🐍 Python 3: My Solution  — [`Solution2132_StampingTheGrid_Approach3.py`](./Solution2132_StampingTheGrid_Approach3.py)

#### 📝 Explanation

**Complexity**

Prefix sum build	O(m × n)
Marking stamps	O(m × n)
Validation	O(m × n)
Total	✅ O(m × n)

_Explanation source: [original post](https://leetcode.com/problems/stamping-the-grid/solutions/6739507/)_

```python
class Solution2132_StampingTheGrid_Approach3:
    def calculate_prefix_sum(self,grid):
        m, n = len(grid), len(grid[0])
        psum = [[0] * n for _ in range(m)]

        for i in range(m):
            for j in range(n):
                psum[i][j] = grid[i][j]
                if i > 0:
                    psum[i][j] += psum[i - 1][j]
                if j > 0:
                    psum[i][j] += psum[i][j - 1]
                if i > 0 and j > 0:
                    psum[i][j] -= psum[i - 1][j - 1]

        return psum

    def sum_region(self,psum, r1, c1, r2, c2):
        res = psum[r2][c2]
        if r1 > 0:
            res -= psum[r1 - 1][c2]
        if c1 > 0:
            res -= psum[r2][c1 - 1]
        if r1 > 0 and c1 > 0:
            res += psum[r1 - 1][c1 - 1]
        return res

    def possibleToStamp(self,grid, stampHeight, stampWidth):
        m, n = len(grid), len(grid[0])
        psum = self.calculate_prefix_sum(grid)

        # Step 1: Mark valid bottom-right corners where stamp can be placed
        marks = [[0] * n for _ in range(m)]
        for i in range(m - stampHeight + 1):
            for j in range(n - stampWidth + 1):
                r1, c1 = i, j
                r2, c2 = i + stampHeight - 1, j + stampWidth - 1
                if self.sum_region(psum, r1, c1, r2, c2) == 0:
                     marks[r2][c2] = 1  # ✅ top-left, not bottom-right

        # Step 2: Build prefix sum of marks
        cover = self.calculate_prefix_sum(marks)

        # Step 3: Check if every zero cell is covered by at least one stamp
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 0:
                    r1 = i
                    c1 = j
                    r2 = min(m-1, i + stampHeight - 1)
                    c2 = min(n-1, j + stampWidth - 1)
                    if self.sum_region(cover, r1, c1, r2, c2) == 0:
                        return False

        return True
```
