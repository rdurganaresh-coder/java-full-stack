[← Back to Matrices & Grids](../../README.md)

# 🧩 #1260 — Shift 2D Grid (Python)

## 📖 Problem Statement

Given a 2D `grid` of size `m x n` and an integer `k`. You need to shift the `grid` `k` times.

In one shift operation:

  * Element at `grid[i][j]` moves to `grid[i][j + 1]`.
  * Element at `grid[i][n - 1]` moves to `grid[i + 1][0]`.
  * Element at `grid[m - 1][n - 1]` moves to `grid[0][0]`.



Return the _2D grid_ after applying shift operation `k` times.

**Example 1:**

![](../java/images/lc_1260_shift_2d_grid_img1.png)
    
    
    **Input:** grid = [[1,2,3],[4,5,6],[7,8,9]], k = 1
    **Output:** [[9,1,2],[3,4,5],[6,7,8]]
    

**Example 2:**

![](../java/images/lc_1260_shift_2d_grid_img2.png)
    
    
    **Input:** grid = [[3,8,1,9],[19,7,2,5],[4,6,11,10],[12,0,21,13]], k = 4
    **Output:** [[12,0,21,13],[3,8,1,9],[19,7,2,5],[4,6,11,10]]
    

**Example 3:**
    
    
    **Input:** grid = [[1,2,3],[4,5,6],[7,8,9]], k = 9
    **Output:** [[1,2,3],[4,5,6],[7,8,9]]
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m <= 50`
  * `1 <= n <= 50`
  * `-1000 <= grid[i][j] <= 1000`
  * `0 <= k <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1260_Shift2dGrid_Approach1_test.py`](../../../../../../test/python/matrix/lc_1260_shift_2d_grid/Solution1260_Shift2dGrid_Approach1_test.py) · [`Solution1260_Shift2dGrid_Approach2_test.py`](../../../../../../test/python/matrix/lc_1260_shift_2d_grid/Solution1260_Shift2dGrid_Approach2_test.py) · [`Solution1260_Shift2dGrid_Approach3_test.py`](../../../../../../test/python/matrix/lc_1260_shift_2d_grid/Solution1260_Shift2dGrid_Approach3_test.py)

### 🐍 Python 1: In-place Rotation | 2D-1D Index Mapping | Beats 100% — [`Solution1260_Shift2dGrid_Approach1.py`](./Solution1260_Shift2dGrid_Approach1.py)

#### 📝 Explanation

---

**Example**

- Shift the $grid$ by $3$:

<div align=center>

</div>

> The $values$ are equal to the $\text{1D}~index$ for simplification.

---

**Index Mapping**

Let's recall how the $2D$ grid coordinates virtually maps into a $1D$ flattened array.

<div align=center>

</div>

To find the $linear~index$ from grid coordinate $(row, col)$, and $colsize$:

$$
\begin{aligned}~
index_{\text{1D}} = (row \times colsize) + col
\end{aligned}
$$

---

**In-place Shifting**

Requires <a href="https://leetcode.com/problems/rotate-array/solutions/7495460/clean-simple-beats-easy-to-understand-ef-z39i">189. Rotate Array</a> Intuition.

<div align=center>

</div>

The $shift(i,~j)$ function takes in $linear~index$ $i$, and $j$, then we swap their values.

The $indexes$ are remapped to $2D$ grid.

---

**Remapping 1D to 2D**

To find the $(row, col)$ from a $linear~index$:

$$
\begin{aligned}
row &= \left\lfloor \frac{index_{\text{1D}}}{colsize} \right\rfloor\\\\
col &= index_{\text{1D}}~~\%~~colsize

\end{aligned}
$$

Return the $shifted~grid$:

<div align=center>

</div>

---

**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)^*$

**⇧⇧ UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/shift-2d-grid/solutions/8408131/)_

```python
class Solution1260_Shift2dGrid_Approach1:
    def shiftGrid(self, grid: List[List[int]], k: int) -> List[List[int]]:
        if not k: return grid
        r, c = len(grid), len(grid[0])
        n = r * c
        k %= n
        if not k: return grid

        def shift(i, j):
            while i < j:
                grid[i // c][i % c], grid[j // c][j % c] = grid[j // c][j % c], grid[i // c][i % c]
                i += 1
                j -= 1

        shift(0, n - 1)
        shift(0, k - 1)
        shift(k, n - 1)

        return grid
```

### 🐍 Python 2: Matrix to 1D Index Mapping | Video solution available — [`Solution1260_Shift2dGrid_Approach2.py`](./Solution1260_Shift2dGrid_Approach2.py)

#### 📝 Explanation

**Intuition**

**steps**

1. observation:

our final answer is same as rotating 1d array k times in right direction and then filling elements back row-wise.
2. do we need to convert 2d => 1d => rotate => refill values ??
- no, instead of doing physical rotation we will do index mapping.
3. index mapping:
-

every row has n elements and lets say we are at (i,j). so number of rows before the current row are i and each row has n elements. so total elements before current row = i*n. position in current row = j
so 1d index = i*n+j.
4. index mapping of rotating k time: (index + k) %(total elements)
- total elements = m*n. so index after rotation = (index + k)% (m * n)
5. Convertig back to 2d
- new row = (index after rotation) / n
- new col = (index after rotation) % n
6. so (i,j) element will go to (new row, new col)
-

_Explanation source: [original post](https://leetcode.com/problems/shift-2d-grid/solutions/8408304/)_

```python
class Solution1260_Shift2dGrid_Approach2:
    def shiftGrid(self, grid: List[List[int]], k: int) -> List[List[int]]:
        m = len(grid)
        n = len(grid[0])

        total = m * n
        k %= total

        ans = [[0] * n for _ in range(m)]

        for i in range(m):
            for j in range(n):

                # index in 1D array (before rotation)
                oldIndex = i * n + j

                # index in 1D array (after rotation)
                newIndex = (oldIndex + k) % total

                # changing from 1D back to 2D
                newRow = newIndex // n
                newCol = newIndex % n

                ans[newRow][newCol] = grid[i][j]

        return ans
```

### 🐍 Python 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1260_Shift2dGrid_Approach3.py`](./Solution1260_Shift2dGrid_Approach3.py)

#### 📝 Explanation

---

**Approach**

I treated the entire grid as a flattened array without actually creating one.

Let:

* `m` = number of rows
* `n` = number of columns
* Total elements = `m * n`

Then I did the following:

1. Find the total number of elements.
2. Reduce `k` using modulo because shifting by the array size brings the grid back to its original state.
3. Create the answer grid with the same dimensions.
4. Visit every cell in the original grid.
5. Convert its `(row, column)` into a single 1D index.
6. Compute its new index after shifting:
   `newIndex = (oldIndex + k) % total`
7. Convert the new 1D index back into `(row, column)`.
8. Store the value at its new position.

This finishes the entire shift in one pass.

---

_Explanation source: [original post](https://leetcode.com/problems/shift-2d-grid/solutions/8408354/)_

```python
class Solution1260_Shift2dGrid_Approach3:
    def shiftGrid(self, grid: List[List[int]], k: int) -> List[List[int]]:

        m = len(grid)
        n = len(grid[0])

        total = m * n

        k %= total

        ans = [[0] * n for _ in range(m)]

        for i in range(m):
            for j in range(n):

                old_index = i * n + j

                new_index = (old_index + k) % total

                new_row = new_index // n
                new_col = new_index % n

                ans[new_row][new_col] = grid[i][j]

        return ans
```
