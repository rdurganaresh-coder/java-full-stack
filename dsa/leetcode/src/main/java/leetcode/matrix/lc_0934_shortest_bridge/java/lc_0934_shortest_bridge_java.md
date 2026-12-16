<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #934 — Shortest Bridge

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#934** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search, Matrix | [`Solution0934_ShortestBridge_Approach1.java`](./Solution0934_ShortestBridge_Approach1.java) · [`Solution0934_ShortestBridge_Approach2.java`](./Solution0934_ShortestBridge_Approach2.java) · [`Solution0934_ShortestBridge_Approach3.java`](./Solution0934_ShortestBridge_Approach3.java) | [Open Problem](https://leetcode.com/problems/shortest-bridge/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `n x n` binary matrix `grid` where `1` represents land and `0` represents water.

An **island** is a 4-directionally connected group of `1`'s not connected to any other `1`'s. There are **exactly two islands** in `grid`.

You may change `0`'s to `1`'s to connect the two islands to form **one island**.

Return _the smallest number of_`0` _'s you must flip to connect the two islands_.

**Example 1:**
    
    
    **Input:** grid = [[0,1],[1,0]]
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** grid = [[0,1,0],[0,0,0],[0,0,1]]
    **Output:** 2
    

**Example 3:**
    
    
    **Input:** grid = [[1,1,1,1,1],[1,0,0,0,1],[1,0,1,0,1],[1,0,0,0,1],[1,1,1,1,1]]
    **Output:** 1
    

**Constraints:**

  * `n == grid.length == grid[i].length`
  * `2 <= n <= 100`
  * `grid[i][j]` is either `0` or `1`.
  * There are exactly two islands in `grid`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0934_ShortestBridge_Approach1.java`](./Solution0934_ShortestBridge_Approach1.java)

```java
import java.util.*;

public class Solution0934_ShortestBridge_Approach1 {

    private List<int[]> bfsQueue;

    // Recursively check the neighboring land cell of current cell grid[x][y] and add all
    // land cells of island A to bfsQueue.
    private void dfs(int[][] grid, int x, int y, int n) {
        grid[x][y] = 2;
        bfsQueue.add(new int[] { x, y });
        for (int[] pair : new int[][] {
            { x + 1, y },
            { x - 1, y },
            { x, y + 1 },
            { x, y - 1 },
        }) {
            int curX = pair[0], curY = pair[1];
            if (
                0 <= curX &&
                curX < n &&
                0 <= curY &&
                curY < n &&
                grid[curX][curY] == 1
            ) {
                dfs(grid, curX, curY, n);
            }
        }
    }

    // Find any land cell, and we treat it as a cell of island A.
    public int shortestBridge(int[][] grid) {
        int n = grid.length;
        int firstX = -1, firstY = -1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    firstX = i;
                    firstY = j;
                    break;
                }
            }
        }

        // Add all land cells of island A to bfsQueue.
        bfsQueue = new ArrayList<>();
        dfs(grid, firstX, firstY, n);

        int distance = 0;
        while (!bfsQueue.isEmpty()) {
            List<int[]> newBfs = new ArrayList<>();
            for (int[] pair : bfsQueue) {
                int x = pair[0], y = pair[1];
                for (int[] nextPair : new int[][] {
                    { x + 1, y },
                    { x - 1, y },
                    { x, y + 1 },
                    { x, y - 1 },
                }) {
                    int curX = nextPair[0], curY = nextPair[1];
                    if (0 <= curX && curX < n && 0 <= curY && curY < n) {
                        if (grid[curX][curY] == 1) {
                            return distance;
                        } else if (grid[curX][curY] == 0) {
                            newBfs.add(nextPair);
                            grid[curX][curY] = -1;
                        }
                    }
                }
            }

            // Once we finish one round without finding land cells of island B, we will
            // start the next round on all water cells that are 1 cell further away from
            // island A and increment the distance by 1.
            bfsQueue = newBfs;
            distance++;
        }

        return distance;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0934_ShortestBridge_Approach2.java`](./Solution0934_ShortestBridge_Approach2.java)

```java
import java.util.*;

public class Solution0934_ShortestBridge_Approach2 {

