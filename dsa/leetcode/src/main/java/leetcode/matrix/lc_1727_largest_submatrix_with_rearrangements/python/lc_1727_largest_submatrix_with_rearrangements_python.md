[← Back to Matrices & Grids](../../README.md)

# 🧩 #1727 — Largest Submatrix With Rearrangements (Python)

## 📖 Problem Statement

You are given a binary matrix `matrix` of size `m x n`, and you are allowed to rearrange the **columns** of the `matrix` in any order.

Return _the area of the largest submatrix within_`matrix` _where**every** element of the submatrix is _`1` _after reordering the columns optimally._

**Example 1:**

![](../java/images/lc_1727_largest_submatrix_with_rearrangements_img1.png)
    
    
    **Input:** matrix = [[0,0,1],[1,1,1],[1,0,1]]
    **Output:** 4
    **Explanation:** You can rearrange the columns as shown above.
    The largest submatrix of 1s, in bold, has an area of 4.
    

**Example 2:**

![](../java/images/lc_1727_largest_submatrix_with_rearrangements_img2.png)
    
    
    **Input:** matrix = [[1,0,1,0,1]]
    **Output:** 3
    **Explanation:** You can rearrange the columns as shown above.
    The largest submatrix of 1s, in bold, has an area of 3.
    

**Example 3:**
    
    
    **Input:** matrix = [[1,1,0],[1,0,1]]
    **Output:** 2
    **Explanation:** Notice that you must rearrange entire columns, and there is no way to make a submatrix of 1s larger than an area of 2.
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m * n <= 10^5`
  * `matrix[i][j]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1727_LargestSubmatrixWithRearrangements_Approach1_test.py`](../../../../../../test/python/matrix/lc_1727_largest_submatrix_with_rearrangements/Solution1727_LargestSubmatrixWithRearrangements_Approach1_test.py) · [`Solution1727_LargestSubmatrixWithRearrangements_Approach2_test.py`](../../../../../../test/python/matrix/lc_1727_largest_submatrix_with_rearrangements/Solution1727_LargestSubmatrixWithRearrangements_Approach2_test.py) · [`Solution1727_LargestSubmatrixWithRearrangements_Approach3_test.py`](../../../../../../test/python/matrix/lc_1727_largest_submatrix_with_rearrangements/Solution1727_LargestSubmatrixWithRearrangements_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1727_LargestSubmatrixWithRearrangements_Approach1.py`](./Solution1727_LargestSubmatrixWithRearrangements_Approach1.py)

```python
class Solution1727_LargestSubmatrixWithRearrangements_Approach1:
    def largestSubmatrix(self, matrix: List[List[int]]) -> int:
        m = len(matrix)
        n = len(matrix[0])
        ans = 0

        for row in range(m):
            for col in range(n):
                if matrix[row][col] != 0 and row > 0:
                    matrix[row][col] += matrix[row - 1][col]

            curr_row = sorted(matrix[row], reverse=True)
            for i in range(n):
                ans = max(ans, curr_row[i] * (i + 1))

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1727_LargestSubmatrixWithRearrangements_Approach2.py`](./Solution1727_LargestSubmatrixWithRearrangements_Approach2.py)

```python
class Solution1727_LargestSubmatrixWithRearrangements_Approach2:
    def largestSubmatrix(self, matrix: List[List[int]]) -> int:
        m = len(matrix)
        n = len(matrix[0])
        prev_row = [0] * n
        ans = 0

        for row in range(m):
            curr_row = matrix[row][:]
            for col in range(n):
                if curr_row[col] != 0:
                    curr_row[col] += prev_row[col]

            sorted_row = sorted(curr_row, reverse=True)
            for i in range(n):
                ans = max(ans, sorted_row[i] * (i + 1))

            prev_row = curr_row

        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1727_LargestSubmatrixWithRearrangements_Approach3.py`](./Solution1727_LargestSubmatrixWithRearrangements_Approach3.py)

```python
class Solution1727_LargestSubmatrixWithRearrangements_Approach3:
    def largestSubmatrix(self, matrix: List[List[int]]) -> int:
        m = len(matrix)
        n = len(matrix[0])
        prev_heights = []
        ans = 0

        for row in range(m):
            heights = []
            seen = [False] * n

            for height, col in prev_heights:
                if matrix[row][col] == 1:
                    heights.append((height + 1, col))
                    seen[col] = True

            for col in range(n):
                if seen[col] == False and matrix[row][col] == 1:
                    heights.append((1, col))

            for i in range(len(heights)):
                ans = max(ans, heights[i][0] * (i + 1))

            prev_heights = heights

        return ans
```
