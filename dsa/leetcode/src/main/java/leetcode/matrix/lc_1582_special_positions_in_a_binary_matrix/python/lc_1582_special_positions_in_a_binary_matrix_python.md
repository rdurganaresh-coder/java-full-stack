[← Back to Matrices & Grids](../../README.md)

# 🧩 #1582 — Special Positions in a Binary Matrix (Python)

## 📖 Problem Statement

Given an `m x n` binary matrix `mat`, return _the number of special positions in_`mat` _._

A position `(i, j)` is called **special** if `mat[i][j] == 1` and all other elements in row `i` and column `j` are `0` (rows and columns are **0-indexed**).

**Example 1:**

![](../java/images/lc_1582_special_positions_in_a_binary_matrix_img1.jpg)
    
    
    **Input:** mat = [[1,0,0],[0,0,1],[1,0,0]]
    **Output:** 1
    **Explanation:** (1, 2) is a special position because mat[1][2] == 1 and all other elements in row 1 and column 2 are 0.
    

**Example 2:**

![](../java/images/lc_1582_special_positions_in_a_binary_matrix_img2.jpg)
    
    
    **Input:** mat = [[1,0,0],[0,1,0],[0,0,1]]
    **Output:** 3
    **Explanation:** (0, 0), (1, 1) and (2, 2) are special positions.
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 100`
  * `mat[i][j]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1582_SpecialPositionsInABinaryMatrix_Approach1_test.py`](../../../../../../test/python/matrix/lc_1582_special_positions_in_a_binary_matrix/Solution1582_SpecialPositionsInABinaryMatrix_Approach1_test.py) · [`Solution1582_SpecialPositionsInABinaryMatrix_Approach2_test.py`](../../../../../../test/python/matrix/lc_1582_special_positions_in_a_binary_matrix/Solution1582_SpecialPositionsInABinaryMatrix_Approach2_test.py) · [`Solution1582_SpecialPositionsInABinaryMatrix_Approach3_test.py`](../../../../../../test/python/matrix/lc_1582_special_positions_in_a_binary_matrix/Solution1582_SpecialPositionsInABinaryMatrix_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1582_SpecialPositionsInABinaryMatrix_Approach1.py`](./Solution1582_SpecialPositionsInABinaryMatrix_Approach1.py)

```python
class Solution1582_SpecialPositionsInABinaryMatrix_Approach1:
    def numSpecial(self, mat: List[List[int]]) -> int:
        ans = 0
        m = len(mat)
        n = len(mat[0])

        for row in range(m):
            for col in range(n):
                if mat[row][col] == 0:
                    continue

                good = True
                for r in range(m):
                    if r != row and mat[r][col] == 1:
                        good = False
                        break

                for c in range(n):
                    if c != col and mat[row][c] == 1:
                        good = False
                        break

                if good:
                    ans += 1

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1582_SpecialPositionsInABinaryMatrix_Approach2.py`](./Solution1582_SpecialPositionsInABinaryMatrix_Approach2.py)

```python
class Solution1582_SpecialPositionsInABinaryMatrix_Approach2:
    def numSpecial(self, mat: List[List[int]]) -> int:
        m = len(mat)
        n = len(mat[0])
        row_count = [0] * m
        col_count = [0] * n

        for row in range(m):
            for col in range(n):
                if mat[row][col] == 1:
                    row_count[row] += 1
                    col_count[col] += 1

        ans = 0
        for row in range(m):
            for col in range(n):
                if mat[row][col] == 1:
                    if row_count[row] == 1 and col_count[col] == 1:
                        ans += 1

        return ans
```

### 🐍 Python 3: The Only-One Rule (Row[i]=1 & Col[j]=1) | Beats 100% — [`Solution1582_SpecialPositionsInABinaryMatrix_Approach3.py`](./Solution1582_SpecialPositionsInABinaryMatrix_Approach3.py)

#### 📝 Explanation

**Intuition**

**A position (i, j) is special if**

- mat[i][j] == 1
- It is the only 1 in its row
- It is the only 1 in its column

Instead of checking the entire row and column every time (which would be inefficient), we can precompute how many 1s each row and column contains.

If a cell is 1 and both its row count and column count equal 1, then it must be special.

**Approach**

**Create two arrays**

- row[i] → count of 1s in row i
- col[j] → count of 1s in column j

**First pass**

- Traverse matrix
- Count 1s for every row and column

**Second pass**

- If mat[i][j] == 1
- AND row[i] == 1
- AND col[j] == 1
- Increase answer

**Complexity**

- Time complexity:O(m × n)

- Space complexity:O(m + n)

**Example**

**Step 1: Count 1s**

**Row counts**

- Each row contains exactly one 1.

**Column counts**

- Column 0 → two 1s
- Column 1 → zero 1s
- Column 2 → one 1
**Step 2: Check each 1**

**Final Answer**

_Explanation source: [original post](https://leetcode.com/problems/special-positions-in-a-binary-matrix/solutions/7623548/)_

```python
class Solution1582_SpecialPositionsInABinaryMatrix_Approach3:
    def numSpecial(self, mat):
        m, n = len(mat), len(mat[0])
        row = [0] * m
        col = [0] * n

        for i in range(m):
            for j in range(n):
                if mat[i][j] == 1:
                    row[i] += 1
                    col[j] += 1

        return sum(
            mat[i][j] == 1 and row[i] == 1 and col[j] == 1
            for i in range(m)
            for j in range(n)
        )
```
