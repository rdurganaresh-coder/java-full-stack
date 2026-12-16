[← Back to Matrices & Grids](../../README.md)

# 🧩 #48 — Rotate Image (Python)

## 📖 Problem Statement

You are given an `n x n` 2D `matrix` representing an image, rotate the image by **90** degrees (clockwise).

You have to rotate the image [**in-place**](https://en.wikipedia.org/wiki/In-place_algorithm), which means you have to modify the input 2D matrix directly. **DO NOT** allocate another 2D matrix and do the rotation.

**Example 1:**

![](../java/images/lc_0048_rotate_image_img1.jpg)
    
    
    **Input:** matrix = [[1,2,3],[4,5,6],[7,8,9]]
    **Output:** [[7,4,1],[8,5,2],[9,6,3]]
    

**Example 2:**

![](../java/images/lc_0048_rotate_image_img2.jpg)
    
    
    **Input:** matrix = [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]
    **Output:** [[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]
    

**Constraints:**

  * `n == matrix.length == matrix[i].length`
  * `1 <= n <= 20`
  * `-1000 <= matrix[i][j] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0048_RotateImage_Approach1_test.py`](../../../../../../test/python/matrix/lc_0048_rotate_image/Solution0048_RotateImage_Approach1_test.py) · [`Solution0048_RotateImage_Approach2_test.py`](../../../../../../test/python/matrix/lc_0048_rotate_image/Solution0048_RotateImage_Approach2_test.py) · [`Solution0048_RotateImage_Approach3_test.py`](../../../../../../test/python/matrix/lc_0048_rotate_image/Solution0048_RotateImage_Approach3_test.py)

### 🐍 Python 1: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution0048_RotateImage_Approach1.py`](./Solution0048_RotateImage_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem asks us to rotate a square matrix 90 degrees clockwise. The elegant approach is to recognize that a 90° clockwise rotation can be achieved through two simple transformations: first transpose the matrix (swap rows with columns), then reverse each row. This avoids complex index calculations and uses straightforward operations.

**Approach**

We'll use a two-phase transformation strategy:
1. **Transpose operation**: Swap elements across the main diagonal (matrix[i][j] ↔ matrix[j][i])
2. **Upper triangle iteration**: Only swap elements above diagonal to avoid double-swapping
3. **Row reversal**: Reverse each row to complete the 90° clockwise rotation
4. **In-place modification**: Both operations modify the matrix directly without extra space
5. **Sequential application**: Transpose converts rows to columns, reversal flips their order

This approach leverages the mathematical property that rotation = transpose + reverse for clockwise 90°.

**Complexity**

- Time complexity: $$O(n^2)$$
  Where n is the matrix dimension, for transposing (n²/2 swaps) and reversing (n²/2 operations).

- Space complexity: $$O(1)$$
  We perform all operations in-place using only constant extra space for swap variables.

_Explanation source: [original post](https://leetcode.com/problems/rotate-image/solutions/7484792/)_

```python
class Solution0048_RotateImage_Approach1:
    def rotate(self, matrix):
        row = len(matrix)
        col = len(matrix[0])

        for i in range(row):
            for j in range(i + 1, col):
                matrix[i][j], matrix[j][i] = matrix[j][i], matrix[i][j]

        for k in range(row):
            matrix[k].reverse()
```

### 🐍 Python 2: [Beats 100%🔥] | Super Easy Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0048_RotateImage_Approach2.py`](./Solution0048_RotateImage_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

To rotate a square matrix 90 degrees clockwise in-place, we can use a two-step transformation. First, we **transpose** the matrix by swapping elements across the main diagonal. Then, we **reverse** each row. This sequence of operations efficiently moves each element to its correct final position.

-----

**🚀 Approach**

1.  **Transpose** the matrix in-place by swapping `matrix[i][j]` with `matrix[j][i]` for all elements in the upper triangle.
2.  After transposing, **reverse** each row to complete the 90-degree clockwise rotation. This can be done by swapping elements from the beginning and end of each row, moving towards the center.

-----

**📈 Complexity**

  - **Time complexity:** *`O(n * n)`* — We perform two passes over the $n * n$ matrix.
  - **Space complexity:** *`O(1)`* — The rotation is done in-place.

-----

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/rotate-image/solutions/7159062/)_

```python
from typing import List

class Solution0048_RotateImage_Approach2:
    def rotate(self, matrix: List[List[int]]) -> None:
        n = len(matrix)

        # Step 1: **Transpose** the matrix
        # Swap elements across the main diagonal
        for i in range(n):
            for j in range(i + 1, n):
                matrix[i][j], matrix[j][i] = matrix[j][i], matrix[i][j]

        # Step 2: **Reverse** each row
        # Use slicing to reverse each row
        for i in range(n):
            matrix[i].reverse()
```

### 🐍 Python 3: NeetCode Python — [`Solution0048_RotateImage_Approach3.py`](./Solution0048_RotateImage_Approach3.py)

```python
class Solution0048_RotateImage_Approach3:
    def rotate(self, matrix: List[List[int]]) -> None:
        """
        Do not return anything, modify matrix in-place instead.
        """
        l, r = 0, len(matrix) - 1
        while l < r:
            for i in range(r - l):
                top, bottom = l, r

                # save the topleft
                topLeft = matrix[top][l + i]

                # move bottom left into top left
                matrix[top][l + i] = matrix[bottom - i][l]

                # move bottom right into bottom left
                matrix[bottom - i][l] = matrix[bottom][r - i]

                # move top right into bottom right
                matrix[bottom][r - i] = matrix[top + i][r]

                # move top left into top right
                matrix[top + i][r] = topLeft
            r -= 1
            l += 1
```
