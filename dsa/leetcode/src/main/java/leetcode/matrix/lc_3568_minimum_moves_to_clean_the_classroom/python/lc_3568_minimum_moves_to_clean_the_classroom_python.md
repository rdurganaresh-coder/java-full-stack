[← Back to Matrices & Grids](../../README.md)

# 🧩 #3568 — Minimum Moves to Clean the Classroom (Python)

## 📖 Problem Statement

You are given an `m x n` grid `classroom` where a student volunteer is tasked with cleaning up litter scattered around the room. Each cell in the grid is one of the following:

  * `'S'`: Starting position of the student
  * `'L'`: Litter that must be collected (once collected, the cell becomes empty)
  * `'R'`: Reset area that restores the student's energy to full capacity, regardless of their current energy level (can be used multiple times)
  * `'X'`: Obstacle the student cannot pass through
  * `'.'`: Empty space



You are also given an integer `energy`, representing the student's maximum energy capacity. The student starts with this energy from the starting position `'S'`.

Each move to an adjacent cell (up, down, left, or right) costs 1 unit of energy. If the energy reaches 0, the student can only continue if they are on a reset area `'R'`, which resets the energy to its **maximum** capacity `energy`.

Return the **minimum** number of moves required to collect all litter items, or `-1` if it's impossible.

**Example 1:**

**Input:** classroom = ["S.", "XL"], energy = 2

**Output:** 2

**Explanation:**

  * The student starts at cell `(0, 0)` with 2 units of energy.
  * Since cell `(1, 0)` contains an obstacle 'X', the student cannot move directly downward.
  * A valid sequence of moves to collect all litter is as follows: 
    * Move 1: From `(0, 0)` → `(0, 1)` with 1 unit of energy and 1 unit remaining.
    * Move 2: From `(0, 1)` → `(1, 1)` to collect the litter `'L'`.
  * The student collects all the litter using 2 moves. Thus, the output is 2.



**Example 2:**

**Input:** classroom = ["LS", "RL"], energy = 4

**Output:** 3

**Explanation:**

  * The student starts at cell `(0, 1)` with 4 units of energy.
  * A valid sequence of moves to collect all litter is as follows: 
    * Move 1: From `(0, 1)` → `(0, 0)` to collect the first litter `'L'` with 1 unit of energy used and 3 units remaining.
    * Move 2: From `(0, 0)` → `(1, 0)` to `'R'` to reset and restore energy back to 4.
    * Move 3: From `(1, 0)` → `(1, 1)` to collect the second litter `'L'`.
  * The student collects all the litter using 3 moves. Thus, the output is 3.



**Example 3:**

**Input:** classroom = ["L.S", "RXL"], energy = 3

**Output:** -1

**Explanation:**

No valid path collects all `'L'`.

**Constraints:**

  * `1 <= m == classroom.length <= 20`
  * `1 <= n == classroom[i].length <= 20`
  * `classroom[i][j]` is one of `'S'`, `'L'`, `'R'`, `'X'`, or `'.'`
  * `1 <= energy <= 50`
  * There is exactly **one** `'S'` in the grid.
  * There are **at most** 10 `'L'` cells in the grid.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3568_MinimumMovesToCleanTheClassroom_Approach1_test.py`](../../../../../../test/python/matrix/lc_3568_minimum_moves_to_clean_the_classroom/Solution3568_MinimumMovesToCleanTheClassroom_Approach1_test.py) · [`Solution3568_MinimumMovesToCleanTheClassroom_Approach2_test.py`](../../../../../../test/python/matrix/lc_3568_minimum_moves_to_clean_the_classroom/Solution3568_MinimumMovesToCleanTheClassroom_Approach2_test.py) · [`Solution3568_MinimumMovesToCleanTheClassroom_Approach3_test.py`](../../../../../../test/python/matrix/lc_3568_minimum_moves_to_clean_the_classroom/Solution3568_MinimumMovesToCleanTheClassroom_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3568_MinimumMovesToCleanTheClassroom_Approach1.py`](./Solution3568_MinimumMovesToCleanTheClassroom_Approach1.py)

