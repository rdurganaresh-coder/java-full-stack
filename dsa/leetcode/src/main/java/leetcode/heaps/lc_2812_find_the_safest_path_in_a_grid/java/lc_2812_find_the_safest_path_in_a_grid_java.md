<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2812 — Find the Safest Path in a Grid

### *Heaps & Priority Queues · Array, Binary Search, Breadth-First Search, Union-Find, Heap (Priority Queue), Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2812** | 🟡 Medium | Array, Binary Search, Breadth-First Search, Union-Find, Heap (Priority Queue), Matrix | [`Solution2812_FindTheSafestPathInAGrid_Approach1.java`](./Solution2812_FindTheSafestPathInAGrid_Approach1.java) · [`Solution2812_FindTheSafestPathInAGrid_Approach2.java`](./Solution2812_FindTheSafestPathInAGrid_Approach2.java) · [`Solution2812_FindTheSafestPathInAGrid_Approach3.java`](./Solution2812_FindTheSafestPathInAGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-safest-path-in-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D matrix `grid` of size `n x n`, where `(r, c)` represents:

  * A cell containing a thief if `grid[r][c] = 1`
  * An empty cell if `grid[r][c] = 0`



You are initially positioned at cell `(0, 0)`. In one move, you can move to any adjacent cell in the grid, including cells containing thieves.

The **safeness factor** of a path on the grid is defined as the **minimum** manhattan distance from any cell in the path to any thief in the grid.

Return _the**maximum safeness factor** of all paths leading to cell _`(n - 1, n - 1)`_._

An **adjacent** cell of cell `(r, c)`, is one of the cells `(r, c + 1)`, `(r, c - 1)`, `(r + 1, c)` and `(r - 1, c)` if it exists.

The **Manhattan distance** between two cells `(a, b)` and `(x, y)` is equal to `|a - x| + |b - y|`, where `|val|` denotes the absolute value of val.

**Example 1:**

![](./images/lc_2812_find_the_safest_path_in_a_grid_img1.png)
    
    
    **Input:** grid = [[1,0,0],[0,0,0],[0,0,1]]
    **Output:** 0
    **Explanation:** All paths from (0, 0) to (n - 1, n - 1) go through the thieves in cells (0, 0) and (n - 1, n - 1).
    

**Example 2:**

![](./images/lc_2812_find_the_safest_path_in_a_grid_img2.png)
    
    
    **Input:** grid = [[0,0,1],[0,0,0],[0,0,0]]
    **Output:** 2
    **Explanation:** The path depicted in the picture above has a safeness factor of 2 since:
    - The closest cell of the path to the thief at cell (0, 2) is cell (0, 0). The distance between them is | 0 - 0 | + | 0 - 2 | = 2.
    It can be shown that there are no other paths with a higher safeness factor.
    

**Example 3:**

![](./images/lc_2812_find_the_safest_path_in_a_grid_img3.png)
    
    
    **Input:** grid = [[0,0,0,1],[0,0,0,0],[0,0,0,0],[1,0,0,0]]
    **Output:** 2
    **Explanation:** The path depicted in the picture above has a safeness factor of 2 since:
    - The closest cell of the path to the thief at cell (0, 3) is cell (1, 2). The distance between them is | 0 - 1 | + | 3 - 2 | = 2.
    - The closest cell of the path to the thief at cell (3, 0) is cell (3, 2). The distance between them is | 3 - 3 | + | 0 - 2 | = 2.
    It can be shown that there are no other paths with a higher safeness factor.
    

**Constraints:**

  * `1 <= grid.length == n <= 400`
  * `grid[i].length == n`
  * `grid[i][j]` is either `0` or `1`.
  * There is at least one thief in the `grid`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2812_FindTheSafestPathInAGrid_Approach1.java`](./Solution2812_FindTheSafestPathInAGrid_Approach1.java)

```java
import java.util.*;

public class Solution2812_FindTheSafestPathInAGrid_Approach1 {

