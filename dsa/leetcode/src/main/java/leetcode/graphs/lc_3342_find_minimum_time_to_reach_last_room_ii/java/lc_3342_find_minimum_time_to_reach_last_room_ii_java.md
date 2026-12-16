<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #3342 — Find Minimum Time to Reach Last Room II

### *Graphs & Shortest Path · Array, Graph Theory, Heap (Priority Queue), Matrix, Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3342** | 🟡 Medium | Array, Graph Theory, Heap (Priority Queue), Matrix, Shortest Path | [`Solution3342_FindMinimumTimeToReachLastRoomIi_Approach1.java`](./Solution3342_FindMinimumTimeToReachLastRoomIi_Approach1.java) · [`Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2.java`](./Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2.java) · [`Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3.java`](./Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-minimum-time-to-reach-last-room-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a dungeon with `n x m` rooms arranged as a grid.

You are given a 2D array `moveTime` of size `n x m`, where `moveTime[i][j]` represents the **minimum** time in seconds when you can **start moving** to that room. You start from the room `(0, 0)` at time `t = 0` and can move to an **adjacent** room. Moving between **adjacent** rooms takes one second for one move and two seconds for the next, **alternating** between the two.

Return the **minimum** time to reach the room `(n - 1, m - 1)`.

Two rooms are **adjacent** if they share a common wall, either _horizontally_ or _vertically_.

**Example 1:**

**Input:** moveTime = [[0,4],[4,4]]

**Output:** 7

**Explanation:**

The minimum time required is 7 seconds.

  * At time `t == 4`, move from room `(0, 0)` to room `(1, 0)` in one second.
  * At time `t == 5`, move from room `(1, 0)` to room `(1, 1)` in two seconds.



**Example 2:**

**Input:** moveTime = [[0,0,0,0],[0,0,0,0]]

**Output:** 6

**Explanation:**

The minimum time required is 6 seconds.

  * At time `t == 0`, move from room `(0, 0)` to room `(1, 0)` in one second.
  * At time `t == 1`, move from room `(1, 0)` to room `(1, 1)` in two seconds.
  * At time `t == 3`, move from room `(1, 1)` to room `(1, 2)` in one second.
  * At time `t == 4`, move from room `(1, 2)` to room `(1, 3)` in two seconds.



**Example 3:**

**Input:** moveTime = [[0,1],[1,2]]

**Output:** 4

**Constraints:**

  * `2 <= n == moveTime.length <= 750`
  * `2 <= m == moveTime[i].length <= 750`
  * `0 <= moveTime[i][j] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3342_FindMinimumTimeToReachLastRoomIi_Approach1.java`](./Solution3342_FindMinimumTimeToReachLastRoomIi_Approach1.java)

```java
import java.util.*;

public class Solution3342_FindMinimumTimeToReachLastRoomIi_Approach1 {

    private static final int INF = 0x3f3f3f3f;

    class State implements Comparable<State> {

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
            if (v[s.x][s.y]) continue;
            if (s.x == n - 1 && s.y == m - 1) break;
            v[s.x][s.y] = true;

            for (int[] dir : dirs) {
                int nx = s.x + dir[0];
                int ny = s.y + dir[1];
                if (nx < 0 || nx >= n || ny < 0 || ny >= m) continue;
                int dist =
                    Math.max(d[s.x][s.y], moveTime[nx][ny]) +
                    ((s.x + s.y) % 2) +
                    1;
                if (d[nx][ny] > dist) {
                    d[nx][ny] = dist;
                    q.offer(new State(nx, ny, dist));
                }
            }
        }
        return d[n - 1][m - 1];
    }
}
```

### 💡 Approach 2: Dijkstra / Tuple Heaps | ✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java   — [`Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2.java`](./Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We're given an `n * m` array `moveTime` which represents the time that will be taken to move to a particular room or cell.
- We can start from room `(0, 0)` at time `t = 0` and we need to find the **minimum possible time** to reach `(n - 1, m - 1)`, that is, the **minimum possible time** to reach the **bottom right** corner of the grid from the **top left** corner of the grid.
- Also, moving from one cell to the other **costs 1 second** and **2 seconds** alternately.
- **For example :** For `moveTime = [[0,4],[4,4]]`,
- There are basically 2 possible ways here,

- And as we can see, it takes **equal time** to reach the bottom right corner from both the ways so picking any one of the ways is optimal here.
- If we pick **Way 1** then, it takes us
    - 4 seconds to reach `(0, 1)` + 1 second to move + 2 second to move to `(n - 1, m - 1)`
    - That is, `4 + 1 + 2 = 7`
    - So the minimum time required to reach `(n - 1, m - 1)` is `7`.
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
- We also do `+ 1` or `+ 2` to count the time taken for moving from one cell to the other.
- So cost basically does `+ 1` based on the row or column that we're currently on. This helps in alternately using `+ 1` and `+ 2` as asked for in the problem.
- `Start` gives us the max of both as we discussed earlier and the `nextTime` is simply the sum of these two.
- **🕒 Time Complexity →** $$O(n * m * log(n * m))$$
- **💾 Space Complexity →** $$O(n * m)$$
---
**💻 Implementation**

---
**💡 Using Tuples**