```python
class Solution3568_MinimumMovesToCleanTheClassroom_Approach1:
    def minMoves(self, classroom: List[str], energy: int) -> int:
        dx = [0, 1, 0, -1]
        dy = [1, 0, -1, 0]
        m = len(classroom)
        n = len(classroom[0])
        id = [[0] * n for _ in range(m)]
        sx = sy = 0
        cnt = 0
        for i in range(m):
            for j in range(n):
                if classroom[i][j] == "S":
                    sx, sy = i, j
                elif classroom[i][j] == "L":
                    id[i][j] = 1 << cnt
                    cnt += 1

        full = 1 << cnt
        bestEnergy = [
            [[-1 for _ in range(full)] for _ in range(n)] for _ in range(m)
        ]
        bestEnergy[sx][sy][0] = energy
        Info = collections.deque()
        Info.append((sx, sy, 0, energy, 0))
        while Info:
            x, y, mask, e, steps = Info.popleft()
            if mask == full - 1:
                return steps
            if e == 0:
                continue
            for d in range(4):
                nx = x + dx[d]
                ny = y + dy[d]
                if (
                    nx < 0
                    or nx >= m
                    or ny < 0
                    or ny >= n
                    or classroom[nx][ny] == "X"
                ):
                    continue
                ne = energy if classroom[nx][ny] == "R" else e - 1
                nmask = mask | id[nx][ny]
                if ne > bestEnergy[nx][ny][nmask]:
                    bestEnergy[nx][ny][nmask] = ne
                    Info.append((nx, ny, nmask, ne, steps + 1))
        return -1
```

### 🐍 Python 2: 216ms | Beats 82.65% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3568_MinimumMovesToCleanTheClassroom_Approach2.py`](./Solution3568_MinimumMovesToCleanTheClassroom_Approach2.py)

#### 📝 Explanation

---

**Approach**

I first number every `L` cell from `0` to `k - 1`.

For example, if there are three litter cells, their bits are:

When I collect `L0`, I turn on bit `0`. When I collect `L1`, I turn on bit `1`, and so on.

The mask containing all litter is:

Then I start BFS from the `S` cell with:

For every state, I try all four directions.

If the next cell is outside the grid or is `X`, I ignore it.

I decrease the energy by one because moving costs one energy.

If the resulting energy is negative, I cannot make that move.

If the new cell is `R`, I reset the energy back to the original maximum energy.

If the new cell is `L`, I update the mask with its corresponding bit.

Before adding the new state to the queue, I check `bestEnergy[row][col][mask]`.

If the new energy is less than or equal to the best energy already recorded for this same position and mask, I skip it. That state cannot provide anything better.

Otherwise, I update the maximum energy and push the state into BFS.

Because BFS processes states in increasing order of moves, the first time I collect all litter, that number of moves is the minimum.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-clean-the-classroom/solutions/8494396/)_

```python
from typing import List
from collections import deque

class Solution3568_MinimumMovesToCleanTheClassroom_Approach2:
    def minMoves(self, classroom: List[str], energy: int) -> int:
        m = len(classroom)
        n = len(classroom[0])

        id = [[-1] * n for _ in range(m)]

        k = 0
        sr = 0
        sc = 0

        for r in range(m):
            for c in range(n):
                if classroom[r][c] == 'S':
                    sr = r
                    sc = c
                elif classroom[r][c] == 'L':
                    id[r][c] = k
                    k += 1

        if k == 0:
            return 0

        total_mask = (1 << k) - 1

        best = [
            [
                [-1] * (1 << k)
                for _ in range(n)
            ]
            for _ in range(m)
        ]

        queue = deque()

        best[sr][sc][0] = energy
        queue.append((sr, sc, 0, energy, 0))

        directions = [(-1, 0), (1, 0), (0, -1), (0, 1)]

        while queue:
            r, c, mask, e, moves = queue.popleft()

            for dr, dc in directions:
                nr = r + dr
                nc = c + dc

                if nr < 0 or nr >= m or nc < 0 or nc >= n:
                    continue

                if classroom[nr][nc] == 'X':
                    continue

                ne = e - 1

                if ne < 0:
                    continue

                nmask = mask

                if classroom[nr][nc] == 'R':
                    ne = energy

                if classroom[nr][nc] == 'L':
                    nmask |= 1 << id[nr][nc]

                if nmask == total_mask:
                    return moves + 1

                if ne <= best[nr][nc][nmask]:
                    continue

                best[nr][nc][nmask] = ne

                queue.append((nr, nc, nmask, ne, moves + 1))

        return -1
```