    public int shortestBridge(int[][] grid) {
        int n = grid.length;
        int firstX = -1, firstY = -1;

        // Find any land cell, and we treat it as a cell of island A.
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    firstX = i;
                    firstY = j;
                    break;
                }
            }
        }

        // bfsQueue for BFS on land cells of island A; secondBfsQueue for BFS on water cells.
        List<int[]> bfsQueue = new ArrayList<>();
        List<int[]> secondBfsQueue = new ArrayList<>();
        bfsQueue.add(new int[] { firstX, firstY });
        secondBfsQueue.add(new int[] { firstX, firstY });
        grid[firstX][firstY] = 2;

        // BFS for all land cells of island A and add them to secondBfsQueue.
        while (!bfsQueue.isEmpty()) {
            List<int[]> newBfs = new ArrayList<>();
            for (int[] cell : bfsQueue) {
                int x = cell[0];
                int y = cell[1];
                for (int[] next : new int[][] {
                    { x + 1, y },
                    { x - 1, y },
                    { x, y + 1 },
                    { x, y - 1 },
                }) {
                    int curX = next[0];
                    int curY = next[1];
                    if (
                        curX >= 0 &&
                        curX < n &&
                        curY >= 0 &&
                        curY < n &&
                        grid[curX][curY] == 1
                    ) {
                        newBfs.add(new int[] { curX, curY });
                        secondBfsQueue.add(new int[] { curX, curY });
                        grid[curX][curY] = 2;
                    }
                }
            }
            bfsQueue = newBfs;
        }

        int distance = 0;
        while (!secondBfsQueue.isEmpty()) {
            List<int[]> newBfs = new ArrayList<>();
            for (int[] cell : secondBfsQueue) {
                int x = cell[0];
                int y = cell[1];
                for (int[] next : new int[][] {
                    { x + 1, y },
                    { x - 1, y },
                    { x, y + 1 },
                    { x, y - 1 },
                }) {
                    int curX = next[0];
                    int curY = next[1];
                    if (curX >= 0 && curX < n && curY >= 0 && curY < n) {
                        if (grid[curX][curY] == 1) {
                            return distance;
                        } else if (grid[curX][curY] == 0) {
                            newBfs.add(new int[] { curX, curY });
                            grid[curX][curY] = -1;
                        }
                    }
                }
            }

            // Once we finish one round without finding land cells of island B, we will
            // start the next round on all water cells that are 1 cell further away from
            // island A and increment the distance by 1.
            secondBfsQueue = newBfs;
            distance++;
        }
        return distance;
    }
}
```

### 💡 Approach 3: [Beats 100%🔥] | DFS + Multi-Source BFS , Easy Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0934_ShortestBridge_Approach3.java`](./Solution0934_ShortestBridge_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

The problem asks for the minimum number of 0s we need to flip to connect two separate islands. This is essentially finding the **shortest distance** between two components in a grid. Since there are only two islands, we can:

1. **Isolate** the first island entirely.
2. **Expand** from that island layer by layer (BFS) until we hit the second island.
The first time our BFS "touches" the second island, the distance traveled represents the minimum bridge length.

---

**🚀 Approach**

1. **Find and Label the First Island (DFS):**
* Traverse the grid to find the first cell containing a `1`.
* Use **DFS** to explore the entire island. Mark these cells as visited.
* While performing DFS, identify the "boundary" cells (or simply all island cells) and add them to a **Queue** for the next step.

2. **Multi-Source BFS to Find the Second Island:**
* The queue now contains all starting points for our bridge expansion.
* Perform a **BFS**. In each step, explore the four neighbors.
* If a neighbor is `0` and unvisited:
* Mark it visited and add it to the queue with an incremented distance.

* If a neighbor is `1` and unvisited:
* We have reached the second island! The current distance is our answer.

3. **Refined logic:** Your specific code increments `grid[i][j]` and uses a `val` starting at 3. The logic `return val - 2` effectively calculates the number of steps (0s flipped) between the two islands.

---

**📈 Complexity**

* **Time complexity:** *`O(n * n)`* — We visit each cell at most a constant number of times (once for DFS, once for BFS).
* **Space complexity:** *`O(n * n)`* — In the worst case, the `visited` array and the queue store all cells in the grid.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/shortest-bridge/solutions/7496104/)_

```java
import java.util.*;

public class Solution0934_ShortestBridge_Approach3 {
    int n;
    boolean[][] visited;
    Queue<int[]> que = new LinkedList<>();
    int[][] directions = {{-1,0},{1,0},{0,1},{0,-1}};

    public int shortestBridge(int[][] grid) {
        n = grid.length;
        visited = new boolean[n][n];
        boolean found = false;

        // Step 1: Find the first island and push its border/cells into the queue via DFS
        for (int i = 0; i < n && !found; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    dfs(grid, i, j);
                    found = true;
                    break;
                }
            }
        }   

        // Step 2: BFS to expand outward until hitting the second island
        while(!que.isEmpty()){
            int[] node = que.poll();
            int r = node[0], c = node[1], val = node[2];
            
            for(int[] dir : directions){
                int newR = r + dir[0], newC = c + dir[1];
                if(newR >= 0 && newR < n && newC >= 0 && newC < n && !visited[newR][newC]){
                    if(grid[newR][newC] == 0){
                        visited[newR][newC] = true;
                        que.offer(new int[]{newR, newC, val + 1});
                    }
                    else if(grid[newR][newC] == 1){
                        // Found the second island
                        return val - 2; 
                    }
                }
            }
        }
        return 0;
    }
    
    void dfs(int[][] grid, int i, int j){
        visited[i][j] = true;
        for(int[] dir : directions){
            int newR = i + dir[0], newC = j + dir[1];
            if(newR >= 0 && newR < n && newC >= 0 && newC < n && !visited[newR][newC]){
                if(grid[newR][newC] == 0) {
                    visited[newR][newC] = true;
                    que.offer(new int[]{newR, newC, 2}); // Start bridge count at 2
                }
                else if(grid[newR][newC] == 1) dfs(grid, newR, newC);
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0934_ShortestBridge_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0934_shortest_bridge/java/Solution0934_ShortestBridge_Approach1Test.java)
- [`Solution0934_ShortestBridge_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0934_shortest_bridge/java/Solution0934_ShortestBridge_Approach2Test.java)
- [`Solution0934_ShortestBridge_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0934_shortest_bridge/java/Solution0934_ShortestBridge_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