- We use a tuple min heap here to store `x, y, time, steps`.
- Also a `visited` array is used here to keep track of the places in the grid that we've visited so far.
- And we keep exploring neighbours and add `+ 1` if the step is even else we add `+ 2`.
---
**🛠️ Tuple Implementation**

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-time-to-reach-last-room-ii/solutions/6724340/)_

```java
import java.util.*;

public class Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2 {
    public int minTimeToReach(int[][] moveTime) {
        int n = moveTime.length, m = moveTime[0].length;
        int INF = Integer.MAX_VALUE;
        int[][] dp = new int[n][m];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], INF);
        }

        PriorityQueue<int[]> minh = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        minh.add(new int[]{0, 0, 0});
        moveTime[0][0] = 0;

        int[][] directions = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
        while (!minh.isEmpty()) {
            int[] current = minh.poll();
            int currTime = current[0];
            int currRow  = current[1];
            int currCol  = current[2];
            if (currTime >= dp[currRow][currCol]) continue;
            if (currRow == n - 1 && currCol == m - 1) return currTime;
            dp[currRow][currCol] = currTime;

            for (int[] dir : directions) {
                int nextRow = currRow + dir[0];
                int nextCol = currCol + dir[1];
                if (nextRow >= 0 && nextRow < n &&
                    nextCol >= 0 && nextCol < m &&
                    dp[nextRow][nextCol] == INF) {
                    int cost  = (currRow + currCol) % 2 + 1;
                    int start = Math.max(moveTime[nextRow][nextCol], currTime);
                    int nextTime = start + cost;
                    minh.add(new int[]{nextTime, nextRow, nextCol});
                }
            }
        }
        return -1;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3.java`](./Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3.java)

#### 📝 Explanation

----
----

PART 1 : EXPLAINED
https://leetcode.com/problems/find-minimum-time-to-reach-last-room-i/solutions/6722749/beats-super-easy-beginners-java-c-c-python-javascript-dart/

**DP (TLE)**

---

**🔍 **Intuition**

To minimize the total time to reach the destination in a grid with dynamic cell availability, we need to prioritize paths with lower travel times, especially when cells have constraints on when they can be visited. This suggests a Dijkstra-like greedy approach.

---

**🧭 **Approach**

* Use **Dijkstra’s algorithm** with a min-heap (`PriorityQueue`) to always process the cell with the current minimum time.
* Maintain a `bestTime` matrix to track the least time to reach each cell and avoid reprocessing worse paths.
* From each cell, try moving in 4 directions.

  * If the cell isn't yet available (`moveTime[x][y] > time`), wait until it's open.
  * Use `futureMove` to alternate movement times between 1 and 2 units (as per the problem's movement constraint).
* Handle the starting cell specially to account for initial delays.
* Stop once the destination cell `(n-1, m-1)` is reached.

**Dry Run Example:**
Given `moveTime = [[0, 2], [1, 3]]`:

* Start at `(0,0)` with `time = 0`, `futureMove = 1`
* Move to `(0,1)` → must wait till `2`, then add `futureMove = 2` → `time = 4`
* Move to `(1,0)` → must wait till `1`, then `futureMove = 2` → `time = 3`
* Continue to pick minimum from queue until destination reached.

---

**⏱️ **Complexity**

* **Time complexity:** `O(n * m * log(n * m))`
  Because each cell is pushed to the priority queue with updated time, and heap operations are `log(N)` where `N = n * m`.

* **Space complexity:** `O(n * m)`
  For storing `bestTime` matrix and the priority queue.

---

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-time-to-reach-last-room-ii/solutions/6724703/)_

```java
import java.util.*;

public class Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3 {
    public int minTimeToReach(int[][] moveTime) {
        int n = moveTime.length;
        int m = moveTime[0].length;

        int[][] bestTime = new int[n][m];
        for (int[] row : bestTime) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        int[][] directions = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, 0, 0, 0}); // time, i, j, nextMoveTime

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int time = curr[0], i = curr[1], j = curr[2], nextMoveTime = curr[3];

            if (time >= bestTime[i][j]) continue;
            bestTime[i][j] = time;

            if (i == n - 1 && j == m - 1) return time;

            for (int[] d : directions) {
                int x = i + d[0], y = j + d[1];
                if (x >= 0 && x < n && y >= 0 && y < m) {
                    int wait = moveTime[x][y];
                    int futureMove = nextMoveTime == 1 ? 2 : 1;
                    int nextTime = wait > time ? wait + futureMove : time + futureMove;

                    if (i == 0 && j == 0 && wait <= time) {
                        nextTime = wait + futureMove;
                    }

                    if (nextTime < bestTime[x][y]) {
                        pq.offer(new int[]{nextTime, x, y, futureMove});
                    }
                }
            }
        }

        return -1; // Should never reach
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3342_FindMinimumTimeToReachLastRoomIi_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_3342_find_minimum_time_to_reach_last_room_ii/java/Solution3342_FindMinimumTimeToReachLastRoomIi_Approach1Test.java)
- [`Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_3342_find_minimum_time_to_reach_last_room_ii/java/Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2Test.java)
- [`Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_3342_find_minimum_time_to_reach_last_room_ii/java/Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
