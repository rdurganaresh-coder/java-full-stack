[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #3342 — Find Minimum Time to Reach Last Room II (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3342_FindMinimumTimeToReachLastRoomIi_Approach1_test.py`](../../../../../../test/python/graphs/lc_3342_find_minimum_time_to_reach_last_room_ii/Solution3342_FindMinimumTimeToReachLastRoomIi_Approach1_test.py) · [`Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2_test.py`](../../../../../../test/python/graphs/lc_3342_find_minimum_time_to_reach_last_room_ii/Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2_test.py) · [`Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3_test.py`](../../../../../../test/python/graphs/lc_3342_find_minimum_time_to_reach_last_room_ii/Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3342_FindMinimumTimeToReachLastRoomIi_Approach1.py`](./Solution3342_FindMinimumTimeToReachLastRoomIi_Approach1.py)

```python
class State:
    def __init__(self, x, y, dis):
        self.x = x
        self.y = y
        self.dis = dis

    def __lt__(self, other):
        return self.dis < other.dis


class Solution3342_FindMinimumTimeToReachLastRoomIi_Approach1:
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
            if s.x == n - 1 and s.y == m - 1:
                break
            v[s.x][s.y] = 1
            for dx, dy in dirs:
                nx, ny = s.x + dx, s.y + dy
                if not (0 <= nx < n and 0 <= ny < m):
                    continue
                dist = max(d[s.x][s.y], moveTime[nx][ny]) + (s.x + s.y) % 2 + 1
                if d[nx][ny] > dist:
                    d[nx][ny] = dist
                    heapq.heappush(q, State(nx, ny, dist))

        return d[n - 1][m - 1]
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2.py`](./Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2.py)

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

```python
import heapq

class Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2:
    def minTimeToReach(self, moveTime):
        n, m = len(moveTime), len(moveTime[0])
        bestTime = [[float('inf')] * m for _ in range(n)]
        directions = [(-1, 0), (0, 1), (1, 0), (0, -1)]

        # Priority queue: (time, x, y, nextMove)
        pq = [(0, 0, 0, 0)]

        while pq:
            time, i, j, nextMove = heapq.heappop(pq)
            if time >= bestTime[i][j]:
                continue
            bestTime[i][j] = time

            if i == n - 1 and j == m - 1:
                return time

            for dx, dy in directions:
                x, y = i + dx, j + dy
                if 0 <= x < n and 0 <= y < m:
                    wait = moveTime[x][y]
                    futureMove = 2 if nextMove == 1 else 1
                    nextTime = wait + futureMove if wait > time else time + futureMove

                    if i == 0 and j == 0 and wait <= time:
                        nextTime = wait + futureMove

                    if nextTime < bestTime[x][y]:
                        heapq.heappush(pq, (nextTime, x, y, futureMove))

        return -1  # Should never reach
```

### 🐍 Python 3: 📌🛤️DIJKSTRAS LIKE BFS 🧠☢️|| ✅DEEP WALKTHROUGH ‼️OF THINKING PROCESS 🧩||💸EASY-EFFICIENT💯 — [`Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3.py`](./Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3.py)

#### 📝 Explanation

**📘 Problem Summary**

We need to find the minimum time to reach the room at position `(n-1, m-1)` in an `n x m` grid dungeon, starting from `(0, 0)` at time `t = 0`. The 2D array `moveTime[i][j]` specifies the earliest time we can start moving to room `(i, j)`. We can move to an adjacent room (up, down, left, or right) in **1 second** for one move and **2 seconds** for the next, alternating between the two. Our goal is to compute the minimum time to reach the target.

**Example 1** 🔍:

**INPUT** 📥:
moveTime = [[0,4],[4,4]]

**OUTPUT** 📤: 7

**Explanation** 💬:

At t=4, move from (0,0) to (1,0) in 1 second (t=5).
At t=5, move from (1,0) to (1,1) in 2 seconds (t=7).

**Example 2** 🔍:

**INPUT** 📥:
moveTime = [[0,0,0,0],[0,0,0,0]]

**OUTPUT** 📤: 6

**Explanation** 💬:

At t=0, move from (0,0) to (1,0) in 1 second (t=1).
At t=1, move from (1,0) to (1,1) in 2 seconds (t=3).
At t=3, move from (1,1) to (1,2) in 1 second (t=4).
At t=4, move from (1,2) to (1,3) in 2 seconds (t=6).

**Constraints** 📏:
- `2 <= n == moveTime.length <= 750`
- `2 <= m == moveTime[i].length <= 750`
- `0 <= moveTime[i][j] <= 10^9`

