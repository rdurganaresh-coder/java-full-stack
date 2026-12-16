<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1263 — Minimum Moves to Move a Box to Their Target Location

### *Heaps & Priority Queues · Array, Breadth-First Search, Heap (Priority Queue), Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1263** | 🔴 Hard | Array, Breadth-First Search, Heap (Priority Queue), Matrix | [`Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach1.java`](./Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach1.java) · [`Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach2.java`](./Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-moves-to-move-a-box-to-their-target-location/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A storekeeper is a game in which the player pushes boxes around in a warehouse trying to get them to target locations.

The game is represented by an `m x n` grid of characters `grid` where each element is a wall, floor, or box.

Your task is to move the box `'B'` to the target position `'T'` under the following rules:

  * The character `'S'` represents the player. The player can move up, down, left, right in `grid` if it is a floor (empty cell).
  * The character `'.'` represents the floor which means a free cell to walk.
  * The character `'#'` represents the wall which means an obstacle (impossible to walk there).
  * There is only one box `'B'` and one target cell `'T'` in the `grid`.
  * The box can be moved to an adjacent free cell by standing next to the box and then moving in the direction of the box. This is a **push**.
  * The player cannot walk through the box.



Return _the minimum number of**pushes** to move the box to the target_. If there is no way to reach the target, return `-1`.

**Example 1:**

![](./images/lc_1263_minimum_moves_to_move_a_box_to_their_target_location_img1.png)
    
    
    **Input:** grid = [["#","#","#","#","#","#"],
                   ["#","T","#","#","#","#"],
                   ["#",".",".","B",".","#"],
                   ["#",".","#","#",".","#"],
                   ["#",".",".",".","S","#"],
                   ["#","#","#","#","#","#"]]
    **Output:** 3
    **Explanation:** We return only the number of times the box is pushed.

**Example 2:**
    
    
    **Input:** grid = [["#","#","#","#","#","#"],
                   ["#","T","#","#","#","#"],
                   ["#",".",".","B",".","#"],
                   ["#","#","#","#",".","#"],
                   ["#",".",".",".","S","#"],
                   ["#","#","#","#","#","#"]]
    **Output:** -1
    

**Example 3:**
    
    
    **Input:** grid = [["#","#","#","#","#","#"],
                   ["#","T",".",".","#","#"],
                   ["#",".","#","B",".","#"],
                   ["#",".",".",".",".","#"],
                   ["#",".",".",".","S","#"],
                   ["#","#","#","#","#","#"]]
    **Output:** 5
    **Explanation:** push the box down, left, left, up and up.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 20`
  * `grid` contains only characters `'.'`, `'#'`, `'S'`, `'T'`, or `'B'`.
  * There is only one character `'S'`, `'B'`, and `'T'` in the `grid`.

---

## ☕ Java Solutions

### 💡 Approach 1: Lessons learned — [`Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach1.java`](./Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach1.java)

#### 📝 Explanation

**Intuition**

Problem asks for shortest path from box to target -> BFS
To move a box, you need to move player adjacent to box -> BFS.

**Approach**

<!-- Describe your approach to solving the problem. -->
Algorithm: Nested BFS
State: Box-Player locations

**Complexity**

- Time complexity:
$$O(mn)^3$$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-move-a-box-to-their-target-location/solutions/8367597/)_

```java
import java.util.*;

