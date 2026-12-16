[← Back to Binary Search](../../README.md)

# 🧩 #2258 — Escape the Spreading Fire (Python)

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `grid` of size `m x n` which represents a field. Each cell has one of three values:

  * `0` represents grass,
  * `1` represents fire,
  * `2` represents a wall that you and fire cannot pass through.



You are situated in the top-left cell, `(0, 0)`, and you want to travel to the safehouse at the bottom-right cell, `(m - 1, n - 1)`. Every minute, you may move to an **adjacent** grass cell. **After** your move, every fire cell will spread to all **adjacent** cells that are not walls.

Return _the**maximum** number of minutes that you can stay in your initial position before moving while still safely reaching the safehouse_. If this is impossible, return `-1`. If you can **always** reach the safehouse regardless of the minutes stayed, return `10^9`.

Note that even if the fire spreads to the safehouse immediately after you have reached it, it will be counted as safely reaching the safehouse.

A cell is **adjacent** to another cell if the former is directly north, east, south, or west of the latter (i.e., their sides are touching).

**Example 1:**

![](../java/images/lc_2258_escape_the_spreading_fire_img1.jpg)
    
    
    **Input:** grid = [[0,2,0,0,0,0,0],[0,0,0,2,2,1,0],[0,2,0,0,1,2,0],[0,0,2,2,2,0,2],[0,0,0,0,0,0,0]]
    **Output:** 3
    **Explanation:** The figure above shows the scenario where you stay in the initial position for 3 minutes.
    You will still be able to safely reach the safehouse.
    Staying for more than 3 minutes will not allow you to safely reach the safehouse.

**Example 2:**

![](../java/images/lc_2258_escape_the_spreading_fire_img2.jpg)
    
    
    **Input:** grid = [[0,0,0,0],[0,1,2,0],[0,2,0,0]]
    **Output:** -1
    **Explanation:** The figure above shows the scenario where you immediately move towards the safehouse.
    Fire will spread to any cell you move towards and it is impossible to safely reach the safehouse.
    Thus, -1 is returned.
    

**Example 3:**

![](../java/images/lc_2258_escape_the_spreading_fire_img3.jpg)
    
    
    **Input:** grid = [[0,0,0],[2,2,0],[1,2,0]]
    **Output:** 1000000000
    **Explanation:** The figure above shows the initial grid.
    Notice that the fire is contained by walls and you will always be able to safely reach the safehouse.
    Thus, 10^9 is returned.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `2 <= m, n <= 300`
  * `4 <= m * n <= 2 * 10^4`
  * `grid[i][j]` is either `0`, `1`, or `2`.
  * `grid[0][0] == grid[m - 1][n - 1] == 0`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2258_EscapeTheSpreadingFire_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2258_escape_the_spreading_fire/Solution2258_EscapeTheSpreadingFire_Approach1_test.py) · [`Solution2258_EscapeTheSpreadingFire_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2258_escape_the_spreading_fire/Solution2258_EscapeTheSpreadingFire_Approach2_test.py) · [`Solution2258_EscapeTheSpreadingFire_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2258_escape_the_spreading_fire/Solution2258_EscapeTheSpreadingFire_Approach3_test.py)

### 🐍 Python 1: [Python] Two linear BFS, No binary search, Linear time, Beats 97%. — [`Solution2258_EscapeTheSpreadingFire_Approach1.py`](./Solution2258_EscapeTheSpreadingFire_Approach1.py)

#### 📝 Explanation

**Intuition**

The binary search approach is definitely more straightforward to think about. In order to perform the second BFS, our main prerequisite is to prove that we'll never need to visit a cell twice via a different path.

When I first approached this question, my intuition was: what if there's another path that reaches the same cell later, but brings a greater bonus time? If we can prove that this never happens, we can limit our runtime to linear.

So take a moment and think: why is this never the case?

Hint:
Say we arrive at a cell c at time x, and our current bonus time is k. That means if we wait for k + 1 units of time, the fire and the player will arrive at some cell in this path at the same time. So, the fire must arrive at cell c at time x + k + 1.

Now, suppose another path reaches this same cell at a later time, say x + b. What is the maximum bonus it could give us?
**Approach**