---

**🧠 Building the Intuition: Walkthrough Step-by-Step**

Let’s break down the problem systematically to arrive at the intuition and approach naturally. We’ll explore the problem’s nuances, consider naive solutions, identify challenges, and gradually build toward the optimal solution using a Dijkstra-like BFS with state tracking.

**🔍 Step 1: Understand the Problem Dynamics**

We start at `(0, 0)` at time `t = 0` and need to reach `(n-1, m-1)`. The grid allows movement to adjacent cells (up, down, left, right), and each move has a cost that alternates between 1 and 2 seconds. Additionally, we cannot move to a room `(i, j)` until time `moveTime[i][j]`. Our goal is to minimize the total time to reach the target.

**Key Elements to Model 📋**

- **Alternating Move Costs** 🔄:
  - First move: 1 second.
  - Second move: 2 seconds.
  - Third move: 1 second, and so on.
  - This alternation depends on the **number of moves** made so far (odd or even).
- **Waiting Time** ⏳:
  - We can arrive at a room `(i, j)` at time `t`, but we cannot move to it until `moveTime[i][j]`.
  - If `t < moveTime[i][j]`, we must wait until `t = moveTime[i][j]` before making the move.
- **Minimizing Time** 🎯:
  - We need the shortest time to reach `(n-1, m-1)`, which suggests a shortest path problem on a grid.

**🚀 Step 2: Naive Approach – Try a Simple BFS**

Since this is a grid problem and we’re looking for the shortest time, let’s first try a Breadth-First Search (BFS), which is commonly used to find the shortest path in a grid with uniform costs.

- **BFS Idea** 💡:
  - Start at `(0, 0)` with time 0.
  - Use a queue to explore cells in order of increasing time.
  - For each cell `(x, y)`, move to its neighbors and compute the new time.
- **Challenges with BFS** ⚠️:
  1. **Alternating Costs** 🔄:
     - BFS assumes uniform edge weights, but our move costs alternate (1, 2, 1, 2, …).
     - We need to track the number of moves made to determine the cost of the next move.
  2. **Waiting Times** ⏳:
     - If we arrive at a cell too early, we must wait until `moveTime[i][j]`.
     - BFS processes nodes in order of distance (or time), but waiting times can disrupt this order (e.g., a path with a long wait might be slower than a later path with no wait).
  3. **Non-Uniform Costs** 📉:
     - The effective cost to move to a cell includes both the move cost (1 or 2 seconds) and the waiting time, which varies per cell.

**Insight** 💡:
Standard BFS won’t work directly because of the alternating costs and waiting times. We need a way to handle these dynamic costs and ensure we’re always exploring the path with the minimum total time.

**🛤️ Step 3: Reframe as a Shortest Path Problem**

The goal of finding the minimum time suggests a shortest path problem, but with complications (alternating costs and waiting times). Let’s model the grid as a graph:
- Each cell `(i, j)` is a node.
- Edges connect adjacent cells, with weights equal to the move cost (1 or 2 seconds) plus any waiting time.

**Why BFS Fails 🚫**

- BFS works when edge weights are uniform (e.g., all 1). Here, the effective cost to move to a cell `(i, j)` is `max(current_time, moveTime[i][j]) + move_cost`, where `move_cost` is 1 or 2 depending on the number of moves.
- A path that takes fewer moves might have a higher total time due to waiting, while a path with more moves might be faster if it avoids waiting.

**Enter Dijkstra’s Algorithm 🌟**

- **Dijkstra’s algorithm** finds the shortest path in a graph with non-negative edge weights, even if the weights vary.
- It uses a priority queue to always process the node with the smallest current distance (or time) first, which naturally handles varying costs and waiting times.
- **Key Insight** 💡: We can adapt Dijkstra’s to our problem by defining the “distance” as the total time to reach a cell, including move costs and waiting times.

**🧩 Step 4: Define the State – Why We Need State Tracking**

To apply Dijkstra’s, we need to define the state of our position. A naive state might be just the position `(x, y)`, but let’s consider the problem’s dynamics:

- **Alternating Costs** 🔄:
  - The cost of a move depends on whether it’s the 1st, 2nd, 3rd, etc., move.
  - We can track this with a **parity** variable:
    - `parity = 0`: Odd-numbered move (1st, 3rd, …) → 1 second.
    - `parity = 1`: Even-numbered move (2nd, 4th, …) → 2 seconds.
  - After each move, `parity` flips: `next_parity = 1 - parity`.
