[← Back to Matrices & Grids](../../README.md)

# 🧩 #3197 — Find the Minimum Area to Cover All Ones II (Python)

## 📖 Problem Statement

You are given a 2D **binary** array `grid`. You need to find 3 **non-overlapping** rectangles having **non-zero** areas with horizontal and vertical sides such that all the 1's in `grid` lie inside these rectangles.

Return the **minimum** possible sum of the area of these rectangles.

**Note** that the rectangles are allowed to touch.

**Example 1:**

**Input:** grid = [[1,0,1],[1,1,1]]

**Output:** 5

**Explanation:**

![](../java/images/lc_3197_find_the_minimum_area_to_cover_all_ones_ii_img1.png)

  * The 1's at `(0, 0)` and `(1, 0)` are covered by a rectangle of area 2.
  * The 1's at `(0, 2)` and `(1, 2)` are covered by a rectangle of area 2.
  * The 1 at `(1, 1)` is covered by a rectangle of area 1.



**Example 2:**

**Input:** grid = [[1,0,1,0],[0,1,0,1]]

**Output:** 5

**Explanation:**

![](../java/images/lc_3197_find_the_minimum_area_to_cover_all_ones_ii_img2.png)

  * The 1's at `(0, 0)` and `(0, 2)` are covered by a rectangle of area 3.
  * The 1 at `(1, 1)` is covered by a rectangle of area 1.
  * The 1 at `(1, 3)` is covered by a rectangle of area 1.



**Constraints:**

  * `1 <= grid.length, grid[i].length <= 30`
  * `grid[i][j]` is either 0 or 1.
  * The input is generated such that there are at least three 1's in `grid`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1_test.py`](../../../../../../test/python/matrix/lc_3197_find_the_minimum_area_to_cover_all_ones_ii/Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1_test.py) · [`Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2_test.py`](../../../../../../test/python/matrix/lc_3197_find_the_minimum_area_to_cover_all_ones_ii/Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2_test.py) · [`Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach3_test.py`](../../../../../../test/python/matrix/lc_3197_find_the_minimum_area_to_cover_all_ones_ii/Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1.py`](./Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1.py)

```python
class Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1:
    def minimumSum2(
        self, grid: List[List[int]], u: int, d: int, l: int, r: int
    ) -> int:
        min_i = len(grid)
        max_i = 0
        min_j = len(grid[0])
        max_j = 0

        for i in range(u, d + 1):
            for j in range(l, r + 1):
                if grid[i][j] == 1:
                    min_i = min(min_i, i)
                    min_j = min(min_j, j)
                    max_i = max(max_i, i)
                    max_j = max(max_j, j)

        return (
            (max_i - min_i + 1) * (max_j - min_j + 1)
            if min_i <= max_i
            else sys.maxsize // 3
        )

    def rotate(self, vec: List[List[int]]) -> List[List[int]]:
        n = len(vec)
        m = len(vec[0]) if n > 0 else 0
        ret = [[0] * n for _ in range(m)]

        for i in range(n):
            for j in range(m):
                ret[m - j - 1][i] = vec[i][j]

        return ret

    def solve(self, grid: List[List[int]]) -> int:
        n = len(grid)
        m = len(grid[0]) if n > 0 else 0
        res = n * m

        for i in range(n - 1):
            for j in range(m - 1):
                res = min(
                    res,
                    self.minimumSum2(grid, 0, i, 0, m - 1)
                    + self.minimumSum2(grid, i + 1, n - 1, 0, j)
                    + self.minimumSum2(grid, i + 1, n - 1, j + 1, m - 1),
                )

                res = min(
                    res,
                    self.minimumSum2(grid, 0, i, 0, j)
                    + self.minimumSum2(grid, 0, i, j + 1, m - 1)
                    + self.minimumSum2(grid, i + 1, n - 1, 0, m - 1),
                )

        for i in range(n - 2):
            for j in range(i + 1, n - 1):
                res = min(
                    res,
                    self.minimumSum2(grid, 0, i, 0, m - 1)
                    + self.minimumSum2(grid, i + 1, j, 0, m - 1)
                    + self.minimumSum2(grid, j + 1, n - 1, 0, m - 1),
                )

        return res

    def minimumSum(self, grid: List[List[int]]) -> int:
        rgrid = self.rotate(grid)
        return min(self.solve(grid), self.solve(rgrid))
```

### 🐍 Python 2: Minimum Area to Cover All Ones II | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2.py`](./Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem is asking us to cover all the 1s in a binary grid using exactly 3 non-overlapping rectangles with the smallest total area.

