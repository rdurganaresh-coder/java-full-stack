<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3568 — Minimum Moves to Clean the Classroom

### *Matrices & Grids · Array, Hash Table, Bit Manipulation, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3568** | 🟡 Medium | Array, Hash Table, Bit Manipulation, Breadth-First Search, Matrix | [`Solution3568_MinimumMovesToCleanTheClassroom_Approach1.java`](./Solution3568_MinimumMovesToCleanTheClassroom_Approach1.java) · [`Solution3568_MinimumMovesToCleanTheClassroom_Approach2.java`](./Solution3568_MinimumMovesToCleanTheClassroom_Approach2.java) · [`Solution3568_MinimumMovesToCleanTheClassroom_Approach3.java`](./Solution3568_MinimumMovesToCleanTheClassroom_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-moves-to-clean-the-classroom/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3568_MinimumMovesToCleanTheClassroom_Approach1.java`](./Solution3568_MinimumMovesToCleanTheClassroom_Approach1.java)

```java
import java.util.*;

public class Solution3568_MinimumMovesToCleanTheClassroom_Approach1 {

    static final int[] dx = { 0, 1, 0, -1 };
    static final int[] dy = { 1, 0, -1, 0 };

    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length;
        int n = classroom[0].length();
        int[][] id = new int[m][n];
        int sx = 0,
            sy = 0,
            cnt = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char c = classroom[i].charAt(j);
                if (c == 'S') {
                    sx = i;
                    sy = j;
                } else if (c == 'L') {
                    id[i][j] = 1 << cnt;
                    cnt++;
                }
            }
        }
        int full = 1 << cnt;
        int[][][] bestEnergy = new int[m][n][full];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                Arrays.fill(bestEnergy[i][j], -1);
            }
        }

        bestEnergy[sx][sy][0] = energy;

        class Info {

            int x, y, mask, e, steps;

            Info(int x, int y, int mask, int e, int steps) {
                this.x = x;
                this.y = y;
                this.mask = mask;
                this.e = e;
                this.steps = steps;
            }
        }
        Deque<Info> q = new ArrayDeque<>();
        q.addLast(new Info(sx, sy, 0, energy, 0));
        while (!q.isEmpty()) {
            Info t = q.removeFirst();
            if (t.mask == full - 1) {
                return t.steps;
            }
            if (t.e == 0) {
                continue;
            }
            for (int d = 0; d < 4; d++) {
                int nx = t.x + dx[d];
                int ny = t.y + dy[d];
                if (
                    nx < 0 ||
                    nx >= m ||
                    ny < 0 ||
                    ny >= n ||
                    classroom[nx].charAt(ny) == 'X'
                ) {
                    continue;
                }
                int ne = classroom[nx].charAt(ny) == 'R' ? energy : t.e - 1;
                int nmask = t.mask | id[nx][ny];
                if (ne > bestEnergy[nx][ny][nmask]) {
                    bestEnergy[nx][ny][nmask] = ne;
                    q.addLast(new Info(nx, ny, nmask, ne, t.steps + 1));
                }
            }
        }
        return -1;
    }
}
```

### 💡 Approach 2: 216ms | Beats 82.65% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3568_MinimumMovesToCleanTheClassroom_Approach2.java`](./Solution3568_MinimumMovesToCleanTheClassroom_Approach2.java)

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

```java
import java.util.*;

public class Solution3568_MinimumMovesToCleanTheClassroom_Approach2 {
    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length;
        int n = classroom[0].length();

        int[][] id = new int[m][n];

        for (int r = 0; r < m; r++) {
            java.util.Arrays.fill(id[r], -1);
        }

        int k = 0;
        int sr = 0, sc = 0;

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (classroom[r].charAt(c) == 'S') {
                    sr = r;
                    sc = c;
                } else if (classroom[r].charAt(c) == 'L') {
                    id[r][c] = k++;
                }
            }
        }

        if (k == 0) return 0;

        int totalMask = (1 << k) - 1;

        int[][][] best = new int[m][n][1 << k];

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                java.util.Arrays.fill(best[r][c], -1);
            }
        }

        class State {
            int r, c, mask, e, moves;

            State(int r, int c, int mask, int e, int moves) {
                this.r = r;
                this.c = c;
                this.mask = mask;
                this.e = e;
                this.moves = moves;
            }
        }

        java.util.ArrayDeque<State> queue = new java.util.ArrayDeque<>();

        best[sr][sc][0] = energy;
        queue.offer(new State(sr, sc, 0, energy, 0));

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while (!queue.isEmpty()) {
            State cur = queue.poll();

            for (int d = 0; d < 4; d++) {
                int nr = cur.r + dr[d];
                int nc = cur.c + dc[d];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n)
                    continue;

                if (classroom[nr].charAt(nc) == 'X')
                    continue;

                int ne = cur.e - 1;

                if (ne < 0)
                    continue;

                int nmask = cur.mask;

                if (classroom[nr].charAt(nc) == 'R') {
                    ne = energy;
                }

                if (classroom[nr].charAt(nc) == 'L') {
                    nmask |= (1 << id[nr][nc]);
                }

                if (nmask == totalMask) {
                    return cur.moves + 1;
                }

                if (ne <= best[nr][nc][nmask])
                    continue;

                best[nr][nc][nmask] = ne;

                queue.offer(new State(nr, nc, nmask, ne, cur.moves + 1));
            }
        }

        return -1;
    }
}
```

