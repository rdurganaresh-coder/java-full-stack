[← Back to Matrices & Grids](../../README.md)

# 🧩 #3242 — Design Neighbor Sum Service (Python)

## 📖 Problem Statement

You are given a `n x n` 2D array `grid` containing **distinct** elements in the range `[0, n^2 - 1]`.

Implement the `NeighborSum` class:

  * `NeighborSum(int [][]grid)` initializes the object.
  * `int adjacentSum(int value)` returns the **sum** of elements which are adjacent neighbors of `value`, that is either to the top, left, right, or bottom of `value` in `grid`.
  * `int diagonalSum(int value)` returns the **sum** of elements which are diagonal neighbors of `value`, that is either to the top-left, top-right, bottom-left, or bottom-right of `value` in `grid`.



![](../java/images/lc_3242_design_neighbor_sum_service_img1.png)

**Example 1:**

**Input:**

["NeighborSum", "adjacentSum", "adjacentSum", "diagonalSum", "diagonalSum"]

[[[[0, 1, 2], [3, 4, 5], [6, 7, 8]]], [1], [4], [4], [8]]

**Output:** [null, 6, 16, 16, 4]

**Explanation:**

**![](../java/images/lc_3242_design_neighbor_sum_service_img2.png)**

  * The adjacent neighbors of 1 are 0, 2, and 4.
  * The adjacent neighbors of 4 are 1, 3, 5, and 7.
  * The diagonal neighbors of 4 are 0, 2, 6, and 8.
  * The diagonal neighbor of 8 is 4.



**Example 2:**

**Input:**

["NeighborSum", "adjacentSum", "diagonalSum"]

[[[[1, 2, 0, 3], [4, 7, 15, 6], [8, 9, 10, 11], [12, 13, 14, 5]]], [15], [9]]

**Output:** [null, 23, 45]

**Explanation:**

**![](../java/images/lc_3242_design_neighbor_sum_service_img3.png)**

  * The adjacent neighbors of 15 are 0, 10, 7, and 6.
  * The diagonal neighbors of 9 are 4, 12, 14, and 15.



**Constraints:**

  * `3 <= n == grid.length == grid[0].length <= 10`
  * `0 <= grid[i][j] <= n^2 - 1`
  * All `grid[i][j]` are distinct.
  * `value` in `adjacentSum` and `diagonalSum` will be in the range `[0, n^2 - 1]`.
  * At most `2 * n^2` calls will be made to `adjacentSum` and `diagonalSum`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3242_DesignNeighborSumService_Approach1_test.py`](../../../../../../test/python/matrix/lc_3242_design_neighbor_sum_service/Solution3242_DesignNeighborSumService_Approach1_test.py) · [`Solution3242_DesignNeighborSumService_Approach2_test.py`](../../../../../../test/python/matrix/lc_3242_design_neighbor_sum_service/Solution3242_DesignNeighborSumService_Approach2_test.py)

### 🐍 Python 1: Matrix Intelligence: Designing a Smart NeighborSum Grid Analyzer — [`Solution3242_DesignNeighborSumService_Approach1.py`](./Solution3242_DesignNeighborSumService_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are given a **square grid** (matrix) of integers.
We need to design a class `NeighborSum` that supports two operations for any given `value` present in the grid:

1. `adjacentSum(value)` → Returns the **sum of values** that are **directly adjacent (up, down, left, right)** to the given value’s position.
2. `diagonalSum(value)` → Returns the **sum of values** that are **diagonally adjacent** to the given value’s position.

**Approach**

<!-- Describe your approach to solving the problem. -->
- During initialization, we store every element’s **(row, column)** position inside a dictionary called `positions`.
- This allows **O(1)** lookup of the position for any given value.

**Step 2: Computing Adjacent Sum**

For a given value, we:

Retrieve its position `(i, j)` from the dictionary.

- Define the 4 possible adjacent directions:

Add up all valid neighbor values that lie within the grid boundaries.

**Step 3: Computing Diagonal Sum**

Similarly, for diagonals we consider `4 diagonal directions`:

- Then, sum all valid ones.
**Example**

For value = 5, position is (1,1).

Adjacent cells: 2, 4, 6, 8 → Sum = 20

Diagonal cells: 1, 3, 7, 9 → Sum = 20

**Complexity**

| Operation       | Time Complexity | Space Complexity | Explanation                |
| --------------- | --------------- | ---------------- | -------------------------- |
| `__init__`      | O(n²)           | O(n²)            | Build position map         |
| `adjacentSum()` | O(1)            | O(1)             | Constant number of lookups |
| `diagonalSum()` | O(1)            | O(1)             | Constant number of lookups |

**Up vote Dude!**

_Explanation source: [original post](https://leetcode.com/problems/design-neighbor-sum-service/solutions/7292088/)_

```python
class NeighborSum:

    def __init__(self, grid: List[List[int]]):
        self.grid = grid
        self.length = len(grid)
        self.positions = {grid[i][j] :(i,j) for i in range(self.length) for j in range(self.length) }

    def adjacentSum(self, value: int) -> int:
        result = 0
        i,j = self.positions[value]
        track = [[i+1,j],[i-1,j],[i,j+1],[i,j-1]]
        for x,y in track:
            if 0<=x<self.length and 0<=y<self.length:
                result+=self.grid[x][y]
        return result

    def diagonalSum(self, value: int) -> int:
        i,j = self.positions[value]
        track = [[i-1,j-1],[i+1,j+1],[i-1,j+1],[i+1,j-1]]
        result = 0
        for x,y in track:
            if 0<=x<self.length and 0<=y<self.length:
                result+=self.grid[x][y]
        return result
```

### 🐍 Python 2: Simple Python Solution - Beats 100% — [`Solution3242_DesignNeighborSumService_Approach2.py`](./Solution3242_DesignNeighborSumService_Approach2.py)

```python
class NeighborSum:

    def __init__(self, grid: list[list[int]]):
        self.grid = grid
        from collections import defaultdict
        self.coords = defaultdict(list)
        rowId = 0
        for row in grid:
            for val in row:
                self.coords[val] = [rowId,row.index(val)]
            rowId += 1


    def adjacentSum(self, value: int) -> int:
        Sum = 0
        valCoords = self.coords[value]
        if valCoords[0] > 0: #up
            Sum += self.grid[valCoords[0]-1][valCoords[1]]
        if valCoords[0] < len(self.grid)-1:#down
            Sum += self.grid[valCoords[0]+1][valCoords[1]]
        if valCoords[1] > 0: #left
            Sum += self.grid[valCoords[0]][valCoords[1]-1]
        if valCoords[1] < len(self.grid)-1: #right
            Sum += self.grid[valCoords[0]][valCoords[1]+1]
        return Sum

    def diagonalSum(self, value: int) -> int:
        Sum = 0
        valCoords = self.coords[value]
        if valCoords[0] > 0 and valCoords[1] > 0: #up left
            Sum += self.grid[valCoords[0]-1][valCoords[1]-1]
        if valCoords[0] > 0 and valCoords[1] < len(self.grid)-1:#up right
            Sum += self.grid[valCoords[0]-1][valCoords[1]+1]
        if valCoords[0] < len(self.grid)-1 and valCoords[1] > 0: #down left
            Sum += self.grid[valCoords[0]+1][valCoords[1]-1]
        if valCoords[0] < len(self.grid)-1 and valCoords[1] < len(self.grid)-1: #down right
            Sum += self.grid[valCoords[0]+1][valCoords[1]+1]
        return Sum
```
