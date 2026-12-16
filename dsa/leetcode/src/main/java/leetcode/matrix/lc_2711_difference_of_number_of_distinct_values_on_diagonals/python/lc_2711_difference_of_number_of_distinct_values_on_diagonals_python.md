[← Back to Matrices & Grids](../../README.md)

# 🧩 #2711 — Difference of Number of Distinct Values on Diagonals (Python)

## 📖 Problem Statement

Given a 2D `grid` of size `m x n`, you should find the matrix `answer` of size `m x n`.

The cell `answer[r][c]` is calculated by looking at the diagonal values of the cell `grid[r][c]`:

  * Let `leftAbove[r][c]` be the number of **distinct** values on the diagonal to the left and above the cell `grid[r][c]` not including the cell `grid[r][c]` itself.
  * Let `rightBelow[r][c]` be the number of **distinct** values on the diagonal to the right and below the cell `grid[r][c]`, not including the cell `grid[r][c]` itself.
  * Then `answer[r][c] = |leftAbove[r][c] - rightBelow[r][c]|`.



A **matrix diagonal** is a diagonal line of cells starting from some cell in either the topmost row or leftmost column and going in the bottom-right direction until the end of the matrix is reached.

  * For example, in the below diagram the diagonal is highlighted using the cell with indices `(2, 3)` colored gray: 
    * Red-colored cells are left and above the cell.
    * Blue-colored cells are right and below the cell.



![](../java/images/lc_2711_difference_of_number_of_distinct_values_on_diagonals_img1.png)

Return the matrix `answer`.

**Example 1:**

**Input:** grid = [[1,2,3],[3,1,5],[3,2,1]]

**Output:** Output: [[1,1,0],[1,0,1],[0,1,1]]

**Explanation:**

To calculate the `answer` cells:

answer | left-above elements | leftAbove | right-below elements | rightBelow | |leftAbove - rightBelow|  
---|---|---|---|---|---  
[0][0] | [] | 0 | [grid[1][1], grid[2][2]] | |{1, 1}| = 1 | 1  
[0][1] | [] | 0 | [grid[1][2]] | |{5}| = 1 | 1  
[0][2] | [] | 0 | [] | 0 | 0  
[1][0] | [] | 0 | [grid[2][1]] | |{2}| = 1 | 1  
[1][1] | [grid[0][0]] | |{1}| = 1 | [grid[2][2]] | |{1}| = 1 | 0  
[1][2] | [grid[0][1]] | |{2}| = 1 | [] | 0 | 1  
[2][0] | [] | 0 | [] | 0 | 0  
[2][1] | [grid[1][0]] | |{3}| = 1 | [] | 0 | 1  
[2][2] | [grid[0][0], grid[1][1]] | |{1, 1}| = 1 | [] | 0 | 1  
  
**Example 2:**

**Input:** grid = [[1]]

