<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #3341 — Find Minimum Time to Reach Last Room I

### *Graphs & Shortest Path · Array, Graph Theory, Heap (Priority Queue), Matrix, Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3341** | 🟡 Medium | Array, Graph Theory, Heap (Priority Queue), Matrix, Shortest Path | [`Solution3341_FindMinimumTimeToReachLastRoomI_Approach1.java`](./Solution3341_FindMinimumTimeToReachLastRoomI_Approach1.java) · [`Solution3341_FindMinimumTimeToReachLastRoomI_Approach2.java`](./Solution3341_FindMinimumTimeToReachLastRoomI_Approach2.java) · [`Solution3341_FindMinimumTimeToReachLastRoomI_Approach3.java`](./Solution3341_FindMinimumTimeToReachLastRoomI_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-minimum-time-to-reach-last-room-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a dungeon with `n x m` rooms arranged as a grid.

You are given a 2D array `moveTime` of size `n x m`, where `moveTime[i][j]` represents the **minimum** time in seconds **after** which the room opens and can be moved to. You start from the room `(0, 0)` at time `t = 0` and can move to an **adjacent** room. Moving between adjacent rooms takes _exactly_ one second.

Return the **minimum** time to reach the room `(n - 1, m - 1)`.

Two rooms are **adjacent** if they share a common wall, either _horizontally_ or _vertically_.

**Example 1:**

**Input:** moveTime = [[0,4],[4,4]]

**Output:** 6

**Explanation:**

The minimum time required is 6 seconds.

  * At time `t == 4`, move from room `(0, 0)` to room `(1, 0)` in one second.
  * At time `t == 5`, move from room `(1, 0)` to room `(1, 1)` in one second.



**Example 2:**

**Input:** moveTime = [[0,0,0],[0,0,0]]

**Output:** 3

**Explanation:**

The minimum time required is 3 seconds.

  * At time `t == 0`, move from room `(0, 0)` to room `(1, 0)` in one second.
  * At time `t == 1`, move from room `(1, 0)` to room `(1, 1)` in one second.
  * At time `t == 2`, move from room `(1, 1)` to room `(1, 2)` in one second.



**Example 3:**

**Input:** moveTime = [[0,1],[1,2]]

**Output:** 3

**Constraints:**

  * `2 <= n == moveTime.length <= 50`
  * `2 <= m == moveTime[i].length <= 50`
  * `0 <= moveTime[i][j] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3341_FindMinimumTimeToReachLastRoomI_Approach1.java`](./Solution3341_FindMinimumTimeToReachLastRoomI_Approach1.java)

```java
import java.util.*;

public class Solution3341_FindMinimumTimeToReachLastRoomI_Approach1 {

    private static final int INF = 0x3f3f3f3f;

    public int minTimeToReach(int[][] moveTime) {
        int n = moveTime.length, m = moveTime[0].length;
        int[][] d = new int[n][m];
        boolean[][] v = new boolean[n][m];
        for (int i = 0; i < n; i++) {
            Arrays.fill(d[i], INF);
        }

        int[][] dirs = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };
        d[0][0] = 0;
        PriorityQueue<State> q = new PriorityQueue<>();
        q.offer(new State(0, 0, 0));

        while (!q.isEmpty()) {
            State s = q.poll();
            if (v[s.x][s.y]) {
                continue;
            }
            v[s.x][s.y] = true;
            for (int[] dir : dirs) {
                int nx = s.x + dir[0];
                int ny = s.y + dir[1];
                if (nx < 0 || nx >= n || ny < 0 || ny >= m) {
                    continue;
                }
                int dist = Math.max(d[s.x][s.y], moveTime[nx][ny]) + 1;
                if (d[nx][ny] > dist) {
                    d[nx][ny] = dist;
                    q.offer(new State(nx, ny, dist));
                }
            }
        }
        return d[n - 1][m - 1];
    }

    static class State implements Comparable<State> {

        int x, y, dis;

        State(int x, int y, int dis) {
            this.x = x;
            this.y = y;
            this.dis = dis;
        }

        @Override
        public int compareTo(State other) {
            return Integer.compare(this.dis, other.dis);
        }
    }
}
```

