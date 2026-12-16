[← Back to Matrices & Grids](../../README.md)

# 🧩 #3537 — Fill a Special Grid (Python)

## 📖 Problem Statement

You are given a non-negative integer `n` representing a `2^n x 2^n` grid. You must fill the grid with integers from 0 to `2^2n - 1` to make it **special**. A grid is **special** if it satisfies **all** the following conditions:

  * All numbers in the top-right quadrant are smaller than those in the bottom-right quadrant.
  * All numbers in the bottom-right quadrant are smaller than those in the bottom-left quadrant.
  * All numbers in the bottom-left quadrant are smaller than those in the top-left quadrant.
  * Each of its quadrants is also a special grid.



Return the **special** `2^n x 2^n` grid.

**Note** : Any 1x1 grid is special.

**Example 1:**

**Input:** n = 0

**Output:** [[0]]

**Explanation:**

The only number that can be placed is 0, and there is only one possible position in the grid.

**Example 2:**

**Input:** n = 1

**Output:** [[3,0],[2,1]]

**Explanation:**

The numbers in each quadrant are:

  * Top-right: 0
  * Bottom-right: 1
  * Bottom-left: 2
  * Top-left: 3



Since `0 < 1 < 2 < 3`, this satisfies the given constraints.

**Example 3:**

**Input:** n = 2

**Output:** [[15,12,3,0],[14,13,2,1],[11,8,7,4],[10,9,6,5]]

**Explanation:**

![](../java/images/lc_3537_fill_a_special_grid_img1.png)

The numbers in each quadrant are:

  * Top-right: 3, 0, 2, 1
  * Bottom-right: 7, 4, 6, 5
  * Bottom-left: 11, 8, 10, 9
  * Top-left: 15, 12, 14, 13
  * `max(3, 0, 2, 1) < min(7, 4, 6, 5)`
  * `max(7, 4, 6, 5) < min(11, 8, 10, 9)`
  * `max(11, 8, 10, 9) < min(15, 12, 14, 13)`



This satisfies the first three requirements. Additionally, each quadrant is also a special grid. Thus, this is a special grid.

**Constraints:**

  * `0 <= n <= 10`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3537_FillASpecialGrid_Approach1_test.py`](../../../../../../test/python/matrix/lc_3537_fill_a_special_grid/Solution3537_FillASpecialGrid_Approach1_test.py) · [`Solution3537_FillASpecialGrid_Approach2_test.py`](../../../../../../test/python/matrix/lc_3537_fill_a_special_grid/Solution3537_FillASpecialGrid_Approach2_test.py) · [`Solution3537_FillASpecialGrid_Approach3_test.py`](../../../../../../test/python/matrix/lc_3537_fill_a_special_grid/Solution3537_FillASpecialGrid_Approach3_test.py)

### 🐍 Python 1: Divide and Conquer | C++, Python, Java — [`Solution3537_FillASpecialGrid_Approach1.py`](./Solution3537_FillASpecialGrid_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
We can use a divide and conquer approach to solve. The problem requires a special grid to basically always be increasing in a spiral direction from `top-right -> bottom-right -> bottom-left -> top-left`. If we recursively solve each each quadrant while using a global counter from zero we can fill the grid will maintaining the special property. We would just need to ensure our recursive calls are in the correct order.
**Complexity**

- Time complexity: $$O(2^n * 2^n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(2^n * 2^n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/fill-a-special-grid/solutions/6712423/)_

```python
class Solution3537_FillASpecialGrid_Approach1:
    def specialGrid(self, N: int) -> List[List[int]]:
        size = 1 << N
        grid = [[0] * size for _ in range(size)]
        val = 0

        def solve(rowStart, rowEnd, colStart, colEnd):
            nonlocal val
            sz = rowEnd - rowStart
            if sz == 1:
                grid[rowStart][colStart] = val
                val += 1
                return
            midRow = rowStart + sz // 2
            midCol = colStart + sz // 2

            solve(rowStart, midRow, midCol, colEnd) # top right
            solve(midRow, rowEnd, midCol, colEnd) # bottom right
            solve(midRow, rowEnd, colStart, midCol) # bottom left
            solve(rowStart, midRow, colStart, midCol) # top left

        solve(0, size, 0, size)
        return grid
