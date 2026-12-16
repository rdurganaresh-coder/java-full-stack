<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1254 — Number of Closed Islands

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1254** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix | [`Solution1254_NumberOfClosedIslands_Approach1.java`](./Solution1254_NumberOfClosedIslands_Approach1.java) · [`Solution1254_NumberOfClosedIslands_Approach2.java`](./Solution1254_NumberOfClosedIslands_Approach2.java) · [`Solution1254_NumberOfClosedIslands_Approach3.java`](./Solution1254_NumberOfClosedIslands_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-closed-islands/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a 2D `grid` consists of `0s` (land) and `1s` (water). An _island_ is a maximal 4-directionally connected group of `0s` and a _closed island_ is an island **totally** (all left, top, right, bottom) surrounded by `1s.`

Return the number of _closed islands_.

**Example 1:**

![](./images/lc_1254_number_of_closed_islands_img1.png)

**Input:** grid = [[1,1,1,1,1,1,1,0],[1,0,0,0,0,1,1,0],[1,0,1,0,1,1,1,0],[1,0,0,0,0,1,0,1],[1,1,1,1,1,1,1,0]]

**Output:** 2

**Explanation:**

  * The grid contains four islands of 0s.
  * The island spanning rows 1 to 3 and columns 1 to 4 is surrounded entirely by 1s. It also encloses the water cell at row 2, column 2. It is therefore closed.
  * The single 0 at row 3, column 6 has 1s on all four sides, so it is also closed.
  * The two remaining islands both lie in column 7, which is on the border of the grid, so neither of them is closed.
  * Two islands are closed, shown in gray, so the answer is 2.



**Example 2:**

![](./images/lc_1254_number_of_closed_islands_img2.png)

**Input:** grid = [[0,0,1,0,0],[0,1,0,1,0],[0,1,1,1,0]]

**Output:** 1

**Explanation:**

  * The grid contains three islands of 0s.
  * The single 0 at row 1, column 2 has 1s above it, below it, to its left and to its right, so it is closed. It is shown in gray.
  * The island formed by rows 0 to 2 of column 0 together with row 0, column 1 lies on the border, so it is not closed.
  * The island formed by rows 0 to 2 of column 4 together with row 0, column 3 also lies on the border, so it is not closed.
  * One island is closed, so the answer is 1.



**Example 3:**

**Input:** grid = [[1,1,1,1,1,1,1],[1,0,0,0,0,0,1],[1,0,1,1,1,0,1],[1,0,1,0,1,0,1],[1,0,1,1,1,0,1],[1,0,0,0,0,0,1],[1,1,1,1,1,1,1]]

**Output:** 2

**Explanation:**

  * The grid contains two islands of 0s, one nested inside the other.
  * The outer island is the ring of 0s occupying rows 1 to 5 and columns 1 to 5. It is enclosed by the outer border of 1s, so it is closed.
  * The inner island is the single 0 at row 3, column 3. It is enclosed by the inner ring of 1s, so it is also closed.
  * Both islands are closed, so the answer is 2.



**Constraints:**

  * `1 <= grid.length, grid[0].length <= 100`
  * `0 <= grid[i][j] <=1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1254_NumberOfClosedIslands_Approach1.java`](./Solution1254_NumberOfClosedIslands_Approach1.java)

```java
import java.util.*;

public class Solution1254_NumberOfClosedIslands_Approach1 {
    public int closedIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visit = new boolean[m][n];
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0 && !visit[i][j] && bfs(i, j, m, n, grid, visit)) {
                    count++;
                }
            }
        }
        return count;
    }

    public boolean bfs(int x, int y, int m, int n, int[][] grid, boolean[][] visit) {
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{x, y});
        visit[x][y] = true;
        boolean isClosed = true;

        int[] dirx = {0, 1, 0, -1};
        int[] diry = {-1, 0, 1, 0};

        while (!q.isEmpty()) {
            int[] temp = q.poll();
            x = temp[0];
            y = temp[1];

            for (int i = 0; i < 4; i++) {
                int r = x +dirx[i];
                int c = y +diry[i];
                if (r < 0 || r >= m || c < 0 || c >= n) {
                    // (x, y) is a boundary cell.
                    isClosed = false;
                } else if (grid[r][c] == 0 && !visit[r][c]) {
                    q.offer(new int[]{r, c});
                    visit[r][c] = true;
                }
            }
        }

        return isClosed;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1254_NumberOfClosedIslands_Approach2.java`](./Solution1254_NumberOfClosedIslands_Approach2.java)

