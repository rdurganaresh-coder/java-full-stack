[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #407 — Trapping Rain Water II (Python)

## 📖 Problem Statement

Given an `m x n` integer matrix `heightMap` representing the height of each unit cell in a 2D elevation map, return _the volume of water it can trap after raining_.

**Example 1:**

![](../java/images/lc_0407_trapping_rain_water_ii_img1.jpg)
    
    
    **Input:** heightMap = [[1,4,3,1,3,2],[3,2,1,3,2,4],[2,3,3,2,3,1]]
    **Output:** 4
    **Explanation:** After the rain, water is trapped between the blocks.
    We have two small ponds 1 and 3 units trapped.
    The total volume of water trapped is 4.
    

**Example 2:**

![](../java/images/lc_0407_trapping_rain_water_ii_img2.jpg)
    
    
    **Input:** heightMap = [[3,3,3,3,3],[3,2,2,2,3],[3,2,1,2,3],[3,2,2,2,3],[3,3,3,3,3]]
    **Output:** 10
    

**Constraints:**

  * `m == heightMap.length`
  * `n == heightMap[i].length`
  * `1 <= m, n <= 200`
  * `0 <= heightMap[i][j] <= 2 * 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0407_TrappingRainWaterIi_Approach1_test.py`](../../../../../../test/python/heaps/lc_0407_trapping_rain_water_ii/Solution0407_TrappingRainWaterIi_Approach1_test.py) · [`Solution0407_TrappingRainWaterIi_Approach2_test.py`](../../../../../../test/python/heaps/lc_0407_trapping_rain_water_ii/Solution0407_TrappingRainWaterIi_Approach2_test.py) · [`Solution0407_TrappingRainWaterIi_Approach3_test.py`](../../../../../../test/python/heaps/lc_0407_trapping_rain_water_ii/Solution0407_TrappingRainWaterIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0407_TrappingRainWaterIi_Approach1.py`](./Solution0407_TrappingRainWaterIi_Approach1.py)

```python
class Solution0407_TrappingRainWaterIi_Approach1:
    # Class to store the height and coordinates of a cell in the grid
    class Cell:
        def __init__(self, height, row, col):
            self.height = height
            self.row = row
            self.col = col

        # Comparison method for the priority queue (min-heap)
        def __lt__(self, other):
            return self.height < other.height

    # Helper function to check if a cell is valid (within grid bounds)
    def _is_valid_cell(self, row, col, num_of_rows, num_of_cols):
        return 0 <= row < num_of_rows and 0 <= col < num_of_cols

    def trapRainWater(self, height_map):
        # Direction arrays
        d_row = [0, 0, -1, 1]
        d_col = [-1, 1, 0, 0]

        num_of_rows = len(height_map)
        num_of_cols = len(height_map[0])

        visited = [[False] * num_of_cols for _ in range(num_of_rows)]

        # Priority queue (min-heap) to process boundary cells in increasing height order
        boundary = []

        # Add the first and last column cells to the boundary and mark them as visited
        for i in range(num_of_rows):
            heapq.heappush(boundary, self.Cell(height_map[i][0], i, 0))
            heapq.heappush(
                boundary,
                self.Cell(height_map[i][num_of_cols - 1], i, num_of_cols - 1),
            )
            visited[i][0] = visited[i][num_of_cols - 1] = True

        # Add the first and last row cells to the boundary and mark them as visited
        for i in range(num_of_cols):
            heapq.heappush(boundary, self.Cell(height_map[0][i], 0, i))
            heapq.heappush(
                boundary,
                self.Cell(height_map[num_of_rows - 1][i], num_of_rows - 1, i),
            )
            visited[0][i] = visited[num_of_rows - 1][i] = True

        # Initialize the total water volume to 0
        total_water_volume = 0

        # Process cells in the boundary (min-heap will always pop the smallest height)
        while boundary:
            # Pop the cell with the smallest height from the boundary
            current_cell = heapq.heappop(boundary)

            current_row = current_cell.row
            current_col = current_cell.col
            min_boundary_height = current_cell.height

            # Explore all 4 neighboring cells
            for direction in range(4):
                # Calculate the row and column of the neighbor
                neighbor_row = current_row + d_row[direction]
                neighbor_col = current_col + d_col[direction]

                # Check if the neighbor is within the grid bounds and not yet visited
                if (
                    self._is_valid_cell(
                        neighbor_row, neighbor_col, num_of_rows, num_of_cols
                    )
                    and not visited[neighbor_row][neighbor_col]
                ):
                    # Get the height of the neighbor cell
                    neighbor_height = height_map[neighbor_row][neighbor_col]

                    # If the neighbor's height is less than the current boundary height, water can be trapped
                    if neighbor_height < min_boundary_height:
                        # Add the trapped water volume
                        total_water_volume += (
                            min_boundary_height - neighbor_height
                        )

                    # Push the neighbor into the boundary with updated height (to prevent water leakage)
                    heapq.heappush(
                        boundary,
                        self.Cell(
                            max(neighbor_height, min_boundary_height),
                            neighbor_row,
                            neighbor_col,
                        ),
                    )
                    visited[neighbor_row][neighbor_col] = True

        # Return the total amount of trapped water
        return total_water_volume
```

### 🐍 Python 2: 🌟31ms | Beats 51.01% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0407_TrappingRainWaterIi_Approach2.py`](./Solution0407_TrappingRainWaterIi_Approach2.py)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. Push all boundary cells into a **min-heap** (priority queue).
2. Mark them as visited.
3. Repeatedly pop the lowest boundary cell from the heap.
4. Check its unvisited neighbors:

   * If the neighbor is lower, water is trapped = `currentHeight - neighborHeight`.
   * Push the neighbor into the heap with updated height = `max(currentHeight, neighborHeight)`.