- **Why Include Parity in the State** ❓:
  - If we reach cell `(x, y)` after 3 moves (parity 0), the next move costs 2 seconds.
  - If we reach the same cell `(x, y)` after 4 moves (parity 1), the next move costs 1 second.
  - The time to reach future cells depends on the parity, so we must track `(x, y, parity)` as our state.

**Final State 📍**

- Our state is `(x, y, parity)`, where:
  - `(x, y)`: Current position in the grid.
  - `parity`: 0 or 1, indicating whether the next move is odd or even.

**⚙️ Step 5: Formulate the Approach – Dijkstra’s with State Tracking**

Now that we have our state, let’s design a Dijkstra-like approach using a priority queue to explore states in order of increasing time.

**Why a Priority Queue 📊?**

- In Dijkstra’s algorithm, we use a min-heap priority queue to always process the node (or state) with the smallest current distance (time).
- This ensures that the first time we reach the target `(n-1, m-1)`, we’ve done so with the minimum possible time, even with varying costs and waiting times.

**State Transitions 🔄**

- From state `(x, y, parity)` with time `time`:
  - Move to an adjacent cell `(nx, ny)`.
  - Compute the waiting time: `wait_time = max(time, moveTime[nx][ny])`.
  - Compute the move cost: `cost = 1 + parity` (1 if `parity = 0`, 2 if `parity = 1`).
  - Total time to reach `(nx, ny)`: `next_time = wait_time + cost`.
  - New parity: `next_parity = 1 - parity`.

**Optimization with DP 📈**

- We might visit the same state `(x, y, parity)` multiple times via different paths.
- To avoid redundant work, use a DP array `dp[x][y][parity]` to store the minimum time to reach that state.
- If we find a better (smaller) time to reach a state, update `dp` and push the state to the priority queue.

**🔄 Step 6: Why This Is a Dijkstra-Like BFS?**

- **Dijkstra’s Core Idea** 🌟:
  - Always process the state with the smallest current distance (time).
  - This guarantees that the first time we reach the target, we’ve found the shortest path.
- **BFS-Like Exploration** 🗺️:
  - We’re exploring a grid, moving to adjacent cells, much like BFS.
  - However, instead of a queue (which assumes uniform costs), we use a priority queue to handle varying costs.
- **State Tracking** 🧩:
  - Including `parity` in the state makes this a **state-space search**, a common technique in graph problems with additional dimensions (like move count).

**Why Not Pure BFS 🚫?**

- Pure BFS would process states in order of moves made, not total time.
- A path with fewer moves might have a higher time due to waiting, while a path with more moves might be faster. A priority queue ensures we prioritize total time, not just move count.

**🏁 Step 7: Finalize the Approach**

- Use a priority queue to store states `(time, (x, y, parity))`, sorted by `time`.
- Use a DP array to track the minimum time to each state.
- Process states in order of increasing time, updating times for adjacent states.
- Return the time when we first reach `(n-1, m-1)`.

---

**🧩 Detailed Approach**

Let’s formalize the solution with clear steps, building on our intuition.

**🛠️ Step 1: Initialize Data Structures**

- **DP Array** 📊:
  - `dp[x][y][parity]`: Minimum time to reach position `(x, y)` with the given `parity`.
  - Size: `n x m x 2` (2 parities: 0 or 1).
  - Initialize all entries to `infinity` except `dp[0][0][0] = 0` (start at `(0, 0)` with 0 moves).
- **Priority Queue** 📍:
  - Min-heap storing `(time, (x, y, parity))`, where `time` is the total time to reach the state.
  - Start by pushing `(0, (0, 0, 0))`.
- **Directions** 🧭:
  - Define the 4 directions: `(-1,0)`, `(1,0)`, `(0,-1)`, `(0,1)` for up, down, left, right.

**🚀 Step 2: Dijkstra’s Algorithm with State Tracking**

- While the priority queue is not empty:
  - Pop the state with the minimum time: `(time, (x, y, parity))`.
  - If `dp[x][y][parity] < time`, skip (we’ve already found a better path to this state).
  - For each adjacent position `(nx, ny)`:
    - Check bounds: `nx` and `ny` must be within `[0, n)` and `[0, m)`.
    - Compute waiting time: `wait_time = max(time, moveTime[nx][ny])`.
    - Compute next parity: `next_parity = 1 - parity`.
    - Compute move cost: `cost = 1 + parity` (1 second if `parity = 0`, 2 seconds if `parity = 1`).
    - Total time: `next_time = wait_time + cost`.
    - If `(nx, ny) == (n-1, m-1)`, return `next_time` (first time reaching the target is the minimum).
    - If `next_time < dp[nx][ny][next_parity]`:
      - Update `dp[nx][ny][next_parity] = next_time`.
      - Push `(next_time, (nx, ny, next_parity))` to the priority queue.

