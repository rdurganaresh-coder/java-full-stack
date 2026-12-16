[← Back to Matrices & Grids](../../README.md)

# 🧩 #3567 — Minimum Absolute Difference in Sliding Submatrix (Python)

## 📖 Problem Statement

You are given an `m x n` integer matrix `grid` and an integer `k`.

For every contiguous `k x k` **submatrix** of `grid`, compute the **minimum absolute** difference between any two **distinct** values within that **submatrix**.

Return a 2D array `ans` of size `(m - k + 1) x (n - k + 1)`, where `ans[i][j]` is the minimum absolute difference in the submatrix whose top-left corner is `(i, j)` in `grid`.

**Note** : If all elements in the submatrix have the same value, the answer will be 0.

A submatrix `(x1, y1, x2, y2)` is a matrix that is formed by choosing all cells `matrix[x][y]` where `x1 <= x <= x2` and `y1 <= y <= y2`. 

**Example 1:**

**Input:** grid = [[1,8],[3,-2]], k = 2

**Output:** [[2]]

**Explanation:**

  * There is only one possible `k x k` submatrix: `[[1, 8], [3, -2]]`.
  * Distinct values in the submatrix are `[1, 8, 3, -2]`.
  * The minimum absolute difference in the submatrix is `|1 - 3| = 2`. Thus, the answer is `[[2]]`.



**Example 2:**

**Input:** grid = [[3,-1]], k = 1

**Output:** [[0,0]]

**Explanation:**

  * Both `k x k` submatrix has only one distinct element.
  * Thus, the answer is `[[0, 0]]`.



**Example 3:**

**Input:** grid = [[1,-2,3],[2,3,5]], k = 2

**Output:** [[1,2]]

**Explanation:**

  * There are two possible `k × k` submatrix: 
    * Starting at `(0, 0)`: `[[1, -2], [2, 3]]`. 
      * Distinct values in the submatrix are `[1, -2, 2, 3]`.
      * The minimum absolute difference in the submatrix is `|1 - 2| = 1`.
    * Starting at `(0, 1)`: `[[-2, 3], [3, 5]]`. 
      * Distinct values in the submatrix are `[-2, 3, 5]`.
      * The minimum absolute difference in the submatrix is `|3 - 5| = 2`.
  * Thus, the answer is `[[1, 2]]`.



**Constraints:**

  * `1 <= m == grid.length <= 30`
  * `1 <= n == grid[i].length <= 30`
  * `-10^5 <= grid[i][j] <= 10^5`
  * `1 <= k <= min(m, n)`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach1_test.py`](../../../../../../test/python/matrix/lc_3567_minimum_absolute_difference_in_sliding_submatrix/Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach1_test.py) · [`Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2_test.py`](../../../../../../test/python/matrix/lc_3567_minimum_absolute_difference_in_sliding_submatrix/Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2_test.py) · [`Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach3_test.py`](../../../../../../test/python/matrix/lc_3567_minimum_absolute_difference_in_sliding_submatrix/Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach1.py`](./Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach1.py)

```python
class Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach1:
    def minAbsDiff(self, grid: List[List[int]], k: int) -> List[List[int]]:
        m, n = len(grid), len(grid[0])
        res = [[0] * (n - k + 1) for _ in range(m - k + 1)]
        for i in range(m - k + 1):
            for j in range(n - k + 1):
                kgrid = []
                for x in range(i, i + k):
                    for y in range(j, j + k):
                        kgrid.append(grid[x][y])
                kmin = float("inf")
                kgrid.sort()
                for t in range(1, len(kgrid)):
                    if kgrid[t] == kgrid[t - 1]:
                        continue
                    kmin = min(kmin, kgrid[t] - kgrid[t - 1])
                if kmin != float("inf"):
                    res[i][j] = kmin
        return res
```

### 🐍 Python 2: Begineer Friendly ✨ | With Dry Run  — [`Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2.py`](./Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2.py)

#### 📝 Explanation

**Intuition**