At first glance, this looks like a partitioning problem. Each rectangle must cover some subset of 1s, and together, they should cover them all. Since rectangles must align with rows and columns, the shape of each rectangle is determined only by the minimum and maximum row/column indices of the 1s it contains.

Thus, the key insight is:
- The area of a rectangle covering a group of 1s depends only on the bounding box of those 1s.
- To minimize the sum of areas, we need to split the grid into three parts (by horizontal or vertical cuts, possibly after rotations) and compute the minimum area rectangles for each part.
- Trying all possible splits ensures we don’t miss the optimal arrangement.

So the solution boils down to:
- Enumerate ways of cutting the grid into 3 subgrids.
- For each subgrid, compute the smallest rectangle covering its 1s.
- Track the minimum total area across all partitions.

This brute-force approach works because the grid size is reasonably small, and with optimization (like rotating the grid to reuse logic), we can systematically explore all configurations.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Helper Function – Minimum Bounding Rectangle
  -Define a function that, given a subgrid, finds the smallest rectangle that covers all the 1s in that subgrid.
  - This is done by tracking the minimum and maximum row/column indices of 1s.
  - The rectangle’s area is (right - left + 1) × (bottom - top + 1).
  -If a subgrid contains no 1s, its rectangle area is 0.
- Partition the Grid into Three Rectangles
Since the rectangles must be axis-aligned and non-overlapping, the grid can be split in two ways:
  - Horizontal cuts: Choose two row indices i and j (i < j) to cut the grid into three parts:
    - Top: rows [0 .. i-1]
    - Middle: rows [i .. j-1]
    - Bottom: rows [j .. n-1]
  - Vertical cuts: Similarly, choose two column indices to divide the grid into three vertical parts.
- Try All Configurations
  - For every valid split (both horizontal and vertical), compute the bounding rectangle areas of the three subgrids.
  - Sum them up to get the total area.
  - Keep track of the minimum sum found.
- Rotation Trick
  - Instead of handling all possible L-shaped partitions separately, we can rotate the grid four times (90° each) and only handle the straightforward partitions (horizontal and vertical).
  - This ensures all possible rectangle arrangements are covered.
- Return the Minimum Area
  - After checking all possible splits across all rotations, return the smallest total area found.
**Complexity**

- Time complexity:O (M^3*N^3)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (M*N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-ii/solutions/7111751/)_

```python
class Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2:
    def minimumSum(self, A: List[List[int]]) -> int:
        res = float("inf")
        for _ in range(4):
            n, m = len(A), len(A[0])
            for i in range(1, n):
                a1 = self.minimumArea(A[:i])
                for j in range(1, m):
                    part2 = [row[:j] for row in A[i:]]
                    part3 = [row[j:] for row in A[i:]]
                    a2 = self.minimumArea(part2)
                    a3 = self.minimumArea(part3)
                    res = min(res, a1 + a2 + a3)
                for i2 in range(i + 1, n):
                    part2 = A[i:i2]
                    part3 = A[i2:]
                    a2 = self.minimumArea(part2)
                    a3 = self.minimumArea(part3)
                    res = min(res, a1 + a2 + a3)
            A = self.rotate(A)
        return res

    def minimumArea(self, A: List[List[int]]) -> int:
        if not A or not A[0]:
            return 0
        n, m = len(A), len(A[0])
        left, top, right, bottom = float("inf"), float("inf"), -1, -1
        for i in range(n):
            for j in range(m):
                if A[i][j] == 1:
                    left = min(left, j)
                    top = min(top, i)
                    right = max(right, j)
                    bottom = max(bottom, i)
        if right == -1:
            return 0
        return (right - left + 1) * (bottom - top + 1)

    def rotate(self, A: List[List[int]]) -> List[List[int]]:
        n, m = len(A), len(A[0])
        return [[A[i][j] for i in range(n-1, -1, -1)] for j in range(m)]
```

### 🐍 Python 3: Bitmask 1D array for grid & its transpose, deal with 6 cases||8ms Beats 100% — [`Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach3.py`](./Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
There are 6 different way to cut the `grid`: 2 vertical cuts, 2 horizontal cuts & 4 different T-shapes.

Use bitmask & bitwise operations to decrease the time complexity from quatic to cubic & its elapsed time is only 8ms. Python code is added.

