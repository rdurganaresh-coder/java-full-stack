[← Back to Matrices & Grids](../../README.md)

# 🧩 #1253 — Reconstruct a 2-Row Binary Matrix (Python)

## 📖 Problem Statement

Given the following details of a matrix with `n` columns and `2` rows :

  * The matrix is a binary matrix, which means each element in the matrix can be `0` or `1`.
  * The sum of elements of the 0-th(upper) row is given as `upper`.
  * The sum of elements of the 1-st(lower) row is given as `lower`.
  * The sum of elements in the i-th column(0-indexed) is `colsum[i]`, where `colsum` is given as an integer array with length `n`.



Your task is to reconstruct the matrix with `upper`, `lower` and `colsum`.

Return it as a 2-D integer array.

If there are more than one valid solution, any of them will be accepted.

If no valid solution exists, return an empty 2-D array.

**Example 1:**
    
    
    **Input:** upper = 2, lower = 1, colsum = [1,1,1]
    **Output:** [[1,1,0],[0,0,1]]
    **Explanation:**[[1,0,1],[0,1,0]], and [[0,1,1],[1,0,0]] are also correct answers.
    

**Example 2:**
    
    
    **Input:** upper = 2, lower = 3, colsum = [2,2,1,1]
    **Output:** []
    

**Example 3:**
    
    
    **Input:** upper = 5, lower = 5, colsum = [2,1,2,0,1,0,1,2,0,1]
    **Output:** [[1,1,1,0,1,0,0,1,0,0],[1,0,1,0,0,0,1,1,0,1]]
    

**Constraints:**

  * `1 <= colsum.length <= 10^5`
  * `0 <= upper, lower <= colsum.length`
  * `0 <= colsum[i] <= 2`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1253_ReconstructA2RowBinaryMatrix_Approach1_test.py`](../../../../../../test/python/matrix/lc_1253_reconstruct_a_2_row_binary_matrix/Solution1253_ReconstructA2RowBinaryMatrix_Approach1_test.py) · [`Solution1253_ReconstructA2RowBinaryMatrix_Approach2_test.py`](../../../../../../test/python/matrix/lc_1253_reconstruct_a_2_row_binary_matrix/Solution1253_ReconstructA2RowBinaryMatrix_Approach2_test.py)

### 🐍 Python 1: python3 — [`Solution1253_ReconstructA2RowBinaryMatrix_Approach1.py`](./Solution1253_ReconstructA2RowBinaryMatrix_Approach1.py)

```python
class Solution1253_ReconstructA2RowBinaryMatrix_Approach1:
    def reconstructMatrix(self, upper: int, lower: int, colsum: List[int]) -> List[List[int]]:
        if upper + lower != sum(colsum):
            return []
        n = len(colsum)
        res = [[0] * n for _ in range(2)]

        for i in range(n):
            if colsum[i] == 2:
                res[0][i] = 1
                res[1][i] = 1
                upper -= 1
                lower -= 1
            elif colsum[i] == 1:
                if upper > lower:
                    res[0][i] = 1
                    upper -= 1
                else:
                    res[1][i] = 1
                    lower -= 1

        return res if lower == 0 and upper == 0 else []
```

### 🐍 Python 2: 1 ms Beats 84.62%|| with INDIAN tAdka || [cpp/java/py] --code — [`Solution1253_ReconstructA2RowBinaryMatrix_Approach2.py`](./Solution1253_ReconstructA2RowBinaryMatrix_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are given:

- A number of `1s` required in each row (`upper`, `lower`)
- A list colsum indicating how many 1s should be present in each column.

So:

- If `colsum[i] == 2`,  we must place 1 in both rows.
- If `colsum[i] == 1`, we must place one 1 in either upper or lower (whichever has quota left).
- If` colsum[i] == 0`, place nothing (both rows get 0).

**Approach**

<!-- Describe your approach to solving the problem. -->
- Precheck 1: If sum(colsum) != upper + lower, return empty — impossible to divide properly.

- Precheck 2: Count how many 2s exist in colsum. Each such column reduces both upper and lower by 1.

    - If count(2) > upper || count(2) > lower, return empty.

- Step 1: Fill all columns with colsum[i] == 2. Put 1 in both rows.

- Step 2: Iterate over remaining 1s and greedily fill upper row if quota (upper > 0), else fill lower.

**Complexity**

- Time complexity:$$O(3*n)$$  accumulate + 2 pass for loop
<!-- Add your time complexity here, e.g. -->

- Space complexity:$$ O(2*n)$$, for the 2D result matrix
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Indian tAdka (**

Socho tumhare paas ek 2-row ki binary matrix hai, jisme sirf 0 ya 1 hone chahiye. Tumhe pata hai:

- Har column me 0, 1, ya 2 ho sakta hai (i.e., dono rows me 1s ho sakti hai ek column me).

- Tumhare paas upper ka matlab hai first row ka total 1s kitne hone chahiye.

- lower matlab second row ka total 1s kitne hone chahiye.

Ab har column ke liye tumhe ek clue diya gaya hai (colsum array) jisme:

- Agar colsum[i] == 2, iska matlab dono rows me 1 hona hi padega.

- Agar colsum[i] == 1, tumhe decide karna hai kahan 1 rakhoge (upper ya lower), based on remaining quota.

- Agar colsum[i] == 0, to us column me dono rows 0 hi hongi.

_Explanation source: [original post](https://leetcode.com/problems/reconstruct-a-2-row-binary-matrix/solutions/7002034/)_

```python
class Solution1253_ReconstructA2RowBinaryMatrix_Approach2:
    def reconstructMatrix(self, upper, lower, colsum):
        n = len(colsum)
        res = [[0]*n for _ in range(2)]

        if sum(colsum) != upper + lower:
            return []

        for i in range(n):
            if colsum[i] == 2:
                res[0][i] = res[1][i] = 1
                upper -= 1
                lower -= 1

        for i in range(n):
            if colsum[i] == 1:
                if upper > 0:
                    res[0][i] = 1
                    upper -= 1
                else:
                    res[1][i] = 1
                    lower -= 1

        return res if upper == 0 and lower == 0 else []
```