... For each valid top-left corner `(i,j)`, we need the minimum absolute difference between any two distinct values in the `k x k` window.
... The trick is to sort the elements. After sorting, the minimum difference always occurs between adjacent elements.
... Removing duplicates before scanning avoids false zero differences from repeated values.

---

**Approach**

**Step 1: Iterate over all valid top-left corners**
Loop `i` from `0` to `m-k` and `j` from `0` to `n-k`. Each `(i,j)` is the top-left of a valid `k x k` submatrix.

**Step 2: Collect, sort, deduplicate**
Gather all `k*k` elements into a vector `v`, sort it, then remove duplicates with `unique`. Now adjacent elements in `v` are the closest possible pairs.

**Step 3: Find min difference**
If `v.size() <= 1`, answer is `0`. Otherwise scan adjacent pairs `v[p+1] - v[p]` and track the minimum.

---

**Dry Run**

**Submatrix at (0,0):** top-left corner = (0,0)

**Submatrix at (0,1):** top-left corner = (0,1)

**Answer = [[1, 2]] ✓**

---

**Complexity**

- Time complexity: $$O((m-k+1) \times (n-k+1) \times k^2 \log k)$$ ... for each of the `(m-k+1)(n-k+1)` submatrices, we collect `k^2` elements and sort them.

- Space complexity: $$O(k^2)$$ ... the temporary vector `v` holds at most `k^2` elements at a time.

`NOTE: this is not the most optimal solution possible but it works well with the given constraints in problem statement and is begineer friendly at the same time`
---

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-difference-in-sliding-submatrix/solutions/7670954/)_

```python
# Added using AI
class Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2:
    def minAbsDiff(self, grid: list[list[int]], k: int) -> list[list[int]]:
        m, n = len(grid), len(grid[0])
        ans = [[0] * (n - k + 1) for _ in range(m - k + 1)]

        for i in range(m - k + 1):
            for j in range(n - k + 1):
                v = sorted(set(
                    grid[x][y]
                    for x in range(i, i + k)
                    for y in range(j, j + k)
                ))
                if len(v) <= 1:
                    ans[i][j] = 0
                else:
                    ans[i][j] = min(v[p+1] - v[p] for p in range(len(v) - 1))

        return ans
```

### 🐍 Python 3: Python3 ||  SortedList()       || T/S: 99% / 98% — [`Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach3.py`](./Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach3.py)

#### 📝 Explanation

Here's the plan:

1. We use `subMat`, a *SortedList*, to keep track of the *k* * *k* elements of the sliding window as it slides across each row.

2. For each iteration of the window, we determine the minimum difference in `subMat` and record it in `ans`.
3. We move `subMat` across its row by removing and attaching the appropiate values to  `subMat` .
4. We return `ans` as the solution when we complete the iteration.

[https://leetcode.com/problems/minimum-absolute-difference-in-sliding-submatrix/submissions/1652771533/](https://leetcode.com/problems/minimum-absolute-difference-in-sliding-submatrix/submissions/1652771533/)

I could be wrong, but I think that time complexity is *O*((*M* - *K*)*(*N* - *K*) * *K* ^2 log *K*) and space complexity is *O*((*M* * *N*  * *K* ^2  log *K*), in which *M, N, K* ~ `m, n, k`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-difference-in-sliding-submatrix/solutions/6805439/)_

```python
class Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach3:
    def minAbsDiff(self, grid: List[List[int]], k: int) -> List[List[int]]:

        m, n = len(grid) + 1, len(grid[0]) + 1
        ans = [[0] * (n - k) for _ in range(m - k)]
        if k == 1: return ans

        for row in range(m - k):
            subMat = SortedList(chain(*[grid[row + i][:k]       # <-- 1)
                                         for i in range(k)]))

            for col in range(n - k):

                diffs = [b - a for a, b in pairwise(subMat) if a != b]
                ans[row][col] = min(diffs, default = 0)         # <-- 2)

                if col == n - k - 1 : continue

                for i in range(k):
                    subMat.remove(grid[row + i][col])           # <-- 3)
                subMat.update([grid[row + i][col + k] for i in range(k)])

        return ans                                              # <-- 4)
```
