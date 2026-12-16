[← Back to Matrices & Grids](../../README.md)

# 🧩 #3529 — Count Cells in Overlapping Horizontal and Vertical Substrings (Python)

## 📖 Problem Statement

You are given an `m x n` matrix `grid` consisting of characters and a string `pattern`.

A **horizontal substring** is a contiguous sequence of characters read from left to right. If the end of a row is reached before the substring is complete, it wraps to the first column of the next row and continues as needed. You do **not** wrap from the bottom row back to the top.

A **vertical substring** is a contiguous sequence of characters read from top to bottom. If the bottom of a column is reached before the substring is complete, it wraps to the first row of the next column and continues as needed. You do **not** wrap from the last column back to the first.

Count the number of cells in the matrix that satisfy the following condition:

  * The cell must be part of **at least** one horizontal substring and **at least** one vertical substring, where **both** substrings are equal to the given `pattern`.



Return the count of these cells.

**Example 1:**

![](../java/images/lc_3529_count_cells_in_overlapping_horizontal_and_vertical_substrings_img1.png)

**Input:** grid = [["a","a","c","c"],["b","b","b","c"],["a","a","b","a"],["c","a","a","c"],["a","a","b","a"]], pattern = "abaca"

**Output:** 1

**Explanation:**

The pattern `"abaca"` appears once as a horizontal substring (colored blue) and once as a vertical substring (colored red), intersecting at one cell (colored purple).

**Example 2:**

![](../java/images/lc_3529_count_cells_in_overlapping_horizontal_and_vertical_substrings_img2.png)

**Input:** grid = [["c","a","a","a"],["a","a","b","a"],["b","b","a","a"],["a","a","b","a"]], pattern = "aba"

**Output:** 4

**Explanation:**

The cells colored above are all part of at least one horizontal and one vertical substring matching the pattern `"aba"`.

**Example 3:**

**Input:** grid = [["a"]], pattern = "a"

**Output:** 1

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 1000`
  * `1 <= m * n <= 10^5`
  * `1 <= pattern.length <= m * n`
  * `grid` and `pattern` consist of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach1_test.py`](../../../../../../test/python/matrix/lc_3529_count_cells_in_overlapping_horizontal_and_vertical_substrings/Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach1_test.py) · [`Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2_test.py`](../../../../../../test/python/matrix/lc_3529_count_cells_in_overlapping_horizontal_and_vertical_substrings/Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2_test.py) · [`Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3_test.py`](../../../../../../test/python/matrix/lc_3529_count_cells_in_overlapping_horizontal_and_vertical_substrings/Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3_test.py)

### 🐍 Python 1: Simple Solution using sliding window and interval — [`Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach1.py`](./Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-cells-in-overlapping-horizontal-and-vertical-substrings/solutions/6689374/)_

```python
class Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach1:
    def countCells(self, grid: List[List[str]], pattern: str) -> int:
        hor = ""
        m = len(grid)
        n = len(grid[0])
        for arr in grid:
            hor += "".join(arr)

        res1 = []
        x = len(pattern)
        pr = 0
        for i in range(len(hor)-len(pattern)+1):
            if hor[i:i+x] == pattern:
                res1.append((max(i,pr),i+x))
                pr = i+x
        if len(res1) == 0:
            return 0
        res = set()
        for a,b in res1:
            for i in range(a,b):
                res.add((i//n,(i%n)))

        var = ""
        for i in range(len(grid[0])):
            for j in range(len(grid)):
                var += grid[j][i]
        # print(res)
        res2 = set()
        prev  =0 
        for i in range(len(var)-x+1):
            if var[i:i+x] == pattern:
                for j in range(max(prev,i),i+x):
                    res2.add((j%m,j//m))
                prev = i+x

        res = res.intersection(res2)


        return len(res)
```

### 🐍 Python 2: Z - Algo | String matching | Intuitive | TLE + AC — [`Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2.py`](./Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2.py)

#### 📝 Explanation

**Intuition**

- Think of converting the grid into a single string (as `wrap` is mentioned) and match it with the pattern.
- Think of KMP or Z-Algo as there is a pattern to match -> string matching.
- Count the overlapping with the help of the occurences

**Approach**

