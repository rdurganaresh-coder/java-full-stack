<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #3286 — Find a Safe Walk Through a Grid

### *Graphs & Shortest Path · Array, Breadth-First Search, Graph Theory, Heap (Priority Queue), Matrix, Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3286** | 🟡 Medium | Array, Breadth-First Search, Graph Theory, Heap (Priority Queue), Matrix, Shortest Path | [`Solution3286_FindASafeWalkThroughAGrid_Approach1.java`](./Solution3286_FindASafeWalkThroughAGrid_Approach1.java) · [`Solution3286_FindASafeWalkThroughAGrid_Approach2.java`](./Solution3286_FindASafeWalkThroughAGrid_Approach2.java) · [`Solution3286_FindASafeWalkThroughAGrid_Approach3.java`](./Solution3286_FindASafeWalkThroughAGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-a-safe-walk-through-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` binary matrix `grid` and an integer `health`.

You start on the upper-left corner `(0, 0)` and would like to get to the lower-right corner `(m - 1, n - 1)`.

You can move up, down, left, or right from one cell to another adjacent cell as long as your health _remains_ **positive**.

Cells `(i, j)` with `grid[i][j] = 1` are considered **unsafe** and reduce your health by 1.

Return `true` if you can reach the final cell with a health value of 1 or more, and `false` otherwise.

**Example 1:**

**Input:** grid = [[0,1,0,0,0],[0,1,0,1,0],[0,0,0,1,0]], health = 1

**Output:** true

**Explanation:**

The final cell can be reached safely by walking along the gray cells below.

![](./images/lc_3286_find_a_safe_walk_through_a_grid_img1.png)

**Example 2:**

**Input:** grid = [[0,1,1,0,0,0],[1,0,1,0,0,0],[0,1,1,1,0,1],[0,0,1,0,1,0]], health = 3

**Output:** false

**Explanation:**

A minimum of 4 health points is needed to reach the final cell safely.

![](./images/lc_3286_find_a_safe_walk_through_a_grid_img2.png)

**Example 3:**

**Input:** grid = [[1,1,1],[1,0,1],[1,1,1]], health = 5

**Output:** true

**Explanation:**

The final cell can be reached safely by walking along the gray cells below.

![](./images/lc_3286_find_a_safe_walk_through_a_grid_img3.png)

Any path that does not go through the cell `(1, 1)` is unsafe since your health will drop to 0 when reaching the final cell.

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 50`
  * `2 <= m * n`
  * `1 <= health <= m + n`
  * `grid[i][j]` is either 0 or 1.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3286_FindASafeWalkThroughAGrid_Approach1.java`](./Solution3286_FindASafeWalkThroughAGrid_Approach1.java)

```java
import java.util.*;

public class Solution3286_FindASafeWalkThroughAGrid_Approach1 {

    public boolean findSafeWalk(List<List<Integer>> grid, int health) {
        int m = grid.size();
        int n = grid.get(0).size();
        int[][] dis = new int[m][n];
        for (int i = 0; i < m; i++) {
            Arrays.fill(dis[i], -1);
        }
        int[][] dirs = { { 0, 1 }, { 1, 0 }, { -1, 0 }, { 0, -1 } };

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            Comparator.comparingInt(a -> a[0])
        );
        pq.offer(new int[] { grid.get(0).get(0), 0, 0 });

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int val = cur[0];
            int cx = cur[1];
            int cy = cur[2];
            if (dis[cx][cy] >= 0) {
                continue;
            }
            dis[cx][cy] = val;
            for (int[] d : dirs) {
                int nx = cx + d[0];
                int ny = cy + d[1];
                if (nx < 0 || ny < 0 || nx >= m || ny >= n) {
                    continue;
                }
                if (dis[nx][ny] >= 0) {
                    continue;
                }
                pq.offer(new int[] { val + grid.get(nx).get(ny), nx, ny });
            }
        }

        return dis[m - 1][n - 1] < health;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3286_FindASafeWalkThroughAGrid_Approach2.java`](./Solution3286_FindASafeWalkThroughAGrid_Approach2.java)

