<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3283 — Maximum Number of Moves to Kill All Pawns

### *Bit Manipulation & Math · Array, Math, Bit Manipulation, Breadth-First Search, Game Theory, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3283** | 🔴 Hard | Array, Math, Bit Manipulation, Breadth-First Search, Game Theory, Bitmask | [`Solution3283_MaximumNumberOfMovesToKillAllPawns.java`](./Solution3283_MaximumNumberOfMovesToKillAllPawns.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-moves-to-kill-all-pawns/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a `50 x 50` chessboard with **one** knight and some pawns on it. You are given two integers `kx` and `ky` where `(kx, ky)` denotes the position of the knight, and a 2D array `positions` where `positions[i] = [x_i, y_i]` denotes the position of the pawns on the chessboard.

Alice and Bob play a _turn-based_ game, where Alice goes first. In each player's turn:

  * The player _selects_ a pawn that still exists on the board and captures it with the knight in the **fewest** possible **moves**. **Note** that the player can select **any** pawn, it **might not** be one that can be captured in the **least** number of moves.
  * In the process of capturing the _selected_ pawn, the knight **may** pass other pawns **without** capturing them. **Only** the _selected_ pawn can be captured in _this_ turn.



Alice is trying to **maximize** the **sum** of the number of moves made by _both_ players until there are no more pawns on the board, whereas Bob tries to **minimize** them.

Return the **maximum** _total_ number of moves made during the game that Alice can achieve, assuming both players play **optimally**.

Note that in one **move,** a chess knight has eight possible positions it can move to, as illustrated below. Each move is two cells in a cardinal direction, then one cell in an orthogonal direction.

![](./images/lc_3283_maximum_number_of_moves_to_kill_all_pawns_img1.jpg)

**Example 1:**

**Input:** kx = 1, ky = 1, positions = [[0,0]]

**Output:** 4

**Explanation:**

![](./images/lc_3283_maximum_number_of_moves_to_kill_all_pawns_img2.gif)

The knight takes 4 moves to reach the pawn at `(0, 0)`.

**Example 2:**

**Input:** kx = 0, ky = 2, positions = [[1,1],[2,2],[3,3]]

**Output:** 8

**Explanation:**

**![](./images/lc_3283_maximum_number_of_moves_to_kill_all_pawns_img3.gif)**

  * Alice picks the pawn at `(2, 2)` and captures it in two moves: `(0, 2) -> (1, 4) -> (2, 2)`.
  * Bob picks the pawn at `(3, 3)` and captures it in two moves: `(2, 2) -> (4, 1) -> (3, 3)`.
  * Alice picks the pawn at `(1, 1)` and captures it in four moves: `(3, 3) -> (4, 1) -> (2, 2) -> (0, 3) -> (1, 1)`.



**Example 3:**

**Input:** kx = 0, ky = 0, positions = [[1,2],[2,4]]

**Output:** 3

**Explanation:**

  * Alice picks the pawn at `(2, 4)` and captures it in two moves: `(0, 0) -> (1, 2) -> (2, 4)`. Note that the pawn at `(1, 2)` is not captured.
  * Bob picks the pawn at `(1, 2)` and captures it in one move: `(2, 4) -> (1, 2)`.



**Constraints:**

  * `0 <= kx, ky <= 49`
  * `1 <= positions.length <= 15`
  * `positions[i].length == 2`
  * `0 <= positions[i][0], positions[i][1] <= 49`
  * All `positions[i]` are unique.
  * The input is generated such that `positions[i] != [kx, ky]` for all `0 <= i < positions.length`.

---

## ☕ Java Solutions

### 💡 Approach 1: 3283. maximum number of moves to kill all pawns 100% Result — [`Solution3283_MaximumNumberOfMovesToKillAllPawns.java`](./Solution3283_MaximumNumberOfMovesToKillAllPawns.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem involves a turn-based game with two players (Alice and Bob) who move a knight on a chessboard to capture pawns. Alice aims to maximize the total number of moves made, while Bob aims to minimize it. Given that both players play optimally, we need to find the maximum number of moves Alice can ensure.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Calculate Distances:**
   - We first need to determine the number of moves it takes for the knight to reach each pawn from any given position. This can be calculated using Breadth-First Search (BFS) because the knight has specific move patterns and BFS is suitable for finding the shortest path in an unweighted grid.

