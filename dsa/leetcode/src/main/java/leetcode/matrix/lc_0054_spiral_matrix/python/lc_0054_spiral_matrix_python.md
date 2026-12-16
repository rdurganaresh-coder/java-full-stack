[← Back to Matrices & Grids](../../README.md)

# 🧩 #54 — Spiral Matrix (Python)

## 📖 Problem Statement

Given an `m x n` `matrix`, return _all elements of the_ `matrix` _in spiral order_.

**Example 1:**

![](../java/images/lc_0054_spiral_matrix_img1.jpg)
    
    
    **Input:** matrix = [[1,2,3],[4,5,6],[7,8,9]]
    **Output:** [1,2,3,6,9,8,7,4,5]
    

**Example 2:**

![](../java/images/lc_0054_spiral_matrix_img2.jpg)
    
    
    **Input:** matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
    **Output:** [1,2,3,4,8,12,11,10,9,5,6,7]
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 10`
  * `-100 <= matrix[i][j] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0054_SpiralMatrix_Approach1_test.py`](../../../../../../test/python/matrix/lc_0054_spiral_matrix/Solution0054_SpiralMatrix_Approach1_test.py) · [`Solution0054_SpiralMatrix_Approach2_test.py`](../../../../../../test/python/matrix/lc_0054_spiral_matrix/Solution0054_SpiralMatrix_Approach2_test.py) · [`Solution0054_SpiralMatrix_Approach3_test.py`](../../../../../../test/python/matrix/lc_0054_spiral_matrix/Solution0054_SpiralMatrix_Approach3_test.py)

### 🐍 Python 1: Video explanation — [`Solution0054_SpiralMatrix_Approach1.py`](./Solution0054_SpiralMatrix_Approach1.py)

#### 📝 Explanation

**Solution Video**

**[54. Spiral Matrix is available from here](https://youtu.be/RSjo4A8WfQ8)**

**Instead of reading this post, you’ll find it much easier to understand the topic by watching my video!**

Thank you for your support!

---

I have related question and use the same logic.

**[59. Spiral Matrix Ⅱ is available from here](https://youtu.be/pLjhGbKMxL4)**

---

**Complexity**

- Time complexity: $$O(n * m)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n * m)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**My recent video**

**[⭐️ 88. Merge Sorted Array video is available from here](https://youtu.be/TTWKBqG-6IU)**

_Explanation source: [original post](https://leetcode.com/problems/spiral-matrix/solutions/5513240/)_

```python
class Solution0054_SpiralMatrix_Approach1:
    def spiralOrder(self, matrix: List[List[int]]) -> List[int]:
        rows, cols = len(matrix), len(matrix[0])
        x, y, dx, dy = 0, 0, 1, 0
        res = []

        for _ in range(rows * cols):
            res.append(matrix[y][x])
            matrix[y][x] = "."

            if not 0 <= x + dx < cols or not 0 <= y + dy < rows or matrix[y+dy][x+dx] == ".":
                dx, dy = -dy, dx

            x += dx
            y += dy

        return res
```

### 🐍 Python 2: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution0054_SpiralMatrix_Approach2.py`](./Solution0054_SpiralMatrix_Approach2.py)

#### 📝 Explanation

**🌀 Spiral Matrix Traversal | Layer-by-Layer Boundary Processing**

**Intuition**

This problem asks us to traverse a matrix in spiral order: right → down → left → up, then repeat for inner layers. We need to maintain four boundaries (top, bottom, left, right) and shrink them inward after processing each side. The key is handling edge cases where rows or columns are exhausted before completing a full spiral layer.

**Approach**

We'll use a boundary-shrinking layer traversal strategy:
1. **Boundary initialization**: Set top=0, bottom=rows-1, left=0, right=cols-1
2. **Right traversal**: Move left to right along top row, then increment top
3. **Down traversal**: Move top to bottom along right column, then decrement right
4. **Left traversal**: Check if layer still valid, move right to left along bottom, decrement bottom
5. **Up traversal**: Check if layer still valid, move bottom to top along left, increment left
6. **Layer completion**: Repeat until boundaries cross

