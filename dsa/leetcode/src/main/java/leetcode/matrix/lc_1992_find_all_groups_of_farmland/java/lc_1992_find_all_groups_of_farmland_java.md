<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1992 — Find All Groups of Farmland

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1992** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search, Matrix | [`Solution1992_FindAllGroupsOfFarmland_Approach1.java`](./Solution1992_FindAllGroupsOfFarmland_Approach1.java) · [`Solution1992_FindAllGroupsOfFarmland_Approach2.java`](./Solution1992_FindAllGroupsOfFarmland_Approach2.java) · [`Solution1992_FindAllGroupsOfFarmland_Approach3.java`](./Solution1992_FindAllGroupsOfFarmland_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-all-groups-of-farmland/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** `m x n` binary matrix `land` where a `0` represents a hectare of forested land and a `1` represents a hectare of farmland.

To keep the land organized, there are designated rectangular areas of hectares that consist **entirely** of farmland. These rectangular areas are called **groups**. No two groups are adjacent, meaning farmland in one group is **not** four-directionally adjacent to another farmland in a different group.

`land` can be represented by a coordinate system where the top left corner of `land` is `(0, 0)` and the bottom right corner of `land` is `(m-1, n-1)`. Find the coordinates of the top left and bottom right corner of each **group** of farmland. A **group** of farmland with a top left corner at `(r_1, c_1)` and a bottom right corner at `(r_2, c_2)` is represented by the 4-length array `[r_1, c_1, r_2, c_2].`

Return _a 2D array containing the 4-length arrays described above for each**group** of farmland in _`land` _. If there are no groups of farmland, return an empty array. You may return the answer in**any order**_.

**Example 1:**

![](./images/lc_1992_find_all_groups_of_farmland_img1.png)
    
    
    **Input:** land = [[1,0,0],[0,1,1],[0,1,1]]
    **Output:** [[0,0,0,0],[1,1,2,2]]
    **Explanation:**
    The first group has a top left corner at land[0][0] and a bottom right corner at land[0][0].
    The second group has a top left corner at land[1][1] and a bottom right corner at land[2][2].
    

**Example 2:**

![](./images/lc_1992_find_all_groups_of_farmland_img2.png)
    
    
    **Input:** land = [[1,1],[1,1]]
    **Output:** [[0,0,1,1]]
    **Explanation:**
    The first group has a top left corner at land[0][0] and a bottom right corner at land[1][1].
    

**Example 3:**

![](./images/lc_1992_find_all_groups_of_farmland_img3.png)
    
    
    **Input:** land = [[0]]
    **Output:** []
    **Explanation:**
    There are no groups of farmland.
    

**Constraints:**

  * `m == land.length`
  * `n == land[i].length`
  * `1 <= m, n <= 300`
  * `land` consists of only `0`'s and `1`'s.
  * Groups of farmland are **rectangular** in shape.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1992_FindAllGroupsOfFarmland_Approach1.java`](./Solution1992_FindAllGroupsOfFarmland_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83D\uDE80 Hi, I\'m [Mohammed Raziullah Ansari](https://leetcode.com/Mohammed_Raziullah_Ansari/), and I\'m excited to share 2 ways to solve this question with detailed explanation of each approach**

**\uD83C\uDFAFProblem Explaination**

In `Find All Groups of Farmland` problem we are given a binary matrix of size `M x N` where `0` represents forest land and `1` represents farmland. Our task is to return a list of coordinates representing the top-left and bottom-right corners of each rectangular farmland in the matrix.

To efficiently solve this problem, we can use a depth-first search (DFS) approach similar to the one used in the `Number of Islands` problem. However, unlike the standard `Number of Islands` problem where islands can have arbitrary shapes, here we exploit the fact that all farmlands are rectangular.

**\uD83D\uDD0D Methods To Solve This Problem**

I\'ll be covering two different methods to solve this problem:
1. Depth-First Search (DFS)
2.  Breadth-First Search (BFS)

**1\uFE0F\u20E3 Depth-First Search (DFS)**

**Approach\uD83E\uDD13**

1. **Initialize:** Start by iterating over each cell in the grid.
2. **DFS Traversal:** When encountering a cell with the value `1` (indicating farmland), initiate a DFS from that cell to explore the entire connected region of farmland.
3. **Marking Farmland:** During the DFS traversal, mark all visited cells to avoid reprocessing.
4. **Recording Rectangles:** Keep track of the coordinates (top-left and bottom-right corners) of each identified rectangle.
5. **Output:** Once all regions are explored, return the list of identified rectangles.

**Algorithm\uD83E\uDD13**

1. Initialize an empty list to store rectangles.
2. Iterate through each cell in the grid:
   - If a cell contains `1` and hasn\'t been visited:
     - Initiate a DFS from that cell to explore the connected farmland.
     - During DFS, keep track of the boundaries (min/max row and column) of the current region.
     - Once DFS completes for a region, record the rectangle\'s coordinates.
3. Implement the DFS function recursively or using a stack to traverse adjacent cells.
4. Return the list of identified rectangles.

<!-- # Complexity
- \u23F1\uFE0F Time Complexity: `O(n)` where n is the number of pairs in the list.
 -->
<!-- - \uD83D\uDE80 Space Complexity: `O(n)` for the HashSet. -->

**Code\uD83D\uDC68\uD83C\uDFFB\u200D\uD83D\uDCBB**

**2\uFE0F\u20E3  Breadth-First Search (BFS)**

**Approach\uD83D\uDE0E**

1. **Initialize:** Traverse through each cell of the grid.
2. **BFS Traversal:** When encountering a cell with the value `1` (indicating farmland) and not visited:
   - Use BFS to explore the entire connected region of farmland starting from this cell.
   - During BFS traversal, use a queue to process cells level by level.
   - Keep track of the boundaries (min/max row and column) of the current region.
3. **Marking Farmland:** Mark visited cells to avoid reprocessing.
4. **Recording Rectangles:** Record the boundaries of each identified rectangle.
5. **Output:** Once all regions are explored, return the list of identified rectangles.

**Algorithm\uD83D\uDE0E**

1. Initialize a queue (`queue`) to perform BFS and a set (`visited`) to keep track of visited cells.
2. Iterate through each cell `(i, j)` in the grid:
   - If `land[i][j]` is `1` and `(i, j)` is not visited:
     - Initialize `min_row`, `min_col`, `max_row`, `max_col` to the current cell `(i, j)`.
     - Enqueue `(i, j)` into the queue and mark it as visited.
     - While the queue is not empty:
       - Dequeue a cell `(cur_i, cur_j)` from the queue.
       - Explore its four neighboring cells `(nx, ny)` (up, down, left, right).
       - If `(nx, ny)` is within the grid bounds and `land[nx][ny]` is `1` and not visited:
         - Enqueue `(nx, ny)`.
         - Mark `(nx, ny)` as visited.
         - Update `min_row`, `min_col`, `max_row`, `max_col` based on `(nx, ny)`.
     - After BFS completes for the current region, record the rectangle `[min_row, min_col, max_row, max_col]`.
3. Return the list of identified rectangles.

<!-- # Complexity
- \u23F1\uFE0F Time Complexity: `O(n)` where n is the number of pairs in the list.

- \uD83D\uDE80 Space Complexity: `O(n)` for the two lists. -->

**Code\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB**

**\uD83D\uDCA1 I invite you to check out [my profile](https://leetcode.com/Mohammed_Raziullah_Ansari/) for detailed explanations and code for each method. Happy coding and learning! \uD83D\uDCDA**

_Explanation source: [original post](https://leetcode.com/problems/find-all-groups-of-farmland/solutions/5047879/)_

```java
import java.util.*;

public class Solution1992_FindAllGroupsOfFarmland_Approach1 {
    // The four directions in which traversal will be done.
    int[][] dirs = {{-1, 0}, {0, -1}, {0, 1}, {1, 0}};
    // Global variables with 0 value initially.
    int row2, col2;
    
    // Returns true if the coordinate is within the boundary of the matrix.
    private boolean isWithinFarm(int x, int y, int N, int M) {
        return x >= 0 && x < N && y >= 0 && y < M;
    }
    
    private void DFS(int[][] land, boolean[][] visited, int x, int y) {
        visited[x][y] = true;
        // Maximum x and y for the bottom right cell.
        row2 = Math.max(row2, x); col2 = Math.max(col2, y);
        
        for (int[] dir : dirs) {
            // Neighbor cell coordinates.
            int newX = x + dir[0], newY = y + dir[1];

            // If the neighbor is within the matrix and is a farmland cell and is not visited yet.
            if (isWithinFarm(newX, newY, land.length, land[0].length) && !visited[newX][newY]
                    && land[newX][newY] == 1) {
                DFS(land, visited, newX, newY);
            }
        }
    }
    
    public int[][] findFarmland(int[][] land) {
        boolean[][] visited = new boolean[land.length][land[0].length];
        List<int[]> ans = new ArrayList<>();

        for (int row1 = 0; row1 < land.length; row1++) {
            for (int col1 = 0; col1 < land[0].length; col1++) {
                if (land[row1][col1] == 1 && !visited[row1][col1]) {
                     row2 = 0; col2 = 0;

                    DFS(land, visited, row1, col1);
                    
                    int[] arr = new int[] {row1, col1, row2, col2};
                    ans.add(arr);
                }
            }
        }
        
        return ans.stream().toArray(int[][] :: new);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1992_FindAllGroupsOfFarmland_Approach2.java`](./Solution1992_FindAllGroupsOfFarmland_Approach2.java)

```java
import java.util.*;

public class Solution1992_FindAllGroupsOfFarmland_Approach2 {
    // The four directions in which traversal will be done.
    int[][] dirs = {{-1, 0}, {0, -1}, {0, 1}, {1, 0}};

    // Returns true if the coordinate is within the boundary of the matrix.
    private boolean isWithinFarm(int x, int y, int N, int M) {
        return x >= 0 && x < N && y >= 0 && y < M;
    }

    private Pair<Integer, Integer> BFS(Queue<Pair<Integer, Integer>> q, int[][] land,
        boolean[][] visited) {
        Pair<Integer, Integer> curr = new Pair<Integer, Integer>(0, 0);

        while (!q.isEmpty()) {
            curr = q.remove();

            int x = curr.getKey();
            int y = curr.getValue();

            for (int[] dir : dirs) {
                // Neighbor cell coordinates.
                int newX = x + dir[0], newY = y + dir[1];

                // If the neighbor is within the matrix and is a farmland cell and not visited yet.
                if (isWithinFarm(newX, newY, land.length, land[0].length) && !visited[newX][newY]
                        && land[newX][newY] == 1) {
                    visited[newX][newY] = true;
                    q.add(new Pair(newX, newY));
                }
            }
        }

        return curr;
    }

    public int[][] findFarmland(int[][] land) {
        boolean[][] visited = new boolean[land.length][land[0].length];
        List<int[]> ans = new ArrayList<>();


        for (int row1 = 0; row1 < land.length; row1++) {
            for (int col1 = 0; col1 < land[0].length; col1++) {
                if (land[row1][col1] == 1 && !visited[row1][col1]) {
                    Queue<Pair<Integer, Integer>> q = new LinkedList<>();

                    q.add(new Pair(row1, col1));
                    visited[row1][col1] = true;

                    Pair<Integer, Integer> last = BFS(q, land, visited);

                    int[] arr = new int[] {row1, col1, last.getKey(), last.getValue()};
                    ans.add(arr);
                }
            }
        }

        return ans.stream().toArray(int[][] :: new);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1992_FindAllGroupsOfFarmland_Approach3.java`](./Solution1992_FindAllGroupsOfFarmland_Approach3.java)

```java
import java.util.*;

public class Solution1992_FindAllGroupsOfFarmland_Approach3 {
    public int[][] findFarmland(int[][] land) {
        int N = land.length, M = land[0].length;
        List<int[]> ans = new ArrayList<>();

        for (int row1 = 0; row1 < N; row1++) {
            for (int col1 = 0; col1 < M; col1++) {
                if (land[row1][col1] == 1) {
                    int x = row1, y = col1;

                    for (x = row1; x < N && land[x][col1] == 1; x++) {
                        for (y = col1; y < M && land[x][y] == 1; y++) {
                            land[x][y] = 0;
                        }
                    }

                    int[] arr = new int[] {row1, col1, x - 1, y - 1};
                    ans.add(arr);
                }
            }
        }
        return ans.stream().toArray(int[][] :: new);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1992_FindAllGroupsOfFarmland_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1992_find_all_groups_of_farmland/java/Solution1992_FindAllGroupsOfFarmland_Approach1Test.java)
- [`Solution1992_FindAllGroupsOfFarmland_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1992_find_all_groups_of_farmland/java/Solution1992_FindAllGroupsOfFarmland_Approach2Test.java)
- [`Solution1992_FindAllGroupsOfFarmland_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_1992_find_all_groups_of_farmland/java/Solution1992_FindAllGroupsOfFarmland_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