### 💡 Approach 2: Dijkstra / Heaps | ✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java   — [`Solution3341_FindMinimumTimeToReachLastRoomI_Approach2.java`](./Solution3341_FindMinimumTimeToReachLastRoomI_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We're given an `n * m` array `moveTime` which represents the time that will be taken to move to a particular room or cell.
- We can start from room `(0, 0)` at time `t = 0` and we need to find the **minimum possible time** to reach `(n - 1, m - 1)`, that is, the **minimum possible time** to reach the **bottom right** corner of the grid from the **top left** corner of the grid.
- Also, moving from one cell to the other **costs 1 second**.
- **For example :** For `moveTime = [[0,4],[4,4]]`,
- There are basically 2 possible ways here,

- And as we can see, it takes **equal time** to reach the bottom right corner from both the ways so picking any one of the ways is optimal here.
- If we pick **Way 1** then, it takes us
    - 4 seconds to reach `(0, 1)` + 1 second to move + 1 second to move to `(n - 1, m - 1)`
    - That is, `4 + 1 + 1 = 6`
    - So the minimum time required to reach `(n - 1, m - 1)` is `6`.
---
**🚀 Using Dijkstra on Grid**

- If anyone who's unaware with the basics of heaps or wants to revise basic heaps before reading this I'd recommend you to go through this short blog [All About Heaps](https://leetcode.com/discuss/post/6533263/all-about-priority-queues-or-heaps-by-sa-3pd3/).
- Now let's get started,
**1️⃣ Step 1 → Initialization**

- For every cell `(r, c)` we track the **earliest time** at which we can reach there.
- We store this in a 2D array `dp` which is initialised by `INT_MAX` (to mark unvisited cells).
- We use a `min heap` so that we can store 3 variables which keep track that : we arrive at cell `(row, col)` at time `t`.
---
**2️⃣ Step 2 → Starting Values**

- We firstly push `(0, 0, 0)` in it , that is, cell `(0, 0)` at time `0`.
- **Unmarked Cells** → `INT_MAX`
---
**3️⃣ Step 3 → Computing Current Time**

- If we find an equal or better time to the `(currRow, currCol)` then we simply skip it otherwise we record it as our current time.
---
**3️⃣ Step 4 → Checking if we've reached the end**

- If the **bottom right corner** is reached then we terminate the check as we've reached the end point of our grid.
---
**3️⃣ Step 5 → Computing the to reach next cell**

- We check in **all 4 directions** for unvisited cells & if a cell is unvisited then we compute the time to reach it.
- This basically checks that if the time required to move to the next cell is greater than the current time then we choose that time else we choose our current time.
- We also do `+ 1` to count the time taken for moving from one cell to the other.
- **For example :** In the case of moving from `4` to `7` we just pick `7 + 1 = 8` because, it we'll have to wait till `7` seconds to reach to the next cell and 1 second to make the move.
- **🕒 Time Complexity →** $$O(n * m * log(n * m))$$
- **💾 Space Complexity →** $$O(n * m)$$
---
**🚶‍♂️Example Walkthrough**

- For `moveTime = [[0, 2], [1, 0]]`,
- Our initial setup using `dp` and `minh` looks like :

- At `i = 0` & `j = 0`,
- We start by popping the existing `(0, 0, 0)` and start looking for the times taken to reach the neighbours.

- At `i = 0` & `j = 1`,
- Simply we push the neighbours again into our min heap after popping the last neighbour / top of the min heap.

- At `i = 1`& `j = 0`,
- As `(1, 1)` is again a neighbour in this case so we push it again into our min heap but as our current time has now reached to `3`.
- So earlier `(1, 1)` had time `1` taken to reach it but now it has `4`.

- At `i = 1` & `j = 1`,
- Now as we're at the bottom right corner of the grid so we just pop the min heap and return the minimum possible time or the time on the top of the min heap which is `3` in this case.
- so **Minimum Time Required to reach `(n - 1, m - 1)` from `(0, 0)` = 3**.
---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-time-to-reach-last-room-i/solutions/6721791/)_