### 🐍 Python 3:  ᯓ★ Trust me it's not Hard! • BFS, BitMask ⚡︎ Visualization • Easy Explanation! ✈︎ — [`Solution3568_MinimumMovesToCleanTheClassroom_Approach3.py`](./Solution3568_MinimumMovesToCleanTheClassroom_Approach3.py)

#### 📝 Explanation

**ᯓ★ Intuition**

We need to collect **all the litter** while moving through the classroom.

- ##### There are 4 important things that affect our state:

- So a normal BFS with only `(row, col)` is not enough.

***For example***

- That is why we store:

which means: the maximum energy with which we have reached `(r, c)` after collecting the litter represented by `mask`.

- The whole problem becomes:

**ᯓ★ Approach**

**1. Give Every Litter an ID**

Suppose the classroom contains 3 litter cells. We assign:

using:

This allows us to represent the collected litter using a bitmask.

**2. Bitmask — How Does It Work?**

- The important point is: each bit represents whether one specific litter has been collected.

**3. Detect When All Litter Is Collected**

**4. Why BFS?**

Every move from one cell to another costs exactly:

That makes this a perfect BFS problem. BFS explores states in increasing number of moves:

So the first state where all litter is collected gives the minimum number of moves.

**5. BFS State**

**6. Moving to a Neighbor**

**7. Energy Handling**

**8. Collecting Litter**

**9. The Most Important Optimization!**

Suppose we have already reached:

with:

Later, we reach the exact same:

with:

The second state is useless. Why? Because the first state has more energy, the same position, and the same collected litter, so it can do everything the second state can do.

That's why we maintain `best[r][c][mask]` and check:

This means we have already reached this state with equal or greater energy, so don't explore it again. Otherwise:

and push the new state.

---

**-1 Example**

---

**ᯓ★  Code**

**ᯓ★ Complexity**

- ### Time:  O(m * n * 2^L)
- ### Space: O(m * n * 2^L)

---
**ᯓ★ Upvote!**

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-clean-the-classroom/solutions/8494456/)_

```python
from collections import deque

class Solution3568_MinimumMovesToCleanTheClassroom_Approach3:
    def minMoves(self, classroom, energy):
        m = len(classroom)
        n = len(classroom[0])

        sr, sc = -1, -1
        cnt = 0

        # Give each litter an ID for bitmask
        id = [[-1] * n for _ in range(m)]

        for i in range(m):
            for j in range(n):
                if classroom[i][j] == 'S':
                    sr = i
                    sc = j
                if classroom[i][j] == 'L':
                    id[i][j] = cnt
                    cnt += 1

        masks = 1 << cnt
        fullMask = masks - 1

        # best[r][c][mask] = max energy reached at this state
        best = [[[-1] * masks for _ in range(n)] for _ in range(m)]

        q = deque()

        q.append((sr, sc, 0, energy, 0))
        best[sr][sc][0] = energy

        dr = [-1, 1, 0, 0]
        dc = [0, 0, -1, 1]

        while q:
            r, c, mask, en, dist = q.popleft()

            # All litter collected
            if mask == fullMask:
                return dist

            # No energy, cannot move
            if en == 0:
                continue

            for d in range(4):

                nr = r + dr[d]
                nc = c + dc[d]

                # Outside grid
                if nr < 0 or nr >= m or nc < 0 or nc >= n:
                    continue

                # Obstacle
                if classroom[nr][nc] == 'X':
                    continue

                newEn = en - 1
                newMask = mask

                # Collect litter
                if classroom[nr][nc] == 'L':
                    newMask |= (1 << id[nr][nc])

                # Recharge
                if classroom[nr][nc] == 'R':
                    newEn = energy

                # Already reached with more energy
                if best[nr][nc][newMask] >= newEn:
                    continue

                best[nr][nc][newMask] = newEn

                q.append((nr, nc, newMask, newEn, dist + 1))

        return -1
```
