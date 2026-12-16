[← Back to Matrices & Grids](../../README.md)

# 🧩 #3548 — Equal Sum Grid Partition II (Python)

## 📖 Problem Statement

You are given an `m x n` matrix `grid` of positive integers. Your task is to determine if it is possible to make **either one horizontal or one vertical cut** on the grid such that:

  * Each of the two resulting sections formed by the cut is **non-empty**.
  * The sum of elements in both sections is **equal** , or can be made equal by discounting **at most** one single cell in total (from either section).
  * If a cell is discounted, the rest of the section must **remain connected**.



Return `true` if such a partition exists; otherwise, return `false`.

**Note:** A section is **connected** if every cell in it can be reached from any other cell by moving up, down, left, or right through other cells in the section.

**Example 1:**

**Input:** grid = [[1,4],[2,3]]

**Output:** true

**Explanation:**

![](../java/images/lc_3548_equal_sum_grid_partition_ii_img1.jpg)

  * A horizontal cut after the first row gives sums `1 + 4 = 5` and `2 + 3 = 5`, which are equal. Thus, the answer is `true`.



**Example 2:**

**Input:** grid = [[1,2],[3,4]]

**Output:** true

**Explanation:**

![](../java/images/lc_3548_equal_sum_grid_partition_ii_img2.png)

  * A vertical cut after the first column gives sums `1 + 3 = 4` and `2 + 4 = 6`.
  * By discounting 2 from the right section (`6 - 2 = 4`), both sections have equal sums and remain connected. Thus, the answer is `true`.



**Example 3:**

**Input:** grid = [[1,2,4],[2,3,5]]

**Output:** false

**Explanation:**

**![](../java/images/lc_3548_equal_sum_grid_partition_ii_img3.png)**

  * A horizontal cut after the first row gives `1 + 2 + 4 = 7` and `2 + 3 + 5 = 10`.
  * By discounting 3 from the bottom section (`10 - 3 = 7`), both sections have equal sums, but they do not remain connected as it splits the bottom section into two parts (`[2]` and `[5]`). Thus, the answer is `false`.



**Example 4:**

**Input:** grid = [[4,1,8],[3,2,6]]

**Output:** false

**Explanation:**

No valid cut exists, so the answer is `false`.

