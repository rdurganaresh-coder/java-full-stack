<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3459 — Length of Longest V-Shaped Diagonal Segment

### *Dynamic Programming · Array, Dynamic Programming, Memoization, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3459** | 🔴 Hard | Array, Dynamic Programming, Memoization, Matrix | [`Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1.java`](./Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1.java) · [`Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2.java`](./Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2.java) · [`Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach3.java`](./Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach3.java) | [Open Problem](https://leetcode.com/problems/length-of-longest-v-shaped-diagonal-segment/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer matrix `grid` of size `n x m`, where each element is either `0`, `1`, or `2`.

A **V-shaped diagonal segment** is defined as:

  * The segment starts with `1`.
  * The subsequent elements follow this infinite sequence: `2, 0, 2, 0, ...`.
  * The segment: 
    * Starts **along** a diagonal direction (top-left to bottom-right, bottom-right to top-left, top-right to bottom-left, or bottom-left to top-right).
    * Continues the**sequence** in the same diagonal direction.
    * Makes**at most one clockwise 90-degree****turn** to another diagonal direction while **maintaining** the sequence.



Return the **length** of the **longest** **V-shaped diagonal segment**. If no valid segment _exists_ , return 0.

**Example 1:**

**Input:** grid = [[2,2,1,2,2],[2,0,2,2,0],[2,0,1,1,0],[1,0,2,2,2],[2,0,0,2,2]]

**Output:** 5

**Explanation:**

![](./images/lc_3459_length_of_longest_v_shaped_diagonal_segment_img1.jpg)

The longest V-shaped diagonal segment has a length of 5 and follows these coordinates: `(0,2) → (1,3) → (2,4)`, takes a **90-degree clockwise turn** at `(2,4)`, and continues as `(3,3) → (4,2)`.

**Example 2:**

**Input:** grid = [[2,2,2,2,2],[2,0,2,2,0],[2,0,1,1,0],[1,0,2,2,2],[2,0,0,2,2]]

**Output:** 4

**Explanation:**

**![](./images/lc_3459_length_of_longest_v_shaped_diagonal_segment_img2.jpg)**

The longest V-shaped diagonal segment has a length of 4 and follows these coordinates: `(2,3) → (3,2)`, takes a **90-degree clockwise turn** at `(3,2)`, and continues as `(2,1) → (1,0)`.

**Example 3:**

**Input:** grid = [[1,2,2,2,2],[2,2,2,2,0],[2,0,0,0,0],[0,0,2,2,2],[2,0,0,2,0]]

**Output:** 5

**Explanation:**

**![](./images/lc_3459_length_of_longest_v_shaped_diagonal_segment_img3.jpg)**

The longest V-shaped diagonal segment has a length of 5 and follows these coordinates: `(0,0) → (1,1) → (2,2) → (3,3) → (4,4)`.

**Example 4:**

**Input:** grid = [[1]]

**Output:** 1

**Explanation:**

The longest V-shaped diagonal segment has a length of 1 and follows these coordinates: `(0,0)`.

**Constraints:**

  * `n == grid.length`
  * `m == grid[i].length`
  * `1 <= n, m <= 500`
  * `grid[i][j]` is either `0`, `1` or `2`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1.java`](./Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1.java)

```java
import java.util.*;

public class Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1 {

    private static final int[][] DIRS = {
        { 1, 1 },
        { 1, -1 },
        { -1, -1 },
        { -1, 1 },
    };
    private int[][][][] memo;
    private int[][] grid;
    private int m, n;

