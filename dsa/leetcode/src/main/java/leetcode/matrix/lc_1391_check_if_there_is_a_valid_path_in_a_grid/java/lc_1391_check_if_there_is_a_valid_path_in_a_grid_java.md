<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1391 — Check if There is a Valid Path in a Grid

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1391** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix | [`Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1.java`](./Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1.java) · [`Solution1391_CheckIfThereIsAValidPathInAGrid_Approach2.java`](./Solution1391_CheckIfThereIsAValidPathInAGrid_Approach2.java) · [`Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3.java`](./Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-there-is-a-valid-path-in-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` `grid`. Each cell of `grid` represents a street. The street of `grid[i][j]` can be:

  * `1` which means a street connecting the left cell and the right cell.
  * `2` which means a street connecting the upper cell and the lower cell.
  * `3` which means a street connecting the left cell and the lower cell.
  * `4` which means a street connecting the right cell and the lower cell.
  * `5` which means a street connecting the left cell and the upper cell.
  * `6` which means a street connecting the right cell and the upper cell.

![](./images/lc_1391_check_if_there_is_a_valid_path_in_a_grid_img1.png)

You will initially start at the street of the upper-left cell `(0, 0)`. A valid path in the grid is a path that starts from the upper left cell `(0, 0)` and ends at the bottom-right cell `(m - 1, n - 1)`. **The path should only follow the streets**.

**Notice** that you are **not allowed** to change any street.

Return `true` _if there is a valid path in the grid or_`false` _otherwise_.

**Example 1:**

![](./images/lc_1391_check_if_there_is_a_valid_path_in_a_grid_img2.png)
    
    
    **Input:** grid = [[2,4,3],[6,5,2]]
    **Output:** true
    **Explanation:** As shown you can start at cell (0, 0) and visit all the cells of the grid to reach (m - 1, n - 1).
    

**Example 2:**

![](./images/lc_1391_check_if_there_is_a_valid_path_in_a_grid_img3.png)
    
    
    **Input:** grid = [[1,2,1],[1,2,1]]
    **Output:** false
    **Explanation:** As shown you the street at cell (0, 0) is not connected with any street of any other cell and you will get stuck at cell (0, 0)
    

**Example 3:**
    
    
    **Input:** grid = [[1,1,2]]
    **Output:** false
    **Explanation:** You will get stuck at cell (0, 1) and you cannot reach cell (0, 2).
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 300`
  * `1 <= grid[i][j] <= 6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1.java`](./Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1.java)

```java
import java.util.*;

public class Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1 {

    class DisjointSet {

        int[] f;

        public DisjointSet(int m, int n) {
            f = new int[m * n];
            for (int i = 0; i < m * n; ++i) {
                f[i] = i;
            }
        }

        public int find(int x) {
            return x == f[x] ? x : (f[x] = find(f[x]));
        }

        public void merge(int x, int y) {
            f[find(x)] = find(y);
        }
    }

    int[][] grid;
    int m;
    int n;
    DisjointSet ds;

    public boolean hasValidPath(int[][] grid) {
        this.grid = grid;
        m = grid.length;
        n = grid[0].length;
        ds = new DisjointSet(m, n);
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                handler(i, j);
            }
        }
        return ds.find(getId(0, 0)) == ds.find(getId(m - 1, n - 1));
    }

    public int getId(int x, int y) {
        return x * n + y;
    }

    public void detectL(int x, int y) {
        if (
            y - 1 >= 0 &&
            (grid[x][y - 1] == 4 || grid[x][y - 1] == 6 || grid[x][y - 1] == 1)
        ) {
            ds.merge(getId(x, y), getId(x, y - 1));
        }
    }

    public void detectR(int x, int y) {
        if (
            y + 1 < n &&
            (grid[x][y + 1] == 3 || grid[x][y + 1] == 5 || grid[x][y + 1] == 1)
        ) {
            ds.merge(getId(x, y), getId(x, y + 1));
        }
    }

    public void detectU(int x, int y) {
        if (
            x - 1 >= 0 &&
            (grid[x - 1][y] == 3 || grid[x - 1][y] == 4 || grid[x - 1][y] == 2)
        ) {
            ds.merge(getId(x, y), getId(x - 1, y));
        }
    }

    public void detectD(int x, int y) {
        if (
            x + 1 < m &&
            (grid[x + 1][y] == 5 || grid[x + 1][y] == 6 || grid[x + 1][y] == 2)
        ) {
            ds.merge(getId(x, y), getId(x + 1, y));
        }
    }

    public void handler(int x, int y) {
        switch (grid[x][y]) {
            case 1:
                detectL(x, y);
                detectR(x, y);
                break;
            case 2:
                detectU(x, y);
                detectD(x, y);
                break;
            case 3:
                detectL(x, y);
                detectD(x, y);
                break;
            case 4:
                detectR(x, y);
                detectD(x, y);
                break;
            case 5:
                detectL(x, y);
                detectU(x, y);
                break;
            case 6:
                detectR(x, y);
                detectU(x, y);
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1391_CheckIfThereIsAValidPathInAGrid_Approach2.java`](./Solution1391_CheckIfThereIsAValidPathInAGrid_Approach2.java)

