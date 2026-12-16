<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1559 — Detect Cycles in 2D Grid

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1559** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix | [`Solution1559_DetectCyclesIn2dGrid_Approach1.java`](./Solution1559_DetectCyclesIn2dGrid_Approach1.java) · [`Solution1559_DetectCyclesIn2dGrid_Approach2.java`](./Solution1559_DetectCyclesIn2dGrid_Approach2.java) | [Open Problem](https://leetcode.com/problems/detect-cycles-in-2d-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a 2D array of characters `grid` of size `m x n`, you need to find if there exists any cycle consisting of the **same value** in `grid`.

A cycle is a path of **length 4 or more** in the grid that starts and ends at the same cell. From a given cell, you can move to one of the cells adjacent to it - in one of the four directions (up, down, left, or right), if it has the **same value** of the current cell.

Also, you cannot move to the cell that you visited in your last move. For example, the cycle `(1, 1) -> (1, 2) -> (1, 1)` is invalid because from `(1, 2)` we visited `(1, 1)` which was the last visited cell.

Return `true` if any cycle of the same value exists in `grid`, otherwise, return `false`.

**Example 1:**

**![](./images/lc_1559_detect_cycles_in_2d_grid_img1.png)**
    
    
    **Input:** grid = [["a","a","a","a"],["a","b","b","a"],["a","b","b","a"],["a","a","a","a"]]
    **Output:** true
    **Explanation:** There are two valid cycles shown in different colors in the image below:
    ![](./images/lc_1559_detect_cycles_in_2d_grid_img2.png)
    

**Example 2:**

**![](./images/lc_1559_detect_cycles_in_2d_grid_img3.png)**
    
    
    **Input:** grid = [["c","c","c","a"],["c","d","c","c"],["c","c","e","c"],["f","c","c","c"]]
    **Output:** true
    **Explanation:** There is only one valid cycle highlighted in the image below:
    ![](./images/lc_1559_detect_cycles_in_2d_grid_img4.png)
    

**Example 3:**

**![](./images/lc_1559_detect_cycles_in_2d_grid_img5.png)**
    
    
    **Input:** grid = [["a","b","b"],["b","z","b"],["b","b","a"]]
    **Output:** false
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 500`
  * `grid` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1559_DetectCyclesIn2dGrid_Approach1.java`](./Solution1559_DetectCyclesIn2dGrid_Approach1.java)

```java
import java.util.*;

public class Solution1559_DetectCyclesIn2dGrid_Approach1 {

    public boolean containsCycle(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        UnionFind uf = new UnionFind(m * n);
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (i > 0 && grid[i][j] == grid[i - 1][j]) {
                    if (!uf.findAndUnite(i * n + j, (i - 1) * n + j)) {
                        return true;
                    }
                }
                if (j > 0 && grid[i][j] == grid[i][j - 1]) {
                    if (!uf.findAndUnite(i * n + j, i * n + j - 1)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}

class UnionFind {

    int[] parent;
    int[] size;
    int n;
    int setCount;

    public UnionFind(int n) {
        parent = new int[n];
        for (int i = 0; i < n; ++i) {
            parent[i] = i;
        }
        size = new int[n];
        Arrays.fill(size, 1);
        this.n = n;
        setCount = n;
    }

    public int findset(int x) {
        return parent[x] == x ? x : (parent[x] = findset(parent[x]));
    }

    public void unite(int x, int y) {
        if (size[x] < size[y]) {
            int temp = x;
            x = y;
            y = temp;
        }
        parent[y] = x;
        size[x] += size[y];
        --setCount;
    }

    public boolean findAndUnite(int x, int y) {
        int parentX = findset(x);
        int parentY = findset(y);
        if (parentX != parentY) {
            unite(parentX, parentY);
            return true;
        }
        return false;
    }
}
```

### 💡 Approach 2: 52ms | Beats 40.38% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1559_DetectCyclesIn2dGrid_Approach2.java`](./Solution1559_DetectCyclesIn2dGrid_Approach2.java)

#### 📝 Explanation

---

**Approach**

I solve the problem like this:

1. I create a `visited` array of the same size as the grid.
2. I go through every cell.
3. If a cell is not visited, I start a DFS from it.
4. During DFS, I only move to neighbors with the **same character**.
5. For each neighbor:

   * if it is the parent, I ignore it,
   * if it is already visited and not the parent, I return `true`,
   * otherwise, I mark it visited and continue.
6. If I finish checking all cells and never find such a case, I return `false`.

Why this works:

* The grid moves are undirected.
* The parent check stops me from treating the immediate back-edge as a cycle.
* Any other visited same-character cell means I have reached an already explored path, so a cycle exists.

I use an **iterative DFS** so the solution is safe even for a large grid.

---

_Explanation source: [original post](https://leetcode.com/problems/detect-cycles-in-2d-grid/solutions/8098274/)_

```java
import java.util.*;

public class Solution1559_DetectCyclesIn2dGrid_Approach2 {
    public boolean containsCycle(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];

        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (visited[r][c]) continue;

                ArrayDeque<int[]> stack = new ArrayDeque<>();
                stack.addLast(new int[]{r, c, -1, -1});
                visited[r][c] = true;

                while (!stack.isEmpty()) {
                    int[] cur = stack.removeLast();
                    int cr = cur[0], cc = cur[1], pr = cur[2], pc = cur[3];

                    for (int k = 0; k < 4; k++) {
                        int nr = cr + dr[k];
                        int nc = cc + dc[k];

                        if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;
                        if (grid[nr][nc] != grid[cr][cc]) continue;
                        if (nr == pr && nc == pc) continue;

                        if (visited[nr][nc]) return true;

                        visited[nr][nc] = true;
                        stack.addLast(new int[]{nr, nc, cr, cc});
                    }
                }
            }
        }

        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1559_DetectCyclesIn2dGrid_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1559_detect_cycles_in_2d_grid/java/Solution1559_DetectCyclesIn2dGrid_Approach1Test.java)
- [`Solution1559_DetectCyclesIn2dGrid_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1559_detect_cycles_in_2d_grid/java/Solution1559_DetectCyclesIn2dGrid_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