**🛑 Step 3: Handle Unreachable Case**

- If the priority queue empties without reaching the target, return `-1`.
- (Per the problem constraints, the target is always reachable, so this case won’t occur.)

**Edge Cases 🔍**

- **Small Grid (n=2, m=2)**: Ensure alternating costs are computed correctly.
- **Large moveTime[i][j]**: Waiting times are handled by `max(time, moveTime[nx][ny])`.
- **Early Arrival**: We wait if we arrive too early, ensuring correctness.

---

**🖼️ Canvas Visualization**

---
**⏱️ Complexity**

**Time Complexity ⏳: `O(n * m * log(n * m))`**

**States 🧩:** `n * m * 2` (each cell with 2 parities).
Each state explores 4 directions.
**Priority queue operations 📍:** `O(log(n * m))`
**Total 📊:** `O(n * m * log(n * m))`

**Space Complexity 💾: `O(n * m)`**

**DP array 📈:** `O(n * m * 2)`
**Priority queue 📍:** Up to `O(n * m)` states.

---
**💻 Code Implementation**

Note for JavaScript 📜: The MinPriorityQueue requires a library like @datastructures-js/priority-queue. Alternatively, implement a min-heap manually.

---

**✅ Example Walkthrough**

---
**🛠️ Deep Workaround Thinking Process**

**🔍 Initial Exploration**

**Greedy Attempt 🤔:**
Always move right or down to minimize moves? Fails because waiting times and alternating costs mean a shorter path (in moves) might take longer.

**DFS Attempt 🔄:**
Explore all paths recursively, tracking time and parity.Exponential time complexity `(O(4^(n*m)))`, infeasible for n, `m <= 750`.

**BFS Attempt 🗺️:**
Fails due to non-uniform costs and waiting times, as discussed.

**Dijkstra’s Insight 🌟:**
Recognize this as a shortest path problem with dynamic costs.Introduce state tracking with parity to handle alternating costs.
Use a priority queue to ensure we process states in order of total time.

---
**🔧 Refining the Logic**

**State Design 🧩:** Including parity in the state was crucial to capture the alternating costs.Without it, we’d need to recompute costs based on path history, which is inefficient.

**Early Termination 🏁:** Dijkstra’s guarantees that the first time we reach (n-1, m-1), it’s the minimum time.This allows us to return immediately, avoiding unnecessary exploration.
Waiting Time Handling ⏳:max(time, moveTime[nx][ny]) elegantly handles the constraint that we can’t move to a cell too early.

**Optimization with DP 📈:** The DP array prevents revisiting states with worse times, reducing redundant work.

---
**✅ Why This Works ?**

**Correctness ✔️:**
 Dijkstra’s ensures the minimum time by always exploring the smallest-time state first.State tracking with (x, y, parity) fully captures the problem’s dynamics.
**Efficiency ⚡:**
Priority queue operations keep the solution feasible for the given constraints.DP array avoids redundant exploration.

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-time-to-reach-last-room-ii/solutions/6724514/)_

```python
class Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3:
    def minTimeToReach(self, t: List[List[int]]) -> int:
        n, m = len(t), len(t[0])
        dp = [[[float('inf')] * 2 for _ in range(m)] for _ in range(n)]
        dp[0][0][0] = 0

        from heapq import heappush, heappop
        pq = [(0, 0, 0, 0)]  # (time, x, y, parity)
        directions = [(-1,0), (1,0), (0,-1), (0,1)]

        while pq:
            time, x, y, parity = heappop(pq)
            if dp[x][y][parity] < time:
                continue

            for dx, dy in directions:
                nx, ny = x + dx, y + dy
                if nx < 0 or ny < 0 or nx >= n or ny >= m:
                    continue

                wait_time = max(time, t[nx][ny])
                next_parity = 1 - parity
                next_time = wait_time + 1 + parity

                if nx == n - 1 and ny == m - 1:
                    return next_time

                if next_time < dp[nx][ny][next_parity]:
                    dp[nx][ny][next_parity] = next_time
                    heappush(pq, (next_time, nx, ny, next_parity))

        return -1
```
