[← Back to Matrices & Grids](../../README.md)

# 🧩 #59 — Spiral Matrix II (Python)

## 📖 Problem Statement

Given a positive integer `n`, generate an `n x n` `matrix` filled with elements from `1` to `n^2` in spiral order.

**Example 1:**

![](../java/images/lc_0059_spiral_matrix_ii_img1.jpg)
    
    
    **Input:** n = 3
    **Output:** [[1,2,3],[8,9,4],[7,6,5]]
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** [[1]]
    

**Constraints:**

  * `1 <= n <= 20`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0059_SpiralMatrixIi_Approach1_test.py`](../../../../../../test/python/matrix/lc_0059_spiral_matrix_ii/Solution0059_SpiralMatrixIi_Approach1_test.py) · [`Solution0059_SpiralMatrixIi_Approach2_test.py`](../../../../../../test/python/matrix/lc_0059_spiral_matrix_ii/Solution0059_SpiralMatrixIi_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0059_SpiralMatrixIi_Approach1.py`](./Solution0059_SpiralMatrixIi_Approach1.py)

```python
class Solution0059_SpiralMatrixIi_Approach1:
    def generateMatrix(self, n: int) -> list[list[int]]:
        result = [[0] * n for _ in range(n)]
        cnt = 1
        for layer in range((n + 1) // 2):
            # direction 1 - traverse from left to right
            for ptr in range(layer, n - layer):
                result[layer][ptr] = cnt
                cnt += 1
            # direction 2 - traverse from top to bottom
            for ptr in range(layer + 1, n - layer):
                result[ptr][n - layer - 1] = cnt
                cnt += 1
            # direction 3 - traverse from right to left
            for ptr in range(n - layer - 2, layer - 1, -1):
                result[n - layer - 1][ptr] = cnt
                cnt += 1
            # direction 4 - traverse from bottom to top
            for ptr in range(n - layer - 2, layer, -1):
                result[ptr][layer] = cnt
                cnt += 1
        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0059_SpiralMatrixIi_Approach2.py`](./Solution0059_SpiralMatrixIi_Approach2.py)

```python
class Solution0059_SpiralMatrixIi_Approach2:
    def generateMatrix(self, n: int) -> List[List[int]]:
        # Converting 2D space to 1D vector
        def idx_convert_1D_2D(idx):
            return idx // n, idx % n

        # Checking for out of bound condition
        def is_out_of_bound(row, col):
            return row < 0 or row >= n or col < 0 or col >= n

        dirs = [(0, 1), (1, 0), (0, -1), (-1, 0)]
        result = [[0] * n for _ in range(n)]
        cur_dir_idx = 0
        row, col = 0, 0
        for i in range(1, n * n + 1):
            result[row][col] = i
            dx, dy = dirs[cur_dir_idx]
            if (
                is_out_of_bound(row + dx, col + dy)
                or result[row + dx][col + dy] > 0
            ):
                cur_dir_idx = (cur_dir_idx + 1) % 4  # change directions
            dx, dy = dirs[cur_dir_idx]
            row, col = row + dx, col + dy
        return result
```