2. **Dynamic Programming on Subsets:**
   - Use dynamic programming to solve the problem by considering all possible subsets of pawns and the state of the game at each subset. The state is defined by:
     - `k`: the current pawn being considered.
     - `curr`: the bitmask representing which pawns have been captured.
     - `flag`: whose turn it is (Alice or Bob).
   - The DP state `dp[k][curr]` represents the maximum (or minimum) number of moves from the state where the current pawn is `k` and the subset of captured pawns is `curr`.

3. **Implementation Details:**
   - **Distance Calculation (BFS):** Compute the shortest path from the knight\'s initial position to each pawn and between all pairs of pawns. This results in a distance matrix `d` where `d[i][j]` indicates the number of moves required to go from pawn `i` to pawn `j`.
   - **Dynamic Programming Recursion:** Implement the DP recursion to handle the turn-based nature of the game. Alice tries to maximize the total moves while Bob tries to minimize them.

**Complexity**

- Time complexity: `O(N x 2^N)`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: `O(N x 2^N)`
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Example Breakdown**

Consider the example:
- `kx = 0, ky = 2, positions = [[1,1],[2,2],[3,3]]`

**Distance Calculation:**
   - Use BFS to compute distances from the knight to each pawn and between pawns. For instance:
     - Distance from `(0, 2)` to `(1, 1)` is 2 moves.
     - Distance from `(0, 2)` to `(2, 2)` is 2 moves.
     - Distance from `(0, 2)` to `(3, 3)` is 4 moves.
     - And so on...

**Dynamic Programming:**
   - Initialize the DP table with the calculated distances.
   - Recursively solve using the DP approach, alternating between Alice\u2019s and Bob\u2019s moves.

**Summary**

- **Initialization:** Use BFS to compute shortest distances.
- **DP Table:** Maintain and update the DP table based on current pawn and captured state.
- **Final Computation:** Use the DP table to determine the maximum number of moves Alice can ensure.

This approach effectively combines BFS for distance calculations and DP for optimal turn-based play analysis to achieve the desired solution.

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-moves-to-kill-all-pawns/solutions/5753439/)_

```java
import java.util.*;

public class Solution3283_MaximumNumberOfMovesToKillAllPawns {
    private Integer[][][] f;
    private Integer[][][] dist;
    private int[][] positions;
    private final int[] dx = {1, 1, 2, 2, -1, -1, -2, -2};
    private final int[] dy = {2, -2, 1, -1, 2, -2, 1, -1};
    public int maxMoves(int kx, int ky, int[][] positions) {
        int n = positions.length;
        final int m = 50;
        dist = new Integer[n + 1][m][m];
        this.positions = positions;
        for (int i = 0; i <= n; ++i) {
            int x = i < n ? positions[i][0] : kx;
            int y = i < n ? positions[i][1] : ky;
            Deque<int[]> q = new ArrayDeque<>();
            q.offer(new int[] {x, y});
            for (int step = 1; !q.isEmpty(); ++step) {
                for (int k = q.size(); k > 0; --k) {
                    var p = q.poll();
                    int x1 = p[0], y1 = p[1];
                    for (int j = 0; j < 8; ++j) {
                        int x2 = x1 + dx[j], y2 = y1 + dy[j];
                        if (x2 >= 0 && x2 < m && y2 >= 0 && y2 < m && dist[i][x2][y2] == null) {
                            dist[i][x2][y2] = step;
                            q.offer(new int[] {x2, y2});
                        }
                    }
                }
            }
        }
        f = new Integer[n + 1][1 << n][2];
        return dfs(n, (1 << n) - 1, 1);
    }
    private int dfs(int last, int state, int k) {
        if (state == 0) {
            return 0;
        }
        if (f[last][state][k] != null) {
            return f[last][state][k];
        }
        int res = k == 1 ? 0 : Integer.MAX_VALUE;
        for (int i = 0; i < positions.length; ++i) {
            int x = positions[i][0], y = positions[i][1];
            if ((state >> i & 1) == 1) {
                int t = dfs(i, state ^ (1 << i), k ^ 1) + dist[last][x][y];
                res = k == 1 ? Math.max(res, t) : Math.min(res, t);
            }
        }
        return f[last][state][k] = res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3283_MaximumNumberOfMovesToKillAllPawnsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3283_maximum_number_of_moves_to_kill_all_pawns/java/Solution3283_MaximumNumberOfMovesToKillAllPawnsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