**Constraints:**

  * `1 <= m == grid.length <= 10^5`
  * `1 <= n == grid[i].length <= 10^5`
  * `2 <= m * n <= 10^5`
  * `1 <= grid[i][j] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3548_EqualSumGridPartitionIi_Approach1_test.py`](../../../../../../test/python/matrix/lc_3548_equal_sum_grid_partition_ii/Solution3548_EqualSumGridPartitionIi_Approach1_test.py) · [`Solution3548_EqualSumGridPartitionIi_Approach2_test.py`](../../../../../../test/python/matrix/lc_3548_equal_sum_grid_partition_ii/Solution3548_EqualSumGridPartitionIi_Approach2_test.py) · [`Solution3548_EqualSumGridPartitionIi_Approach3_test.py`](../../../../../../test/python/matrix/lc_3548_equal_sum_grid_partition_ii/Solution3548_EqualSumGridPartitionIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3548_EqualSumGridPartitionIi_Approach1.py`](./Solution3548_EqualSumGridPartitionIi_Approach1.py)

```python
class Solution3548_EqualSumGridPartitionIi_Approach1:
    def canPartitionGrid(self, grid: List[List[int]]) -> bool:
        total = 0
        m = len(grid)
        n = len(grid[0])
        for i in range(m):
            for j in range(n):
                total += grid[i][j]
        for _ in range(4):
            exist = set()
            exist.add(0)
            sum_val = 0
            m = len(grid)
            n = len(grid[0])
            if m < 2:
                grid = self.rotation(grid)
                continue
            if n == 1:
                for i in range(m - 1):
                    sum_val += grid[i][0]
                    tag = sum_val * 2 - total
                    if tag == 0 or tag == grid[0][0] or tag == grid[i][0]:
                        return True
                grid = self.rotation(grid)
                continue
            for i in range(m - 1):
                for j in range(n):
                    exist.add(grid[i][j])
                    sum_val += grid[i][j]
                tag = sum_val * 2 - total
                if i == 0:
                    if tag == 0 or tag == grid[0][0] or tag == grid[0][n - 1]:
                        return True
                    continue
                if tag in exist:
                    return True
            grid = self.rotation(grid)
        return False

    def rotation(self, grid: List[List[int]]) -> List[List[int]]:
        m = len(grid)
        n = len(grid[0])
        tmp = [[0] * m for _ in range(n)]
        for i in range(m):
            for j in range(n):
                tmp[j][m - 1 - i] = grid[i][j]
        return tmp
```

### 🐍 Python 2: solved using prefix sum and sweep line | video solution available — [`Solution3548_EqualSumGridPartitionIi_Approach2.py`](./Solution3548_EqualSumGridPartitionIi_Approach2.py)

#### 📝 Explanation

**Intuition**

steps:
1. first compute total sum, and store all elements in bottom map and right map
2. then we try all the possible cuts
3. in horizontal row, when move to next cut, we shift the row from bottom to top map
Update:
top sum, bottom map and top map
4. then check if top sum == bottom sum
5. if yes return true
6. else diff = abs(top sum - bottom sum)
7. now check which map has more sum and then try to remove diff from that map
8. make sure connectivity do not get affected when you remove an element
9. cases when connectivity is affected
10. if we have 1d arrays on one side of cut or we have only 1 element

**Using maps**

**Using arrays instead of maps (faster)**

_Explanation source: [original post](https://leetcode.com/problems/equal-sum-grid-partition-ii/solutions/7692950/)_

```python
class Solution3548_EqualSumGridPartitionIi_Approach2:
    def canPartitionGrid(self, grid):
        m, n = len(grid), len(grid[0])

        total = 0
        bottom = defaultdict(int)
        top = defaultdict(int)
        left = defaultdict(int)
        right = defaultdict(int)

        # Initialize bottom and right maps
        for row in grid:
            for x in row:
                total += x
                bottom[x] += 1
                right[x] += 1

        sumTop = 0

        # Horizontal cuts
        for i in range(m - 1):
            for j in range(n):
                val = grid[i][j]
                sumTop += val

                top[val] += 1
                bottom[val] -= 1

            sumBottom = total - sumTop

            if sumTop == sumBottom:
                return True

            diff = abs(sumTop - sumBottom)

            if sumTop > sumBottom:
                if self.check(top, grid, 0, i, 0, n - 1, diff):
                    return True
            else:
                if self.check(bottom, grid, i + 1, m - 1, 0, n - 1, diff):
                    return True

        sumLeft = 0

        # Vertical cuts
        for j in range(n - 1):
            for i in range(m):
                val = grid[i][j]
                sumLeft += val

                left[val] += 1
                right[val] -= 1

            sumRight = total - sumLeft

            if sumLeft == sumRight:
                return True

            diff = abs(sumLeft - sumRight)

            if sumLeft > sumRight:
                if self.check(left, grid, 0, m - 1, 0, j, diff):
                    return True
            else:
                if self.check(right, grid, 0, m - 1, j + 1, n - 1, diff):
                    return True

        return False

    def check(self, mp, grid, r1, r2, c1, c2, diff):
        rows = r2 - r1 + 1
        cols = c2 - c1 + 1

        # single cell
        if rows * cols == 1:
            return False

        # 1D row
        if rows == 1:
            return grid[r1][c1] == diff or grid[r1][c2] == diff

        # 1D column
        if cols == 1:
            return grid[r1][c1] == diff or grid[r2][c1] == diff

        return mp.get(diff, 0) > 0
```

### 🐍 Python 3: || ALL LANGUAGE SOLUTION || C++ / Java / Python / Rust / Go / JS / TS / C / C# / kotlin / Swift || — [`Solution3548_EqualSumGridPartitionIi_Approach3.py`](./Solution3548_EqualSumGridPartitionIi_Approach3.py)

#### 📝 Explanation

**If this solution helped you, please consider upvoting.**

**Have a nice day.**

_Explanation source: [original post](https://leetcode.com/problems/equal-sum-grid-partition-ii/solutions/7693945/)_

```python
import collections

class Solution3548_EqualSumGridPartitionIi_Approach3:
    def canPartitionGrid(self, grid: List[List[int]]) -> bool:
        n = len(grid)
        m = len(grid[0])

        pref_row = [0] * n
        pref_col = [0] * m
        mp = collections.defaultdict(list)

        for i in range(n):
            row_sum = 0
            for j in range(m):
                val = grid[i][j]
                row_sum += val
                mp[val].append((i, j))
            pref_row[i] = row_sum + (pref_row[i-1] if i > 0 else 0)

        for j in range(m):
            col_sum = 0
            for i in range(n):
                col_sum += grid[i][j]
            pref_col[j] = col_sum + (pref_col[j-1] if j > 0 else 0)

        total = pref_row[-1]

        def can_remove(r1, c1, r2, c2, i, j):
            rows = r2 - r1 + 1
            cols = c2 - c1 + 1
            if rows * cols == 1: return False
            if rows == 1: return j == c1 or j == c2
            if cols == 1: return i == r1 or i == r2
            return True

        for i in range(n - 1):
            top = pref_row[i]
            bottom = total - top
            if top == bottom: return True

            diff = abs(top - bottom)
            if diff in mp:
                if top > bottom:
                    for x, y in mp[diff]:
                        if x <= i and can_remove(0, 0, i, m - 1, x, y):
                            return True
                else:
                    for x, y in mp[diff]:
                        if x > i and can_remove(i + 1, 0, n - 1, m - 1, x, y):
                            return True

        for j in range(m - 1):
            left = pref_col[j]
            right = total - left
            if left == right: return True

            diff = abs(left - right)
            if diff in mp:
                if left > right:
                    for x, y in mp[diff]:
                        if y <= j and can_remove(0, 0, n - 1, j, x, y):
                            return True
                else:
                    for x, y in mp[diff]:
                        if y > j and can_remove(0, j + 1, n - 1, m - 1, x, y):
                            return True

        return False
```
