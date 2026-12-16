[← Back to Matrices & Grids](../../README.md)

# 🧩 #1765 — Map of Highest Peak (Python)

## 📖 Problem Statement

You are given an integer matrix `isWater` of size `m x n` that represents a map of **land** and **water** cells.

  * If `isWater[i][j] == 0`, cell `(i, j)` is a **land** cell.
  * If `isWater[i][j] == 1`, cell `(i, j)` is a **water** cell.



You must assign each cell a height in a way that follows these rules:

  * The height of each cell must be non-negative.
  * If the cell is a **water** cell, its height must be `0`.
  * Any two adjacent cells must have an absolute height difference of **at most** `1`. A cell is adjacent to another cell if the former is directly north, east, south, or west of the latter (i.e., their sides are touching).



Find an assignment of heights such that the maximum height in the matrix is **maximized**.

Return _an integer matrix_`height` _of size_`m x n` _where_`height[i][j]`_is cell_`(i, j)`_'s height. If there are multiple solutions, return**any** of them_.

**Example 1:**

**![](../java/images/lc_1765_map_of_highest_peak_img1.png)**
    
    
    **Input:** isWater = [[0,1],[0,0]]
    **Output:** [[1,0],[2,1]]
    **Explanation:** The image shows the assigned heights of each cell.
    The blue cell is the water cell, and the green cells are the land cells.
    

**Example 2:**

**![](../java/images/lc_1765_map_of_highest_peak_img2.png)**
    
    
    **Input:** isWater = [[0,0,1],[1,0,0],[0,0,0]]
    **Output:** [[1,1,0],[0,1,1],[1,2,2]]
    **Explanation:** A height of 2 is the maximum possible height of any assignment.
    Any height assignment that has a maximum height of 2 while still meeting the rules will also be accepted.
    

**Constraints:**

  * `m == isWater.length`
  * `n == isWater[i].length`
  * `1 <= m, n <= 1000`
  * `isWater[i][j]` is `0` or `1`.
  * There is at least **one** water cell.