**Output:** Output: [[0]]

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n, grid[i][j] <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach1_test.py`](../../../../../../test/python/matrix/lc_2711_difference_of_number_of_distinct_values_on_diagonals/Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach1_test.py) · [`Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach2_test.py`](../../../../../../test/python/matrix/lc_2711_difference_of_number_of_distinct_values_on_diagonals/Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach2_test.py) · [`Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach3_test.py`](../../../../../../test/python/matrix/lc_2711_difference_of_number_of_distinct_values_on_diagonals/Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach3_test.py)

### 🐍 Python 1: Very easy solution O(m*n) — [`Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach1.py`](./Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach1.py)

#### 📝 Explanation

**Intuition**

When we iterate from top-left to bottom-right we already know the left-above diagonal and when we itereta from bottom-down to top-left we already know the right-down diagonal.

Based on this approch we save the unique value of the diagonal based on iteration and we save the first part of answer eqaution, for example leftAbove on the answer matrix. With the same approch for rightDown and we update the value of answer matrix in position i,j based of the previous iteration and the newone
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

Iterate from top-left to bottom-right in order to fill the matrix answer we the leftabove value for each position.

The second the to iterare from bottom-right to top-left to update the value of answer matrix with che finale equation.

To evaluete the number of unique value we save the values on hashmap
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(m*n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(m*n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/difference-of-number-of-distinct-values-on-diagonals/solutions/7546917/)_

```python
class Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach1:
    def differenceOfDistinctValues(self, grid: List[List[int]]) -> List[List[int]]:
        ROW=len(grid)
        COL=len(grid[0])
        answer=[[0]*COL for _ in range(ROW)]

        diagonal=collections.defaultdict(set)

        for i in range(ROW):
            for j in range(COL):

                answer[i][j]=len(diagonal[i-j])
                diagonal[i-j].add(grid[i][j])

        diagonal=collections.defaultdict(set)

        for i in range(ROW-1, -1, -1):
            for j in range(COL-1, -1,-1):
                right=len(diagonal[i-j])
                diagonal[i-j].add(grid[i][j])
                answer[i][j]=abs(answer[i][j]-right)
        return answer
```

### 🐍 Python 2: ✅ Diagonal Traverse | O(mn) — [`Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach2.py`](./Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach2.py)

#### 📝 Explanation

**Approach**

We can traverse the matrix diagonal by diagonal and calculate result using sliding window. To traverse matrix diagonal by diagonal we will find starting points of all diagonals, it's just first row + first col

Then for each diagonal we find it's length

So values of the diagonal will be

After that first we build right below Counter with all the values. We use counter instead of set to handle multioccurences correctly.

And then we traverse diagonal and move elements from right_below to left_above one by one and saving the result.

**Complexity**

- Time complexity:  $$O(m*n)$$
- Space complexity:  $$O(m + n)$$ to store right_below and left_above

_Explanation source: [original post](https://leetcode.com/problems/difference-of-number-of-distinct-values-on-diagonals/solutions/7534842/)_

```python
class Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach2:
    def differenceOfDistinctValues(self, grid: List[List[int]]) -> List[List[int]]:
        rows, cols = len(grid), len(grid[0])
        result = [[0] * cols for _ in range(rows)]

        # diagonals start points
        starts = [(0, c) for c in range(cols)] + [(r, 0) for r in range(1, rows)]
        for r0, c0 in starts:
            # Build right_below
            diag_len = min(rows - r0, cols - c0)
            right_below = Counter(grid[r0 + i][c0 + i] for i in range(diag_len))

            # Calculate result using window
            left_above = Counter()
            for i in range(diag_len):
                val = grid[r0 + i][c0 + i]
                right_below[val] -= 1
                if right_below[val] == 0:
                    del right_below[val]
                result[r0 + i][c0 + i] = abs(len(left_above) - len(right_below))
                left_above[val] += 1

        return result
```

### 🐍 Python 3: Simple Python Solution - Beats 100% — [`Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach3.py`](./Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach3.py)

```python
class Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach3:
    def differenceOfDistinctValues(self, grid: list[list[int]]) -> list[list[int]]:
        def helper(x,y):
            pos, val = [], []
            while x < m and y < n:
                pos.append((x,y))
                val.append(grid[x][y])
                x += 1
                y += 1
            l = len(val)
            prefix, suffix = [0]*l, [0]*l
            s = set()
            for t in range(l):
                prefix[t] = len(s)
                s.add(val[t])
            s.clear()
            for t in range(l-1, -1, -1):
                suffix[t] = len(s)
                s.add(val[t])
            for t,(x,y) in enumerate(pos):
                answer[x][y] = abs(prefix[t]-suffix[t])

        m, n = len(grid), len(grid[0])
        answer = [[0]*n for _ in range(m)]
        for j in range(n):
            helper(0,j)
        for i in range(1,m):
            helper(i,0)
        return answer
```
