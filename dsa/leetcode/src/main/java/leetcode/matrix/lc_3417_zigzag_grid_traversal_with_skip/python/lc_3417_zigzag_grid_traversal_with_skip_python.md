[← Back to Matrices & Grids](../../README.md)

# 🧩 #3417 — Zigzag Grid Traversal With Skip (Python)

## 📖 Problem Statement

You are given an `m x n` 2D array `grid` of **positive** integers.

Your task is to traverse `grid` in a **zigzag** pattern while skipping every **alternate** cell.

Zigzag pattern traversal is defined as following the below actions:

  * Start at the top-left cell `(0, 0)`.
  * Move _right_ within a row until the end of the row is reached.
  * Drop down to the next row, then traverse _left_ until the beginning of the row is reached.
  * Continue **alternating** between right and left traversal until every row has been traversed.



**Note** that you **must skip** every _alternate_ cell during the traversal.

Return an array of integers `result` containing, **in order** , the value of the cells visited during the zigzag traversal with skips.

**Example 1:**

**Input:** grid = [[1,2],[3,4]]

**Output:** [1,4]

**Explanation:**

**![](../java/images/lc_3417_zigzag_grid_traversal_with_skip_img1.png)**

**Example 2:**

**Input:** grid = [[2,1],[2,1],[2,1]]

**Output:** [2,1,2]

**Explanation:**

![](../java/images/lc_3417_zigzag_grid_traversal_with_skip_img2.png)

**Example 3:**

**Input:** grid = [[1,2,3],[4,5,6],[7,8,9]]

**Output:** [1,3,5,7,9]

**Explanation:**

![](../java/images/lc_3417_zigzag_grid_traversal_with_skip_img3.png)

**Constraints:**

  * `2 <= n == grid.length <= 50`
  * `2 <= m == grid[i].length <= 50`
  * `1 <= grid[i][j] <= 2500`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3417_ZigzagGridTraversalWithSkip_Approach1_test.py`](../../../../../../test/python/matrix/lc_3417_zigzag_grid_traversal_with_skip/Solution3417_ZigzagGridTraversalWithSkip_Approach1_test.py) · [`Solution3417_ZigzagGridTraversalWithSkip_Approach2_test.py`](../../../../../../test/python/matrix/lc_3417_zigzag_grid_traversal_with_skip/Solution3417_ZigzagGridTraversalWithSkip_Approach2_test.py) · [`Solution3417_ZigzagGridTraversalWithSkip_Approach3_test.py`](../../../../../../test/python/matrix/lc_3417_zigzag_grid_traversal_with_skip/Solution3417_ZigzagGridTraversalWithSkip_Approach3_test.py)

### 🐍 Python 1: Python Solution — [`Solution3417_ZigzagGridTraversalWithSkip_Approach1.py`](./Solution3417_ZigzagGridTraversalWithSkip_Approach1.py)

```python
class Solution3417_ZigzagGridTraversalWithSkip_Approach1:
    def zigzagTraversal(self, grid: List[List[int]]) -> List[int]:
        res = []
        for i, r in enumerate(grid):
            res += r[::-1] if i % 2 else r
        return res[::2]
```

### 🐍 Python 2: Python3 || 2 lines, reverse, chain  || T/S: 99% / 84% — [`Solution3417_ZigzagGridTraversalWithSkip_Approach2.py`](./Solution3417_ZigzagGridTraversalWithSkip_Approach2.py)

#### 📝 Explanation

We use Example 3 to illustrate.

Here's the plan:

1. We reverse (in place) the odd rows of *grid*:

2. We use *chain* to flatten *grid*:

3. We return the even-indexed elements of the flattened *grid*:

___

Here's the code

[https://leetcode.com/problems/zigzag-grid-traversal-with-skip/submissions/1506347548/](https://leetcode.com/problems/zigzag-grid-traversal-with-skip/submissions/1506347548/)

I could be wrong, but I think that time complexity is *O*(*MN*) and space complexity is *O*(*MN*), in which *M* ~ `len(grid)` and *N* ~ `len(grid[0])`.

_Explanation source: [original post](https://leetcode.com/problems/zigzag-grid-traversal-with-skip/solutions/6269982/)_

```python
class Solution3417_ZigzagGridTraversalWithSkip_Approach2:
    def zigzagTraversal(self, grid: List[List[int]]) -> List[int]:

        for row in grid[1::2]: row.reverse()        # <-- 1)

        return list(chain(*grid))[::2]              # <-- 2) & 3)
```

### 🐍 Python 3: Simple Python code — [`Solution3417_ZigzagGridTraversalWithSkip_Approach3.py`](./Solution3417_ZigzagGridTraversalWithSkip_Approach3.py)

#### 📝 Explanation

**Complexity**

- Time complexity:
$$O(m*n)$$

- Space complexity:
$$O(m*n)$$

_Explanation source: [original post](https://leetcode.com/problems/zigzag-grid-traversal-with-skip/solutions/6267328/)_

```python
class Solution3417_ZigzagGridTraversalWithSkip_Approach3:
    def zigzagTraversal(self, grid: List[List[int]]) -> List[int]:
        m, n = len(grid), len(grid[0]) 
        result = []


        for i in range(m):
            if i % 2 == 0: 
                row = grid[i][::2]  
            else:  
                row = grid[i][::-1][n%2::2]  
            result.extend(row)

        return result
```
