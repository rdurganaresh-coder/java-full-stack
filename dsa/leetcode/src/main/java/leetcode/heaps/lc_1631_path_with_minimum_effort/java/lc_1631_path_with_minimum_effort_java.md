<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1631 — Path With Minimum Effort

### *Heaps & Priority Queues · Array, Binary Search, Depth-First Search, Breadth-First Search, Union-Find, Heap (Priority Queue), Matrix, Dijkstra's Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1631** | 🟡 Medium | Array, Binary Search, Depth-First Search, Breadth-First Search, Union-Find, Heap (Priority Queue), Matrix, Dijkstra's Algorithm | [`Solution1631_PathWithMinimumEffort.java`](./Solution1631_PathWithMinimumEffort.java) | [Open Problem](https://leetcode.com/problems/path-with-minimum-effort/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are a hiker preparing for an upcoming hike. You are given `heights`, a 2D array of size `rows x columns`, where `heights[row][col]` represents the height of cell `(row, col)`. You are situated in the top-left cell, `(0, 0)`, and you hope to travel to the bottom-right cell, `(rows-1, columns-1)` (i.e., **0-indexed**). You can move **up** , **down** , **left** , or **right** , and you wish to find a route that requires the minimum **effort**.

A route's **effort** is the **maximum absolute difference****** in heights between two consecutive cells of the route.

Return _the minimum**effort** required to travel from the top-left cell to the bottom-right cell._

**Example 1:**

![](./images/lc_1631_path_with_minimum_effort_img1.png)
    
    
    **Input:** heights = [[1,2,2],[3,8,2],[5,3,5]]
    **Output:** 2
    **Explanation:** The route of [1,3,5,3,5] has a maximum absolute difference of 2 in consecutive cells.
    This is better than the route of [1,2,2,2,5], where the maximum absolute difference is 3.
    

**Example 2:**

![](./images/lc_1631_path_with_minimum_effort_img2.png)
    
    
    **Input:** heights = [[1,2,3],[3,8,4],[5,3,5]]
    **Output:** 1
    **Explanation:** The route of [1,2,3,4,5] has a maximum absolute difference of 1 in consecutive cells, which is better than route [1,3,5,3,5].
    

**Example 3:**

![](./images/lc_1631_path_with_minimum_effort_img3.png)
    
    
    **Input:** heights = [[1,2,1,1,1],[1,2,1,2,1],[1,2,1,2,1],[1,2,1,2,1],[1,1,1,2,1]]
    **Output:** 0
    **Explanation:** This route does not require any effort.
    

**Constraints:**

  * `rows == heights.length`
  * `columns == heights[i].length`
  * `1 <= rows, columns <= 100`
  * `1 <= heights[i][j] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Simple Solution with Min Heap and BFS - Python, JavaScript, Java and C++ — [`Solution1631_PathWithMinimumEffort.java`](./Solution1631_PathWithMinimumEffort.java)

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

```java
import java.util.*;

public class Solution1631_PathWithMinimumEffort {
    public int minimumEffortPath(int[][] heights) {
        if (heights.length == 0) {
            return 0;
        }
        
        int rows = heights.length;
        int cols = heights[0].length;
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]); // [effort, row, col]
        minHeap.offer(new int[]{0, 0, 0});
        int maxEffort = 0;
        Set<String> visited = new HashSet<>();

        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int effort = current[0];
            int curRow = current[1];
            int curCol = current[2];

            maxEffort = Math.max(maxEffort, effort);
            if (curRow == rows - 1 && curCol == cols - 1) {
                return maxEffort;
            }
            visited.add(curRow + "," + curCol);

            int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
            for (int[] direction : directions) {
                int newRow = curRow + direction[0];
                int newCol = curCol + direction[1];

                if (0 <= newRow && newRow < rows && 0 <= newCol && newCol < cols &&
                    !visited.contains(newRow + "," + newCol)) {
                    int newEffort = Math.abs(heights[newRow][newCol] - heights[curRow][curCol]);
                    minHeap.offer(new int[]{newEffort, newRow, newCol});
                }
            }
        }
        
        return maxEffort;        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1631_PathWithMinimumEffortTest.java`](../../../../../../test/java/leetcode/heaps/lc_1631_path_with_minimum_effort/java/Solution1631_PathWithMinimumEffortTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
