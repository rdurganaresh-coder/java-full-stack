<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #417 — Pacific Atlantic Water Flow

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#417** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search, Matrix | [`Solution0417_PacificAtlanticWaterFlow_Approach1.java`](./Solution0417_PacificAtlanticWaterFlow_Approach1.java) · [`Solution0417_PacificAtlanticWaterFlow_Approach2.java`](./Solution0417_PacificAtlanticWaterFlow_Approach2.java) · [`Solution0417_PacificAtlanticWaterFlow_Approach3.java`](./Solution0417_PacificAtlanticWaterFlow_Approach3.java) | [Open Problem](https://leetcode.com/problems/pacific-atlantic-water-flow/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an `m x n` rectangular island that borders both the **Pacific Ocean** and **Atlantic Ocean**. The **Pacific Ocean** touches the island's left and top edges, and the **Atlantic Ocean** touches the island's right and bottom edges.

The island is partitioned into a grid of square cells. You are given an `m x n` integer matrix `heights` where `heights[r][c]` represents the **height above sea level** of the cell at coordinate `(r, c)`.

The island receives a lot of rain, and the rain water can flow to neighboring cells directly north, south, east, and west if the neighboring cell's height is **less than or equal to** the current cell's height. Water can flow from any cell adjacent to an ocean into the ocean.

Return _a**2D list** of grid coordinates _`result` _where_`result[i] = [r_i, c_i]`_denotes that rain water can flow from cell_`(r_i, c_i)`_to**both** the Pacific and Atlantic oceans_.

**Example 1:**

![](./images/lc_0417_pacific_atlantic_water_flow_img1.jpg)
    
    
    **Input:** heights = [[1,2,2,3,5],[3,2,3,4,4],[2,4,5,3,1],[6,7,1,4,5],[5,1,1,2,4]]
    **Output:** [[0,4],[1,3],[1,4],[2,2],[3,0],[3,1],[4,0]]
    **Explanation:** The following cells can flow to the Pacific and Atlantic oceans, as shown below:
    [0,4]: [0,4] -> Pacific Ocean 
           [0,4] -> Atlantic Ocean
    [1,3]: [1,3] -> [0,3] -> Pacific Ocean 
           [1,3] -> [1,4] -> Atlantic Ocean
    [1,4]: [1,4] -> [1,3] -> [0,3] -> Pacific Ocean 
           [1,4] -> Atlantic Ocean
    [2,2]: [2,2] -> [1,2] -> [0,2] -> Pacific Ocean 
           [2,2] -> [2,3] -> [2,4] -> Atlantic Ocean
    [3,0]: [3,0] -> Pacific Ocean 
           [3,0] -> [4,0] -> Atlantic Ocean
    [3,1]: [3,1] -> [3,0] -> Pacific Ocean 
           [3,1] -> [4,1] -> Atlantic Ocean
    [4,0]: [4,0] -> Pacific Ocean 
           [4,0] -> Atlantic Ocean
    Note that there are other possible paths for these cells to flow to the Pacific and Atlantic oceans.
    

**Example 2:**
    
    
    **Input:** heights = [[1]]
    **Output:** [[0,0]]
    **Explanation:** The water can flow from the only cell to the Pacific and Atlantic oceans.
    

**Constraints:**

  * `m == heights.length`
  * `n == heights[r].length`
  * `1 <= m, n <= 200`
  * `0 <= heights[r][c] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 💯 100% Beats | Pacific Atlantic Water Flow 🌊✨| C++ | Java | Python | JS — [`Solution0417_PacificAtlanticWaterFlow_Approach1.java`](./Solution0417_PacificAtlanticWaterFlow_Approach1.java)

#### 📝 Explanation

**Intuition**

The problem asks us to find cells in a grid of heights from which water can flow to both the Pacific Ocean (top/left edges) and the Atlantic Ocean (bottom/right edges).

Instead of simulating water flowing from each cell to the oceans (which would be slow ❌), we reverse the process ✅:

Start from the oceans’ borders and simulate water flowing inward (to higher or equal height cells).

Any cell visited by both Pacific and Atlantic flows can reach both oceans.
**Approach**

1. Use DFS (or BFS) from all border cells touching the Pacific and Atlantic oceans.

    - Pacific → top row + left column

    - Atlantic → bottom row + right column

2. During DFS/BFS, only move to neighbors with height ≥ current height.

    - This ensures water could have flowed down into the current cell.

3. Maintain two visited matrices (or sets): pacific and atlantic.

4. After traversal, the answer is the intersection of these two sets.
**Complexity**

- **Time complexity : O(m * n)**
Every cell is visited at most twice (once from each ocean).

- **Space complexity : O(m * n)**
For visited matrices + recursion/stack space.

_Explanation source: [original post](https://leetcode.com/problems/pacific-atlantic-water-flow/solutions/7249348/)_

```java
import java.util.*;