    // Directions for moving to neighboring cells: right, left, down, up
    final int[][] dir = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    public int maximumSafenessFactor(List<List<Integer>> grid) {
        int n = grid.size();
        int[][] mat = new int[n][n];
        Queue<int[]> multiSourceQueue = new LinkedList<>();

        // To make modifications and navigation easier, the grid is converted into a 2-d array.
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid.get(i).get(j) == 1) {
                    // Push thief coordinates to the queue
                    multiSourceQueue.add(new int[]{i, j});
                    // Mark thief cell with 0
                    mat[i][j] = 0;
                } else {
                    // Mark empty cell with -1
                    mat[i][j] = -1;
                }
            }
        }

        // Calculate safeness factor for each cell using BFS
        while (!multiSourceQueue.isEmpty()) {
            int size = multiSourceQueue.size();
            while (size-- > 0) {
                int[] curr = multiSourceQueue.poll();
                // Check neighboring cells
                for (int[] d : dir) {
                    int di = curr[0] + d[0];
                    int dj = curr[1] + d[1];
                    int val = mat[curr[0]][curr[1]];
                    // Check if the neighboring cell is valid and unvisited
                    if (isValidCell(mat, di, dj) && mat[di][dj] == -1) {
                        // Update safeness factor and push to the queue
                        mat[di][dj] = val + 1;
                        multiSourceQueue.add(new int[]{di, dj});
                    }
                }
            }
        }

        // Binary search for maximum safeness factor
        int start = 0;
        int end = 0;
        int res = -1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // Set end as the maximum safeness factor possible
                end = Math.max(end, mat[i][j]);
            }
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (isValidSafeness(mat, mid)) {
                // Store valid safeness and search for larger ones 
                res = mid; 
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return res;
    }

    // Check if a path exists with given minimum safeness value
    private boolean isValidSafeness(int[][] grid, int minSafeness) {
        int n = grid.length;

        // Check if the source and destination cells satisfy minimum safeness
        if (grid[0][0] < minSafeness || grid[n - 1][n - 1] < minSafeness) {
            return false;
        }

        Queue<int[]> traversalQueue = new LinkedList<>();
        traversalQueue.add(new int[]{0, 0});
        boolean[][] visited = new boolean[n][n];
        visited[0][0] = true;

        // Breadth-first search to find a valid path
        while (!traversalQueue.isEmpty()) {
            int[] curr = traversalQueue.poll();
            if (curr[0] == n - 1 && curr[1] == n - 1) {
                return true; // Valid path found
            }
            // Check neighboring cells
            for (int[] d : dir) {
                int di = curr[0] + d[0];
                int dj = curr[1] + d[1];
                // Check if the neighboring cell is valid, unvisited and satisfying minimum safeness
                if (isValidCell(grid, di, dj) && !visited[di][dj] && grid[di][dj] >= minSafeness) {
                    visited[di][dj] = true;
                    traversalQueue.add(new int[]{di, dj});
                }
            }
        }

        return false; // No valid path found
    }

    // Check if a given cell lies within the grid
    private boolean isValidCell(int[][] mat, int i, int j) {
        int n = mat.length;
        return i >= 0 && j >= 0 && i < n && j < n;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2812_FindTheSafestPathInAGrid_Approach2.java`](./Solution2812_FindTheSafestPathInAGrid_Approach2.java)

```java
import java.util.*;

public class Solution2812_FindTheSafestPathInAGrid_Approach2 {

    // Directions for moving to neighboring cells: right, left, down, up
    final int[][] dir = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    public int maximumSafenessFactor(List<List<Integer>> grid) {
        int n = grid.size();
        int[][] mat = new int[n][n];
        Queue<int[]> multiSourceQueue = new LinkedList<>();

        // To make modifications and navigation easier, the grid is converted into a 2-d array
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid.get(i).get(j) == 1) {
                    // Push thief coordinates to the queue
                    multiSourceQueue.add(new int[] {i, j});
                    // Mark thief cell with 0
                    mat[i][j] = 0;
                } else {
                    // Mark empty cell with -1
                    mat[i][j] = -1;
                }
            }
        }

        // Calculate safeness factor for each cell using BFS
        while (!multiSourceQueue.isEmpty()) {
            int size = multiSourceQueue.size();
            while (size-- > 0) {
                int[] curr = multiSourceQueue.poll();
                // Check neighboring cells
                for (int[] d : dir) {
                    int di = curr[0] + d[0];
                    int dj = curr[1] + d[1];
                    int val = mat[curr[0]][curr[1]];
                    // Check if the neighboring cell is valid and unvisited
                    if (isValidCell(mat, di, dj) && mat[di][dj] == -1) {
                        // Update safeness factor and push to the queue
                        mat[di][dj] = val + 1;
                        multiSourceQueue.add(new int[] {di, dj});
                    }
                }
            }
        }

        // Priority queue to prioritize cells with higher safeness factor
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[2] - a[2]);
        // Push starting cell to the priority queue
        pq.add(new int[] {0, 0, mat[0][0]}); // [x-coordinate, y-coordinate, maximum_safeness_till_now]
        mat[0][0] = -1; // Mark the source cell as visited

        // BFS to find the path with maximum safeness factor
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            // If reached the destination, return safeness factor
            if (curr[0] == n - 1 && curr[1] == n - 1) {
                return curr[2];
            }
            // Explore neighboring cells
            for (int[] d : dir) {
                int di = d[0] + curr[0];
                int dj = d[1] + curr[1];
                if (isValidCell(mat, di, dj) && mat[di][dj] != -1) {
                    // Update safeness factor for the path and mark the cell as visited
                    pq.add(new int[] {di, dj, Math.min(curr[2], mat[di][dj])});
                    mat[di][dj] = -1;
                }
            }
        }

        return -1; // No valid path found
    }

    // Check if a given cell lies within the grid
    private boolean isValidCell(int[][] mat, int i, int j) {
        int n = mat.length;
        return i >= 0 && j >= 0 && i < n && j < n;
    }
}
```

### 💡 Approach 3: BFS + Modified Dijkstra's Algorithm | video solution available — [`Solution2812_FindTheSafestPathInAGrid_Approach3.java`](./Solution2812_FindTheSafestPathInAGrid_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1. first of all we need minimum distance of each cell from every thief, so for this we will apply multi source bfs.
- we find all the thiefs and store in a queue.
- then we apply bfs from every thief.
-

2. so after BFS, we will get a score matrix in which every cell store the distance from its nearest thief.
3. next we need to find the path with the maximum safeness value or we can say path whose minimum score is maximum.
4.

5. so then we use modified dijkstra algorithm to find the path from (0,0) to (n-1,n-1) with maximum safeness value.
- we use a priority queue that stores {score,{x,y}} where x and y is the coordinates and score is the safeness value.
- initially we put {score[0][0],{0,0}} in pq
- then when we take an element from pq, we check if it (n-1,n-1)
- if yes, we get our safeness value
- else we find the path to the neighbours and calculate the new safeness value as min(current_safeness, score of neighbour)

_Explanation source: [original post](https://leetcode.com/problems/find-the-safest-path-in-a-grid/solutions/8368689/)_

```java
import java.util.*;