1. Convert the grid into 2 strings (one for horizontal wrap and the other for vertical wrap) by traversing
2. Match each of the string with the given pattern using any string matching algorithms like KMP, Z-algo (i've done it using Z-algo) in `O(n)` (`1e5` is the given constraint)
3. Store the occurences of the starting point (indices) of the matches in an array for each string (horizontal and vertical)
3. For each position mark the corresponding cell in the grid as `used` (do this for both arrays, you need 2 `m * n` extra matrices for this)
4. Finally count the cells which are `used` in both the `matrices`

**Note**

- while marking take care of double marking the cells as it might lead to `(m * n) ^ 2` and you might get TLE (even i faced the same)
- you can have a look at my both codes TLE and AC (during contest)

**TLE Code**

**AC Code**

- feel free to improve and make optimisations

_Explanation source: [original post](https://leetcode.com/problems/count-cells-in-overlapping-horizontal-and-vertical-substrings/solutions/6689411/)_

```python
class Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2:
    def countCells(self, grid: List[List[str]], pattern: str) -> int:
        rows, cols = len(grid), len(grid[0])
        k = len(pattern)

        l1 = []
        for l in grid:
            l1.extend(l)
        s1 = ''.join(l1)
        # print(s1)

        l2 = []
        for c in range(cols):
            for r in range(rows):
                l2.append(grid[r][c])
        s2 = ''.join(l2)
        # print(s2)

        def z_algorithm(s):
            n = len(s)
            z = [0] * n
            l = r = 0
            for i in range(1, n):
                if i <= r:
                    z[i] = min(r - i + 1, z[i - l])
                while i + z[i] < n and s[z[i]] == s[i + z[i]]:
                    z[i] += 1
                if i + z[i] - 1 > r:
                    l, r = i, i + z[i] - 1
            return z

        def match(p, t):
            s = p + "$" + t
            z = z_algorithm(s)
            res = []
            for i in range(k + 1, len(s)):
                if z[i] == k:
                    res.append(i - k - 1)
            return res

        m1 = match(pattern, s1)
        m2 = match(pattern, s2)
        # print(m1)
        # print(m2)

        used1 = [[False] * cols for _ in range(rows)]
        used2 = [[False] * cols for _ in range(rows)]

        for x in m1:
            for ind in range(x, x + k):
                r = ind // cols
                c = ind % cols
                used1[r][c] = True

        for x in m2:
            for ind in range(x, x + k):
                c = ind // rows
                r = ind % rows
                used2[r][c] = True

        # for x in used1:print(x)

        return sum(used1[r][c] & used2[r][c] for r in range(rows) for c in range(cols))
```

### 🐍 Python 3: Z-Algorithm — [`Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3.py`](./Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3.py)

#### 📝 Explanation

**Intuition**

1. **Flatten Matrix**:
   - `Horizontal String`: Read row-wise (left-to-right, top-to-bottom)
   - `Vertical String`: Read column-wise (top-to-bottom, left-to-right)

2. **Pattern Matching**:
   - Use the `Z-algorithm` to find all pattern occurrences in both flattened strings

3. **Range Marking**:
   - Mark all positions covered by pattern matches using difference arrays
   - Compute prefix sums to determine coverage counts

4. **Count Valid Cells**:
   - Check which positions are covered by both horizontal and vertical matches
   - Return the total count of such positions

**Complexity**

- Time complexity: $$O(N \times M)$$
  - (Flattening + Z-algorithm + range marking + counting)

- Space complexity: $$O(N \times M)$$
  - (Storage for flattened strings and difference arrays)

_Explanation source: [original post](https://leetcode.com/problems/count-cells-in-overlapping-horizontal-and-vertical-substrings/solutions/6689659/)_

```python
class Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3:
    # Z-Algorithm
    def getIndices(self , S , P):
        ZS = P + "#" + S
        N = len(ZS)

        Z = [0] * N
        L , R = 0 , 0
        for i in range(1 , N):
            if i < R:
                Z[i] = min(R - i , Z[i - L])
            while i + Z[i] < N and ZS[Z[i]] == ZS[i + Z[i]]:
                Z[i] += 1
            if i + Z[i] > R:
                R = i + Z[i]
                L = i

        indices = []
        for i in range(len(Z)):
            if Z[i] == len(P):
                indices.append(i - len(P) - 1)
        return indices

    def countCells(self , grid , pattern):
        N , M = len(grid) , len(grid[0])

        # flatten horizontally and vertically by wrapping
        H = []
        V = []
        for i in range(N):
            for j in range(M):
                H.append(grid[i][j])
        for j in range(M):
            for i in range(N):
                V.append(grid[i][j])

        # get Indices where the pattern matches;
        H_indices = self.getIndices("".join(H) , pattern)
        V_indices = self.getIndices("".join(V) , pattern)

        # use difference arrays to mark the cells optimally
        H_mark = [0] * (N * M + 2)
        V_mark = [0] * (N * M + 2)

        # marking horizontal ranges
        for index in H_indices:
            H_mark[index] += 1
            H_mark[index + len(pattern)] -= 1

        # marking vertical ranges
        for index in V_indices:
            V_mark[index] += 1
            V_mark[index + len(pattern)] -= 1

        # marking all the cells in horizontal and vertical ranges
        for i in range(1 , N * M):
            H_mark[i] += H_mark[i - 1]
            V_mark[i] += V_mark[i - 1]

        goodCells = 0

        # count cells covered by both
        for i in range(N):
            for j in range(M):
                Count_H_mark = H_mark[i * M + j]
                Count_V_mark = V_mark[j * N + i]
                if Count_H_mark > 0 and Count_V_mark > 0:
                    goodCells += 1

        return goodCells
```
