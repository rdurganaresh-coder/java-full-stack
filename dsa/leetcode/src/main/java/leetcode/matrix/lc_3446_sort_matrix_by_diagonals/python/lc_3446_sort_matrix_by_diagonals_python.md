[← Back to Matrices & Grids](../../README.md)

# 🧩 #3446 — Sort Matrix by Diagonals (Python)

## 📖 Problem Statement

You are given an `n x n` square matrix of integers `grid`. Return the matrix such that:

  * The diagonals in the **bottom-left triangle** (including the middle diagonal) are sorted in **non-increasing order**.
  * The diagonals in the **top-right triangle** are sorted in **non-decreasing order**.



**Example 1:**

**Input:** grid = [[1,7,3],[9,8,2],[4,5,6]]

**Output:** [[8,2,3],[9,6,7],[4,5,1]]

**Explanation:**

![](../java/images/lc_3446_sort_matrix_by_diagonals_img1.png)

The diagonals with a black arrow (bottom-left triangle) should be sorted in non-increasing order:

  * `[1, 8, 6]` becomes `[8, 6, 1]`.
  * `[9, 5]` and `[4]` remain unchanged.



The diagonals with a blue arrow (top-right triangle) should be sorted in non-decreasing order:

  * `[7, 2]` becomes `[2, 7]`.
  * `[3]` remains unchanged.



**Example 2:**

**Input:** grid = [[0,1],[1,2]]

**Output:** [[2,1],[1,0]]

**Explanation:**

![](../java/images/lc_3446_sort_matrix_by_diagonals_img2.png)

The diagonals with a black arrow must be non-increasing, so `[0, 2]` is changed to `[2, 0]`. The other diagonals are already in the correct order.

**Example 3:**

**Input:** grid = [[1]]

**Output:** [[1]]

**Explanation:**

Diagonals with exactly one element are already in order, so no changes are needed.

**Constraints:**

  * `grid.length == grid[i].length == n`
  * `1 <= n <= 10`
  * `-10^5 <= grid[i][j] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3446_SortMatrixByDiagonals_Approach1_test.py`](../../../../../../test/python/matrix/lc_3446_sort_matrix_by_diagonals/Solution3446_SortMatrixByDiagonals_Approach1_test.py) · [`Solution3446_SortMatrixByDiagonals_Approach2_test.py`](../../../../../../test/python/matrix/lc_3446_sort_matrix_by_diagonals/Solution3446_SortMatrixByDiagonals_Approach2_test.py) · [`Solution3446_SortMatrixByDiagonals_Approach3_test.py`](../../../../../../test/python/matrix/lc_3446_sort_matrix_by_diagonals/Solution3446_SortMatrixByDiagonals_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3446_SortMatrixByDiagonals_Approach1.py`](./Solution3446_SortMatrixByDiagonals_Approach1.py)

```python
class Solution3446_SortMatrixByDiagonals_Approach1:
    def sortMatrix(self, grid: List[List[int]]) -> List[List[int]]:
        n = len(grid)

        for i in range(n):
            tmp = [grid[i + j][j] for j in range(n - i)]
            tmp.sort(reverse=True)
            for j in range(n - i):
                grid[i + j][j] = tmp[j]

        for j in range(1, n):
            tmp = [grid[i][j + i] for i in range(n - j)]
            tmp.sort()
            for i in range(n - j):
                grid[i][j + i] = tmp[i]

        return grid
```

### 🐍 Python 2: Sort Matrix | Most Efficient | Java | C++ | C | C# |Python3 | Go | JS | TS — [`Solution3446_SortMatrixByDiagonals_Approach2.py`](./Solution3446_SortMatrixByDiagonals_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The matrix needs to be sorted along its diagonals, but with different rules depending on whether the diagonal belongs to the bottom-left triangle (including the main diagonal) or the top-right triangle.
  - Bottom-left diagonals → sort in non-increasing order.
  - Top-right diagonals → sort in non-decreasing order.
- This suggests grouping numbers by diagonals (where each diagonal can be uniquely identified by i - j) and then sorting them appropriately.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Each diagonal can be mapped using the key i - j:
  - If i - j >= 0 → bottom-left → sort in descending order.
  - If i - j < 0 → top-right → sort in ascending order.
- To efficiently sort while building the matrix back:
  - Use a min-heap (PriorityQueue) for ascending order (top-right).
  - Use a max-heap (PriorityQueue with reverse order) for descending order (bottom-left).
 - Traverse the matrix once to collect elements into their corresponding priority queues.
 - Traverse the matrix again, and for each cell (i, j) fetch the next element from its diagonal’s heap.
 - Return the modified matrix.
**Complexity**

- Time complexity: O (M∗Nlog(M∗N))
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (M*N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sort-matrix-by-diagonals/solutions/7129398/)_

```python
class Solution3446_SortMatrixByDiagonals_Approach2:
    def sortMatrix(self, grid: List[List[int]]) -> List[List[int]]:
        import heapq
        n, m = len(grid), len(grid[0])
        diags = {}

        for i in range(n):
            for j in range(m):
                key = i - j
                if key not in diags: diags[key] = []
                if key < 0: heapq.heappush(diags[key], grid[i][j])
                else: heapq.heappush(diags[key], -grid[i][j])

        for i in range(n):
            for j in range(m):
                key = i - j
                if key < 0: grid[i][j] = heapq.heappop(diags[key])
                else: grid[i][j] = -heapq.heappop(diags[key])
        return grid
```

### 🐍 Python 3: sort diagonals||beats 100% — [`Solution3446_SortMatrixByDiagonals_Approach3.py`](./Solution3446_SortMatrixByDiagonals_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
A very easy question on matrix with tiny testcases, even much smaller than the similar question `1329. Sort the Matrix Diagonally`
Reuse `grid`; C++ & Python are made.
[Please turn on the English subtiltles, the Python code is made during filming]
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare `diag[10]` as the global variable as the temp array
2. let `n=|grid|`
3. Compute the upper triangle part `i<j` as follows

4. The lower triangle part `i>=j` is proceeding in the similar way; but sort `diag` w.r.t. the descending order
5. return `grid`
6. Since `diag` has at most 10 elements, it's no need to replace `std::sort` by other sorting method(but for the size<=4, bubble sort is the most efficient one)
7. Python code is done in the simila way.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n^2\log n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(10)$
**Code||C++ 0ms|Py3 10ms**

_Explanation source: [original post](https://leetcode.com/problems/sort-matrix-by-diagonals/solutions/7129343/)_

```python
class Solution3446_SortMatrixByDiagonals_Approach3:
    def sortMatrix(self, grid: List[List[int]]) -> List[List[int]]:
        n=len(grid)
        # upper right triangle j=i+d
        for d in range(n-2, 0, -1):
            diag=sorted(grid[i][i+d] for i in range(n-d))
            for i, x in enumerate(diag):
                grid[i][i+d]=x
        # lower left triangle i=j+d
        for d in range(n-1):
            diag=sorted((grid[j+d][j] for j in range(n-d)), reverse=True)
            for j, x in enumerate(diag):
                grid[j+d][j]=x
        return grid
```