The boundary checks before left and up traversals prevent duplicate elements in non-square matrices.

**Complexity**

- Time complexity: $$O(m \times n)$$
  Where m and n are matrix dimensions, as we visit each element exactly once.

- Space complexity: $$O(1)$$
  Excluding output array, we use only constant space for boundary variables.

_Explanation source: [original post](https://leetcode.com/problems/spiral-matrix/solutions/7487622/)_

```python
class Solution0054_SpiralMatrix_Approach2:
    def spiralOrder(self, matrix):
        top = 0
        bottom = len(matrix) - 1
        left = 0
        right = len(matrix[0]) - 1
        spiral = []

        while top <= bottom and left <= right:
            for i in range(left, right + 1):
                spiral.append(matrix[top][i])
            top += 1

            for j in range(top, bottom + 1):
                spiral.append(matrix[j][right])
            right -= 1

            if top <= bottom:
                for k in range(right, left - 1, -1):
                    spiral.append(matrix[bottom][k])
                bottom -= 1

            if left <= right:
                for l in range(bottom, top - 1, -1):
                    spiral.append(matrix[l][left])
                left += 1

        return spiral
```

### 🐍 Python 3: ⚡CLEAN CODE⚡| ✅✅BEATS 100%🍨| [C++/Java/Py3/JS]🗝️ EASY EXPLANATION🧊 — [`Solution0054_SpiralMatrix_Approach3.py`](./Solution0054_SpiralMatrix_Approach3.py)

#### 📝 Explanation

**Intuition**

The goal is to traverse a 2D matrix in a spiral order. This involves starting from the top-left corner and iteratively moving outward layer by layer in a spiral pattern. The traversal sequence is as follows:
- Traverse the top row from left to right.
- Traverse the right column from top to bottom.
- Traverse the bottom row from right to left (if applicable).
- Traverse the left column from bottom to top (if applicable).

The boundaries (`top`, `bottom`, `left`, `right`) are updated after traversing each layer until all elements of the matrix are visited.

---

**Approach**

1. Initialize the boundaries:
   - `top` to 0 (representing the first row).
   - `bottom` to the last row.
   - `left` to 0 (representing the first column).
   - `right` to the last column.
2. Create an empty list `res` to store the result.
3. Use a `while` loop that continues as long as `top <= bottom` and `left <= right`.
4. Perform the following steps in sequence:
   - Traverse the **top row** from `left` to `right` and add elements to `res`. Increment `top` to move the boundary downward.
   - Traverse the **right column** from `top` to `bottom` and add elements to `res`. Decrement `right` to move the boundary inward.
   - If `top <= bottom`, traverse the **bottom row** from `right` to `left` in reverse order and add elements to `res`. Decrement `bottom` to move the boundary upward.
   - If `left <= right`, traverse the **left column** from `bottom` to `top` in reverse order and add elements to `res`. Increment `left` to move the boundary inward.
5. Repeat the process until all elements are visited.
6. Return the result list `res`.

---

**Complexity**

- **Time Complexity**: \( O(N \times M) \), where \( N \) is the number of rows and \( M \) is the number of columns. Each element is visited exactly once.
- **Space Complexity**: \( O(1) \) additional space (excluding the output list).

```

_Explanation source: [original post](https://leetcode.com/problems/spiral-matrix/solutions/6300590/)_

```python
class Solution0054_SpiralMatrix_Approach3:
    def spiralOrder(self, matrix):
        res = []
        top, bottom = 0, len(matrix) - 1
        left, right = 0, len(matrix[0]) - 1

        while top <= bottom and left <= right:
            # Top row
            for i in range(left, right + 1):
                res.append(matrix[top][i])
            top += 1

            # Right column
            for i in range(top, bottom + 1):
                res.append(matrix[i][right])
            right -= 1

            if top <= bottom:
                # Bottom row
                for i in range(right, left - 1, -1):
                    res.append(matrix[bottom][i])
                bottom -= 1

            if left <= right:
                # Left column
                for i in range(bottom, top - 1, -1):
                    res.append(matrix[i][left])
                left += 1

        return res
```