2 linear BFS

**Complexity**

- Time complexity:
O(MN)
MN being the the number of cells in the grid.
- Space complexity:
O(MN)

_Explanation source: [original post](https://leetcode.com/problems/escape-the-spreading-fire/solutions/7036553/)_

```python
class Solution2258_EscapeTheSpreadingFire_Approach1:
    def maximumMinutes(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        # Record the arrival time OverflowError() fire
        fire = [[inf] * n for _ in range(m)]
        # BFS to find time fire reach each cell
        queue_fire = deque()
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 1:
                    queue_fire.append((i, j))
        time = 0
        while queue_fire:
            for _ in range(len(queue_fire)):
                i, j = queue_fire.popleft()
                fire[i][j] = time
                for di, dj in [(1, 0), (-1, 0), (0, 1), (0, -1)]:
                    new_i, new_j = i + di, j + dj
                    if (
                        0 <= new_i < m
                        and 0 <= new_j < n
                        and grid[new_i][new_j] == 0
                        and fire[new_i][new_j] == inf
                    ):
                        queue_fire.append((new_i, new_j))
            time += 1
        fire[m - 1][n - 1] += 1

        queue = deque([(0, 0, fire[0][0] - 1)])  # i, j, max_wait_time
        time = 0
        visited = set((0, 0))
        res = []
        while queue:
            for _ in range(len(queue)):
                i, j, bonus_time = queue.popleft()
                if bonus_time >= 0:
                    # Reached safehouse
                    if i == m - 1 and j == n - 1:
                        res.append(bonus_time)
                        continue

                    for di, dj in [(1, 0), (-1, 0), (0, 1), (0, -1)]:
                        new_i, new_j = i + di, j + dj
                        if (
                            0 <= new_i < m
                            and 0 <= new_j < n
                            and grid[new_i][new_j] == 0
                            and (new_i, new_j) not in visited
                        ):
                            # There could be 2 paths arriving at the safehouse at the same time, we want to consider both of them.
                            if not (new_i == m - 1 and new_j == n - 1):
                                visited.add((new_i, new_j))
                            queue.append(
                                (
                                    new_i,
                                    new_j,
                                    min(
                                        bonus_time, fire[new_i][new_j] - (time + 1) - 1
                                    ),
                                )
                            )
            time += 1
        if not res:
            return -1
        if max(res) == inf:
            return 10**9
        return max(res)
```

### 🐍 Python 2: Mutli Source BFS — [`Solution2258_EscapeTheSpreadingFire_Approach2.py`](./Solution2258_EscapeTheSpreadingFire_Approach2.py)

```python
from collections import deque
class Solution2258_EscapeTheSpreadingFire_Approach2:
    def maximumMinutes(self, grid: list[list[int]]) -> int:

        '''
        notes:
        fire = 1
        wall = 2
        path = 0 

        '''

        rows = len(grid)
        cols = len(grid[0])

        fire_time = [[ float('inf') for i in range(cols)] for j in range(rows)]
        fires = deque()

        for i in range(rows):
            for j in range(cols):
                if grid[i][j] == 1:
                    fire_time[i][j] = 0
                    fires.append((i, j))


        dirs = [(-1,0), (1,0), (0,1), (0,-1)]

        # find the time step fire reaches each grid cell and then put it on the world grid
        while fires: 

            r,c = fires.popleft()


            for dr, dc in dirs:
                row, col = r + dr, c + dc

                if (row < 0 or row >= rows) or (col < 0 or col >= cols): # out of bounds
                    continue
                if grid[row][col] == 2 or fire_time[row][col] != float('inf'):
                    continue

                fire_time[row][col] = fire_time[r][c] + 1
                fires.append((row,col))

        def escape(wait):
            if wait >= fire_time[0][0]:
                return False

            player = [[-1] * cols for _ in range(rows)]
            player[0][0] = wait
            q = deque([(0,0)])

            while q:
                r,c = q.popleft()

                # safehouse
                if (r, c) == (rows-1, cols-1):
                    return True

                for dr, dc in dirs:
                    row, col = r + dr, c + dc


                    if (row < 0 or row >=rows) or (col < 0 or col >= cols):
                        continue

                    if grid[row][col] == 2 or player[row][col] != -1:
                        continue

                    arrival = player[r][c] + 1

                    if (row, col) == (rows -1, cols -1):
                        safe = arrival <= fire_time[row][col]

                    else:
                        safe = arrival < fire_time[row][col]


                    if safe:
                        player[row][col] = arrival
                        q.append((row, col))
            return False

        if not escape(0):
            return -1

        if escape(10**9):
            return 10**9

        low, high = 0, 10**9
        while high - low > 1:
            mid = (low + high) // 2

            if escape(mid):
                low = mid
            else:
                high = mid
        return low
```

### 🐍 Python 3: Two BFS | O(M × N) | No Binary Search | Shortest Path Predecessors — [`Solution2258_EscapeTheSpreadingFire_Approach3.py`](./Solution2258_EscapeTheSpreadingFire_Approach3.py)

#### 📝 Explanation

**Intuition**

The problem asks us to find the maximum amount of time the man can wait before starting his journey while still safely reaching the destination.

The important observation is that both the man and the fire travel at the same speed.

Instead of performing binary search on the waiting time, we can calculate:

- `manTime`: The minimum time taken by the man to reach the destination.
- `fireTime`: The minimum time taken by the fire to reach the destination.
- `manNodes`: All immediate predecessors of the destination along the man's shortest paths.
- `fireNodes`: All immediate predecessors of the destination along the fire's shortest paths.

The maximum possible waiting time is:

However, depending on how the man and the fire enter the destination, the actual answer is either:

or:

**Why do we need the last predecessors?**

The problem has a special condition:

- The man must reach every intermediate cell strictly before the fire.
- The man is allowed to reach the destination at the same time as the fire.

Since the destination is the bottom-right cell, there are at most two possible predecessors.

We need to determine whether the man can enter the destination without colliding with the fire at the previous cell.

**Case 1: The man and fire use different predecessors**

Suppose:

After waiting for 4 minutes, the man reaches the destination at minute 10.

The man enters through B, while the fire enters through A.

Since B is not one of the fire's shortest-path predecessors, the fire cannot reach B at minute 9 or earlier. Otherwise, it could also reach the destination through B at minute 10 or earlier.

Therefore, the man can safely reach B and then enter the destination at the same time as the fire.

In this case:

**Case 2: The man and fire use the same predecessor**

Again, suppose:

But this time, both use B as their last predecessor.

Although reaching the destination simultaneously is allowed, reaching B simultaneously is not allowed.

Therefore, the man must start one minute earlier.

In this case:

**Case 3: Multiple shortest-path predecessors**

The man and the fire may have multiple shortest paths to the destination.

Diagram:

Even though A is unsafe when using the maximum waiting time, the man can choose B instead.

Therefore, we only need at least one predecessor that belongs to the man's shortest paths but does not belong to the fire's shortest paths.

This is exactly what set difference gives us:

Hence, the final condition becomes:

**Why is checking only the last predecessor sufficient?**

This is the key observation behind the solution.

One might ask: what if the fire catches the man somewhere earlier along the path?

Consider a shortest path taken by the man:

Suppose the man reaches B strictly before the fire.

Now assume that the fire catches the man at some earlier intermediate cell C2.

Since the man and the fire travel at the same speed, the fire can follow the remaining portion of the man's path:

If the fire reaches C2 before or at the same time as the man, it must also be able to reach B before or at the same time as the man.

But this contradicts our original assumption that the man reaches B strictly before the fire.

Therefore:

**If the man reaches the last predecessor strictly before the fire, every earlier cell along that path must also be safe.**

Similarly, if the man reaches the destination strictly before the fire, every intermediate cell along his path must be safe.

This proves why starting one minute earlier is always sufficient when starting with the full waiting time is unsafe.

There is no need to compare arrival times at every intermediate cell.

**Why only shortest paths?**

Let:

If the man waits `W` minutes, his earliest possible arrival time is:

To successfully escape:

Therefore:

This establishes `F - M` as the upper bound.

At this maximum waiting time, taking a longer path would cause the man to reach the destination after the fire. Therefore, we only need to consider shortest paths.

If no shortest path allows the man to wait exactly `F - M` minutes, starting one minute earlier guarantees that the man reaches the destination strictly before the fire.

Thus, the answer can only be:

or:

**Approach**

Perform two BFS traversals:

1. Run BFS from the man's starting position `(0, 0)`.
2. Run multi-source BFS from all initial fire positions.
3. During each BFS, calculate the shortest distance to the destination.
4. Collect all immediate predecessors that reach the destination at that shortest distance.
5. Handle the edge cases:
   - If the man cannot reach the destination, return `-1`.
   - If the fire cannot reach the destination but the man can, return `10**9`.
   - If the man takes longer than the fire to reach the destination, return `-1`.
6. Calculate `wait = fireTime - manTime`.
7. If `manNodes - fireNodes` is nonempty, return `wait`. Otherwise, return `wait - 1`.

**Implementation Details**

**Why store the previous row and column?**

Each BFS queue entry contains:

When we reach the destination, we store its predecessor:

This allows us to identify the direction from which the man or fire enters the destination.

**Why check the destination before the visited set?**

The destination may be reached through multiple shortest paths.

If we apply the visited check to the destination first, we might discard another valid shortest-path predecessor.

Therefore, we process the destination before checking `visited`.

**Why stop when distance exceeds minTime?**

BFS processes nodes in nondecreasing order of distance.

Once the current distance exceeds the shortest distance to the destination, no remaining queue entry can contribute another shortest-path predecessor.

**Why use set difference instead of symmetric difference?**

We specifically need a predecessor that the man can use but the fire cannot use along its shortest path.

Symmetric difference would also include predecessors belonging exclusively to the fire, which are irrelevant.

**Complexity Analysis**

Let M and N be the number of rows and columns.

**Time Complexity: O(M × N)**

Each BFS processes every reachable cell at most once, with at most four neighboring cells explored.

We perform exactly two BFS traversals.

**Space Complexity: O(M × N)**

The BFS queue and visited set require O(M × N) space.

The predecessor sets require O(1) space because the bottom-right destination has at most two immediate predecessors.

**Conclusion**

The key insight is that because the man and the fire move at the same speed, checking the last predecessor is sufficient to establish the safety of the entire shortest path.

By comparing the shortest-path predecessor sets of the man and the fire, we can calculate the maximum waiting time using only two BFS traversals, eliminating the need for binary search.

_Explanation source: [original post](https://leetcode.com/problems/escape-the-spreading-fire/solutions/8628996/)_

```python
from collections import deque

class Solution2258_EscapeTheSpreadingFire_Approach3:
    def maximumMinutes(self, grid: list[list[int]]) -> int:
        manDq = deque([(0, 0, 0, 0, 0)])

        manTime, manNodes = self.getDistance(
            manDq, grid, True
        )

        fireDq = deque([
            (row, col, row, col, 0)
            for row, rowVal in enumerate(grid)
            for col, value in enumerate(rowVal)
            if value == 1
        ])

        fireTime, fireNodes = self.getDistance(
            fireDq, grid, False
        )

        if not manNodes or manTime > fireTime:
            return -1

        if not fireNodes:
            return 10**9

        wait = fireTime - manTime

        return wait if manNodes - fireNodes else wait - 1

    def getDistance(self, pos, grid, isMan):
        M, N = len(grid), len(grid[0])

        visited = set()
        lastNodes = set()
        minTime = float("inf")

        while pos:
            row, col, prevRow, prevCol, distance = pos.popleft()

            if distance > minTime:
                break

            key = (row, col)

            if row == M - 1 and col == N - 1:
                minTime = distance
                lastNodes.add((prevRow, prevCol))
                continue

            if key in visited:
                continue

            visited.add(key)

            for nr, nc in [(0, 1), (1, 0), (-1, 0), (0, -1)]:
                new_r, new_c = row + nr, col + nc

                if 0 <= new_r < M and 0 <= new_c < N:

                    if (new_r, new_c) in visited:
                        continue

                    if grid[new_r][new_c] == 2:
                        continue

                    if isMan and grid[new_r][new_c] == 1:
                        continue

                    pos.append((
                        new_r, new_c,
                        row, col,
                        distance + 1
                    ))

        return minTime, lastNodes
```