5. Continue until all cells are processed.

---

_Explanation source: [original post](https://leetcode.com/problems/trapping-rain-water-ii/solutions/7244248/)_

```python
import heapq

class Solution0407_TrappingRainWaterIi_Approach2:
    def trapRainWater(self, heightMap: List[List[int]]) -> int:
        if not heightMap or len(heightMap) < 3 or len(heightMap[0]) < 3:
            return 0

        m, n = len(heightMap), len(heightMap[0])
        visited = [[False] * n for _ in range(m)]
        heap = []

        for i in range(m):
            heapq.heappush(heap, (heightMap[i][0], i, 0))
            heapq.heappush(heap, (heightMap[i][n - 1], i, n - 1))
            visited[i][0] = visited[i][n - 1] = True
        for j in range(n):
            heapq.heappush(heap, (heightMap[0][j], 0, j))
            heapq.heappush(heap, (heightMap[m - 1][j], m - 1, j))
            visited[0][j] = visited[m - 1][j] = True

        result = 0
        directions = [(0, 1), (1, 0), (0, -1), (-1, 0)]

        while heap:
            height, x, y = heapq.heappop(heap)

            for dx, dy in directions:
                nx, ny = x + dx, y + dy
                if 0 <= nx < m and 0 <= ny < n and not visited[nx][ny]:
                    result += max(0, height - heightMap[nx][ny])
                    heapq.heappush(heap, (max(height, heightMap[nx][ny]), nx, ny))
                    visited[nx][ny] = True

        return result
```

### 🐍 Python 3: BFS over min heap using make_heap+pack||C++11ms beats 98.90% — [`Solution0407_TrappingRainWaterIi_Approach3.py`](./Solution0407_TrappingRainWaterIi_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This question is solved long ago by using priority_queue.

C++ Python are made.

For revisiting, it is changed into make_heap + pack info into an uint
it's to mention, the method such as monotonic stack solving [42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/solutions/5010020/monotonic-stack-vs-priority-queue-using-pyplot-explain-3ms-beats-99-10/) cannot  work for this question.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on English subtitles if necessary]
1. Declare 4-elemented arrays `di, dj` as global variables
2. Define `unsigned pack(unsigned h, unsigned i, unsigned j)` to pack the info data `(h, i, j)` to an uint
3. Define `array<int, 3> unpack(unsigned info)` to recover the data from the packed info
4. In `int trapRainWater(vector<vector<int>>& height)`, let `m=|height|, n=|height[0]|`
5. return 0 for the special case `m<=2 or n<=2`
6. Construct the 1D dynamic array `boundary`& reserve the space for it
7. Add boundary cells  and mark them as visited by using loops
8. Apply `make_heap` to `boundary` wrt ordering greater() to make it a min heap
9. Use BFS to fill the water when current height `currH` is below `water_level`. Use the conditional while  loop to proceed as follows

10. return `ans`
11. Python is made which is much shorter

**Why 1D methods not working?**

2-pointer & monotonic stack methods work well for 1D question, but hard to generalize to 2D case. ****Boundary in 1D space means 2 points, just left & right; Boundary in 2D space means a contour.****
**Real RUN for testcases**

Consider the testcase `[[12,13,1,12],[13,4,13,12],[13,8,10,12],[12,13,12,12],[13,13,13,13]]` add some ouput below the line updating ans, one obtain

The other testcase is `[[9,9,9,9,9,9,8,9,9,9,9],[9,0,0,0,0,0,1,0,0,0,9],[9,0,0,0,0,0,0,0,0,0,9],[9,0,0,0,0,0,0,0,0,0,9],[9,9,9,9,9,9,9,9,9,9,9]]` its process is as follows

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(mn\log(mn))$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(mn)$
**Code ||C++ using make_heap+ pack 11ms beats 98.90%**

**Python code**

_Explanation source: [original post](https://leetcode.com/problems/trapping-rain-water-ii/solutions/6300513/)_

```python
class Solution0407_TrappingRainWaterIi_Approach3:
    def trapRainWater(self, height: List[List[int]]) -> int:
        dir = (0, 1, 0, -1, 0)
        m, n = len(height), len(height[0])
        if m <= 2 or n <= 2:
            return 0

        boundary = []
        for i in range(m):
            boundary.append((height[i][0], i, 0))
            boundary.append((height[i][-1], i, n - 1))
            height[i][0] = height[i][-1] = -1

        for j in range(1, n - 1):
            boundary.append((height[0][j], 0, j))
            boundary.append((height[-1][j], m - 1, j))
            height[0][j] = height[-1][j] = -1

        heapify(boundary)
        ans, water_level = 0, 0

        while boundary:
            h, i, j = heappop(boundary)

            water_level = max(water_level, h)

            for a in range(4):
                i0, j0 = i + dir[a], j + dir[a + 1]
                if i0 < 0 or i0 >= m or j0 < 0 or j0 >= n or height[i0][j0] == -1:
                    continue
                currH = height[i0][j0]
                if currH < water_level:
                    ans += water_level - currH

                height[i0][j0] = -1
                heappush(boundary, (currH, i0, j0))
        return ans
```