    public int lenOfVDiagonal(int[][] grid) {
        this.grid = grid;
        this.m = grid.length;
        this.n = grid[0].length;
        this.memo = new int[m][n][4][2];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < 4; k++) {
                    Arrays.fill(memo[i][j][k], -1);
                }
            }
        }

        int res = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    for (int direction = 0; direction < 4; direction++) {
                        res = Math.max(res, dfs(i, j, direction, true, 2) + 1);
                    }
                }
            }
        }
        return res;
    }

    private int dfs(int cx, int cy, int direction, boolean turn, int target) {
        int nx = cx + DIRS[direction][0];
        int ny = cy + DIRS[direction][1];
        /* If it goes beyond the boundary or the next node's value is not the target value, then return */
        if (nx < 0 || ny < 0 || nx >= m || ny >= n || grid[nx][ny] != target) {
            return 0;
        }

        int turnInt = turn ? 1 : 0;
        if (memo[nx][ny][direction][turnInt] != -1) {
            return memo[nx][ny][direction][turnInt];
        }

        /* Continue walking in the original direction. */
        int maxStep = dfs(nx, ny, direction, turn, 2 - target);
        if (turn) {
            /* Clockwise rotate 90 degrees turn */
            maxStep = Math.max(
                maxStep,
                dfs(nx, ny, (direction + 1) % 4, false, 2 - target)
            );
        }
        memo[nx][ny][direction][turnInt] = maxStep + 1;
        return maxStep + 1;
    }
}
```

### 💡 Approach 2: Longest V-Shaped Diagonal Path in Segment | Most Efficient | Beat 100% | Java | Python | C++ | Rust — [`Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2.java`](./Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We want to find the longest "V-shaped" diagonal path in a grid.

- A valid path alternates between 1 and 2.

- It must move diagonally (↘️, ↙️, ↖️, ↗️).

- At most one turn is allowed (making the “V” shape).

- The goal is to maximize the path length.

**Problem Explanation**

We are given an n × m grid filled with numbers 0, 1, or 2.
We want to find the longest V-shaped diagonal path that:

1. Starts with 1.

2. Follows the repeating sequence:

  > 1 → 2 → 0 → 2 → 0 → ...

3. Moves along a diagonal direction:

- ↘ (down-right)

- ↙ (down-left)

- ↖ (up-left)

- ↗ (up-right)

4. Can make at most one 90° clockwise turn into another diagonal direction.
(That’s what creates the V shape).
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Start from each cell (i, j) that has value 1.

2. Try all 4 diagonal directions as starting directions.

- ↘️, ↙️, ↖️, ↗️

3. Use DFS with memoization:

- Move to the next cell in the current diagonal direction.

- Alternate between 1 → 2 → 1 → 2 ....

- If a turn is available (canTurn = 1), allow exactly one change of direction.

4. Store results in memo[i][j][mask] where:

- i, j → position

- mask = (direction << 1) | canTurn (compressed state)

5. Track the maximum path length.
**Complexity**

- Time complexity: O(m * n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(m * n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/length-of-longest-v-shaped-diagonal-segment/solutions/7126195/)_

```java
import java.util.*;

/**
Time Complexity: O(mn)
Space Complexity: O(mn)
 */
public class Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2 {
    private static final int[][] DIRS = { { 1, 1 }, { 1, -1 }, { -1, -1 }, { -1, 1 } };

