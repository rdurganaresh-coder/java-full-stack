[← Back to Matrices & Grids](../../README.md)

# 🧩 #2536 — Increment Submatrices by One (Python)

## 📖 Problem Statement

You are given a positive integer `n`, indicating that we initially have an `n x n` **0-indexed** integer matrix `mat` filled with zeroes.

You are also given a 2D integer array `query`. For each `query[i] = [row1_i, col1_i, row2_i, col2_i]`, you should do the following operation:

  * Add `1` to **every element** in the submatrix with the **top left** corner `(row1_i, col1_i)` and the **bottom right** corner `(row2_i, col2_i)`. That is, add `1` to `mat[x][y]` for all `row1_i <= x <= row2_i` and `col1_i <= y <= col2_i`.



Return _the matrix_ `mat` _after performing every query._

**Example 1:**

![](../java/images/lc_2536_increment_submatrices_by_one_img1.png)
    
    
    **Input:** n = 3, queries = [[1,1,2,2],[0,0,1,1]]
    **Output:** [[1,1,0],[1,2,1],[0,1,1]]
    **Explanation:** The diagram above shows the initial matrix, the matrix after the first query, and the matrix after the second query.
    - In the first query, we add 1 to every element in the submatrix with the top left corner (1, 1) and bottom right corner (2, 2).
    - In the second query, we add 1 to every element in the submatrix with the top left corner (0, 0) and bottom right corner (1, 1).
    

**Example 2:**

![](../java/images/lc_2536_increment_submatrices_by_one_img2.png)
    
    
    **Input:** n = 2, queries = [[0,0,1,1]]
    **Output:** [[1,1],[1,1]]
    **Explanation:** The diagram above shows the initial matrix and the matrix after the first query.
    - In the first query we add 1 to every element in the matrix.
    

