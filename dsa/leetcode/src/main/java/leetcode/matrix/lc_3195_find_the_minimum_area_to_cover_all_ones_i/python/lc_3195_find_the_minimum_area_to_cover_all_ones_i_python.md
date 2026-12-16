[← Back to Matrices & Grids](../../README.md)

# 🧩 #3195 — Find the Minimum Area to Cover All Ones I (Python)

## 📖 Problem Statement

You are given a 2D **binary** array `grid`. Find a rectangle with horizontal and vertical sides with the**smallest** area, such that all the 1's in `grid` lie inside this rectangle.

Return the **minimum** possible area of the rectangle.

**Example 1:**

**Input:** grid = [[0,1,0],[1,0,1]]

**Output:** 6

**Explanation:**

![](../java/images/lc_3195_find_the_minimum_area_to_cover_all_ones_i_img1.png)

The smallest rectangle has a height of 2 and a width of 3, so it has an area of `2 * 3 = 6`.

**Example 2:**

**Input:** grid = [[1,0],[0,0]]

**Output:** 1

**Explanation:**

![](../java/images/lc_3195_find_the_minimum_area_to_cover_all_ones_i_img2.png)

The smallest rectangle has both height and width 1, so its area is `1 * 1 = 1`.

**Constraints:**

  * `1 <= grid.length, grid[i].length <= 1000`
  * `grid[i][j]` is either 0 or 1.
  * The input is generated such that there is at least one 1 in `grid`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach1_test.py`](../../../../../../test/python/matrix/lc_3195_find_the_minimum_area_to_cover_all_ones_i/Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach1_test.py) · [`Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2_test.py`](../../../../../../test/python/matrix/lc_3195_find_the_minimum_area_to_cover_all_ones_i/Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2_test.py) · [`Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach3_test.py`](../../../../../../test/python/matrix/lc_3195_find_the_minimum_area_to_cover_all_ones_i/Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach1.py`](./Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach1.py)

```python
class Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach1:
    def minimumArea(self, grid: List[List[int]]) -> int:
        n, m = len(grid), len(grid[0])
        min_i, max_i = n, 0
        min_j, max_j = m, 0

        for i in range(n):
            for j in range(m):
                if grid[i][j] == 1:
                    min_i = min(min_i, i)
                    max_i = max(max_i, i)
                    min_j = min(min_j, j)
                    max_j = max(max_j, j)

        return (max_i - min_i + 1) * (max_j - min_j + 1)
```

### 🐍 Python 2: Minimum Area to Cover All Ones | 100% Beat | Efficient |Java | C++ | C | C# | Python3 | JS | TS | Go — [`Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2.py`](./Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal is to find the smallest rectangle that covers all the 1’s in the grid.

When we think about it, such a rectangle is completely determined by:
- The topmost row that contains a 1.
- The bottommost row that contains a 1.
- The leftmost column that contains a 1.
- The rightmost column that contains a 1.

Once we know these boundaries, the rectangle is fixed, and its area is simply:
- height × width = (maxRow - minRow + 1) × (maxCol - minCol + 1)
**Approach**

<!-- Describe your approach to solving the problem. -->
- Initialize boundaries
  - Set minRow to the maximum possible row index (start with grid.length).
  - Set maxRow to -1.
  - Set minCol to the maximum possible column index (start with grid[0].length).
  - Set maxCol to -1.

- Traverse the grid
  - For every cell (i, j) in the grid:
    - If grid[i][j] == 1:
      - Update minRow = min(minRow, i)
      - Update maxRow = max(maxRow, i)
      - Update minCol = min(minCol, j)
      - Update maxCol = max(maxCol, j)

- Compute dimensions
  - Height = (maxRow - minRow + 1)
  - Width = (maxCol - minCol + 1)

- Return area
  - Area = height × width
**Complexity**

- Time complexity: O (rows*column)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-i/solutions/7108030/)_

```python
class Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2:
    def minimumArea(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        minRow, maxRow = m, -1
        minCol, maxCol = n, -1

        for i in range(m):
            for j in range(n):
                if grid[i][j] == 1:
                    minRow = min(minRow, i)
                    maxRow = max(maxRow, i)
                    minCol = min(minCol, j)
                    maxCol = max(maxCol, j)

        return (maxRow - minRow + 1) * (maxCol - minCol + 1)
```

### 🐍 Python 3: 1 pass O(1) space vs 2-pass using transpose||C++164ms 99.09%|py3 94.24% — [`Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach3.py`](./Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Again a rectangle question but fair easy to obtain an acceptible solution, done several month ago.
I think that's a preparation for the next hard question [3197. Find the Minimum Area to Cover All Ones II](https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-ii/description/) in which the constraints become very small.

But if considering the speed issue, this question becomes not trivial. Even for C/C++, since the array could be 1M, a better implementation should consider the hardware cache issue.

The speed for Python code is not based on the algorithm, but on the modules used. a 2nd approach for Python code is made which uses its transpose matrix & is a 2-pass solution.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Trasverse (i,j) for each (i, j) do the following

2. The answer is `(iMax-iMin+1)*(jMax-jMin+1)` where width=`iMax-iMin+1`, height=`jMax-jMin+1`
3. Python code is made which is similar to C++ code; but enumerate-for loop is so slow; it takes probably 3 sec.
4. 2nd approach using python is a 2-pass solution which outperforms the 1-pass one significantly
5. the 1st pass is to check whether the i-th row has 1; if yes, update `iMin=min(iMin, i)
                iMax=max(iMax, i)`
6. the 2nd pass is to check whether the j-th col has 1; if yes, update `jMin=min(jMin, j)
                jMax=max(jMax, j)`. In this part a trick to obtain transposed matrix is used like solving [867. Transpose Matrix](https://leetcode.com/problems/transpose-matrix/solutions/4383965/easy-transpose-c-c-python-zip-1-line/)
[Please turn on the English subtiles if necessary]
7. A C++ implementation using transpose like Python 2nd code is made.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(nm)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code 1 pass O(1) space**

**Python 2-pass||2586ms Beats 94.24%**

**C++ using transpose with bitset|164ms Beats 99.09%**

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-i/solutions/7108035/)_

```python
class Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach3:
    def minimumArea(self, grid: List[List[int]]) -> int:
        iMin, iMax, jMin, jMax=1000, -1, 1000, -1
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                if x==0: continue
                iMin=min(iMin, i)
                iMax=max(iMax, i)
                jMin=min(jMin, j)
                jMax=max(jMax, j)
        return (iMax-iMin+1)*(jMax-jMin+1)
```
