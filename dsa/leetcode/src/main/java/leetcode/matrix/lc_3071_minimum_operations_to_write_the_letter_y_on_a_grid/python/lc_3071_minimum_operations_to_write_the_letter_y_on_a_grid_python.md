[← Back to Matrices & Grids](../../README.md)

# 🧩 #3071 — Minimum Operations to Write the Letter Y on a Grid (Python)

## 📖 Problem Statement

You are given a **0-indexed** `n x n` grid where `n` is odd, and `grid[r][c]` is `0`, `1`, or `2`.

We say that a cell belongs to the Letter **Y** if it belongs to one of the following:

  * The diagonal starting at the top-left cell and ending at the center cell of the grid.
  * The diagonal starting at the top-right cell and ending at the center cell of the grid.
  * The vertical line starting at the center cell and ending at the bottom border of the grid.



The Letter **Y** is written on the grid if and only if:

  * All values at cells belonging to the Y are equal.
  * All values at cells not belonging to the Y are equal.
  * The values at cells belonging to the Y are different from the values at cells not belonging to the Y.



Return _the**minimum** number of operations needed to write the letter Y on the grid given that in one operation you can change the value at any cell to_ `0` _,_ `1` _,_ _or_ `2` _._

**Example 1:**

![](../java/images/lc_3071_minimum_operations_to_write_the_letter_y_on_a_grid_img1.png)
    
    
    **Input:** grid = [[1,2,2],[1,1,0],[0,1,0]]
    **Output:** 3
    **Explanation:** We can write Y on the grid by applying the changes highlighted in blue in the image above. After the operations, all cells that belong to Y, denoted in bold, have the same value of 1 while those that do not belong to Y are equal to 0.
    It can be shown that 3 is the minimum number of operations needed to write Y on the grid.
    

**Example 2:**

![](../java/images/lc_3071_minimum_operations_to_write_the_letter_y_on_a_grid_img2.png)
    
    
    **Input:** grid = [[0,1,0,1,0],[2,1,0,1,2],[2,2,2,0,1],[2,2,2,2,2],[2,1,2,2,2]]
    **Output:** 12
    **Explanation:** We can write Y on the grid by applying the changes highlighted in blue in the image above. After the operations, all cells that belong to Y, denoted in bold, have the same value of 0 while those that do not belong to Y are equal to 2. 
    It can be shown that 12 is the minimum number of operations needed to write Y on the grid.

**Constraints:**

  * `3 <= n <= 49 `
  * `n == grid.length == grid[i].length`
  * `0 <= grid[i][j] <= 2`
  * `n` is odd.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach1_test.py`](../../../../../../test/python/matrix/lc_3071_minimum_operations_to_write_the_letter_y_on_a_grid/Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach1_test.py) · [`Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach2_test.py`](../../../../../../test/python/matrix/lc_3071_minimum_operations_to_write_the_letter_y_on_a_grid/Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach2_test.py) · [`Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach3_test.py`](../../../../../../test/python/matrix/lc_3071_minimum_operations_to_write_the_letter_y_on_a_grid/Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach3_test.py)

### 🐍 Python 1: Python 3 || Counters, w/ explanation || T/S: 99% / 45% — [`Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach1.py`](./Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach1.py)

#### 📝 Explanation

Here's the plan:

1. We determine the values on the *Y* (except the center) and store them in `y`.

1. We store the counts of `y` in `ctr1` and add in the center value to `ctr1`.
2. We determine the values outside the *Y* and store them in `ctr2`.
3. We return the optimum solution from the six possibilities.

[https://leetcode.com/problems/minimum-operations-to-write-the-letter-y-on-a-grid/submissions/1192988466/](https://leetcode.com/problems/minimum-operations-to-write-the-letter-y-on-a-grid/submissions/1192988466/)

I could be wrong, but I think that time complexity is *O*(*N*^2) and space complexity is *O*(*N*^2), in which *N* ~ `n`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-write-the-letter-y-on-a-grid/solutions/4818606/)_

```python
class Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach1:
    def minimumOperationsToWriteY(self, grid: List[List[int]]) -> int:

        n  = len(grid)   
        n2 = n//2

        y = ((grid[i][i], grid[n-i-1][n2],          #  <-- 1)
                grid[i][n-i-1]) for i in range(n2)) # 

        ctr1 = Counter(chain(*y))                   #  <-- 2)
        ctr1[grid[n2][n2]]+= 1                      #

        ctr2 = Counter(chain(*grid)) - ctr1         #  <-- 3)

        return n*n - max(                           #  <-- 4)
                ctr1[0]+ctr2[1], ctr1[1]+ctr2[0],
                ctr1[0]+ctr2[2], ctr1[2]+ctr2[0], 
                ctr1[1]+ctr2[2], ctr1[2]+ctr2[1])
```

### 🐍 Python 2: Beginner Friendly Python Solution — [`Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach2.py`](./Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach2.py)

```python
class Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach2:
    def minimumOperationsToWriteY(self, grid: List[List[int]]) -> int:
        y_count  = {0: 0, 1: 0, 2: 0}
        non_count = {0: 0, 1: 0, 2: 0}

        n = len(grid)
        mid = n // 2

        for r in range(n):
            for c in range(n):
                if r < mid:  # above midpoint
                    if c == r or c == (n - r - 1): #diagonal
                        y_count[grid[r][c]] += 1
                    else:
                        non_count[grid[r][c]] += 1
                else:  # below midpoint     
                    if c == mid: # center column
                        y_count[grid[r][c]] += 1
                    else:
                        non_count[grid[r][c]] += 1

        total_y = 0 
        for key in y_count: 
            total_y += y_count[key] 

        total_others = (n*n)-total_y
        min_ops = float("inf")

        for a in (0, 1, 2): #brute force check all combinations
            for b in (0, 1, 2):
                if a==b:
                    continue
                ops = (total_y - y_count[a]) + (total_others - non_count[b])
                min_ops = min(ops, min_ops)

        return min_ops
```

### 🐍 Python 3: Simple loops and counters in python — [`Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach3.py`](./Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach3.py)

```python
class Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach3:
    def minimumOperationsToWriteY(self, grid: List[List[int]]) -> int:
        # initialize variables & counters
        ops = []
        end = len(grid)-1
        mid = end / 2

        fill_dict = {0: 0, 1: 0, 2: 0} 
        y_dict = {0: 0, 1: 0, 2: 0}

        # traverse grid and count occurrence
        for r in range(len(grid)):
            for c in range(len(grid)):
                # Y antlers
                if ((r==c or r==end-c) and r<mid):
                    y_dict[grid[r][c]] = y_dict[grid[r][c]] + 1
                # Y stem
                elif c==mid and r>=mid:
                    y_dict[grid[r][c]] = y_dict[grid[r][c]] + 1
                # Fill
                else:
                    fill_dict[grid[r][c]] = fill_dict[grid[r][c]] + 1

        # calculate all possibilities
        for f_key,f_val in fill_dict.items():
            for y_key, y_val in y_dict.items():
                if y_key != f_key:
                    ops.append( sum(fill_dict.values()) - fill_dict[f_key] + sum(y_dict.values()) - y_dict[y_key] )

        # return minimum number of operations 
        return min(ops)
```