public class Solution0417_PacificAtlanticWaterFlow_Approach1 {
    private int m, n;
    private int[][] directions = {{1,0}, {-1,0}, {0,1}, {0,-1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        m = heights.length;
        n = heights[0].length;
        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];
        for (int j = 0; j < n; j++) dfs(0, j, heights, pacific);
        for (int i = 0; i < m; i++) dfs(i, 0, heights, pacific);
        for (int j = 0; j < n; j++) dfs(m - 1, j, heights, atlantic);
        for (int i = 0; i < m; i++) dfs(i, n - 1, heights, atlantic);

        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    result.add(Arrays.asList(i, j));
                }
            }
        }
        return result;
    }

    private void dfs(int i, int j, int[][] heights, boolean[][] visited) {
        if (visited[i][j]) return;
        visited[i][j] = true;
        for (int[] d : directions) {
            int x = i + d[0], y = j + d[1];
            if (x < 0 || x >= m || y < 0 || y >= n) continue;
            if (heights[x][y] < heights[i][j]) continue;
            dfs(x, y, heights, visited);
        }
    }
}
```

### 💡 Approach 2: ✅🚀 Without BFS / DFS [C++/Python/Java] — [`Solution0417_PacificAtlanticWaterFlow_Approach2.java`](./Solution0417_PacificAtlanticWaterFlow_Approach2.java)

#### 📝 Explanation

**Iterative Propagation Approach**

1. **1️⃣ Initialize Borders**
- **Pacific :** First Row & Left Column
- **Atlantic :** Last Row & Right Column
2. **2️⃣ Iterative Update**
- Loop over the grid repeatedly
- Mark a cell as **reachable** if any neighbor (with **lower/equal** height) is reachable.
- Continue until no more updates are possible.
3. **3️⃣ Collect Result**
- Return the cells which are reachable by both the oceans.
- **Note :** This is **not an optimal solution**, the **BFS / DFS** is the optimal solution, this is just a creative alternative I'm curious to post.
    - There are already plenty of solutions covering the optimal approaches you can check them out, this is merely a creative one.
---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/pacific-atlantic-water-flow/solutions/7249318/)_

```java
import java.util.*;