```

### 🐍 Python 2: Simple ✅| Easy to understand❤️| Detailed Approach — [`Solution3537_FillASpecialGrid_Approach2.py`](./Solution3537_FillASpecialGrid_Approach2.py)

#### 📝 Explanation

**Intuition**

We need to create a `2^N x 2^N` grid where:

* The grid is divided into four quadrants (Q0, Q1, Q2, Q3).

* The values must satisfy: `Q1 < Q2 < Q3 < Q0`.
* Each quadrant is recursively a special grid.

**Approach**

1. **Divide the grid** into 4 smaller quadrants.
2. **Logic for the q0, q1, q2, q3 value**:
   - Q0: Largest values, so the offset is `offset + 3 * blockSize`.

   - Q1: Smallest values, so the offset is `offset`.

   - Q2: Medium values, so the offset is `offset + blockSize`.

   - Q3: Second-largest values, so the offset is `offset + 2 * blockSize`.
2. **Recursively fill each quadrant**:

   * Start with Q0 (largest) and fill each quadrant with a specific range of numbers.
3. **Base case**: When size is 1, place the value at the given position.

---
**Time Complexity**

* $$O(4^N)$$ (Exponential growth with N, due to recursive quadrant filling).

**Space Complexity**

* $$(4^N)$$ due to storing the entire grid.

**Edge Case**

* For `N = 0`, the grid is `1x1`, which is trivially special.

_Explanation source: [original post](https://leetcode.com/problems/fill-a-special-grid/solutions/6712429/)_

```python
class Solution3537_FillASpecialGrid_Approach2:
    def __init__(self):
        self.grid = []

    def fillGrid(self, x, y, size, offset):
        if size == 1:
            self.grid[x][y] = offset
            return

        half = size // 2
        blockSize = half * half

        self.fillGrid(x, y, half, offset + 3 * blockSize)          # Q0
        self.fillGrid(x, y + half, half, offset)                    # Q1
        self.fillGrid(x + half, y + half, half, offset + blockSize) # Q2
        self.fillGrid(x + half, y, half, offset + 2 * blockSize)   # Q3

    def specialGrid(self, N: int) -> List[List[int]]:
        size = 1 << N  # 2^N
        self.grid = [[0] * size for _ in range(size)]  # Initialize the grid with 0s
        self.fillGrid(0, 0, size, 0)
        return self.grid
```

### 🐍 Python 3: Python3 ||  array & concat  || T/S: 99% / 31% — [`Solution3537_FillASpecialGrid_Approach3.py`](./Solution3537_FillASpecialGrid_Approach3.py)

#### 📝 Explanation

1. We use recursion to determine `upRght`, the upper right quadrant. The base case is n = 0, which puts us in the cell in the upper right corner of the grid, which is zero for all *n*.

1. We increment each element `upRght` to determine `dnRght`, each element `dnRght` to determine `upLeft` and each element `upLeft` to determine `upLeft`.
2. We use the *array* and *concat* features from *Numpy* to efficiently create and splice these four subarrays to determine the next-level array.

I could be wrong, but I think that time complexity is *O*(4^*N*) and space complexity is *O*(4^*N*), in which *N* ~ `n`.

_Explanation source: [original post](https://leetcode.com/problems/fill-a-special-grid/solutions/6714825/)_

```python
from numpy import array, concatenate as concat

class Solution3537_FillASpecialGrid_Approach3:
    def specialGrid(self, n: int) -> List[List[int]]:

        def dfs(n: int, incr: int)-> array:

            if n == 0:
                return array([[0]])

            n-= 1
            incr//= 4

            upRght = dfs(n, incr)
            dnRght = upRght + incr
            dnLeft = dnRght + incr
            upLeft = dnLeft + incr

            return concat((concat((upLeft, upRght), axis = 1),
                           concat((dnLeft, dnRght), axis = 1)))


        return dfs(n, 1 << (2*n)).tolist()
```
