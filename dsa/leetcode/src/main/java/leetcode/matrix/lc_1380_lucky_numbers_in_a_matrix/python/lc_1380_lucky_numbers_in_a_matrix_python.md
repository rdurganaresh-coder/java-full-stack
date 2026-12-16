[← Back to Matrices & Grids](../../README.md)

# 🧩 #1380 — Lucky Numbers in a Matrix (Python)

## 📖 Problem Statement

Given an `m x n` matrix of **distinct** numbers, return _all**lucky numbers** in the matrix in **any** order_.

A **lucky number** is an element of the matrix such that it is the minimum element in its row and maximum in its column.

**Example 1:**
    
    
    **Input:** matrix = [[3,7,8],[9,11,13],[15,16,17]]
    **Output:** [15]
    **Explanation:** 15 is the only lucky number since it is the minimum in its row and the maximum in its column.
    

**Example 2:**
    
    
    **Input:** matrix = [[1,10,4,2],[9,3,8,7],[15,16,17,12]]
    **Output:** [12]
    **Explanation:** 12 is the only lucky number since it is the minimum in its row and the maximum in its column.
    

**Example 3:**
    
    
    **Input:** matrix = [[7,8],[1,2]]
    **Output:** [7]
    **Explanation:** 7 is the only lucky number since it is the minimum in its row and the maximum in its column.
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= n, m <= 50`
  * `1 <= matrix[i][j] <= 10^5`.
  * All elements in the matrix are distinct.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1380_LuckyNumbersInAMatrix_Approach1_test.py`](../../../../../../test/python/matrix/lc_1380_lucky_numbers_in_a_matrix/Solution1380_LuckyNumbersInAMatrix_Approach1_test.py) · [`Solution1380_LuckyNumbersInAMatrix_Approach2_test.py`](../../../../../../test/python/matrix/lc_1380_lucky_numbers_in_a_matrix/Solution1380_LuckyNumbersInAMatrix_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1380_LuckyNumbersInAMatrix_Approach1.py`](./Solution1380_LuckyNumbersInAMatrix_Approach1.py)

```python
class Solution1380_LuckyNumbersInAMatrix_Approach1:
    def luckyNumbers(self, matrix):
        N = len(matrix)
        M = len(matrix[0])

        rowMin = []
        for i in range(N):
            rMin = float('inf')
            for j in range(M):
                rMin = min(rMin, matrix[i][j])
            rowMin.append(rMin)

        colMax = []
        for i in range(M):
            cMax = float('-inf')
            for j in range(N):
                cMax = max(cMax, matrix[j][i])
            colMax.append(cMax)

        luckyNumbers = []
        for i in range(N):
            for j in range(M):
                if matrix[i][j] == rowMin[i] and matrix[i][j] == colMax[j]:
                    luckyNumbers.append(matrix[i][j])

        return luckyNumbers
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1380_LuckyNumbersInAMatrix_Approach2.py`](./Solution1380_LuckyNumbersInAMatrix_Approach2.py)

```python
class Solution1380_LuckyNumbersInAMatrix_Approach2:
    def luckyNumbers(self, matrix: List[List[int]]) -> List[int]:
        N, M = len(matrix), len(matrix[0])

        r_min_max = float('-inf')
        for i in range(N):
            r_min = min(matrix[i])  
            r_min_max = max(r_min_max, r_min)

        c_max_min = float('inf')
        for i in range(M):
            c_max = max(matrix[j][i] for j in range(N))
            c_max_min = min(c_max_min, c_max)

        if r_min_max == c_max_min:
            return [r_min_max]
        else:
            return []
```