```java
import java.util.*;

public class Solution1254_NumberOfClosedIslands_Approach2 {
    public int closedIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visit = new boolean[m][n];
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 0 && !visit[i][j] && dfs(i, j, m, n, grid, visit)) {
                    count++;
                }
            }
        }
        return count;
    }

    public boolean dfs(int x, int y, int m, int n, int[][] grid, boolean[][] visit) {
        if (x < 0 || x >= m || y < 0 || y >= n) {
            return false;
        }
        if (grid[x][y] == 1 || visit[x][y]) {
            return true;
        }

        visit[x][y] = true;
        bool isClosed = true;
        int[] dirx = {0, 1, 0, -1};
        int[] diry = {-1, 0, 1, 0};

        for (int i = 0; i < 4; i++) {
            int r = x + dirx[i];
            int c = y + diry[i];
            if (!dfs(r, c, m, n, grid, visit)) {
                isClosed = false;
            }
        }

        return isClosed;
    }
}
```

### 💡 Approach 3: ✅ Did the Flood Escape? | One-Pass DFS | Bonus: Wrap in Land — [`Solution1254_NumberOfClosedIslands_Approach3.java`](./Solution1254_NumberOfClosedIslands_Approach3.java)

#### 📝 Explanation

**Intuition**

An island is closed unless it touches the border. In Example 2, the two islands along the edges touch the border, and only the  in the middle is walled in by water:

So flood each island from any of its cells and watch for one thing: **does the flood ever step off the grid?** If it never does, the island is closed.

**Approach: One-Pass DFS | O(mn)**

- **Flood each island once.** For every  not flooded yet,  spreads to all 4 neighbors and turns each land cell into , so the island is never counted twice.
- **The answer is an AND.** Off the grid: , the flood escaped. Water: , a wall. Land:  only if all 4 neighbors are . One escape anywhere makes the whole island .
- **, not .**  stops at the first  and leaves the rest of the island unflooded; its leftover s would later be counted as extra islands.  always makes all 4 calls.

**Complexity:**
- Time: $O(mn)$: each cell is flooded at most once, and each call checks 4 neighbors.
- Space: $O(mn)$: the recursion can go as deep as the island is big ( for a grid of all land).

**Bonus: Wrap in Land | No Recursion**

Put a ring of land around the grid. Every island that touches the border now touches the ring and merges with it into one big island, while closed islands stay separate:

So the answer is the number of islands minus 1 (the ring), with no border checks at all. Here each island is flooded one wave at a time:  holds the cells reached last, and their neighbors still in  form the next wave. Cells are complex numbers , so the 4 neighbors of  are  and . Same $O(mn)$, and no recursion.

_Explanation source: [original post](https://leetcode.com/problems/number-of-closed-islands/solutions/8587361/)_

```java
import java.util.*;

public class Solution1254_NumberOfClosedIslands_Approach3 {
    private int[][] grid;
    private int m, n;

    private boolean closed(int i, int j) {  // flood the island through (i, j); true if it never reaches the border
        if (i < 0 || i >= m || j < 0 || j >= n) return false;  // stepped off the grid: the island touches the border
        if (grid[i][j] == 1) return true;  // water, or land we already flooded
        grid[i][j] = 1;  // visited: turn it into water
        return closed(i + 1, j) & closed(i - 1, j) & closed(i, j + 1) & closed(i, j - 1);  // & (not &&) floods all 4 sides
    }

    public int closedIsland(int[][] grid) {
        this.grid = grid;
        m = grid.length;
        n = grid[0].length;
        int count = 0;
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                if (grid[i][j] == 0 && closed(i, j)) count++;
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1254_NumberOfClosedIslands_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1254_number_of_closed_islands/java/Solution1254_NumberOfClosedIslands_Approach1Test.java)
- [`Solution1254_NumberOfClosedIslands_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1254_number_of_closed_islands/java/Solution1254_NumberOfClosedIslands_Approach2Test.java)
- [`Solution1254_NumberOfClosedIslands_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_1254_number_of_closed_islands/java/Solution1254_NumberOfClosedIslands_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