```java
import java.util.*;

public class Solution1391_CheckIfThereIsAValidPathInAGrid_Approach2 {

    class DisjointSet {

        int[] f;

        public DisjointSet(int m, int n) {
            f = new int[m * n];
            for (int i = 0; i < m * n; ++i) {
                f[i] = i;
            }
        }

        public int find(int x) {
            return x == f[x] ? x : (f[x] = find(f[x]));
        }

        public void merge(int x, int y) {
            f[find(x)] = find(y);
        }
    }

    int[] patterns = { 0, 0b1010, 0b0101, 0b1100, 0b0110, 0b1001, 0b0011 };
    int[][] dirs = { { -1, 0 }, { 0, 1 }, { 1, 0 }, { 0, -1 } };
    int[][] grid;
    int m;
    int n;
    DisjointSet ds;

    public boolean hasValidPath(int[][] grid) {
        this.grid = grid;
        m = grid.length;
        n = grid[0].length;
        ds = new DisjointSet(m, n);
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                handler(i, j);
            }
        }
        return ds.find(getId(0, 0)) == ds.find(getId(m - 1, n - 1));
    }

    public int getId(int x, int y) {
        return x * n + y;
    }

    public void handler(int x, int y) {
        int pattern = patterns[grid[x][y]];
        for (int i = 0; i < 4; ++i) {
            if ((pattern & (1 << i)) != 0) {
                int sx = x + dirs[i][0];
                int sy = y + dirs[i][1];
                if (
                    sx >= 0 &&
                    sx < m &&
                    sy >= 0 &&
                    sy < n &&
                    (patterns[grid[sx][sy]] & (1 << ((i + 2) % 4))) != 0
                ) {
                    ds.merge(getId(x, y), getId(sx, sy));
                }
            }
        }
    }
}
```

### 💡 Approach 3: BFS | video solution available — [`Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3.java`](./Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1. start with (0,0) and push it in the queue and mark it visited
2. apply BFS, take out the front co-ordinates from the queue and check if it is (m-1,n-1), if yes return true
3. take the direction and find the new allowed cells
4. check if the new allowed cell is present in the grid, also they are not already visited
5. check reverse connection between the new cell and current cell
6. if the new cell in grid, not visited and reverse connected then put that cell in the queue and mark visited
7. keep doing until the queue do not become empty

_Explanation source: [original post](https://leetcode.com/problems/check-if-there-is-a-valid-path-in-a-grid/solutions/8100772/)_

```java
import java.util.*;

public class Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3 {
    public boolean hasValidPath(int[][] grid) {
        int m = grid.length, n = grid[0].length;

        int[][][] dir = new int[7][][];

        dir[1] = new int[][]{{0,-1},{0,1}};
        dir[2] = new int[][]{{-1,0},{1,0}};
        dir[3] = new int[][]{{0,-1},{1,0}};
        dir[4] = new int[][]{{0,1},{1,0}};
        dir[5] = new int[][]{{0,-1},{-1,0}};
        dir[6] = new int[][]{{0,1},{-1,0}};

        boolean[][] vis = new boolean[m][n];
        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{0,0});
        vis[0][0] = true;

        while(!q.isEmpty()){
            int[] cur = q.poll();
            int r = cur[0], c = cur[1];

            if(r == m-1 && c == n-1)
                return true;

            for(int[] move : dir[grid[r][c]]){
                int nr = r + move[0];
                int nc = c + move[1];

                if(nr<0 || nc<0 || nr>=m || nc>=n || vis[nr][nc])
                    continue;

                for(int[] back : dir[grid[nr][nc]]){
                    if(nr + back[0] == r && nc + back[1] == c){
                        vis[nr][nc] = true;
                        q.offer(new int[]{nr,nc});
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

- [`Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1391_check_if_there_is_a_valid_path_in_a_grid/java/Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1Test.java)
- [`Solution1391_CheckIfThereIsAValidPathInAGrid_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1391_check_if_there_is_a_valid_path_in_a_grid/java/Solution1391_CheckIfThereIsAValidPathInAGrid_Approach2Test.java)
- [`Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_1391_check_if_there_is_a_valid_path_in_a_grid/java/Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
