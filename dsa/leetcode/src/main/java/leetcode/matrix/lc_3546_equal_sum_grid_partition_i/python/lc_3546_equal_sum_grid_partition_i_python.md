[← Back to Matrices & Grids](../../README.md)

# 🧩 #3546 — Equal Sum Grid Partition I (Python)

## 📖 Problem Statement

You are given an `m x n` matrix `grid` of positive integers. Your task is to determine if it is possible to make **either one horizontal or one vertical cut** on the grid such that:

  * Each of the two resulting sections formed by the cut is **non-empty**.
  * The sum of the elements in both sections is **equal**.



Return `true` if such a partition exists; otherwise return `false`.

**Example 1:**

**Input:** grid = [[1,4],[2,3]]

**Output:** true

**Explanation:**

![](../java/images/lc_3546_equal_sum_grid_partition_i_img1.png)![](../java/images/lc_3546_equal_sum_grid_partition_i_img2.jpg)

A horizontal cut between row 0 and row 1 results in two non-empty sections, each with a sum of 5. Thus, the answer is `true`.

**Example 2:**

**Input:** grid = [[1,3],[2,4]]

**Output:** false

**Explanation:**

No horizontal or vertical cut results in two non-empty sections with equal sums. Thus, the answer is `false`.

**Constraints:**

  * `1 <= m == grid.length <= 10^5`
  * `1 <= n == grid[i].length <= 10^5`
  * `2 <= m * n <= 10^5`
  * `1 <= grid[i][j] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3546_EqualSumGridPartitionI_Approach1_test.py`](../../../../../../test/python/matrix/lc_3546_equal_sum_grid_partition_i/Solution3546_EqualSumGridPartitionI_Approach1_test.py) · [`Solution3546_EqualSumGridPartitionI_Approach2_test.py`](../../../../../../test/python/matrix/lc_3546_equal_sum_grid_partition_i/Solution3546_EqualSumGridPartitionI_Approach2_test.py) · [`Solution3546_EqualSumGridPartitionI_Approach3_test.py`](../../../../../../test/python/matrix/lc_3546_equal_sum_grid_partition_i/Solution3546_EqualSumGridPartitionI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3546_EqualSumGridPartitionI_Approach1.py`](./Solution3546_EqualSumGridPartitionI_Approach1.py)

```python
class Solution3546_EqualSumGridPartitionI_Approach1:
    def canPartitionGrid(self, grid: List[List[int]]) -> bool:
        m, n = len(grid), len(grid[0])
        sum = [[0] * (n + 1) for _ in range(m + 1)]
        total = 0
        for i in range(m):
            for j in range(n):
                sum[i + 1][j + 1] = (
                    sum[i + 1][j] + sum[i][j + 1] - sum[i][j] + grid[i][j]
                )
                total += grid[i][j]
        for i in range(m - 1):
            if total == sum[i + 1][n] * 2:
                return True
        for i in range(n - 1):
            if total == sum[m][i + 1] * 2:
                return True
        return False
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3546_EqualSumGridPartitionI_Approach2.py`](./Solution3546_EqualSumGridPartitionI_Approach2.py)

```python
class Solution3546_EqualSumGridPartitionI_Approach2:
    def canPartitionGrid(self, grid: List[List[int]]) -> bool:
        total = 0
        m = len(grid)
        n = len(grid[0])
        for i in range(m):
            for j in range(n):
                total += grid[i][j]
        for _ in range(2):
            sum_val = 0
            m = len(grid)
            n = len(grid[0])
            for i in range(m - 1):
                for j in range(n):
                    sum_val += grid[i][j]
                if sum_val * 2 == total:
                    return True
            grid = self.rotation(grid)
        return False

    def rotation(self, grid: List[List[int]]) -> List[List[int]]:
        m = len(grid)
        n = len(grid[0])
        tmp = [[0] * m for _ in range(n)]
        for i in range(m):
            for j in range(n):
                tmp[j][m - 1 - i] = grid[i][j]
        return tmp
```

### 🐍 Python 3: || ALL LANGUAGE SOLUTION || C++ / Java / Python / Rust / Go / JS / TS / C / C# / kotlin / Swift || — [`Solution3546_EqualSumGridPartitionI_Approach3.py`](./Solution3546_EqualSumGridPartitionI_Approach3.py)

#### 📝 Explanation

**If this solution helped you, please consider upvoting.**

**Have a nice day.**

_Explanation source: [original post](https://leetcode.com/problems/equal-sum-grid-partition-i/solutions/7689721/)_

```python
class Solution3546_EqualSumGridPartitionI_Approach3:
    def canPartitionGrid(self, grid: List[List[int]]) -> bool:
        m, n = len(grid), len(grid[0])
        total = sum(sum(row) for row in grid)

        if total % 2:
            return False

        target = total // 2
        s = 0

        for i in range(m - 1):
            s += sum(grid[i])
            if s == target:
                return True

        s = 0

        for j in range(n - 1):
            for i in range(m):
                s += grid[i][j]
            if s == target:
                return True

        return False
```