public class Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach1 {
    int[][] deltas = new int[][]{{0,-1}, {0,1}, {-1,0}, {1,0}};
    public int minPushBox(char[][] grid) {
        int rowLength = grid.length;
        int colLength = grid[0]. length;

        int[][] boxPlayeplayerRowTarget = findBoxPlayeplayerRowTarget(grid);
        int[] box = boxPlayeplayerRowTarget[0];
        int[] player = boxPlayeplayerRowTarget[1];
        int[] target = boxPlayeplayerRowTarget[2];

        Queue<int[]> queue = new LinkedList<>();
        boolean[][][][] visited = new boolean[rowLength][colLength][rowLength][colLength];
        queue.add(new int[]{box[0], box[1], player[0], player[1]});
        visited[box[0]][box[1]][player[0]][player[1]] = true;
        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            while (size-- > 0) {
                int[] item = queue.remove();
                int boxRow = item[0]; 
                int boxCol = item[1]; 
                int playerRow = item[2];  
                int playerCol = item[3]; 
                if (boxRow == target[0] && boxCol == target[1]) {
                    return level;
                }

                for (int i = 0; i < deltas.length; ++i) {
                    int[] delta = deltas[i];
                    int nextBoxRow = boxRow + delta[0];
                    int nextBoxCol = boxCol + delta[1];

                    int[] pDelta = i % 2 == 0 ? deltas[i + 1] : deltas[i - 1];
                    int nextPlayerRow = boxRow + pDelta[0];
                    int nextPlayerCol = boxCol + pDelta[1];

                    
                    // System.out.println("[" + boxRow + "," + boxCol + "] -> [" + nextBoxRow + "," + nextBoxCol + "]");
                    // System.out.println("[" + playerRow + "," + playerCol + "] -> [" + nextPlayerRow + "," + nextPlayerCol + "]");

                    if (!isValid(grid, visited, boxRow, boxCol, nextBoxRow, nextBoxCol, playerRow, playerCol, nextPlayerRow, nextPlayerCol, rowLength, colLength)) {
                        continue;
                    }
                    queue.add(new int[]{nextBoxRow, nextBoxCol, nextPlayerRow, nextPlayerCol});
                    visited[nextBoxRow][nextBoxCol][nextPlayerRow][nextPlayerCol] = true;
                }
            }
            ++level;
        }

        return -1;
    }

    private boolean isValid(char[][] grid, boolean[][][][] visited, int boxRow, int boxCol, int nextBoxRow, int nextBoxCol, int playerRow, int playerCol, int nextPlayerRow, int nextPlayerCol, int rowLength, int colLength) {
        if (nextBoxRow < 0 || nextBoxRow >= rowLength || nextBoxCol < 0 || nextBoxCol >= colLength) return false;
        if (nextPlayerRow < 0 || nextPlayerRow >= rowLength || nextPlayerCol < 0 || nextPlayerCol >= colLength) return false;
        if (visited[nextBoxRow][nextBoxCol][nextPlayerRow][nextPlayerCol]) return false;
        if (grid[nextBoxRow][nextBoxCol] == '#') return false;
        if (!canMovePlayer(grid, playerRow, playerCol, nextPlayerRow, nextPlayerCol, rowLength, colLength, boxRow, boxCol)) return false;
        return true;
    }

    private boolean canMovePlayer(char[][] grid, int playerRowSource, int playerColSource, int playerRowTarget, int playerColTarget, int rowLength, int colLength, int boxRow, int boxCol) {
        if (playerRowSource < 0 || playerRowSource >= rowLength || playerColSource < 0 || playerColSource >= colLength) {
            return false;
        }
        if (playerRowTarget < 0 || playerRowTarget >= rowLength || playerColTarget < 0 || playerColTarget >= colLength) {
            return false;
        }
        boolean[][] visited = new boolean[rowLength][colLength];
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{playerRowSource, playerColSource});
        visited[playerRowSource][playerColSource] = true;
        while (!queue.isEmpty()) {
            int[] item = queue.remove();
            int playerRow = item[0];
            int playerCol = item[1];
            if (playerRow == playerRowTarget && playerCol == playerColTarget) {
                return true;
            }
            for (int[] delta : deltas) {
                int nextPlayerRow = playerRow + delta[0];
                int nextPlayerCol = playerCol + delta[1];
                if (nextPlayerRow < 0 || nextPlayerRow >= rowLength || nextPlayerCol < 0 || nextPlayerCol >= colLength) continue;
                if (grid[nextPlayerRow][nextPlayerCol] == '#' || (nextPlayerRow == boxRow && nextPlayerCol == boxCol) || visited[nextPlayerRow][nextPlayerCol]) continue;
                queue.add(new int[]{nextPlayerRow, nextPlayerCol});
                visited[nextPlayerRow][nextPlayerCol] = true;
            }

        }
        return false;
    }

    private int[][] findBoxPlayeplayerRowTarget(char[][] grid) {
        int[] box = new int[2];
        int[] player = new int[2];
        int[] target = new int[2];
        for (int i = 0; i < grid.length; ++i) {
            for (int j = 0; j < grid[0].length; ++j) {
                if (grid[i][j] == 'B') box = new int[]{i,j};
                if (grid[i][j] == 'S') player = new int[]{i,j};
                if (grid[i][j] == 'T') target = new int[]{i,j};
            }
        }
        return new int[][]{box, player, target};
    }
}

