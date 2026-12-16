[← Back to Matrices & Grids](../../README.md)

# 🧩 #2643 — Row With Maximum Ones (Python)

## 📖 Problem Statement

Given a `m x n` binary matrix `mat`, find the **0-indexed** position of the row that contains the **maximum** count of **ones,** and the number of ones in that row.

In case there are multiple rows that have the maximum count of ones, the row with the **smallest row number** should be selected.

Return _an array containing the index of the row, and the number of ones in it._

**Example 1:**
    
    
    **Input:** mat = [[0,1],[1,0]]
    **Output:** [0,1]
    **Explanation:** Both rows have the same number of 1's. So we return the index of the smaller row, 0, and the maximum count of ones (1). So, the answer is [0,1]. 
    

**Example 2:**
    
    
    **Input:** mat = [[0,0,0],[0,1,1]]
    **Output:** [1,2]
    **Explanation:** The row indexed 1 has the maximum count of ones (2). So we return its index, 1, and the count. So, the answer is [1,2].
    

**Example 3:**
    
    
    **Input:** mat = [[0,0],[1,1],[0,0]]
    **Output:** [1,2]
    **Explanation:** The row indexed 1 has the maximum count of ones (2). So the answer is [1,2].
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 100`
  * `mat[i][j]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2643_RowWithMaximumOnes_Approach1_test.py`](../../../../../../test/python/matrix/lc_2643_row_with_maximum_ones/Solution2643_RowWithMaximumOnes_Approach1_test.py) · [`Solution2643_RowWithMaximumOnes_Approach2_test.py`](../../../../../../test/python/matrix/lc_2643_row_with_maximum_ones/Solution2643_RowWithMaximumOnes_Approach2_test.py)

### 🐍 Python 1: leetcodedaybyday - Beats 100% C++ - 56.47% Python3 - 100% Java - 100% JS - 85.71% TS — [`Solution2643_RowWithMaximumOnes_Approach1.py`](./Solution2643_RowWithMaximumOnes_Approach1.py)

#### 📝 Explanation

**Intuition**

The task is to identify the row in a binary matrix (`mat`) that contains the maximum number of `1`s. If multiple rows have the same maximum count, we return the row with the smallest index.

**Approach**

- **Iterate over the rows** of the matrix.
- **Count the number of `1`s** in each row.
- Keep track of the **maximum count of `1`s** and the **index of the row** with the maximum count.
- After iterating over all rows, the result will be the row index and the count of `1`s in that row.

**Steps**

1. For each row, count how many `1`s are present.
2. If the count of `1`s in the current row is greater than the maximum found so far, update the result.
3. After processing all rows, return the row index and the count of `1`s in that row.

**Complexity**

- **Time complexity:** O(m * n), where `m` is the number of rows and `n` is the number of columns. We need to iterate over all elements in the matrix to count the number of `1`s in each row.
- **Space complexity:** O(1), since we are only using a constant amount of extra space for the result (`res`).

_Explanation source: [original post](https://leetcode.com/problems/row-with-maximum-ones/solutions/6554877/)_

```python
class Solution2643_RowWithMaximumOnes_Approach1:
    def rowAndMaximumOnes(self, mat: List[List[int]]) -> List[int]:
        res = [0, 0]
        row = len(mat)
        col = len(mat[0])

        for i in range(row):
            count = sum(mat[i])
            if count > res[1]:
                res[0] = i
                res[1] = count
        return res
```

### 🐍 Python 2: 🌟 Simplest Solution For Beginners with only 2 Lines 💯🔥  — [`Solution2643_RowWithMaximumOnes_Approach2.py`](./Solution2643_RowWithMaximumOnes_Approach2.py)

#### 📝 Explanation

**Step 1**

First i used list comprehension to get the count of every row
and stored in indexes

**Step 2**

returning the index of that row containing the maximum 1's
and maximum 1's

**You can change the Variables name to meaningful one and comment it**

_Explanation source: [original post](https://leetcode.com/problems/row-with-maximum-ones/solutions/6342484/)_

```python
class Solution2643_RowWithMaximumOnes_Approach2:
    def rowAndMaximumOnes(self, mat: List[List[int]]) -> List[int]:
        indexes = [i.count(1) for i in mat]
        return [indexes.index(max(indexes)), max(indexes)]
```