```java
import java.util.*;

public class Solution3341_FindMinimumTimeToReachLastRoomI_Approach2 {
    public int minTimeToReach(int[][] moveTime) {
        int n = moveTime.length, m = moveTime[0].length;
        int[][] dp = new int[n][m];
        for (int[] row : dp) Arrays.fill(row, Integer.MAX_VALUE);
        PriorityQueue<int[]> minh = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        minh.add(new int[]{0, 0, 0});
        moveTime[0][0] = 0;
        int[][] directions = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
        while (!minh.isEmpty()) {
            int[] current = minh.poll();
            int currTime = current[0];
            int currRow = current[1];
            int currCol = current[2];
            if (currTime >= dp[currRow][currCol]) continue;
            if (currRow == n - 1 && currCol == m - 1) return currTime;
            dp[currRow][currCol] = currTime;
            for (int[] dir : directions) {
                int nextRow = currRow + dir[0];
                int nextCol = currCol + dir[1];
                if (nextRow >= 0 && nextRow < n &&
                    nextCol >= 0 && nextCol < m &&
                    dp[nextRow][nextCol] == Integer.MAX_VALUE) {
                    int nextTime = Math.max(moveTime[nextRow][nextCol], currTime) + 1;
                    minh.add(new int[]{nextTime, nextRow, nextCol});
                }
            }
        }
        return -1;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution3341_FindMinimumTimeToReachLastRoomI_Approach3.java`](./Solution3341_FindMinimumTimeToReachLastRoomI_Approach3.java)

#### 📝 Explanation

-----

-----

---

**🔍 **Intuition**

The goal is to reach the bottom-right cell of a grid (`n x m`) from the top-left while minimizing the total time. Each cell has a `moveTime[x][y]`, which may cause a delay before entering it. A DFS traversal is used to explore all possible paths while pruning longer paths to the same cell.

---

**🧭 **Approach**

* Use **DFS with backtracking** to explore all paths from `(0,0)` to `(n-1,m-1)`.
* Maintain a `bestTime` matrix to store the minimum time taken to reach each cell and **prune paths** that take more time.
* At each cell, choose one of the 4 directions (up, right, down, left) and compute the next visit time:

  * If the cell is not yet available (based on its `moveTime`), **wait** until it is.
  * For the starting cell, ensure any immediate move accounts for delays.
* Mark cells as visited/unvisited during recursion to avoid cycles.

**Dry Run Example:**
Let’s say:

* Start at `(0,0)` at `time = 0`.
* From `(0,0)`, options are:

  * Move to `(1,0)` with `wait = 1`, `time = 1` ⇒ `time + 1 = 2`.
  * Move to `(0,1)` with `wait = 2`, must wait till `2`, then `time = 3`.

Track the minimum of all such paths to reach `(1,1)`.

---

**⏱️ **Complexity**

* **Time complexity:** `O(n * m * 4^k)` in worst-case due to DFS (where `k` is the number of steps in a path), but effective pruning via `bestTime` reduces redundant paths.
* **Space complexity:** `O(n * m)` for both `visited` and `bestTime` matrices.

---

**NOTE : *JAVA & JS code have minor isues, they are placed for refererence**

-----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-time-to-reach-last-room-i/solutions/6722749/)_

```java
import java.util.*;

public class Solution3341_FindMinimumTimeToReachLastRoomI_Approach3 {
    public int minTimeToReach(int[][] moveTime) {
        int n = moveTime.length;
        int m = moveTime[0].length;
        boolean[][] visited = new boolean[n][m];
        
        int[][] bestTime = new int[n][m];
        for (int[] row : bestTime) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        
        int[][] dir = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
        int ans = Integer.MAX_VALUE;

        // Helper function
        void helper(int i, int j, int time) {
            if (time >= bestTime[i][j]) return;
            bestTime[i][j] = time;

            if (i == n - 1 && j == m - 1) {
                ans = Math.min(ans, time);
                return;
            }

            for (int[] d : dir) {
                int x = i + d[0];
                int y = j + d[1];
                if (x >= 0 && x < n && y >= 0 && y < m && !visited[x][y]) {
                    visited[x][y] = true;
                    int wait = moveTime[x][y];
                    int nextTime = wait > time ? wait + 1 : time + 1;
                    if (i == 0 && j == 0 && wait <= time) {
                        nextTime = 1 + wait;
                    }
                    helper(x, y, nextTime);
                    visited[x][y] = false;
                }
            }
        }

        visited[0][0] = true;
        helper(0, 0, 0);
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3341_FindMinimumTimeToReachLastRoomI_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_3341_find_minimum_time_to_reach_last_room_i/java/Solution3341_FindMinimumTimeToReachLastRoomI_Approach1Test.java)
- [`Solution3341_FindMinimumTimeToReachLastRoomI_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_3341_find_minimum_time_to_reach_last_room_i/java/Solution3341_FindMinimumTimeToReachLastRoomI_Approach2Test.java)
- [`Solution3341_FindMinimumTimeToReachLastRoomI_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_3341_find_minimum_time_to_reach_last_room_i/java/Solution3341_FindMinimumTimeToReachLastRoomI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