public class Solution0417_PacificAtlanticWaterFlow_Approach2 {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length, n = heights[0].length;
        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            pacific[i][0] = true;
            atlantic[i][n - 1] = true;
        }
        for (int j = 0; j < n; j++) {
            pacific[0][j] = true;
            atlantic[m - 1][j] = true;
        }

        boolean updated = true;

        while (updated) {
            updated = false;
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (!pacific[i][j]) {
                        if (i > 0 && pacific[i - 1][j] && heights[i][j] >= heights[i - 1][j]) {
                            pacific[i][j] = true;
                            updated = true;
                        } else if (i < m - 1 && pacific[i + 1][j] && heights[i][j] >= heights[i + 1][j]) {
                            pacific[i][j] = true;
                            updated = true;
                        } else if (j > 0 && pacific[i][j - 1] && heights[i][j] >= heights[i][j - 1]) {
                            pacific[i][j] = true;
                            updated = true;
                        } else if (j < n - 1 && pacific[i][j + 1] && heights[i][j] >= heights[i][j + 1]) {
                            pacific[i][j] = true;
                            updated = true;
                        }
                    }

                    if (!atlantic[i][j]) {
                        if (i > 0 && atlantic[i - 1][j] && heights[i][j] >= heights[i - 1][j]) {
                            atlantic[i][j] = true;
                            updated = true;
                        } else if (i < m - 1 && atlantic[i + 1][j] && heights[i][j] >= heights[i + 1][j]) {
                            atlantic[i][j] = true;
                            updated = true;
                        } else if (j > 0 && atlantic[i][j - 1] && heights[i][j] >= heights[i][j - 1]) {
                            atlantic[i][j] = true;
                            updated = true;
                        } else if (j < n - 1 && atlantic[i][j + 1] && heights[i][j] >= heights[i][j + 1]) {
                            atlantic[i][j] = true;
                            updated = true;
                        }
                    }
                }
            }
        }

        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    result.add(Arrays.asList(i, j));
                }
            }
        }

        return result;
    }
}
```

### 💡 Approach 3: Simple and best intutive solution using BFS || Beats 100% || JAVA,C++,PYTHON — [`Solution0417_PacificAtlanticWaterFlow_Approach3.java`](./Solution0417_PacificAtlanticWaterFlow_Approach3.java)

#### 📝 Explanation

**🌊 Pacific Atlantic Water Flow — BFS Approach**

**🧠 Intuition**

We have a grid of heights.
Water can flow **from a cell to its neighbor** if the neighbor’s height ≤ current cell’s height.
We need cells from which water can reach **both** the **Pacific Ocean** (top/left edges) and **Atlantic Ocean** (bottom/right edges).

Instead of starting from every cell,
we **reverse the flow direction**:
- Start BFS **from the oceans**.
- Mark all cells that can reach each ocean by moving **to equal or higher height**.
- Intersection of both reachable sets → cells where water can reach both oceans.

---

**⚙️ Approach**

1. Maintain two boolean matrices: `po` (Pacific reachable) and `ao` (Atlantic reachable).
2. Run BFS from:
   - Pacific edges → top row & left column
   - Atlantic edges → bottom row & right column
3. From each ocean cell, flow to adjacent cells that have **height ≥ current**.
4. Finally, add all cells where both `po[i][j]` and `ao[i][j]` are `true`.

---

**⏱️ Complexity**

- **Time:** `O(n * m)` → each cell visited at most twice.
- **Space:** `O(n * m)` → for visited arrays and queues.

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/pacific-atlantic-water-flow/solutions/7250391/)_

```java
import java.util.*;

public class Solution0417_PacificAtlanticWaterFlow_Approach3 {
    int dirs[][] = {{-1,0},{1,0},{0,1},{0,-1}};

    void bfs(int X, int Y, boolean vis[][], int heights[][]) {
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{X, Y});
        vis[X][Y] = true;

        int n = heights.length, m = heights[0].length;
        while (!q.isEmpty()) {
            int[] top = q.remove();
            int x = top[0], y = top[1];

            for (int[] d : dirs) {
                int nx = x + d[0], ny = y + d[1];
                if (nx >= 0 && nx < n && ny >= 0 && ny < m &&
                    !vis[nx][ny] && heights[nx][ny] >= heights[x][y]) {
                    vis[nx][ny] = true;
                    q.add(new int[]{nx, ny});
                }
            }
        }
    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> list = new ArrayList<>();
        int n = heights.length, m = heights[0].length;
        boolean po[][] = new boolean[n][m];
        boolean ao[][] = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            bfs(i, 0, po, heights);
            bfs(i, m - 1, ao, heights);
        }
        for (int j = 0; j < m; j++) {
            bfs(0, j, po, heights);
            bfs(n - 1, j, ao, heights);
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (po[i][j] && ao[i][j]) list.add(Arrays.asList(i, j));
            }
        }
        return list;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0417_PacificAtlanticWaterFlow_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0417_pacific_atlantic_water_flow/java/Solution0417_PacificAtlanticWaterFlow_Approach1Test.java)
- [`Solution0417_PacificAtlanticWaterFlow_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0417_pacific_atlantic_water_flow/java/Solution0417_PacificAtlanticWaterFlow_Approach2Test.java)
- [`Solution0417_PacificAtlanticWaterFlow_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0417_pacific_atlantic_water_flow/java/Solution0417_PacificAtlanticWaterFlow_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