**Constraints:**

  * `1 <= n <= 500`
  * `1 <= queries.length <= 10^4`
  * `0 <= row1_i <= row2_i < n`
  * `0 <= col1_i <= col2_i < n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2536_IncrementSubmatricesByOne_Approach1_test.py`](../../../../../../test/python/matrix/lc_2536_increment_submatrices_by_one/Solution2536_IncrementSubmatricesByOne_Approach1_test.py) · [`Solution2536_IncrementSubmatricesByOne_Approach2_test.py`](../../../../../../test/python/matrix/lc_2536_increment_submatrices_by_one/Solution2536_IncrementSubmatricesByOne_Approach2_test.py) · [`Solution2536_IncrementSubmatricesByOne_Approach3_test.py`](../../../../../../test/python/matrix/lc_2536_increment_submatrices_by_one/Solution2536_IncrementSubmatricesByOne_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2536_IncrementSubmatricesByOne_Approach1.py`](./Solution2536_IncrementSubmatricesByOne_Approach1.py)

```python
class Solution2536_IncrementSubmatricesByOne_Approach1:
    def rangeAddQueries(
        self, n: int, queries: List[List[int]]
    ) -> List[List[int]]:
        diff = [[0] * (n + 1) for _ in range(n + 1)]
        for row1, col1, row2, col2 in queries:
            diff[row1][col1] += 1
            diff[row2 + 1][col1] -= 1
            diff[row1][col2 + 1] -= 1
            diff[row2 + 1][col2 + 1] += 1

        mat = [[0] * n for _ in range(n)]
        for i in range(n):
            for j in range(n):
                x1 = 0 if i == 0 else mat[i - 1][j]
                x2 = 0 if j == 0 else mat[i][j - 1]
                x3 = 0 if i == 0 or j == 0 else mat[i - 1][j - 1]
                mat[i][j] = diff[i][j] + x1 + x2 - x3
        return mat
```

### 🐍 Python 2: ☠️ Super Duper Easy Solution ☠️ || Difference Array Technique 🔥🔥 — [`Solution2536_IncrementSubmatricesByOne_Approach2.py`](./Solution2536_IncrementSubmatricesByOne_Approach2.py)

#### 📝 Explanation

**Note**

This question becomes very easy once you understand the difference array technique, because it allows you to apply range updates efficiently using only start and end markers followed by a prefix sum.
**Intuition**

We need to apply multiple +1 updates on sub-rectangles of an n x n grid.
If we try to update each cell inside every query directly, it becomes O(q * n²) — too slow.

So we use the 2D version of a difference array.

Then run prefix sums on all rows to form the final matrix.

**Approach**

Create a 2D diff array.

For each query [r1, c1, r2, c2]:

We loop from row r1 to row r2.

On each row:

Add +1 at diff[row][c1] → start of increment

Add -1 at diff[row][c2 + 1] (if inside the grid) → end of increment
This ensures only columns c1 to c2 get incremented.

That's what we do in 1D difference array but applied row-wise.

For each row, run a prefix sum:
diff[i][j] += diff[i][j - 1];

This spreads the increments across the row and produces the final values.

Return the diff array as the final matrix.

**Complexity**

- Time complexity:
Processing queries: at most n rows per query → O(q * n)
Prefix sum on the whole matrix → O(n²)
Total: O(q*n + n²)

- Space complexity:
O(n²) for the 2D diff array we created.

_Explanation source: [original post](https://leetcode.com/problems/increment-submatrices-by-one/solutions/7347730/)_

```python
class Solution2536_IncrementSubmatricesByOne_Approach2:
    def rangeAddQueries(self, n: int, queries: List[List[int]]) -> List[List[int]]:
        diff = [[0] * n for _ in range(n)]

        # diff array updates
        for row1, col1, row2, col2 in queries:
            for i in range(row1, row2 + 1):
                diff[i][col1] += 1
                if col2 + 1 < n:
                    diff[i][col2 + 1] -= 1

        # prefix sum row-wise
        for i in range(n):
            for j in range(1, n):
                diff[i][j] += diff[i][j - 1]

        return diff
```

### 🐍 Python 3: 2D sweep+ Prefix sum|Beats 100% — [`Solution2536_IncrementSubmatricesByOne_Approach3.py`](./Solution2536_IncrementSubmatricesByOne_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
[the video explains how to use 2D sweep to implement Python solution. Please turn on the English subtitles if necessary.]
Done several days ago, learned from the solution by @Vlad. Use 2D sweep with prefix sum to solve. For  top-left (r1, c1) & bottom-right (r2, c2), just set

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare 2D vector `arr(n+1, vector<int>(n, 0))`; adding 1 more row for less branches.
2. Proceed the loop, the step before scan:

3. Proceed sweeps columnwise by using prefix sum `arr[i][j]+=arr[i][j-1]` for i=0 to n-1 for j=1 to n-1.
4. Proceed sweeps rowwise by using prefix sum `arr[i][j]+=arr[i-1][j]` for j=0 to n-1 for i=1 to n-1
5. resize n for `arr`
6. Return `arr`
7. Worked out a variant with scan once without if-branches in the scanning.
8. Add a Python code
9. Add a C code.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n^2+|queries|)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Extra: $O(n)$
**Code scan twice|3ms Beats 98.75%**

**Python solution|120ms Beats 97.65%**

**See the submission of several days ago [ref](https://leetcode.com/problems/increment-submatrices-by-one/submissions/1826381160/)**

When n=500, an n×n matrix already takes a lot of memory, so allocating an extra matrix is not practical.

Adding one more row is cheap because it only requires a single resize, but adding one more column requires resizing the structure
n+1 times.

Eliminating branch checks speeds things up, but the repeated resizing slows things down—so it becomes a performance trade-off.
**variant scan once| C++ the fastest elapsed time 0ms|C code 7ms**

_Explanation source: [original post](https://leetcode.com/problems/increment-submatrices-by-one/solutions/7347247/)_

```python
class Solution2536_IncrementSubmatricesByOne_Approach3:
    def rangeAddQueries(self, n: int, queries: List[List[int]]) -> List[List[int]]:
        arr=[[0]*n for _ in range(n+1)]
        for r1, c1, r2, c2 in queries:
            arr[r1][c1]+=1
            arr[r2+1][c1]-=1
            if c2+1<n:
                arr[r1][c2+1]-=1
                arr[r2+1][c2+1]+=1
        for i in range(n):
            arr[i]=list(accumulate(arr[i]))
        for j in range(n):
            for i in range(1, n):
                arr[i][j]+=arr[i-1][j]
        return arr[:n]
```