```java
import java.util.*;

public class Solution3286_FindASafeWalkThroughAGrid_Approach2 {

    private static final int[][] DIRS = {
        { 0, 1 },
        { 0, -1 },
        { 1, 0 },
        { -1, 0 },
    };

    public boolean findSafeWalk(List<List<Integer>> grid, int health) {
        int m = grid.size();
        int n = grid.get(0).size();
        int[][] dis = new int[m][n];
        for (int[] row : dis) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        Deque<int[]> q = new ArrayDeque<>();
        q.offerFirst(new int[] { 0, 0 });
        dis[0][0] = grid.get(0).get(0);

        while (!q.isEmpty()) {
            int[] cur = q.pollFirst();
            int cx = cur[0];
            int cy = cur[1];
            // the first time it leaves the queue, the shortest distance is guaranteed
            if (cx == m - 1 && cy == n - 1) {
                return true;
            }

            for (int[] dir : DIRS) {
                int nx = cx + dir[0];
                int ny = cy + dir[1];
                if (nx < 0 || ny < 0 || nx >= m || ny >= n) {
                    continue;
                }
                int cost = dis[cx][cy] + grid.get(nx).get(ny);
                // pruning: the new distance does not meet health requirements
                if (cost >= health) {
                    continue;
                }
                if (cost < dis[nx][ny]) {
                    dis[nx][ny] = cost;
                    if (grid.get(nx).get(ny) == 0) {
                        q.offerFirst(new int[] { nx, ny });
                    } else {
                        q.offerLast(new int[] { nx, ny });
                    }
                }
            }
        }
        return false;
    }
}
```

### 💡 Approach 3: 0-1 BFS | Video solution available — [`Solution3286_FindASafeWalkThroughAGrid_Approach3.java`](./Solution3286_FindASafeWalkThroughAGrid_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1. Treat every cell as a graph node
2. Assign edge weight equal to the value of the destination cell:
- Safe cell (0) => weight 0
- Unsafe cell (1) => weight 1
-

3. when we move to safe cell the health will be same, but when we move to an unsafe cell health will be reduced by 1.
4. so instead of thinking in terms of health, we can think in terms of damage taken.
- Entering a safe cell => damage = 0
- Entering an unsafe cell => damage = 1
5. Run 0-1 BFS from (0,0) to compute the minimum damage required to reach every cell
6. how 0-1 BFS works ??
- Initialize a dist matrix with ∞ and set dist[0][0] = grid[0][0] (damage at the starting cell). Push (0,0) into the front of the deque.
- While the deque is not empty, remove the cell from the front.
- If the current cell is the destination (m-1,n-1), return whether dist[m-1][n-1] < health.
- Otherwise, process all four neighbours of the current cell.
- For every valid neighbour, compute the new damage:
newDamage = dist[current] + grid[neighbour]
- If this path gives a smaller damage than the previously recorded value, update the neighbour's damage.
- Now decide where to insert the neighbour:
-- If grid[neighbour] == 0 (edge weight = 0), push it to the front of the deque since its damage remains the same and it should be processed immediately.
-- If grid[neighbour] == 1 (edge weight = 1), push it to the back of the deque since its damage increases by one and should be processed later.
- Continue this process until the destination is reached or the deque becomes empty.

_Explanation source: [original post](https://leetcode.com/problems/find-a-safe-walk-through-a-grid/solutions/8370660/)_

```java
import java.util.*;

public class Solution3286_FindASafeWalkThroughAGrid_Approach3 {
    public boolean findSafeWalk(List<List<Integer>> grid, int health) {
        int m = grid.size();
        int n = grid.get(0).size();

        int[][] dist = new int[m][n];
        for (int[] row : dist)
            Arrays.fill(row, Integer.MAX_VALUE);

        Deque<int[]> dq = new ArrayDeque<>();

        dist[0][0] = grid.get(0).get(0);
        dq.offerFirst(new int[]{0, 0});

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!dq.isEmpty()) {
            int[] curr = dq.pollFirst();
            int x = curr[0];
            int y = curr[1];

            if (x == m - 1 && y == n - 1)
                return dist[x][y] < health;

            for (int k = 0; k < 4; k++) {
                int nx = x + dx[k];
                int ny = y + dy[k];

                if (nx < 0 || nx >= m || ny < 0 || ny >= n)
                    continue;

                int w = grid.get(nx).get(ny);

                if (dist[x][y] + w < dist[nx][ny]) {
                    dist[nx][ny] = dist[x][y] + w;

                    if (w == 0)
                        dq.offerFirst(new int[]{nx, ny});
                    else
                        dq.offerLast(new int[]{nx, ny});
                }
            }
        }

        return dist[m - 1][n - 1] < health;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3286_FindASafeWalkThroughAGrid_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_3286_find_a_safe_walk_through_a_grid/java/Solution3286_FindASafeWalkThroughAGrid_Approach1Test.java)
- [`Solution3286_FindASafeWalkThroughAGrid_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_3286_find_a_safe_walk_through_a_grid/java/Solution3286_FindASafeWalkThroughAGrid_Approach2Test.java)
- [`Solution3286_FindASafeWalkThroughAGrid_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_3286_find_a_safe_walk_through_a_grid/java/Solution3286_FindASafeWalkThroughAGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
