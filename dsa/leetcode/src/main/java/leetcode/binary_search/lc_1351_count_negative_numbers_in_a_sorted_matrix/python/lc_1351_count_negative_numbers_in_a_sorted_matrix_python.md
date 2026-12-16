[← Back to Binary Search](../../README.md)

# 🧩 #1351 — Count Negative Numbers in a Sorted Matrix (Python)

## 📖 Problem Statement

Given a `m x n` matrix `grid` which is sorted in non-increasing order both row-wise and column-wise, return _the number of**negative** numbers in_ `grid`.

**Example 1:**
    
    
    **Input:** grid = [[4,3,2,-1],[3,2,1,-1],[1,1,-1,-2],[-1,-1,-2,-3]]
    **Output:** 8
    **Explanation:** There are 8 negatives number in the matrix.
    

**Example 2:**
    
    
    **Input:** grid = [[3,2],[1,0]]
    **Output:** 0
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 100`
  * `-100 <= grid[i][j] <= 100`



**Follow up:** Could you find an `O(n + m)` solution?

---

## 🐍 Python Solutions

**Python tests:** [`Solution1351_CountNegativeNumbersInASortedMatrix_test.py`](../../../../../../test/python/binary_search/lc_1351_count_negative_numbers_in_a_sorted_matrix/Solution1351_CountNegativeNumbersInASortedMatrix_test.py)

### 🐍 Python 1: Python 3   ||   2 lines,  binary search   ||   T/S: 99% / 95% — [`Solution1351_CountNegativeNumbersInASortedMatrix.py`](./Solution1351_CountNegativeNumbersInASortedMatrix.py)

#### 📝 Explanation

[https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/submissions/1867039172/](https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/submissions/1867039172/)

I could be wrong, but I think that time complexity is *O*(*M*log*N*) and space complexity is *O*(1), in which *M* ~ `len(grid)` and *N* ~ `len(grid[0])`.

_Explanation source: [original post](https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/solutions/4543367/)_

```python
class Solution1351_CountNegativeNumbersInASortedMatrix:
    def countNegatives(self, grid: List[List[int]]) -> int:

        bin = lambda y: bisect_right(y, .5, key = lambda x: -x)
        return len(grid)*len(grid[0])- sum(map(bin, grid))
```