### 💡 Approach 3:  ᯓ★ Trust me it's not Hard! • BFS, BitMask ⚡︎ Visualization • Easy Explanation! ✈︎ — [`Solution3568_MinimumMovesToCleanTheClassroom_Approach3.java`](./Solution3568_MinimumMovesToCleanTheClassroom_Approach3.java)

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

```java
import java.util.*;

public class Solution3568_MinimumMovesToCleanTheClassroom_Approach3 {
    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length;
        int n = classroom[0].length();

        int sr = -1, sc = -1;
        int cnt = 0;

        // Give each litter an ID for bitmask
        int[][] id = new int[m][n];
        for(int[] row : id) Arrays.fill(row, -1);

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(classroom[i].charAt(j) == 'S'){
                    sr = i;
                    sc = j;
                }
                if(classroom[i].charAt(j) == 'L'){
                    id[i][j] = cnt++;
                }
            }
        }

        int masks = 1 << cnt;
        int fullMask = masks - 1;

        // best[r][c][mask] = max energy reached at this state
        int[][][] best = new int[m][n][masks];
        for(int[][] layer : best)
            for(int[] row : layer)
                Arrays.fill(row, -1);

        class State {
            int r, c, mask, en, dist;

            State(int r, int c, int mask, int en, int dist){
                this.r = r;
                this.c = c;
                this.mask = mask;
                this.en = en;
                this.dist = dist;
            }
        }

        Queue<State> q = new LinkedList<>();

        q.add(new State(sr, sc, 0, energy, 0));
        best[sr][sc][0] = energy;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while(!q.isEmpty()){
            State cur = q.poll();
            int r = cur.r;
            int c = cur.c;
            int mask = cur.mask;
            int en = cur.en;
            int dist = cur.dist;

            // All litter collected
            if(mask == fullMask){
                return dist;
            }

            // No energy, cannot move
            if(en == 0){
                continue;
            }

            for(int d = 0; d < 4; d++){
                int nr = r + dr[d];
                int nc = c + dc[d];

                // Outside grid
                if(nr < 0 || nr >= m || nc < 0 || nc >= n){
                    continue;
                }

                // Obstacle
                if(classroom[nr].charAt(nc) == 'X'){
                    continue;
                }

                int newEn = en - 1;
                int newMask = mask;

                // Collect litter
                if(classroom[nr].charAt(nc) == 'L'){
                    newMask |= (1 << id[nr][nc]);
                }

                // Recharge
                if(classroom[nr].charAt(nc) == 'R'){
                    newEn = energy;
                }

                // Already reached with more energy
                if(best[nr][nc][newMask] >= newEn){
                    continue;
                }

                best[nr][nc][newMask] = newEn;

                q.add(new State(nr, nc, newMask, newEn, dist + 1));
            }
        }

        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3568_MinimumMovesToCleanTheClassroom_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3568_minimum_moves_to_clean_the_classroom/java/Solution3568_MinimumMovesToCleanTheClassroom_Approach1Test.java)
- [`Solution3568_MinimumMovesToCleanTheClassroom_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3568_minimum_moves_to_clean_the_classroom/java/Solution3568_MinimumMovesToCleanTheClassroom_Approach2Test.java)
- [`Solution3568_MinimumMovesToCleanTheClassroom_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_3568_minimum_moves_to_clean_the_classroom/java/Solution3568_MinimumMovesToCleanTheClassroom_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