public class Solution2812_FindTheSafestPathInAGrid_Approach3 {
    private final int[] row = {0, 0, -1, 1};
    private final int[] col = {-1, 1, 0, 0};

    private void bfs(int[][] grid, int[][] score, int n) {
        Queue<int[]> queue = new LinkedList<>();

        // Finding all thieves
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    score[i][j] = 0;
                    queue.offer(new int[]{i, j});
                }
            }
        }

        // Multi-source BFS
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int x = curr[0];
            int y = curr[1];
            int s = score[x][y];

            for (int k = 0; k < 4; k++) {
                int newX = x + row[k];
                int newY = y + col[k];

                if (newX >= 0 && newX < n && newY >= 0 && newY < n
                        && score[newX][newY] > s + 1) {

                    score[newX][newY] = s + 1;
                    queue.offer(new int[]{newX, newY});
                }
            }
        }
    }

    public int maximumSafenessFactor(List<List<Integer>> grid) {
        int n = grid.size();

        if (grid.get(0).get(0) == 1 || grid.get(n - 1).get(n - 1) == 1)
            return 0;

        int[][] score = new int[n][n];
        for (int[] arr : score)
            Arrays.fill(arr, Integer.MAX_VALUE);

        int[][] mat = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                mat[i][j] = grid.get(i).get(j);

        bfs(mat, score, n);

        boolean[][] vis = new boolean[n][n];

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        pq.offer(new int[]{score[0][0], 0, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();

            int safe = curr[0];
            int x = curr[1];
            int y = curr[2];

            if (x == n - 1 && y == n - 1)
                return safe;

            if (vis[x][y])
                continue;

            vis[x][y] = true;

            for (int k = 0; k < 4; k++) {
                int newX = x + row[k];
                int newY = y + col[k];

                if (newX >= 0 && newX < n && newY >= 0 && newY < n
                        && !vis[newX][newY]) {

                    int newSafe = Math.min(safe, score[newX][newY]);
                    pq.offer(new int[]{newSafe, newX, newY});
                }
            }
        }

        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2812_FindTheSafestPathInAGrid_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2812_find_the_safest_path_in_a_grid/java/Solution2812_FindTheSafestPathInAGrid_Approach1Test.java)
- [`Solution2812_FindTheSafestPathInAGrid_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2812_find_the_safest_path_in_a_grid/java/Solution2812_FindTheSafestPathInAGrid_Approach2Test.java)
- [`Solution2812_FindTheSafestPathInAGrid_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_2812_find_the_safest_path_in_a_grid/java/Solution2812_FindTheSafestPathInAGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
