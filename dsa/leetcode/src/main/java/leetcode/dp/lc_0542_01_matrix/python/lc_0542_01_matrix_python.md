[← Back to Dynamic Programming](../../README.md)

# 🧩 #542 — 01 Matrix (Python)

## 📖 Problem Statement

Given an `m x n` binary matrix `mat`, return _the distance of the nearest_`0` _for each cell_.

The distance between two cells sharing a common edge is `1`.

**Example 1:**

![](../java/images/lc_0542_01_matrix_img1.jpg)
    
    
    **Input:** mat = [[0,0,0],[0,1,0],[0,0,0]]
    **Output:** [[0,0,0],[0,1,0],[0,0,0]]
    

**Example 2:**

![](../java/images/lc_0542_01_matrix_img2.jpg)
    
    
    **Input:** mat = [[0,0,0],[0,1,0],[1,1,1]]
    **Output:** [[0,0,0],[0,1,0],[1,2,1]]
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 10^4`
  * `1 <= m * n <= 10^4`
  * `mat[i][j]` is either `0` or `1`.
  * There is at least one `0` in `mat`.



**Note:** This question is the same as 1765: [https://leetcode.com/problems/map-of-highest-peak/](https://leetcode.com/problems/map-of-highest-peak/description/)

---

## 🐍 Python Solutions

**Python tests:** [`Solution0542_Problem01Matrix_test.py`](../../../../../../test/python/dp/lc_0542_01_matrix/Solution0542_Problem01Matrix_test.py)

### 🐍 Python 1: 【Video】Using Queue solution — [`Solution0542_Problem01Matrix.py`](./Solution0542_Problem01Matrix.py)

#### 📝 Explanation

**Intuition**

Change non-zero cells to infinity and enqueue zero cells at first and we will update only non-zero cells.

**Solution Video**

 In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!

Thank you for your support!

---

**Approach**

This is based on Python. Other might be differnt a bit.

1. **Initialize Variables**:
   - Get the number of rows and columns in the matrix `mat`.
   - Create a list `directions` containing tuples representing the four possible directions to move (up, down, left, right).
   - Create an empty queue using the `deque()` function.

2. **Initialization Loop**:
   - Iterate through each cell in the matrix using nested loops.
   - If the current cell's value is 0:
     - Append the cell coordinates `(i, j)` to the queue to mark it as a starting point for BFS.
   - Otherwise, if the cell's value is not 0:
     - Assign the value `float('inf')` (positive infinity) to the current cell. This initializes all non-zero cells with an initial distance of infinity.

3. **Breadth-First Search (BFS)**:
   - Enter a while loop that continues until the queue is empty:
     - Pop the front element from the queue. This element contains the row and column coordinates of the cell under consideration.
     - Iterate through each direction `(dr, dc)` in the `directions` list:
       - Calculate the new row and column coordinates `new_row` and `new_col` by adding `dr` and `dc` to the current row and column.
       - Check if the new coordinates are within the bounds of the matrix:
         - If the coordinates are valid (`0 <= new_row < rows` and `0 <= new_col < cols`):
           - Check if the value of the `mat` matrix at `new_row` and `new_col` is greater than the value at the current cell `(row, col)` plus 1. This checks if updating the distance from the current cell is beneficial.
             - If the condition is met, update the value of the `mat` matrix at `new_row` and `new_col` to the value of the current cell `(row, col)` plus 1.
             - Append the new cell coordinates `(new_row, new_col)` to the queue. This will make sure the neighbors of this cell are visited in the next BFS iteration.

4. **Return Result**:
   - After the BFS process completes, return the updated matrix `mat`.

In summary, the code uses Breadth-First Search (BFS) to traverse through the matrix while maintaining a queue of cells to visit. It updates the distance of each cell from the nearest 0 cell in the matrix. This process ensures that the minimum distance of each cell to the nearest 0 is calculated efficiently.

---

---

**Complexity**

- Time complexity: O(rows * cols)
    - Initialization Loop: The nested loops iterate through each cell in the matrix once, so they contribute O(rows * cols) time complexity.
    - BFS Loop: The while loop iterates through cells in the matrix at most once. For each cell, it explores its neighboring cells. In the worst case, each cell is explored along with its neighbors, contributing O(rows * cols) iterations.

- Space complexity: O(rows * cols)
    - The space occupied by the queue is directly proportional to the maximum number of cells that can be in the queue at a given time. In the worst case, all cells in the matrix are visited, and each cell is enqueued once. So, the space complexity due to the queue is O(rows * cols).

_Explanation source: [original post](https://leetcode.com/problems/01-matrix/solutions/6750388/)_

```python
class Solution0542_Problem01Matrix:
    def updateMatrix(self, mat: List[List[int]]) -> List[List[int]]:
        rows, cols = len(mat), len(mat[0])
        directions = [(0, 1), (0, -1), (1, 0), (-1, 0)]
        queue = deque()

        for i in range(rows):
            for j in range(cols):
                if mat[i][j] == 0:
                    queue.append((i, j))
                else:
                    mat[i][j] = float('inf')

        while queue:
            row, col = queue.popleft()

            for dr, dc in directions:
                new_row, new_col = row + dr, col + dc

                if 0 <= new_row < rows and 0 <= new_col < cols and mat[new_row][new_col] > mat[row][col] + 1:
                    mat[new_row][new_col] = mat[row][col] + 1
                    queue.append((new_row, new_col))

        return mat
```
