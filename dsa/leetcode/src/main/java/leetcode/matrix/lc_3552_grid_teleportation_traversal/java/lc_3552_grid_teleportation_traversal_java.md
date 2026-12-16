<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3552 — Grid Teleportation Traversal

### *Matrices & Grids · Array, Hash Table, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3552** | 🟡 Medium | Array, Hash Table, Breadth-First Search, Matrix | [`Solution3552_GridTeleportationTraversal_Approach1.java`](./Solution3552_GridTeleportationTraversal_Approach1.java) · [`Solution3552_GridTeleportationTraversal_Approach2.java`](./Solution3552_GridTeleportationTraversal_Approach2.java) · [`Solution3552_GridTeleportationTraversal_Approach3.java`](./Solution3552_GridTeleportationTraversal_Approach3.java) | [Open Problem](https://leetcode.com/problems/grid-teleportation-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D character grid `matrix` of size `m x n`, represented as an array of strings, where `matrix[i][j]` represents the cell at the intersection of the `i^th` row and `j^th` column. Each cell is one of the following:

  * `'.'` representing an empty cell.
  * `'#'` representing an obstacle.
  * An uppercase letter (`'A'`-`'Z'`) representing a teleportation portal.



You start at the top-left cell `(0, 0)`, and your goal is to reach the bottom-right cell `(m - 1, n - 1)`. You can move from the current cell to any adjacent cell (up, down, left, right) as long as the destination cell is within the grid bounds and is not an obstacle**.**

If you step on a cell containing a portal letter and you haven't used that portal letter before, you may instantly teleport to any other cell in the grid with the same letter. This teleportation does not count as a move, but each portal letter can be used**at most** once during your journey.

Return the **minimum** number of moves required to reach the bottom-right cell. If it is not possible to reach the destination, return `-1`.

**Example 1:**

**Input:** matrix = ["A..",".A.","..."]

**Output:** 2

**Explanation:**

![](./images/lc_3552_grid_teleportation_traversal_img1.png)

  * Before the first move, teleport from `(0, 0)` to `(1, 1)`.
  * In the first move, move from `(1, 1)` to `(1, 2)`.
  * In the second move, move from `(1, 2)` to `(2, 2)`.



**Example 2:**

**Input:** matrix = [".#...",".#.#.",".#.#.","...#."]

**Output:** 13

**Explanation:**

![](./images/lc_3552_grid_teleportation_traversal_img2.gif)

**Constraints:**

  * `1 <= m == matrix.length <= 10^3`
  * `1 <= n == matrix[i].length <= 10^3`
  * `matrix[i][j]` is either `'#'`, `'.'`, or an uppercase English letter.
  * `matrix[0][0]` is not an obstacle.

---

## ☕ Java Solutions

### 💡 Approach 1: Concise and clear solution in Java – BFS in O(n * m) Time! — [`Solution3552_GridTeleportationTraversal_Approach1.java`](./Solution3552_GridTeleportationTraversal_Approach1.java)

#### 📝 Explanation

**Intuition**

We need to find the shortest path from the start `(0, 0)` to the bottom-right corner in a grid that may contain portals. If we step on a portal (represented by a letter), we can instantly "jump" to any other occurrence of that same letter in the grid. This allows for a BFS (Breadth-First Search) approach, where we traverse the grid layer by layer to find the minimum number of steps.

**Approach**

1. **Initialization:**
   - Build a `grid` representation of the input matrix for easy access.
   - Track the locations of all letter portals in a `Map<Character, List<int[]>>`.

2. **Starting Point:**
   - If the starting point `(0, 0)` is a portal, enqueue all of its instances.
   - Otherwise, start the BFS from `(0, 0)`.

3. **BFS Traversal:**
   - For each cell, explore its neighbors:
     - If it's an empty cell `('.')`, mark it as visited (`'*'`) and add it to the queue.
     - If it's a letter, teleport to all other instances of that letter and mark them as visited.
   - If the bottom-right cell is reached, return the number of steps.

4. **Termination:**
   - If the BFS completes and the bottom-right is not reached, return `-1`.

**Complexity**

- **Time Complexity:**
  $$O(n \cdot m)$$ — where `n` is the number of rows and `m` is the number of columns. Each cell is visited at most once, and each portal jump is constant time.

- **Space Complexity:**
  $$O(n \cdot m)$$ — for the BFS queue, the `grid`, and the character-location map.