    public int lenOfVDiagonal(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        // Too many dimensions affect efficiency, so compress k and canTurn into one int
        int[][][] memo = new int[m][n][1 << 3];
        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] != 1) {
                    continue;
                }
                int[] maxs = { m - i, j + 1, i + 1, n - j }; //Theoretical maximum (go to the boundary)
                for (int k = 0; k < 4; k++) { // Enumerate starting direction
                    // Optimization 1: If the theoretical maximum does not exceed ans, skip recursion
                    if (maxs[k] > ans) { 
                        ans = Math.max(ans, dfs(i, j, k, 1, 2, grid, memo) + 1);
                    }
                }
            }
        }
        return ans;
    }

    private int dfs(int i, int j, int k, int canTurn, int target, int[][] grid, int[][][] memo) {
        i += DIRS[k][0];
        j += DIRS[k][1];
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[i].length || grid[i][j] != target) {
            return 0;
        }
        int mask = k << 1 | canTurn;
        if (memo[i][j][mask] > 0) {
            return memo[i][j][mask];
        }
        int res = dfs(i, j, k, canTurn, 2 - target, grid, memo);
        if (canTurn == 1) {
            int[] maxs = { grid.length - i - 1, j, i, grid[i].length - j - 1 }; // Theoretical maximum (go to the boundary)
            k = (k + 1) % 4;
            // Optimization 2: If the theoretical maximum does not exceed res, skip recursion
            if (maxs[k] > res) {
                res = Math.max(res, dfs(i, j, k, 0, 2 - target, grid, memo));
            }
        }
        return memo[i][j][mask] = res + 1;
    }
}
```

### 💡 Approach 3: 98% Beats | ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations — [`Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach3.java`](./Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**The Code!** 🕵️‍♂️**

---

**Time and Space Complexity** ⚡**

*   **Time Complexity: O(m * n)**

*   **Space Complexity: O(m * n)**

---

**The Overall Actions** 🧱**

1.  **Preparation:** Set up the map dimensions, initialize `memo` (our memory) to all zeros, and set `maxLength` to 0. Define the four possible diagonal directions.
2.  **Scan the Map:** Go through every cell `(i, j)` of the `grid`.
3.  **Find a Start:** If a cell `grid[i][j]` contains a `1`, it's a potential start of a V-shape.
4.  **Explore from Start:** From this `1`, try starting a DFS exploration in each of the 4 possible diagonal directions.
5.  **DFS Exploration:** The `dfs` function does the heavy lifting:
    *   It moves one step in the current direction.
    *   **Base Cases:** If it goes out of bounds or finds the wrong number, it stops that path.
    *   **Memoization:** If it's visited this exact state (cell + direction + turn status) before, it uses the stored result.
    *   **Recursive Steps:**
        *   It explores continuing in the **same direction**, looking for the next number in the `2, 0, 2, 0...` sequence.
        *   If a turn is still allowed, it also explores making a **90-degree clockwise turn** and continuing the sequence in the new direction.
    *   It returns the maximum length it found from its current state.
6.  **Update Maximum:** The main loop takes the result from DFS (adding 1 for the starting `1`) and updates `maxLength` if this path is longer.
7.  **Return Result:** After checking all possible starts and paths, `maxLength` holds the answer.

_Explanation source: [original post](https://leetcode.com/problems/length-of-longest-v-shaped-diagonal-segment/solutions/7127220/)_

```java
import java.util.*;

public class Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach3 {

    // DIRS: These are the four possible diagonal directions we can move.
    // The order is important! It dictates how we find the next direction after a turn.
    // If we are currently moving in direction k, the next direction after a 90-degree clockwise turn is (k + 1) % 4.
    // Example: If we are moving down-right (k=0), a turn leads us up-right (k=1).
    private static final int[][] DIRS = {{1, 1}, {1, -1}, {-1, -1}, {-1, 1}}; // {dr, dc} -> {change in row, change in column}