Thanks to @Sergei, reorganize the 6 ways & simply the function `minRect` to obtain a faster code, say with elapsed time 0ms
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on the English subtitles if necessary. In the film, the elapsed time is only 7ms]
1. Let 1D arrays `unsigned A[30], T[30]` be the bitwise packed forms for `grid` & its transpose
2. Define `void build_A_T(vector<vector<int>>& grid, int n, int m)` to build `A` & `T`. Since `grid` has only values either 0 or 1 & `1 <= grid.length, grid[i].length <= 30`, it can be used bitmask method to pack the whole row, col into 1 unsigned int. This part has TC $O(nm)$
3. Define `int minRect(int i0, int iN, int j0, int jN)` to compute the area of the bounding box of 1s in submatrix `[i0..iN][j0..jN]`. If none, just return a large int, say `1e8`. The computational way is to proceed in 4 directions from top, bottom, left & right, all bitwise operations, such as (TC here is at worst $O(n+m)$ )

4. In `int minimumSum(vector<vector<int>>& grid)`, let `n=|grid|, m=|grid[0]` in matrix convention; then apply `build_A_T(grid, n, m)`
5. 6 different cases to discuss. 2 vertical cuts & 2 horizontal cuts are proceeded in double loop, such as

6. T-shapes (3-rectangle partitions) has 4 ways to cut. They can all be proceeded in a large double for-loop, such as

7. return `ans`

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Roughly speaking $O((n+m)^3)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n+m)$
**Code|C++7ms beats 100%**

**Reorganization of 6 ways & some simplfying||0ms**

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-ii/solutions/7111740/)_

```python
class Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach3:
    def minimumSum(self, grid: List[List[int]]) -> int:
        n, m=len(grid), len(grid[0])
        A=[0]*n
        T=[0]*m
        def build_A_T():
            for i, row in enumerate(grid):
                for j, x in enumerate(row):
                    if x==0: continue
                    A[i]|=(1<<j)
                    T[j]|=(1<<i)

        def minRect(i0, iN, j0, jN):
            iMin, iMax, jMin, jMax=30, -1, 30, -1
            for i in range(i0, iN+1):
                row=A[i]
                mRow=(row>>j0)<<j0
                mRow&=((1<<(jN+1))-1)
                if mRow:
                    iMin=i 
                    break
            if iMin==30: return 10**8
            for i in range(iN, iMin-1, -1):
                row=A[i]
                mRow=(row>>j0)<<j0
                mRow&=((1<<(jN+1))-1)
                if mRow:
                    iMax=i 
                    break
            for j in range(j0, jN+1):
                col=T[j]
                mCol=(col>>i0)<<i0
                mCol&=((1<<(iN+1))-1)
                if mCol:
                    jMin=j 
                    break
            for j in range(jN, jMin-1, -1):
                col=T[j]
                mCol=(col>>i0)<<i0
                mCol&=((1<<(iN+1))-1)
                if mCol:
                    jMax=j 
                    break
            return (iMax-iMin+1)*(jMax-jMin+1)

        build_A_T()
        ans=(1<<32)

        for c1 in range(m-2):
            for c2 in range(c1+1, m-1):
                a=minRect(0, n-1, 0,c1)
                b=minRect(0, n-1, c1+1, c2)
                c=minRect(0, n-1, c2+1, m-1)
                ans=min(ans, a+b+c)
        for r1 in range(n-2):
            for r2 in range(r1+1, n-1):
                a=minRect(0, r1, 0, m-1)
                b=minRect(r1+1, r2, 0, m-1)
                c=minRect(r2+1, n-1, 0, m-1)
                ans=min(ans, a+b+c)
        for r in range(n-1):
            for c in range(m-1):
                top=minRect(0, r, 0, m-1)
                bl=minRect(r+1, n-1, 0, c)
                br=minRect(r+1, n-1, c+1, m-1)
                ans=min(ans, top+bl+br)

                bottom=minRect(r+1, n-1, 0, m-1)
                tl=minRect(0, r, 0, c)
                tr=minRect(0, r, c+1, m-1)
                ans=min(ans, bottom+tl+tr)

                left=minRect(0, n-1, 0, c)
                tr=minRect(0, r, c+1, m-1)
                br=minRect(r+1, n-1, c+1, m-1)
                ans=min(ans, left+tr+br)

                right=minRect(0, n-1, c+1, m-1)
                tl=minRect(0, r, 0, c)
                bl=minRect(r+1, n-1, 0, c)
                ans=min(ans, right+tl+bl)
        return ans
```
