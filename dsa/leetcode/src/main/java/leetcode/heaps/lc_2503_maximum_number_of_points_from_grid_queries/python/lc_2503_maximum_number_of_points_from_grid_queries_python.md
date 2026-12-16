[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2503 — Maximum Number of Points From Grid Queries (Python)

## 📖 Problem Statement

You are given an `m x n` integer matrix `grid` and an array `queries` of size `k`.

Find an array `answer` of size `k` such that for each integer `queries[i]` you start in the **top left** cell of the matrix and repeat the following process:

  * If `queries[i]` is **strictly** greater than the value of the current cell that you are in, then you get one point if it is your first time visiting this cell, and you can move to any **adjacent** cell in all `4` directions: up, down, left, and right.
  * Otherwise, you do not get any points, and you end this process.



After the process, `answer[i]` is the **maximum** number of points you can get. **Note** that for each query you are allowed to visit the same cell **multiple** times.

Return _the resulting array_ `answer`.

**Example 1:**

![](../java/images/lc_2503_maximum_number_of_points_from_grid_queries_img1.png)
    
    
    **Input:** grid = [[1,2,3],[2,5,7],[3,5,1]], queries = [5,6,2]
    **Output:** [5,8,1]
    **Explanation:** The diagrams above show which cells we visit to get points for each query.

**Example 2:**

![](../java/images/lc_2503_maximum_number_of_points_from_grid_queries_img2.png)
    
    
    **Input:** grid = [[5,2,1],[1,1,2]], queries = [3]
    **Output:** [0]
    **Explanation:** We can not get any points because the value of the top left cell is already greater than or equal to 3.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `2 <= m, n <= 1000`
  * `4 <= m * n <= 10^5`
  * `k == queries.length`
  * `1 <= k <= 10^4`
  * `1 <= grid[i][j], queries[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2503_MaximumNumberOfPointsFromGridQueries_Approach1_test.py`](../../../../../../test/python/heaps/lc_2503_maximum_number_of_points_from_grid_queries/Solution2503_MaximumNumberOfPointsFromGridQueries_Approach1_test.py) · [`Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2_test.py`](../../../../../../test/python/heaps/lc_2503_maximum_number_of_points_from_grid_queries/Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2_test.py) · [`Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3_test.py`](../../../../../../test/python/heaps/lc_2503_maximum_number_of_points_from_grid_queries/Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2503_MaximumNumberOfPointsFromGridQueries_Approach1.py`](./Solution2503_MaximumNumberOfPointsFromGridQueries_Approach1.py)

```python
class Solution2503_MaximumNumberOfPointsFromGridQueries_Approach1:
    def maxPoints(self, grid: List[List[int]], queries: List[int]) -> List[int]:
        row_count, col_count = len(grid), len(grid[0])
        result = [0] * len(queries)
        # Directions for moving in 4 directions (right, down, left, up)
        DIRECTIONS = [(0, 1), (1, 0), (0, -1), (-1, 0)]

        # Iterate through each query value
        for queryIndex, queryValue in enumerate(queries):
            bfs_queue = deque([(0, 0)])
            visited = [[0] * col_count for _ in range(row_count)]
            # Mark the starting cell as visited
            visited[0][0] = 1
            points = 0

            # BFS traversal
            while bfs_queue:
                queue_size = len(bfs_queue)
                for _ in range(queue_size):
                    current_row, current_col = bfs_queue.popleft()

                    # If the current cell's value is greater than or equal to
                    # queryValue, stop expanding from here
                    if grid[current_row][current_col] >= queryValue:
                        continue

                    # Count the valid cell
                    points += 1

                    # Explore all four possible directions
                    for row_offset, col_offset in DIRECTIONS:
                        new_row = current_row + row_offset
                        new_col = current_col + col_offset

                        # Ensure the new position is within bounds and has not
                        # been visited
                        if (
                            0 <= new_row < row_count
                            and 0 <= new_col < col_count
                            and not visited[new_row][new_col]
                            and grid[new_row][new_col] < queryValue
                        ):
                            bfs_queue.append((new_row, new_col))
                            # Mark the new cell as visited
                            visited[new_row][new_col] = 1
                # Store the result for the current query
                result[queryIndex] = points
        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2.py`](./Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2.py)

```python
from queue import PriorityQueue


class Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2:
    def maxPoints(self, grid: List[List[int]], queries: List[int]) -> List[int]:
        row_count, col_count = len(grid), len(grid[0])
        result = [0] * len(queries)
        # Directions for movement (right, down, left, up)
        DIRECTIONS = [(0, 1), (1, 0), (0, -1), (-1, 0)]

        # Store queries along with their original indices to restore order
        # later
        sorted_queries = sorted([(val, idx) for idx, val in enumerate(queries)])

        # Min-heap (priority queue) to process cells in increasing order of
        # value
        min_heap = PriorityQueue()
        visited = [[False] * col_count for _ in range(row_count)]
        # Keeps track of the number of cells processed
        total_points = 0
        # Start from the top-left cell
        min_heap.put((grid[0][0], 0, 0))
        visited[0][0] = True

        # Process queries in sorted order
        for query_value, query_index in sorted_queries:
            # Expand the cells that are smaller than the current query value
            while not min_heap.empty() and min_heap.queue[0][0] < query_value:
                cellValue, current_row, current_col = min_heap.get()

                # Increment count of valid cells
                total_points += 1

                # Explore all four possible directions
                for row_offset, col_offset in DIRECTIONS:
                    new_row, new_col = (
                        current_row + row_offset,
                        current_col + col_offset,
                    )

                    # Check if the new cell is within bounds and not visited
                    if (
                        new_row >= 0
                        and new_col >= 0
                        and new_row < row_count
                        and new_col < col_count
                        and not visited[new_row][new_col]
                    ):
                        min_heap.put((grid[new_row][new_col], new_row, new_col))
                        # Mark as visited
                        visited[new_row][new_col] = True
            # Store the result for this query
            result[query_index] = total_points

        return result
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3.py`](./Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3.py)

```python
from queue import PriorityQueue


class Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3:

    DIRECTIONS = [[1, 0], [-1, 0], [0, 1], [0, -1]]

    def maxPoints(self, grid, queries):
        query_count = len(queries)
        result = [0] * query_count
        row_count = len(grid)
        col_count = len(grid[0])
        total_cells = row_count * col_count

        threshold_for_max_points = [0] * (total_cells + 1)
        min_value_to_reach = [
            [float("inf")] * col_count for _ in range(row_count)
        ]

        min_value_to_reach[0][0] = grid[0][0]

        # Min-heap for processing cells in increasing order of their maximum
        # encountered value.
        min_heap = PriorityQueue()
        min_heap.put((grid[0][0], 0, 0))
        visited_cells = 0

        # Dijkstra's algorithm to compute minValueToReach for each cell
        while not min_heap.empty():
            current = min_heap.get()

            # Store the value required to reach `visitedCells` points.
            threshold_for_max_points[visited_cells + 1] = current[0]
            visited_cells += 1

            # Explore all possible directions.
            for direction in self.DIRECTIONS:
                new_row, new_col = (
                    current[1] + direction[0],
                    current[2] + direction[1],
                )

                # Check if the new position is within bounds and not visited
                # before.
                if (
                    0 <= new_row < row_count
                    and 0 <= new_col < col_count
                    and min_value_to_reach[new_row][new_col] == float("inf")
                ):
                    # The max value encountered on the path to this cell.
                    min_value_to_reach[new_row][new_col] = max(
                        current[0], grid[new_row][new_col]
                    )

                    # Add the cell to the heap for further exploration.
                    min_heap.put(
                        (min_value_to_reach[new_row][new_col], new_row, new_col)
                    )

        # Use binary search to determine the maximum number of points that can
        # be collected for each query.
        for i in range(query_count):
            threshold = queries[i]
            left, right = 0, total_cells

            # Find the rightmost number of points we can collect before
            # exceeding the query threshold.
            while left < right:
                mid = left + (right - left + 1) // 2

                if threshold_for_max_points[mid] < threshold:
                    left = mid
                else:
                    right = mid - 1

            # Return `left`.
            result[i] = left

        return result
```
