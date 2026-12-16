[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1631 — Path With Minimum Effort (Python)

## 📖 Problem Statement

You are a hiker preparing for an upcoming hike. You are given `heights`, a 2D array of size `rows x columns`, where `heights[row][col]` represents the height of cell `(row, col)`. You are situated in the top-left cell, `(0, 0)`, and you hope to travel to the bottom-right cell, `(rows-1, columns-1)` (i.e., **0-indexed**). You can move **up** , **down** , **left** , or **right** , and you wish to find a route that requires the minimum **effort**.

A route's **effort** is the **maximum absolute difference****** in heights between two consecutive cells of the route.

Return _the minimum**effort** required to travel from the top-left cell to the bottom-right cell._

**Example 1:**

![](../java/images/lc_1631_path_with_minimum_effort_img1.png)
    
    
    **Input:** heights = [[1,2,2],[3,8,2],[5,3,5]]
    **Output:** 2
    **Explanation:** The route of [1,3,5,3,5] has a maximum absolute difference of 2 in consecutive cells.
    This is better than the route of [1,2,2,2,5], where the maximum absolute difference is 3.
    

**Example 2:**

![](../java/images/lc_1631_path_with_minimum_effort_img2.png)
    
    
    **Input:** heights = [[1,2,3],[3,8,4],[5,3,5]]
    **Output:** 1
    **Explanation:** The route of [1,2,3,4,5] has a maximum absolute difference of 1 in consecutive cells, which is better than route [1,3,5,3,5].
    

**Example 3:**

![](../java/images/lc_1631_path_with_minimum_effort_img3.png)
    
    
    **Input:** heights = [[1,2,1,1,1],[1,2,1,2,1],[1,2,1,2,1],[1,2,1,2,1],[1,1,1,2,1]]
    **Output:** 0
    **Explanation:** This route does not require any effort.
    

**Constraints:**

  * `rows == heights.length`
  * `columns == heights[i].length`
  * `1 <= rows, columns <= 100`
  * `1 <= heights[i][j] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1631_PathWithMinimumEffort_Approach1_test.py`](../../../../../../test/python/heaps/lc_1631_path_with_minimum_effort/Solution1631_PathWithMinimumEffort_Approach1_test.py) · [`Solution1631_PathWithMinimumEffort_Approach2_test.py`](../../../../../../test/python/heaps/lc_1631_path_with_minimum_effort/Solution1631_PathWithMinimumEffort_Approach2_test.py)

### 🐍 Python 1: 【Video】Simple Solution with Min Heap and BFS - Python, JavaScript, Java and C++ — [`Solution1631_PathWithMinimumEffort_Approach1.py`](./Solution1631_PathWithMinimumEffort_Approach1.py)

#### 📝 Explanation

**Intuition**

Using min heap and BFS.

---

**Solution Video**

In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

This is based on Python. Other might be different a bit.

**Algorithm Overview**

1. **Input Validation:**
   - Check if the input `heights` is empty. If it is, return 0 (no effort needed).

2. **Initialization:**
   - Initialize variables: `rows`, `cols` to store the number of rows and columns in `heights`.
   - Create a min heap `min_heap` to store tuples (effort, row, col) starting with (0, 0, 0).
   - Initialize `max_effort` to 0, which stores the maximum effort encountered so far.
   - Create a set `visited` to keep track of visited cells.

3. **Dijkstra's Algorithm using Heap:**
   - Begin a loop while the min heap is not empty:
     - Pop the tuple with the smallest effort from the min heap.
     - Update `max_effort` if the current effort is greater than `max_effort`.
     - If the current cell is the bottom-right cell, return `max_effort`.
     - Mark the current cell as visited.

4. **Explore Neighbors:**
   - Iterate through the four directions (down, up, right, left):
     - Calculate the new row and column based on the current direction.
     - If the new cell is within the grid bounds and has not been visited:
       - Calculate the new effort for this step.
       - If the new effort is less than the effort for the current cell, update the heap and set `new_effort`.

5. **Return Maximum Effort:**
   - If the bottom-right cell is not reached, return `max_effort`.

**Detailed Explanation**

1. **Input Validation:**
   - Check if `heights` is an empty list. If so, return 0 indicating no effort is needed.

