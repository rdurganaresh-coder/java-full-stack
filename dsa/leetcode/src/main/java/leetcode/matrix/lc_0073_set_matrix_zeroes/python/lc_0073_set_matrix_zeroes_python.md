[← Back to Matrices & Grids](../../README.md)

# 🧩 #73 — Set Matrix Zeroes (Python)

## 📖 Problem Statement

Given an `m x n` integer matrix `matrix`, if an element is `0`, set its entire row and column to `0`'s.

You must do it [in place](https://en.wikipedia.org/wiki/In-place_algorithm).

**Example 1:**

![](../java/images/lc_0073_set_matrix_zeroes_img1.jpg)
    
    
    **Input:** matrix = [[1,1,1],[1,0,1],[1,1,1]]
    **Output:** [[1,0,1],[0,0,0],[1,0,1]]
    

**Example 2:**

![](../java/images/lc_0073_set_matrix_zeroes_img2.jpg)
    
    
    **Input:** matrix = [[0,1,2,0],[3,4,5,2],[1,3,1,5]]
    **Output:** [[0,0,0,0],[0,4,5,0],[0,3,1,0]]
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[0].length`
  * `1 <= m, n <= 200`
  * `-2^31 <= matrix[i][j] <= 2^31 - 1`



**Follow up:**

  * A straightforward solution using `O(mn)` space is probably a bad idea.
  * A simple improvement uses `O(m + n)` space, but still not the best solution.
  * Could you devise a constant space solution?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0073_SetMatrixZeroes_Approach1_test.py`](../../../../../../test/python/matrix/lc_0073_set_matrix_zeroes/Solution0073_SetMatrixZeroes_Approach1_test.py) · [`Solution0073_SetMatrixZeroes_Approach2_test.py`](../../../../../../test/python/matrix/lc_0073_set_matrix_zeroes/Solution0073_SetMatrixZeroes_Approach2_test.py) · [`Solution0073_SetMatrixZeroes_Approach3_test.py`](../../../../../../test/python/matrix/lc_0073_set_matrix_zeroes/Solution0073_SetMatrixZeroes_Approach3_test.py)

### 🐍 Python 1: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0073_SetMatrixZeroes_Approach1.py`](./Solution0073_SetMatrixZeroes_Approach1.py)

#### 📝 Explanation

**Key Idea**

1. **Marking Rows and Columns**:
   - Use the first row and the first column of the matrix as markers:
     - If `matrix[i][j] == 0`, mark `matrix[i][0]` and `matrix[0][j]` as 0.
   - This avoids the need for extra space while still keeping track of which rows and columns should be zeroed out.

2. **Handle Zeroes in Place**:
   - First, traverse the matrix (excluding the first row and column) and use the markers to set appropriate elements to zero.
   - Then, handle the first row and first column separately.

3. **Edge Case**:
   - To prevent overwriting the markers prematurely, keep track of whether the first row and first column themselves need to be zeroed out.

---

**Steps**

1. Traverse the matrix to identify zero elements.
   - Mark the corresponding row and column in the first row and column.

2. Traverse the matrix again (excluding the first row and column) to zero out cells based on the markers.

3. Zero out the first row and first column if necessary.

---

**Code Implementation**

**C++**

---

**Java**

---

**Python**

---

**Complexity**

- **Time Complexity**:  O(m × n)
  - Traverse the matrix twice: once to mark rows/columns and once to zero out cells.
- **Space Complexity**:  O(1)
  - No additional space is used apart from the input matrix itself.

---