    /**
     * The main function that finds the longest V-shaped diagonal segment.
     *
     * @param grid The 2D map with 0s, 1s, and 2s.
     * @return The length of the longest V-shaped diagonal segment.
     */
    public int lenOfVDiagonal(int[][] grid) {
        int m = grid.length;      // Total number of rows on the map.
        int n = grid[0].length;   // Total number of columns on the map.

        // memo[i][j][state]: This is our "memory". It stores the result of a DFS call
        // starting at cell (i, j) with a specific 'state'.
        // The 'state' is a clever way to encode two things:
        // 1. The current direction of movement (k: 0 to 3).
        // 2. Whether we are still allowed to make a turn (canTurn: 0 or 1).
        // We pack these into a single integer 'mask' using bitwise operations.
        // 'k << 1' shifts the direction bits, and '| canTurn' adds the turn flag.
        // So, memo[i][j][(k << 1) | canTurn] stores the max length from this state.
        int[][][] memo = new int[m][n][8]; // 8 states: 4 directions * 2 possibilities for canTurn.

        int maxLen = 0; // This variable will keep track of the longest V-shape we find.

        // We need to start our search from every cell that contains a '1',
        // as '1' is the mandatory starting point of a V-shape.
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // If the current cell is not a '1', it can't be the start of our V-shape, so we skip it.
                if (grid[i][j] != 1) {
                    continue;
                }

                // If we found a '1', it's a potential starting point.
                // From this '1', we can potentially start moving in any of the 4 diagonal directions.
                for (int k = 0; k < 4; k++) {
                    // We call our DFS helper function to explore paths starting from (i, j)
                    // in direction 'k'.
                    // Initial state:
                    // - (i, j): Starting cell.
                    // - k: The initial direction (0 to 3).
                    // - canTurn: 1 (we are allowed to make a turn initially).
                    // - target: 2 (the value we expect immediately after '1').
                    // - grid: The map.
                    // - memo: Our memory array.
                    
                    // The DFS returns the length of the path *after* the starting '1'.
                    // So, we add 1 to include the starting '1' itself.
                    // We update maxLen if this path is longer than any we've found so far.
                    maxLen = Math.max(maxLen, dfs(i, j, k, 1, 2, grid, memo) + 1);
                }
            }
        }
        return maxLen; // Finally, return the longest V-shape found.
    }

    /**
     * The recursive Depth-First Search function.
     * It explores paths starting from (i, j) in direction 'dir', looking for 'target' value,
     * and considering if a turn is allowed.
     *
     * @param i Current row.
     * @param j Current column.
     * @param dir Current direction index (0-3 in DIRS array).
     * @param canTurn Flag: 1 if a turn is allowed, 0 if not.
     * @param target The value we expect to find in the next cell (either 0 or 2).
     * @param grid The treasure map.
     * @param memo The memoization table to store computed results.
     * @return The maximum length of the V-shaped path starting from (i, j) with the given state.
     */
    private int dfs(int i, int j, int dir, int canTurn, int target, int[][] grid, int[][][] memo) {
        // Calculate the coordinates of the next cell based on the current direction.
        i += DIRS[dir][0]; // Move to the next row.
        j += DIRS[dir][1]; // Move to the next column.

        // --- Base Cases (When to stop exploring this path) ---
        // 1. Check if we've gone out of bounds of the grid.
        // 2. Check if the value in the next cell is NOT what we are looking for ('target').
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[i].length || grid[i][j] != target) {
            return 0; // If any of these conditions are met, this path ends here. Return 0 length for this step.
        }

        // --- Memoization: Have we been here with this state before? ---
        // We create a 'state' integer by combining the current direction ('dir') and the 'canTurn' flag.
        // 'dir << 1' shifts the direction bits to the left (e.g., 00 becomes 000, 01 becomes 010).
        // '| canTurn' combines this with the turn flag (0 or 1).
        // This gives us a unique identifier for our current situation (position + direction + turn status).
        int state = (dir << 1) | canTurn;
        // If we've already computed the result for this (i, j, state), we just return it from the memo table.
        if (memo[i][j][state] != 0) {
            return memo[i][j][state]; // Return the cached result.
        }

        // --- Recursive Steps: Explore possibilities ---
        // We found the 'target' value at (i, j)! Now we need to see how far we can go from here.

        // Possibility 1: Continue in the SAME direction ('dir').
        // We need to look for the NEXT value in the sequence (0 if target was 2, or 2 if target was 0).
        // We call dfs recursively for the next step in the same direction.
        // 'canTurn' remains the same because we haven't used our turn yet.
        int res = dfs(i, j, dir, canTurn, 2 - target, grid, memo); // Note: 2 - target cleverly switches between 0 and 2.

        // Possibility 2: Make a TURN (if we are allowed to).
        // If 'canTurn' is 1, it means we haven't used our turn yet.
        if (canTurn == 1) {
            // Find the next direction after a 90-degree clockwise turn.
            // If current direction index is 'dir', the next one is '(dir + 1) % 4'.
            int nextDir = (dir + 1) % 4;

            // Now, we explore the path starting from the current cell (i, j) BUT in the NEW direction ('nextDir').
            // We are still looking for the SAME 'target' value in the next step.
            // Crucially, 'canTurn' becomes 0 because we have now used our one allowed turn.
            res = Math.max(res, dfs(i, j, nextDir, 0, 2 - target, grid, memo));
        }

        // --- Memoization & Return ---
        // We've explored both possibilities (continue straight or turn and continue).
        // 'res' now holds the maximum length from the NEXT step onwards.
        // To get the total length *including* the current cell (i, j), we add 1.
        // We store this result in our memo table for future use and then return it.
        return memo[i][j][state] = res + 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3459_length_of_longest_v_shaped_diagonal_segment/java/Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1Test.java)
- [`Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3459_length_of_longest_v_shaped_diagonal_segment/java/Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2Test.java)
- [`Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3459_length_of_longest_v_shaped_diagonal_segment/java/Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