/**

Input:
- Static data: floor, wall, target
- Dynamic data: player, box

Output:
- Count of box moves to target, else -1 // Box push

Validations:
- Box move is 4 directional
- Box can only be moved to a floor/target
- Box move requires player to be moved to adjacent cell in opposite direction.
- Player can only be moved to a floor/target
- IMPORTANT: When moving box (or player), the new location will have previous remains of 'B' or 'S'. This can be handled by not using them during validations, instead use others like walls.

Handling Cycles and Junctions:
- Mark Pr-Pc-Br-Bc visited (Player after relocation to nearby box) on a visit
- Do not revisit a state.

Approach:
- BFS 
- Return the bfs last level

Example normal:
p -> b -> t

Example cycle:

 <-
v  ^
 ->  // p b 

Example junction:
 ->
    \
     common 
    /
 ->


 */
```

### 💡 Approach 2: java || simple queue using Array  — [`Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach2.java`](./Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(m*n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(m*n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-move-a-box-to-their-target-location/solutions/8174961/)_

```java
import java.util.*;

public class Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach2 {

    static int[] row = { -1, 0, 1, 0 };
    int m, n;
    char[][] grid;

    public int minPushBox(char[][] grid) {

      this.grid = grid;

      m = grid.length;
      n = grid[0].length;

      int px = 0;
      int py = 0;
      int bx = 0;
      int by = 0;
      int tx = 0;
      int ty = 0;

      for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
          if (grid[i][j] == 'S') {
            px = i;
            py = j;
          }
          if (grid[i][j] == 'B') {
            bx = i;
            by = j;
          }
          if (grid[i][j] == 'T') {
            tx = i;
            ty = j;
          }
        }
      }

      int MN = m * n;
      int totalStates = MN * MN;

      var queue = new int[MN];
      var vis = new boolean[totalStates];

      int left = 0;
      int right = -1;

      int start = encode(px, py, bx, by);

      queue[++right] = start;
      vis[start] = true;

      int sz = 1;
      int pushes = 0;

      while (sz > 0) {

        int size = sz;

        while (size-- > 0) {

          int state = queue[left];
          left = (left + 1) % MN;
          sz--;
          int p = state / MN;
          int b = state % MN;

          px = p / n;
          py = p % n;

          bx = b / n;
          by = b % n;

          if (bx == tx && by == ty)
            return pushes;

          for (int k = 0; k <= 3; k++) {

            int nbx = bx + row[k];
            int nby = by + row[3 - k];

            int reqx = bx - row[k];
            int reqy = by - row[3 - k];

            if (!valid(nbx, nby) || !valid(reqx, reqy))
              continue;

            if (!canReach(px, py, reqx, reqy, bx, by))
              continue;

            int next = encode(bx, by, nbx, nby);

            if (vis[next])
              continue;

            vis[next] = true;

            right = (right + 1) % MN;
            queue[right] = next;
            sz++;
          }
        }
        pushes++;
      }

      return -1;
    }

    int encode(int px, int py, int bx, int by) {
      int MN = m * n;
      return ((px * n + py) * MN) + (bx * n + by);
    }

    boolean valid(int x, int y) {
      return x >= 0 && y >= 0 && x < m && y < n && grid[x][y] != '#';
    }

    boolean canReach(int sx, int sy, int tx, int ty, int bx, int by) {

      int MN = m * n;

      var queue = new int[MN];
      var vis = new boolean[MN];

      int l = 0;
      int r = -1;

      int start = sx * n + sy;

      queue[++r] = start;
      vis[start] = true;

      while (r - l >= 0) {

        int cur = queue[l++];

        int x = cur / n;
        int y = cur % n;

        if (x == tx && y == ty)
          return true;

        for (int k = 0; k <= 3; k++) {

          int nx = x + row[k];
          int ny = y + row[3 - k];

          int id = nx * n + ny;

          if (!valid(nx, ny) || vis[id])
            continue;

          if (nx == bx && ny == by)
            continue;

          vis[id] = true;

          queue[++r] = id;
        }
      }

      return false;
    }
  }
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1263_minimum_moves_to_move_a_box_to_their_target_location/java/Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach1Test.java)
- [`Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1263_minimum_moves_to_move_a_box_to_their_target_location/java/Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