_Explanation source: [original post](https://leetcode.com/problems/set-matrix-zeroes/solutions/6096537/)_

```python
class Solution0073_SetMatrixZeroes_Approach1:
    def setZeroes(self, matrix: List[List[int]]) -> None:
        m, n = len(matrix), len(matrix[0])
        firstRowZero = any(matrix[0][j] == 0 for j in range(n))
        firstColZero = any(matrix[i][0] == 0 for i in range(m))

        # Mark zeros in the first row and column
        for i in range(1, m):
            for j in range(1, n):
                if matrix[i][j] == 0:
                    matrix[i][0] = 0
                    matrix[0][j] = 0

        # Set matrix cells to zero based on markers
        for i in range(1, m):
            for j in range(1, n):
                if matrix[i][0] == 0 or matrix[0][j] == 0:
                    matrix[i][j] = 0

        # Zero out the first row if needed
        if firstRowZero:
            for j in range(n):
                matrix[0][j] = 0

        # Zero out the first column if needed
        if firstColZero:
            for i in range(m):
                matrix[i][0] = 0
```

### 🐍 Python 2: Bitset vs Hashset vs In-Place||C++ Py3 beats 100% — [`Solution0073_SetMatrixZeroes_Approach2.py`](./Solution0073_SetMatrixZeroes_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Leetcode classical question.
Provide 3 kinds of solutions: 1 is to use bitset(Py3 uses bit mask), 1 uses hash set(unordered_set). Both have 0ms & beat 100%.

Look the question carefully, it needs a in-place solution, so make one. That's the 3rd approach.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Bitset method declare `bitset<200> col0=0, row0=0`
2. Use a double loop to set `row0[i]=1 col0[j]=1` whenever `matrix[i][j]==0`
3. Use a loop to fill  the ith row `matrix[i]` with 0 if `row0[i]==1`
4. Use a loop to set the jth column to be all 0 if `col0[j]=0`
5. 2nd approach is to use the  hashset `unordered_set<int> col0, row0`; Python version uses `set()`.
6. The 1st trasversal is like the 1st solution
7. 2nd trasversal is to proceed for `row0` & `col0`, & set the corresponding row column to be all 0s.
8. The in-place solution uses 0th-row & 0-column for marking
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
bitset: $O(200+nm)$
hashset: $O(nm)$
in-place: $O(nm)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
bitset: $O(200)$
hashset $O(n+m)$
in-place: $O(1)$
**Code for bitset/bitmask|C++ 0ms |Py3 0ms**

**Code for hashset|Py3 C++ 0ms**

**In-place solution|C++ 0ms|Py3 0ms**

_Explanation source: [original post](https://leetcode.com/problems/set-matrix-zeroes/solutions/6764770/)_

```python
class Solution0073_SetMatrixZeroes_Approach2:
    def setZeroes(self, matrix: List[List[int]]) -> None:
        """
        Do not return anything, modify matrix in-place instead.
        """
        n, m=len(matrix), len(matrix[0])
        col0, row0=0, 0
        for i, row in enumerate(matrix):
            for j, x in enumerate(row):
                if x==0:
                    row0|=(1<<i)
                    col0|=(1<<j)
        for i in range(n):
            if (row0>>i) &1:
                for j in range(m):
                    matrix[i][j]=0
        for j in range(m):
            if (col0>>j) &1:
                for i in range(n):
                    matrix[i][j]=0
```

### 🐍 Python 3: NeetCode Python — [`Solution0073_SetMatrixZeroes_Approach3.py`](./Solution0073_SetMatrixZeroes_Approach3.py)

```python
class Solution0073_SetMatrixZeroes_Approach3:
    def setZeroes(self, matrix: List[List[int]]) -> None:
        # O(1)
        ROWS, COLS = len(matrix), len(matrix[0])
        rowZero = False

        # determine which rows/cols need to be zero
        for r in range(ROWS):
            for c in range(COLS):
                if matrix[r][c] == 0:
                    matrix[0][c] = 0
                    if r > 0:
                        matrix[r][0] = 0
                    else:
                        rowZero = True

        for r in range(1, ROWS):
            for c in range(1, COLS):
                if matrix[0][c] == 0 or matrix[r][0] == 0:
                    matrix[r][c] = 0

        if matrix[0][0] == 0:
            for r in range(ROWS):
                matrix[r][0] = 0

        if rowZero:
            for c in range(COLS):
                matrix[0][c] = 0
```
