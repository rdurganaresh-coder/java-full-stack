<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #695 — Max Area of Island

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#695** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix | [`Solution0695_MaxAreaOfIsland_Approach1.java`](./Solution0695_MaxAreaOfIsland_Approach1.java) · [`Solution0695_MaxAreaOfIsland_Approach2.java`](./Solution0695_MaxAreaOfIsland_Approach2.java) · [`Solution0695_MaxAreaOfIsland_Approach3.java`](./Solution0695_MaxAreaOfIsland_Approach3.java) | [Open Problem](https://leetcode.com/problems/max-area-of-island/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` binary matrix `grid`. An island is a group of `1`'s (representing land) connected **4-directionally** (horizontal or vertical.) You may assume all four edges of the grid are surrounded by water.

The **area** of an island is the number of cells with a value `1` in the island.

Return _the maximum**area** of an island in _`grid`. If there is no island, return `0`.

**Example 1:**

![](./images/lc_0695_max_area_of_island_img1.jpg)
    
    
    **Input:** grid = [[0,0,1,0,0,0,0,1,0,0,0,0,0],[0,0,0,0,0,0,0,1,1,1,0,0,0],[0,1,1,0,1,0,0,0,0,0,0,0,0],[0,1,0,0,1,1,0,0,1,0,1,0,0],[0,1,0,0,1,1,0,0,1,1,1,0,0],[0,0,0,0,0,0,0,0,0,0,1,0,0],[0,0,0,0,0,0,0,1,1,1,0,0,0],[0,0,0,0,0,0,0,1,1,0,0,0,0]]
    **Output:** 6
    **Explanation:** The answer is not 11, because the island must be connected 4-directionally.
    

**Example 2:**
    
    
    **Input:** grid = [[0,0,0,0,0,0,0,0]]
    **Output:** 0
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 50`
  * `grid[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0695_MaxAreaOfIsland_Approach1.java`](./Solution0695_MaxAreaOfIsland_Approach1.java)

```java
import java.util.*;

public class Solution0695_MaxAreaOfIsland_Approach1 {
    int[][] grid;
    boolean[][] seen;

    public int area(int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length ||
                seen[r][c] || grid[r][c] == 0)
            return 0;
        seen[r][c] = true;
        return (1 + area(r+1, c) + area(r-1, c)
                  + area(r, c-1) + area(r, c+1));
    }

    public int maxAreaOfIsland(int[][] grid) {
        this.grid = grid;
        seen = new boolean[grid.length][grid[0].length];
        int ans = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                ans = Math.max(ans, area(r, c));
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0695_MaxAreaOfIsland_Approach2.java`](./Solution0695_MaxAreaOfIsland_Approach2.java)

```java
import java.util.*;

public class Solution0695_MaxAreaOfIsland_Approach2 {
    public int maxAreaOfIsland(int[][] grid) {
        boolean[][] seen = new boolean[grid.length][grid[0].length];
        int[] dr = new int[]{1, -1, 0, 0};
        int[] dc = new int[]{0, 0, 1, -1};

        int ans = 0;
        for (int r0 = 0; r0 < grid.length; r0++) {
            for (int c0 = 0; c0 < grid[0].length; c0++) {
                if (grid[r0][c0] == 1 && !seen[r0][c0]) {
                    int shape = 0;
                    Stack<int[]> stack = new Stack();
                    stack.push(new int[]{r0, c0});
                    seen[r0][c0] = true;
                    while (!stack.empty()) {
                        int[] node = stack.pop();
                        int r = node[0], c = node[1];
                        shape++;
                        for (int k = 0; k < 4; k++) {
                            int nr = r + dr[k];
                            int nc = c + dc[k];
                            if (0 <= nr && nr < grid.length &&
                                    0 <= nc && nc < grid[0].length &&
                                    grid[nr][nc] == 1 && !seen[nr][nc]) {
                                stack.push(new int[]{nr, nc});
                                seen[nr][nc] = true;
                            }
                        }
                    }
                    ans = Math.max(ans, shape);
                }
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: 【Video】Check 4 directions with DFS — [`Solution0695_MaxAreaOfIsland_Approach3.java`](./Solution0695_MaxAreaOfIsland_Approach3.java)

#### 📝 Explanation

**Intuition**

Check 4 directions

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

There isn't much to explain, actually. There are two important points:

1. **Check all four directions at every position**
   The four directions are up, down, left, and right. If you find a `1`, check all four directions again from that position.

2. **Keep track of visited positions**
   When checking in four directions, you may revisit a previously visited position. However, that would be a waste of time, so use a data structure like a set to store the row and column of already visited positions.

**Complexity**

- Time complexity: $$O(row * col)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(row * col)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

⭐️ related video

_Explanation source: [original post](https://leetcode.com/problems/max-area-of-island/solutions/6756624/)_

```java
import java.util.*;

public class Solution0695_MaxAreaOfIsland_Approach3 {
    public int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int maxIsland = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1 && !visited[r][c]) {
                    maxIsland = Math.max(maxIsland, dfs(grid, visited, r, c));
                }
            }
        }

        return maxIsland;        
    }

    private int dfs(int[][] grid, boolean[][] visited, int r, int c) {
        int rows = grid.length, cols = grid[0].length;
        if (r < 0 || r >= rows || c < 0 || c >= cols || visited[r][c] || grid[r][c] == 0) {
            return 0;
        }

        visited[r][c] = true;
        return 1 + dfs(grid, visited, r + 1, c) + dfs(grid, visited, r - 1, c)
                 + dfs(grid, visited, r, c + 1) + dfs(grid, visited, r, c - 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0695_MaxAreaOfIsland_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0695_max_area_of_island/java/Solution0695_MaxAreaOfIsland_Approach1Test.java)
- [`Solution0695_MaxAreaOfIsland_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0695_max_area_of_island/java/Solution0695_MaxAreaOfIsland_Approach2Test.java)
- [`Solution0695_MaxAreaOfIsland_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0695_max_area_of_island/java/Solution0695_MaxAreaOfIsland_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