**Note:** This question is the same as 542: [https://leetcode.com/problems/01-matrix/](https://leetcode.com/problems/01-matrix/description/)

---

## 🐍 Python Solutions

**Python tests:** [`Solution1765_MapOfHighestPeak_Approach1_test.py`](../../../../../../test/python/matrix/lc_1765_map_of_highest_peak/Solution1765_MapOfHighestPeak_Approach1_test.py) · [`Solution1765_MapOfHighestPeak_Approach2_test.py`](../../../../../../test/python/matrix/lc_1765_map_of_highest_peak/Solution1765_MapOfHighestPeak_Approach2_test.py) · [`Solution1765_MapOfHighestPeak_Approach3_test.py`](../../../../../../test/python/matrix/lc_1765_map_of_highest_peak/Solution1765_MapOfHighestPeak_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1765_MapOfHighestPeak_Approach1.py`](./Solution1765_MapOfHighestPeak_Approach1.py)

```python
class Solution1765_MapOfHighestPeak_Approach1:
    def highestPeak(self, is_water):
        dx = [0, 0, 1, -1]  # Horizontal movement: right, left, down, up
        dy = [1, -1, 0, 0]  # Vertical movement corresponding to dx

        rows = len(is_water)
        columns = len(is_water[0])

        # Initialize the height matrix with -1 (unprocessed cells)
        cell_heights = [[-1 for _ in range(columns)] for _ in range(rows)]

        # Queue to perform breadth-first search
        cell_queue = deque()

        # Add all water cells to the queue and set their height to 0
        for x in range(rows):
            for y in range(columns):
                if is_water[x][y] == 1:
                    cell_queue.append((x, y))
                    cell_heights[x][y] = 0

        # Initial height for land cells adjacent to water
        height_of_next_layer = 1

        # Perform BFS
        while cell_queue:
            layer_size = len(cell_queue)

            # Iterate through all cells in the current layer
            for _ in range(layer_size):
                current_cell = cell_queue.popleft()

                # Check all four possible directions for neighboring cells
                for d in range(4):
                    neighbor_x = current_cell[0] + dx[d]
                    neighbor_y = current_cell[1] + dy[d]

                    # Check if the neighbor is valid and unprocessed
                    if (
                        self._is_valid_cell(
                            neighbor_x, neighbor_y, rows, columns
                        )
                        and cell_heights[neighbor_x][neighbor_y] == -1
                    ):
                        cell_heights[neighbor_x][
                            neighbor_y
                        ] = height_of_next_layer
                        cell_queue.append((neighbor_x, neighbor_y))

            height_of_next_layer += 1  # Increment height for the next layer

        return cell_heights

    def _is_valid_cell(self, x, y, rows, columns):
        """Check if a cell is within the grid boundaries."""
        return 0 <= x < rows and 0 <= y < columns
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1765_MapOfHighestPeak_Approach2.py`](./Solution1765_MapOfHighestPeak_Approach2.py)

```python
class Solution1765_MapOfHighestPeak_Approach2:
    def highestPeak(self, is_water: List[List[int]]) -> List[List[int]]:
        rows = len(is_water)
        columns = len(is_water[0])
        INF = rows * columns  # Large value to represent uninitialized heights

        # Initialize the cellHeights matrix with INF (unprocessed cells)
        cell_heights = [[INF] * columns for _ in range(rows)]

        # Set the height of water cells to 0
        for row in range(rows):
            for col in range(columns):
                if is_water[row][col] == 1:
                    cell_heights[row][col] = 0  # Water cells have height 0

        # Forward pass: updating heights based on top and left neighbors
        for row in range(rows):
            for col in range(columns):
                # Initialize minimum neighbor distance
                min_neighbor_distance = INF

                # Check the cell above
                neighbor_row = row - 1
                neighbor_col = col
                if self.is_valid_cell(
                    neighbor_row, neighbor_col, rows, columns
                ):
                    min_neighbor_distance = min(
                        min_neighbor_distance,
                        cell_heights[neighbor_row][neighbor_col],
                    )

                # Check the cell to the left
                neighbor_row = row
                neighbor_col = col - 1
                if self.is_valid_cell(
                    neighbor_row, neighbor_col, rows, columns
                ):
                    min_neighbor_distance = min(
                        min_neighbor_distance,
                        cell_heights[neighbor_row][neighbor_col],
                    )

                # Set the current cell's height as the minimum of its neighbors + 1
                cell_heights[row][col] = min(
                    cell_heights[row][col], min_neighbor_distance + 1
                )

        # Backward pass: updating heights based on bottom and right neighbors
        for row in range(rows - 1, -1, -1):
            for col in range(columns - 1, -1, -1):
                # Initialize minimum neighbor distance
                min_neighbor_distance = INF

                # Check the cell below
                neighbor_row = row + 1
                neighbor_col = col
                if self.is_valid_cell(
                    neighbor_row, neighbor_col, rows, columns
                ):
                    min_neighbor_distance = min(
                        min_neighbor_distance,
                        cell_heights[neighbor_row][neighbor_col],
                    )

                # Check the cell to the right
                neighbor_row = row
                neighbor_col = col + 1
                if self.is_valid_cell(
                    neighbor_row, neighbor_col, rows, columns
                ):
                    min_neighbor_distance = min(
                        min_neighbor_distance,
                        cell_heights[neighbor_row][neighbor_col],
                    )

                # Set the current cell's height as the minimum of its neighbors + 1
                cell_heights[row][col] = min(
                    cell_heights[row][col], min_neighbor_distance + 1
                )

        return cell_heights  # Return the calculated cell heights

    # Function to check if a cell is within grid bounds
    def is_valid_cell(
        self, row: int, col: int, rows: int, columns: int
    ) -> bool:
        return 0 <= row < rows and 0 <= col < columns
```

### 🐍 Python 3: 🔥No BFS Simple Loop Detailed Explanation — [`Solution1765_MapOfHighestPeak_Approach3.py`](./Solution1765_MapOfHighestPeak_Approach3.py)

#### 📝 Explanation

**🌟 Intuition**

The goal is to assign heights to all cells in the grid such that:
1. Cells with water (`isWater[i][j] == 1`) have a height of `0`.
2. Adjacent cells differ in height by at most `1`.
3. The overall height values are maximized while satisfying the constraints.

This can be achieved by propagating heights across the grid in **two passes**, ensuring that every cell considers its neighbors both from the previous and subsequent directions.

**Important Note**:
The order of these passes is flexible. You could choose:
1. **Top-to-bottom and left-to-right** followed by **bottom-to-top and right-to-left** (used in the explanation below).
2. Or reverse the order: **Bottom-to-top and right-to-left** followed by **top-to-bottom and left-to-right**.

Both approaches yield the same result because we update the heights based on all neighbors in both directions.

---

**📚 Approach**

**Step 1: Initialization**

- Create a `height` matrix of size `R x C` (same as the grid `isWater`).
- Initialize each cell in `height` to a very large value, such as `R + C` (ensures propagation works correctly).
- Set water cells (`isWater[i][j] == 1`) to `0`, as their height is fixed.

**Step 2: Propagation in Two Passes**

**First Pass: Top-to-Bottom and Left-to-Right**

- Process the grid row by row from top to bottom and column by column from left to right.
- For each cell `(i, j)`:
  - If the cell has a top neighbor (`i > 0`), update its height:
    `height[i][j] = min(height[i][j], height[i - 1][j] + 1)`
  - If the cell has a left neighbor (`j > 0`), update its height:
    `height[i][j] = min(height[i][j], height[i][j - 1] + 1)`

**Second Pass: Bottom-to-Top and Right-to-Left**

- Process the grid row by row from bottom to top and column by column from right to left.
- For each cell `(i, j)`:
  - If the cell has a bottom neighbor (`i < R - 1`), update its height:
    `height[i][j] = min(height[i][j], height[i + 1][j] + 1)`
  - If the cell has a right neighbor (`j < C - 1`), update its height:
    `height[i][j] = min(height[i][j], height[i][j + 1] + 1)`

---

**📝 Why the Order of Passes Doesn’t Matter**

- The goal of the two passes is to ensure that **all neighbors** (top, bottom, left, and right) influence the height of each cell.
- By updating the matrix twice, every cell eventually considers all possible directions.
- Whether you start with top-to-bottom/left-to-right or bottom-to-top/right-to-left doesn’t affect the final result.

---

**⏳ Complexity**

- **Time Complexity**:
  - \(O(R*C)\): Each cell is visited twice—once in each pass.

- **Space Complexity**:
  - \(O(R*C)\): For storing the `height` matrix.

**Solution For Count Servers That Comunicate [Leetcode](https://leetcode.com/problems/count-servers-that-communicate/solutions/6317335/simple-servers-count-detailed-explanation/)**

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/map-of-highest-peak/solutions/6313071/)_

```python
class Solution1765_MapOfHighestPeak_Approach3:
    def highestPeak(self, isWater: List[List[int]]) -> List[List[int]]:
        R = len(isWater)
        C = len(isWater[0])
        height = [[float('inf')] * C for _ in range(R)]

        for i in range(R):
            for j in range(C):
                if isWater[i][j] == 1:
                    height[i][j] = 0
                else:
                    if i > 0:
                        height[i][j] = min(height[i][j], height[i - 1][j] + 1)
                    if j > 0:
                        height[i][j] = min(height[i][j], height[i][j - 1] + 1)

        for i in range(R - 1, -1, -1):
            for j in range(C - 1, -1, -1):
                if i < R - 1:
                    height[i][j] = min(height[i][j], height[i + 1][j] + 1)
                if j < C - 1:
                    height[i][j] = min(height[i][j], height[i][j + 1] + 1)

        return height
```
