[← Back to Dynamic Programming](../../README.md)

# 🧩 #1504 — Count Submatrices With All Ones (Python)

## 📖 Problem Statement

Given an `m x n` binary matrix `mat`, _return the number of**submatrices** that have all ones_.

**Example 1:**

![](../java/images/lc_1504_count_submatrices_with_all_ones_img1.jpg)
    
    
    **Input:** mat = [[1,0,1],[1,1,0],[1,1,0]]
    **Output:** 13
    **Explanation:** 
    There are 6 rectangles of side 1x1.
    There are 2 rectangles of side 1x2.
    There are 3 rectangles of side 2x1.
    There is 1 rectangle of side 2x2. 
    There is 1 rectangle of side 3x1.
    Total number of rectangles = 6 + 2 + 3 + 1 + 1 = 13.
    

**Example 2:**

![](../java/images/lc_1504_count_submatrices_with_all_ones_img2.jpg)
    
    
    **Input:** mat = [[0,1,1,0],[0,1,1,1],[1,1,1,0]]
    **Output:** 24
    **Explanation:** 
    There are 8 rectangles of side 1x1.
    There are 5 rectangles of side 1x2.
    There are 2 rectangles of side 1x3. 
    There are 4 rectangles of side 2x1.
    There are 2 rectangles of side 2x2. 
    There are 2 rectangles of side 3x1. 
    There is 1 rectangle of side 3x2. 
    Total number of rectangles = 8 + 5 + 2 + 4 + 2 + 2 + 1 = 24.
    

**Constraints:**

  * `1 <= m, n <= 150`
  * `mat[i][j]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1504_CountSubmatricesWithAllOnes_Approach1_test.py`](../../../../../../test/python/dp/lc_1504_count_submatrices_with_all_ones/Solution1504_CountSubmatricesWithAllOnes_Approach1_test.py) · [`Solution1504_CountSubmatricesWithAllOnes_Approach2_test.py`](../../../../../../test/python/dp/lc_1504_count_submatrices_with_all_ones/Solution1504_CountSubmatricesWithAllOnes_Approach2_test.py) · [`Solution1504_CountSubmatricesWithAllOnes_Approach3_test.py`](../../../../../../test/python/dp/lc_1504_count_submatrices_with_all_ones/Solution1504_CountSubmatricesWithAllOnes_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1504_CountSubmatricesWithAllOnes_Approach1.py`](./Solution1504_CountSubmatricesWithAllOnes_Approach1.py)

```python
class Solution1504_CountSubmatricesWithAllOnes_Approach1:
    def numSubmat(self, mat: List[List[int]]) -> int:
        m, n = len(mat), len(mat[0])
        res = 0
        row = [[0] * n for _ in range(m)]
        for i in range(m):
            for j in range(n):
                if j == 0:
                    row[i][j] = mat[i][j]
                else:
                    row[i][j] = 0 if mat[i][j] == 0 else row[i][j - 1] + 1
                cur = row[i][j]
                for k in range(i, -1, -1):
                    cur = min(cur, row[k][j])
                    if cur == 0:
                        break
                    res += cur
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1504_CountSubmatricesWithAllOnes_Approach2.py`](./Solution1504_CountSubmatricesWithAllOnes_Approach2.py)

```python
class Solution1504_CountSubmatricesWithAllOnes_Approach2:
    def numSubmat(self, mat: List[List[int]]) -> int:
        heights = [0] * len(mat[0])
        res = 0
        for row in mat:
            for i, x in enumerate(row):
                heights[i] = 0 if x == 0 else heights[i] + 1
            stack = [[-1, 0, -1]]
            for i, h in enumerate(heights):
                while stack[-1][2] >= h:
                    stack.pop()
                j, prev, _ = stack[-1]
                cur = prev + (i - j) * h
                stack.append([i, cur, h])
                res += cur
        return res
```

### 🐍 Python 3: Count Submatrices With All Ones | 100% Beat | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution1504_CountSubmatricesWithAllOnes_Approach3.py`](./Solution1504_CountSubmatricesWithAllOnes_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks us to count all submatrices that consist entirely of ones. A direct way would be to check every possible submatrix, but that would be too slow.
Instead, notice that each row can be treated like the base of a histogram where the height at each column represents how many consecutive ones extend upward. For example, if a column has value 3, it means there are three continuous ones stacked vertically up to this row.
Now the task reduces to:
For each row, count the number of submatrices that end at this row.
This is equivalent to counting the number of rectangles in a histogram formed by the heights.
To do this efficiently, we use a monotonic increasing stack:
- It helps maintain previous smaller heights.
- For each column, we calculate how many submatrices end at this position.
- By accumulating these counts, we avoid repeatedly scanning backward for minimum heights.

This reduces the complexity to O(rows × cols), making it optimal for large matrices.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Build Heights (Histogram Representation):
- Traverse the matrix row by row.
- For each row, update an array h where h[j] represents the number of consecutive 1s ending at column j up to the current row.
- If mat[i][j] == 0, reset h[j] = 0; otherwise, increment it.
2. Count Submatrices per Row:
- For each row (after updating h), count how many submatrices end at this row.
- This reduces to counting rectangles in a histogram defined by h.
3. Monotonic Stack Optimization:
- Use a stack to keep indices of increasing heights.
- For each column i:
A). Pop from the stack until it is strictly increasing.
B). If the stack is not empty, calculate submatrices using the previous smaller element’s index.
C). Otherwise, calculate directly with h[i] * (i + 1).
- Maintain an auxiliary array sum[i] that stores the total number of submatrices ending exactly at column i.
- Accumulate sum[i] into the result.
4. Final Result:
- Repeat the process for all rows and add the counts.
- The sum gives the total number of submatrices with all ones.
**Complexity**

- Time complexity: O (R∗C)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-submatrices-with-all-ones/solutions/7104868/)_

```python
class Solution1504_CountSubmatricesWithAllOnes_Approach3:
    def numSubmat(self, mat: List[List[int]]) -> int:
        r, c = len(mat), len(mat[0])
        h = [0] * c
        ans = 0
        for i in range(r):
            for j in range(c):
                h[j] = h[j] + 1 if mat[i][j] else 0
            sumv, st = [0] * c, []
            for j in range(c):
                while st and h[st[-1]] >= h[j]:
                    st.pop()
                if st:
                    p = st[-1]
                    sumv[j] = sumv[p] + h[j] * (j - p)
                else:
                    sumv[j] = h[j] * (j + 1)
                st.append(j)
                ans += sumv[j]
        return ans
```