_Explanation source: [original post](https://leetcode.com/problems/grid-teleportation-traversal/solutions/6755069/)_

```java
import java.util.*;

public class Solution3552_GridTeleportationTraversal_Approach1 {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int minMoves(String[] matrix) {
        int rows = matrix.length, cols = matrix[0].length();
        char[][] grid = new char[rows][cols];
        Map<Character, List<int[]>> charLocations = new HashMap<>();

        // Initialize grid and map letter locations
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                char ch = matrix[r].charAt(c);
                grid[r][c] = ch;
                if (Character.isLetter(ch)) {
                    charLocations.putIfAbsent(ch, new ArrayList<>());
                    charLocations.get(ch).add(new int[]{r, c});
                }
            }
        }

        Queue<int[]> queue = new LinkedList<>();

        // Start BFS from (0, 0) or all instances of the letter if it is one
        if (Character.isLetter(grid[0][0])) {
            for (int[] loc : charLocations.get(grid[0][0])) {
                queue.offer(loc);
                grid[loc[0]][loc[1]] = '*';
            }
        } else {
            queue.offer(new int[]{0, 0});
            grid[0][0] = '*';
        }

        if (grid[rows - 1][cols - 1] == '*') return 0;

        int steps = 1;

        // BFS to find the shortest path
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] loc = queue.poll();
                int r = loc[0], c = loc[1];

                for (int[] dir : DIRS) {
                    int newR = r + dir[0], newC = c + dir[1];

                    if (isValid(newR, newC, grid)) {
                        if (grid[newR][newC] == '.') {
                            grid[newR][newC] = '*';
                            if (newR == rows - 1 && newC == cols - 1) return steps;
                            queue.offer(new int[]{newR, newC});
                        } else if (Character.isLetter(grid[newR][newC])) {
                            for (int[] portal : charLocations.get(grid[newR][newC])) {
                                if (grid[portal[0]][portal[1]] != '*') {
                                    queue.offer(portal);
                                    grid[portal[0]][portal[1]] = '*';
                                    if (portal[0] == rows - 1 && portal[1] == cols - 1) return steps;
                                }
                            }
                        }
                    }
                }
            }
            steps++;
        }
        return -1;
    }

    // Check if coordinates are within bounds
    private boolean isValid(int r, int c, char[][] grid) {
        return r >= 0 && r < grid.length && c >= 0 && c < grid[0].length;
    }
}
```

### 💡 Approach 2: ✅BFS + 0-1 Deque 🔥 C++ || Java || Python — [`Solution3552_GridTeleportationTraversal_Approach2.java`](./Solution3552_GridTeleportationTraversal_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem is a grid traversal problem with an extra twist: teleportation via uppercase letters.
Each uppercase letter can act as a teleport portal to all other cells with the same letter, usable only once.
Since teleportation is cost-free (doesn't add a move), we want to prioritize it when it helps us reach the goal faster.

**Approach**

<!-- Describe your approach to solving the problem. -->
- Use a 0-1 BFS (Breadth-First Search with a deque) because:
    - Regular grid movement costs 1.
    - Teleportation costs 0.
- Track distances from the start using a 2D vector `dist`.
- Store teleport portals in a hashmap `mp` keyed by character.
- Maintain a boolean vector `used` to ensure each teleport character is used only once.
- Push teleportation moves to the front of the deque (since they're cost 0) and normal moves to the back (cost 1).(Why teleportation moves pushed to back? Answer is:You always want to try the teleport first, before taking the next physical step — because it might land you closer to the goal for free.)
- Pushing teleportation to the front ensures we explore cheaper (better) paths first, maintaining the optimality of the BFS.
- Continue BFS until you reach the bottom-right cell or all possibilities are exhausted.
**Complexity**

- **Time complexity**:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- O(m * n *K): Each cell is visited at most once.
-  Where K is the total number of teleport positions (at most 26 * m * n in theory, but practically much lower).
- **Overall: O(m * n)**

- **Space complexity**:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- O(m * n) for:
    - `dist` matrix to store distances.
    - BFS deque.
- O(26 * k) for the teleportation map `mp`, where `k` is the average number of positions per portal letter.
- **Overall: O(m * n)**

_Explanation source: [original post](https://leetcode.com/problems/grid-teleportation-traversal/solutions/6755199/)_

```java
import java.util.*;

public class Solution3552_GridTeleportationTraversal_Approach2 {
    private final int[][] d4 = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public int minMoves(String[] matrix) {
        int m = matrix.length;
        if (m == 0) return -1;
        int n = matrix[0].length();

        Map<Character, List<int[]>> mp = new HashMap<>();
        for (int i = 0; i < m; ++i) {
            String row = matrix[i];
            for (int j = 0; j < n; ++j) {
                char c = row.charAt(j);
                if (Character.isUpperCase(c)) {
                    mp.computeIfAbsent(c, k -> new ArrayList<>()).add(new int[]{i, j});
                }
            }
        }

        return solve(0, 0, matrix, mp);
    }

    private int solve(int sx, int sy, String[] grid, Map<Character, List<int[]>> mp) {
        int m = grid.length, n = grid[0].length();
        int[][] dist = new int[m][n];
        for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);
        boolean[] used = new boolean[26];
        Deque<int[]> dq = new ArrayDeque<>();

        dist[sx][sy] = 0;
        dq.offerFirst(new int[]{sx, sy});

        while (!dq.isEmpty()) {
            int[] pos = dq.pollFirst();
            int x = pos[0], y = pos[1];
            int d = dist[x][y];
            char c = grid[x].charAt(y);

            if (Character.isUpperCase(c) && !used[c - 'A']) {
                used[c - 'A'] = true;
                for (int[] p : mp.get(c)) {
                    int nx = p[0], ny = p[1];
                    if (dist[nx][ny] > d) {
                        dist[nx][ny] = d;
                        dq.offerFirst(new int[]{nx, ny});
                    }
                }
            }

            for (int[] dir : d4) {
                int nx = x + dir[0], ny = y + dir[1];
                if (nx < 0 || nx >= m || ny < 0 || ny >= n) continue;
                if (grid[nx].charAt(ny) == '#') continue;
                if (dist[nx][ny] > d + 1) {
                    dist[nx][ny] = d + 1;
                    dq.offerLast(new int[]{nx, ny});
                }
            }
        }

        return dist[m - 1][n - 1] == Integer.MAX_VALUE ? -1 : dist[m - 1][n - 1];
    }
}
```

### 💡 Approach 3: BFS + Deque — [`Solution3552_GridTeleportationTraversal_Approach3.java`](./Solution3552_GridTeleportationTraversal_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity:

        O(N*M)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:

        O(N*M)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/grid-teleportation-traversal/solutions/6755017/)_

```java
import java.util.*;

public class Solution3552_GridTeleportationTraversal_Approach3 {

    int solve(char[][] mat, List<int[]>[] pos) {
        int n = mat.length, m = mat[0].length;
        if (mat[0][0] == '#' || mat[n-1][m-1] == '#')
            return -1;

        int[][] dist = new int[n][m];
        for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);

        boolean[] used = new boolean[26];
        Deque<int[]> q = new ArrayDeque<>();
        dist[0][0] = 0;
        q.addFirst(new int[]{0, 0});

        int[][] dirs = {{-1,0},{1,0},{0,-1},{0,1}};
        while (!q.isEmpty()) {
            int[] cur = q.pollFirst();
            int x = cur[0], y = cur[1];
            int d = dist[x][y];
            if (x == n-1 && y == m-1) 
                return d;

            char c = mat[x][y];
            if (c >= 'A' && c <= 'Z') {
                int idx = c - 'A';
                if (!used[idx]) {
                    used[idx] = true;
                    for (int[] p : pos[idx]) {
                        int px = p[0], py = p[1];
                        if (d < dist[px][py]) {
                            dist[px][py] = d;
                            q.addFirst(new int[]{px, py});
                        }
                    }
                }
            }

            for (int[] dir : dirs) {
                int newX = x + dir[0], newY = y + dir[1];
                if (newX >= 0 && newX< n && newY >= 0 && newY < m
                    && mat[newX][newY] != '#' && d + 1 < dist[newX][newY]) {
                    dist[newX][newY] = d + 1;
                    q.addLast(new int[]{newX, newY});
                }
            }
        }
        return -1;
    }
    
    public int minMoves(String[] matrix) {
        int n = matrix.length, m = matrix[0].length();
    
        List<int[]>[] pos = new List[26];
        char[][] mat = new char[n][m];
        for (int i = 0; i < 26; i++) pos[i] = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            mat[i]= matrix[i].toCharArray();
            for (int j = 0; j < m; j++) {
                char c = mat[i][j];
                if (c >= 'A' && c <= 'Z') {
                    pos[c - 'A'].add(new int[]{i, j});
                }
            }
        }
        return solve(mat, pos);
    }

    
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3552_GridTeleportationTraversal_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3552_grid_teleportation_traversal/java/Solution3552_GridTeleportationTraversal_Approach1Test.java)
- [`Solution3552_GridTeleportationTraversal_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3552_grid_teleportation_traversal/java/Solution3552_GridTeleportationTraversal_Approach2Test.java)
- [`Solution3552_GridTeleportationTraversal_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_3552_grid_teleportation_traversal/java/Solution3552_GridTeleportationTraversal_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
