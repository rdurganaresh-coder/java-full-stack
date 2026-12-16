[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #3341 — Find Minimum Time to Reach Last Room I (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3341_FindMinimumTimeToReachLastRoomI_Approach1_test.py`](../../../../../../test/python/graphs/lc_3341_find_minimum_time_to_reach_last_room_i/Solution3341_FindMinimumTimeToReachLastRoomI_Approach1_test.py) · [`Solution3341_FindMinimumTimeToReachLastRoomI_Approach2_test.py`](../../../../../../test/python/graphs/lc_3341_find_minimum_time_to_reach_last_room_i/Solution3341_FindMinimumTimeToReachLastRoomI_Approach2_test.py) · [`Solution3341_FindMinimumTimeToReachLastRoomI_Approach3_test.py`](../../../../../../test/python/graphs/lc_3341_find_minimum_time_to_reach_last_room_i/Solution3341_FindMinimumTimeToReachLastRoomI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3341_FindMinimumTimeToReachLastRoomI_Approach1.py`](./Solution3341_FindMinimumTimeToReachLastRoomI_Approach1.py)

```python
class State:
    def __init__(self, x, y, dis):
        self.x = x
        self.y = y
        self.dis = dis

    def __lt__(self, other):
        return self.dis < other.dis


class Solution3341_FindMinimumTimeToReachLastRoomI_Approach1:
    def minTimeToReach(self, moveTime):
        n = len(moveTime)
        m = len(moveTime[0])
        inf = float("inf")
        d = [[inf] * m for _ in range(n)]
        v = [[0] * m for _ in range(n)]

        dirs = [(1, 0), (-1, 0), (0, 1), (0, -1)]

        d[0][0] = 0
        q = []
        heapq.heappush(q, State(0, 0, 0))

        while q:
            s = heapq.heappop(q)
            if v[s.x][s.y]:
                continue
            v[s.x][s.y] = 1
            for dx, dy in dirs:
                nx, ny = s.x + dx, s.y + dy
                if not (0 <= nx < n and 0 <= ny < m):
                    continue
                dist = max(d[s.x][s.y], moveTime[nx][ny]) + 1
                if d[nx][ny] > dist:
                    d[nx][ny] = dist
                    heapq.heappush(q, State(nx, ny, dist))

        return d[n - 1][m - 1]
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution3341_FindMinimumTimeToReachLastRoomI_Approach2.py`](./Solution3341_FindMinimumTimeToReachLastRoomI_Approach2.py)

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

```python
class Solution3341_FindMinimumTimeToReachLastRoomI_Approach2:
    def minTimeToReach(self, moveTime):
        n, m = len(moveTime), len(moveTime[0])
        visited = [[False] * m for _ in range(n)]
        bestTime = [[float('inf')] * m for _ in range(n)]
        directions = [(-1, 0), (0, 1), (1, 0), (0, -1)]
        ans = float('inf')

        def _helper(i, j, time):
            nonlocal ans
            # Prune worse paths
            if time >= bestTime[i][j]:
                return
            bestTime[i][j] = time

            if i == n - 1 and j == m - 1:
                ans = min(ans, time)
                return

            for d in directions:
                x, y = i + d[0], j + d[1]
                if 0 <= x < n and 0 <= y < m and not visited[x][y]:
                    visited[x][y] = True
                    wait = moveTime[x][y]
                    nextTime = wait + 1 if wait > time else time + 1
                    if i == 0 and j == 0 and wait <= time:
                        nextTime = 1 + wait
                    _helper(x, y, nextTime)
                    visited[x][y] = False

        visited[0][0] = True
        _helper(0, 0, 0)
        return ans
```

### 🐍 Python 3: 🕐 Minimum Time to Reach Destination in a Grid — [`Solution3341_FindMinimumTimeToReachLastRoomI_Approach3.py`](./Solution3341_FindMinimumTimeToReachLastRoomI_Approach3.py)

#### 📝 Explanation

**✨ Intuition**

The task is to reach the bottom-right cell of a grid, where each cell has a minimum time constraint for entering it. This resembles Dijkstra's algorithm where edge weights depend dynamically on arrival time — a priority queue ensures we always process the shortest-time path first. ⏳📍

---

**🧠 Approach**

- Use **Dijkstra's algorithm** with a **min-heap (priority queue)**.
- Each cell has a minimum required arrival time `moveTime[i][j]`, so we wait there until `curr_time ≥ moveTime[i][j]`.
- On moving to a neighbor, update its time as `max(curr_time, moveTime[nrow][ncol]) + 1`.
- Track the shortest time to each cell with a 2D distance array.
- Return once the bottom-right corner is reached.

---

**📊 Complexity**

- **Time complexity:** $$O(m \cdot n \cdot \log(m \cdot n))$$ — each cell is pushed to the priority queue possibly once.
- **Space complexity:** $$O(m \cdot n)$$ — for the distance matrix and priority queue.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-time-to-reach-last-room-i/solutions/6722087/)_

```python
import heapq

class Solution3341_FindMinimumTimeToReachLastRoomI_Approach3:
    def minTimeToReach(self, moveTime):
        m, n = len(moveTime), len(moveTime[0])
        dist = [[float('inf')] * n for _ in range(m)]
        dist[0][0] = 0
        heap = [(0, 0, 0)]  # time, row, col

        while heap:
            time, r, c = heapq.heappop(heap)
            if (r, c) == (m-1, n-1):
                return time
            for dr, dc in [(-1,0), (1,0), (0,-1), (0,1)]:
                nr, nc = r + dr, c + dc
                if 0 <= nr < m and 0 <= nc < n:
                    wait_time = max(time, moveTime[nr][nc]) + 1
                    if wait_time < dist[nr][nc]:
                        dist[nr][nc] = wait_time
                        heapq.heappush(heap, (wait_time, nr, nc))
        return -1
```