2. **Initialization:**
   - Get the number of rows `rows` and columns `cols` in the input grid.
   - Create a min heap `min_heap` and initialize `max_effort` to store the maximum effort encountered so far.
   - Create a set `visited` to keep track of visited cells.

3. **Dijkstra's Algorithm using Heap:**
   - While the min heap is not empty:
     - Pop the tuple with the smallest effort from the min heap.
     - Update `max_effort` if the current effort is greater than `max_effort`.
     - If the current cell is the bottom-right cell, return `max_effort`.
     - Mark the current cell as visited.

4. **Explore Neighbors:**
   - Iterate through the four directions (down, up, right, left):
     - Calculate the new row and column based on the current direction.
     - If the new cell is within the grid bounds and has not been visited:
       - Calculate the new effort for this step.
       - If the new effort is less than the effort for the current cell, update the heap and set `new_effort`.

5. **Return Maximum Effort:**
   - If the bottom-right cell is not reached, return `max_effort`.

This algorithm uses Dijkstra's algorithm to find the path with the minimum effort. It explores cells in a priority-based manner, where the priority is the effort required to reach the cell. The min heap helps in efficiently selecting cells with the minimum effort.

**Complexity**

**Time Complexity**

- The main loop in Dijkstra's algorithm iterates until the min heap is empty or until reaching the bottom-right cell.
- Extracting the minimum from the min heap (heapify) and pushing elements into the min heap takes O(log n) time, where n is the number of elements in the heap.
- In the worst case, the min heap can contain all cells (rows * columns).

Therefore, the overall time complexity is approximately `O((R * C) * log(R * C))`, where R is the number of rows and C is the number of columns in the grid. The log term arises from the heap operations.

**Space Complexity**

- The `min_heap` can have at most R * C elements, so the space complexity for the min heap is O(R * C) and `visited` also has (R * C) data.
- Other variables (e.g., `max_effort`, `effort`, `cur_row`, `cur_col`, `new_row`, `new_col`, `new_effort`) and constants use O(1) additional space.

Therefore, the overall space complexity is `O(R * C)` due to the min heap, where R is the number of rows and C is the number of columns in the grid.

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/path-with-minimum-effort/solutions/6280163/)_

```python
class Solution1631_PathWithMinimumEffort_Approach1:

    def minimumEffortPath(self, heights):

        if not heights:

            return 0


        rows, cols = len(heights), len(heights[0])

        min_heap = [(0, 0, 0)] # (effort, row, col)

        max_effort = 0

        visited = set()


        while min_heap:

            effort, cur_row, cur_col = heapq.heappop(min_heap)


            max_effort = max(max_effort, effort)

            if (cur_row, cur_col) == (rows - 1, cols - 1):

                return max_effort

            visited.add((cur_row, cur_col))


            for dr, dc in [(1, 0), (-1, 0), (0, 1), (0, -1)]:

                new_row, new_col = cur_row + dr, cur_col + dc


                if 0 <= new_row < rows and 0 <= new_col < cols and(new_row, new_col) not in visited:

                    new_effort = abs(heights[new_row][new_col] - heights[cur_row][cur_col])

                    heapq.heappush(min_heap, (new_effort, new_row, new_col))


        return max_effort
```

### 🐍 Python 2: NeetCode Python — [`Solution1631_PathWithMinimumEffort_Approach2.py`](./Solution1631_PathWithMinimumEffort_Approach2.py)

```python
class Solution1631_PathWithMinimumEffort_Approach2:

    def minimumEffortPath(self, heights: List[List[int]]) -> int:

        m, n = len(heights), len(heights[0])

        

        efforts = [[float('inf')] * n for _ in range(m)]

        directions = [(-1, 0), (1, 0), (0, -1), (0, 1)]

        

        efforts[0][0] = 0

        pq = [(0, 0, 0)]  # (effort, row, col)

        

        while pq:

            curEffort, i, j = heapq.heappop(pq)

            

            # reached the bottom-right corner => return the effort

            if i == m - 1 and j == n - 1:

                return curEffort

            

            for dx, dy in directions:

                x, y = i + dx, j + dy

                

                if 0 <= x < m and 0 <= y < n:

                    newEffort = max(abs(heights[x][y] - heights[i][j]), curEffort)

                    

                    if newEffort < efforts[x][y]:

                        efforts[x][y] = newEffort

                        heapq.heappush(pq, (newEffort, x, y))

        

        return efforts[m - 1][n - 1]
```
