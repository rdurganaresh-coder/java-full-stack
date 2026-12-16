[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #329 — Longest Increasing Path in a Matrix (Python)

## 📖 Problem Statement

Given an `m x n` integers `matrix`, return _the length of the longest increasing path in_`matrix`.

From each cell, you can either move in four directions: left, right, up, or down. You **may not** move **diagonally** or move **outside the boundary** (i.e., wrap-around is not allowed).

**Example 1:**

![](../java/images/lc_0329_longest_increasing_path_in_a_matrix_img1.jpg)
    
    
    **Input:** matrix = [[9,9,4],[6,6,8],[2,1,1]]
    **Output:** 4
    **Explanation:** The longest increasing path is [1, 2, 6, 9].
    

**Example 2:**

![](../java/images/lc_0329_longest_increasing_path_in_a_matrix_img2.jpg)
    
    
    **Input:** matrix = [[3,4,5],[3,2,6],[2,2,1]]
    **Output:** 4
    **Explanation:** The longest increasing path is [3, 4, 5, 6]. Moving diagonally is not allowed.
    

**Example 3:**
    
    
    **Input:** matrix = [[1]]
    **Output:** 1
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 200`
  * `0 <= matrix[i][j] <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0329_LongestIncreasingPathInAMatrix_Approach1_test.py`](../../../../../../test/python/graphs/lc_0329_longest_increasing_path_in_a_matrix/Solution0329_LongestIncreasingPathInAMatrix_Approach1_test.py) · [`Solution0329_LongestIncreasingPathInAMatrix_Approach2_test.py`](../../../../../../test/python/graphs/lc_0329_longest_increasing_path_in_a_matrix/Solution0329_LongestIncreasingPathInAMatrix_Approach2_test.py)

### 🐍 Python 1: Memoized DFS | Increasing Paths Never Loop | Beats 97% | O(M · N) Time & Space | Python + Java — [`Solution0329_LongestIncreasingPathInAMatrix_Approach1.py`](./Solution0329_LongestIncreasingPathInAMatrix_Approach1.py)

#### 📝 Explanation

**Intuition**

A path that has to keep increasing can never return to a cell it already covers, so the longest path starting from any given cell is fixed and does not depend on how we got there. Each cell is worth itself, plus the best of whatever its larger neighbours turn out to be.

Walking paths through a grid normally means carrying the set of cells already covered, because without it the walk loops back on itself — and that same set is what rules out caching, since the value at a cell would then depend on the route that reached it. Here the increasing path value requirement does that job for us. Traversing only strictly larger values makes a loop impossible, so there is no route to carry, and with no route to carry, a cell is worth the same amount every time it is asked about, which is exactly what earns us the cache.

So if we put that question to every cell:

In this example, every line reads a value that was already settled, because a cell only ever looks at strictly larger neighbours and a neighbouring cell always finishes before the cell that asked for it. The `4` in the bottom row is the answer. Notice that the `9` in the middle of the top row gets consulted twice, once by the `4` beside it and once by the `6` beneath it, and the second of those reads costs nothing at all — so no cell is ever worked out twice, however often it is asked for

---

**Approach**

- `get_longest_path()`
  - Hands back the stored value straight away from the `cache` if there is one, and a zero can only mean "not worked out yet", because every real answer counts at least the cell itself
  - Tries the four neighbours in turn, descending into one only when it is inside the grid and holds a strictly larger value
  - Stores `1 + max_length` in the `cache` — the current cell plus the longest path length that the neighbours report — and returns it
- `longestIncreasingPath()`
  - Builds `cache` as a grid of zeroes the same shape as `matrix`
  - Evaluates the longest path from every cell using `get_longest_path()` and stores the largest answer in `longest_path_length`

---

**Complexity**

- Time complexity: $O(M \cdot N)$ — Every cell in the $M$ by $N$ grid is worked out once, and each one weighs up four neighbours
- Space complexity: $O(M \cdot N)$ — The `cache` is a second grid the same size as `matrix`, and the recursion can run as deep as a path that covers every cell

---

**If this helped, please Upvote! 🙂**

---

_Explanation source: [original post](https://leetcode.com/problems/longest-increasing-path-in-a-matrix/solutions/8525904/)_

```python
class Solution0329_LongestIncreasingPathInAMatrix_Approach1:
    def get_longest_path(self, i, j, matrix, cache, rows, cols):
        if cache[i][j] != 0:
            return cache[i][j]


        max_length = 0
        val = matrix[i][j]


        if i + 1 < rows and matrix[i + 1][j] > val:
            max_length = max(max_length, self.get_longest_path(i + 1, j, matrix, cache, rows, cols))


        if i - 1 >= 0 and matrix[i - 1][j] > val:
            max_length = max(max_length, self.get_longest_path(i - 1, j, matrix, cache, rows, cols))


        if j + 1 < cols and matrix[i][j + 1] > val:
            max_length = max(max_length, self.get_longest_path(i, j + 1, matrix, cache, rows, cols))


        if j - 1 >= 0 and matrix[i][j - 1] > val:
            max_length = max(max_length, self.get_longest_path(i, j - 1, matrix, cache, rows, cols))


        cache[i][j] = 1 + max_length
        return cache[i][j]


    def longestIncreasingPath(self, matrix: list[list[int]]) -> int:
        rows = len(matrix)
        cols = len(matrix[0])
        longest_path_length = 0
        cache = [[0] * cols for _ in range(rows)]


        for i in range(rows):
            for j in range(cols):
                l = self.get_longest_path(i, j, matrix, cache, rows, cols)
                longest_path_length = max(l, longest_path_length)


        return longest_path_length
```

### 🐍 Python 2: NeetCode Python — [`Solution0329_LongestIncreasingPathInAMatrix_Approach2.py`](./Solution0329_LongestIncreasingPathInAMatrix_Approach2.py)

```python
class Solution0329_LongestIncreasingPathInAMatrix_Approach2:
    def longestIncreasingPath(self, matrix: List[List[int]]) -> int:
        ROWS, COLS = len(matrix), len(matrix[0])
        dp = {}  # (r, c) -> LIP

        def dfs(r, c, prevVal):
            if r < 0 or r == ROWS or c < 0 or c == COLS or matrix[r][c] <= prevVal:
                return 0
            if (r, c) in dp:
                return dp[(r, c)]

            res = 1
            res = max(res, 1 + dfs(r + 1, c, matrix[r][c]))
            res = max(res, 1 + dfs(r - 1, c, matrix[r][c]))
            res = max(res, 1 + dfs(r, c + 1, matrix[r][c]))
            res = max(res, 1 + dfs(r, c - 1, matrix[r][c]))
            dp[(r, c)] = res
            return res

        for r in range(ROWS):
            for c in range(COLS):
                dfs(r, c, -1)
        return max(dp.values())
```
