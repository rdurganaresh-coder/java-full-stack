[← Back to Matrices & Grids](../../README.md)

# 🧩 #3402 — Minimum Operations to Make Columns Strictly Increasing (Python)

## 📖 Problem Statement

You are given a `m x n` matrix `grid` consisting of **non-negative** integers.

In one operation, you can increment the value of any `grid[i][j]` by 1.

Return the **minimum** number of operations needed to make all columns of `grid` **strictly increasing**.

**Example 1:**

**Input:** grid = [[3,2],[1,3],[3,4],[0,1]]

**Output:** 15

**Explanation:**

  * To make the `0^th` column strictly increasing, we can apply 3 operations on `grid[1][0]`, 2 operations on `grid[2][0]`, and 6 operations on `grid[3][0]`.
  * To make the `1^st` column strictly increasing, we can apply 4 operations on `grid[3][1]`.

![](../java/images/lc_3402_minimum_operations_to_make_columns_strictly_increasing_img1.png)

**Example 2:**

**Input:** grid = [[3,2,1],[2,1,0],[1,2,3]]

**Output:** 12

**Explanation:**

  * To make the `0^th` column strictly increasing, we can apply 2 operations on `grid[1][0]`, and 4 operations on `grid[2][0]`.
  * To make the `1^st` column strictly increasing, we can apply 2 operations on `grid[1][1]`, and 2 operations on `grid[2][1]`.
  * To make the `2^nd` column strictly increasing, we can apply 2 operations on `grid[1][2]`.

![](../java/images/lc_3402_minimum_operations_to_make_columns_strictly_increasing_img2.png)

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 50`
  * `0 <= grid[i][j] < 2500`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach1_test.py`](../../../../../../test/python/matrix/lc_3402_minimum_operations_to_make_columns_strictly_increasing/Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach1_test.py) · [`Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2_test.py`](../../../../../../test/python/matrix/lc_3402_minimum_operations_to_make_columns_strictly_increasing/Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2_test.py) · [`Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach3_test.py`](../../../../../../test/python/matrix/lc_3402_minimum_operations_to_make_columns_strictly_increasing/Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach3_test.py)

### 🐍 Python 1: Python3 || 6 lines, mapping  || T/S: 57% / 53% — [`Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach1.py`](./Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach1.py)

#### 📝 Explanation

[https://leetcode.com/problems/minimum-operations-to-make-columns-strictly-increasing/submissions/1491425601/](https://leetcode.com/problems/minimum-operations-to-make-columns-strictly-increasing/submissions/1491425601/)

I could be wrong, but I think that time complexity is *O*(*MN*) and space complexity is *O*(*M*), in which *M, N* ~ `m, n`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-columns-strictly-increasing/solutions/6200659/)_

```python
class Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach1:
    def minimumOperations(self, grid: List[List[int]]) -> int:

        def sm(row: List[int])-> int:
            init = sum(row)

            for i in range(1, len(row)):
                row[i] = max(row[i], row[i-1] + 1)

            return sum(row) - init


        return sum(map(sm, map(list, zip(*grid))))
```

### 🐍 Python 2: 🪟[C++/Java/Python/JavaScript]✅| ⚡BEST SOLUTION 🗝️| BEATS 💯⌛ — [`Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2.py`](./Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2.py)

#### 📝 Explanation

**Intuition**

To make each column in the grid strictly increasing, we need to ensure that every element in a column is strictly greater than the one above it. If an element is not greater, we calculate the difference required to make it valid and increment the value. This ensures the column maintains the strictly increasing property with the minimum number of operations.

**Approach**

1. Initialize `operations` to 0 to store the total number of operations needed.
2. For each column in the grid:
   - Iterate through the rows starting from the second row (index 1).
   - For the current element, check if it is less than or equal to the element directly above it:
     - If true, calculate the difference needed to make it greater by at least 1.
     - Add the difference to `operations` and update the current element to the new value.
3. After processing all columns, return the total number of `operations`.

**Complexity**

- **Time Complexity**:
  \( O(m \times n) \), where \( m \) is the number of rows and \( n \) is the number of columns.
  We traverse all elements of the grid once.
- **Space Complexity**:
  \( O(1) \), as no additional space proportional to the input size is used.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-columns-strictly-increasing/solutions/6274154/)_

```python
class Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2:
    def minimumOperations(self, grid: List[List[int]]) -> int:
        total_ops = 0
        for col in range(len(grid[0])):
            prev_val = -1
            for row in range(len(grid)):
                if grid[row][col] <= prev_val:
                    total_ops += prev_val - grid[row][col] + 1
                    prev_val += 1
                else:
                    prev_val = grid[row][col]
        return total_ops
```

### 🐍 Python 3: simple approach — [`Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach3.py`](./Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
**o(M*N)**

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(1)

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-columns-strictly-increasing/solutions/6199496/)_

```python
class Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach3:
    def minimumOperations(self, grid: List[List[int]]) -> int:
        result=0
        for i in range(1,len(grid)):
            for j in range(len(grid[0])):
                if grid[i][j]<=grid[i-1][j]:
                    value=grid[i-1][j]-grid[i][j]+1
                    result+=value
                    grid[i][j]+=value
        return result
```
