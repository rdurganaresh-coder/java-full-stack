<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #174 — Dungeon Game

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#174** | 🔴 Hard | Array, Dynamic Programming, Matrix | [`Solution0174_DungeonGame.java`](./Solution0174_DungeonGame.java) | [Open Problem](https://leetcode.com/problems/dungeon-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The demons had captured the princess and imprisoned her in **the bottom-right corner** of a `dungeon`. The `dungeon` consists of `m x n` rooms laid out in a 2D grid. Our valiant knight was initially positioned in **the top-left room** and must fight his way through `dungeon` to rescue the princess.

The knight has an initial health point represented by a positive integer. If at any point his health point drops to `0` or below, he dies immediately.

Some of the rooms are guarded by demons (represented by negative integers), so the knight loses health upon entering these rooms; other rooms are either empty (represented as 0) or contain magic orbs that increase the knight's health (represented by positive integers).

To reach the princess as quickly as possible, the knight decides to move only **rightward** or **downward** in each step.

Return _the knight's minimum initial health so that he can rescue the princess_.

**Note** that any room can contain threats or power-ups, even the first room the knight enters and the bottom-right room where the princess is imprisoned.

**Example 1:**

![](./images/lc_0174_dungeon_game_img1.jpg)
    
    
    **Input:** dungeon = [[-2,-3,3],[-5,-10,1],[10,30,-5]]
    **Output:** 7
    **Explanation:** The initial health of the knight must be at least 7 if he follows the optimal path: RIGHT-> RIGHT -> DOWN -> DOWN.
    

**Example 2:**
    
    
    **Input:** dungeon = [[0]]
    **Output:** 1
    

**Constraints:**

  * `m == dungeon.length`
  * `n == dungeon[i].length`
  * `1 <= m, n <= 200`
  * `-1000 <= dungeon[i][j] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅🔥Detailed Dry Run with Diagram ||✅Beginner-Friendly 🔥|| Memoization ||Step-by-Step Solution ✅ || — [`Solution0174_DungeonGame.java`](./Solution0174_DungeonGame.java)

#### 📝 Explanation

**Intuition**

The problem is asking for the minimum initial health required to save the princess while navigating through a dungeon represented as a 2D grid. Each cell in the grid may contain positive or negative values that affect the knight's health, and the knight can only move right or down. The idea is to use dynamic programming (DP) to calculate the minimum health needed to reach the bottom-right corner (princess's room) from the top-left corner, considering all obstacles (health loss or gain) along the way.

We work backwards, starting from the bottom-right corner, where the knight needs at least 1 health point to survive. For each cell, the knight needs enough health to move to the next cell without dying. The key idea is to keep track of the minimum health required to reach the destination and recursively compute this value for each cell, ensuring that we avoid re-calculating already solved subproblems.

**Complexity**

- **Time complexity**: $$O(m \times n)$$, where `m` is the number of rows and `n` is the number of columns in the dungeon grid. Each cell is visited once, and the solution is computed in constant time for each cell.

- **Space complexity**: $$O(m \times n)$$, where `m` is the number of rows and `n` is the number of columns. We use a memoization table `dp` of size `m x n` to store the computed minimum health values.

**Recursive Function: `solve(i, j)`**

**Overview**

* **Inputs**:
    * `i, j`: Current cell position.
    * `dungeon`: The grid with health values.
    * `dp`: Memoization table to store results of previously solved subproblems.
    * `indent`: Used for debugging to simulate the tree diagram.
* **Base Case**:
    * If the knight reaches the **princess's room** `(m-1, n-1)`, compute the health required:

      `health required = max(1, 1 - dungeon[i][j])`

      (Knight needs at least 1 health to survive).
* **Recursive Case**:
    * Compute the **minimum health needed** for the knight to survive if he moves **right** or **down**:

      `
      min health needed = min(solve(i, j+1), solve}(i+1, j)) - dungeon[i][j]
      `

      If this value is less than 1, adjust it to **1** because the knight needs at least 1 health to survive.
* **Memoization**:
    * Store the result in `dp[i][j]` to avoid recomputation.

---

**Dry Run Example**

**Input: `dungeon = [[-2, -3, 3], [-5, -10, 1], [10, 30, -5]]`**

**Step-by-Step Dry Run**

We start at `(0,0)` and recursively compute the minimum health needed at each step. Below is the process:

---

**Step 1: Start at `(0,0)`**

* Call `solve(0, 0)`.
* Compute the health needed for the **next steps**:
    * Rightward: `solve(0,1)`
    * Downward: `solve(1,0)`

---

**Step 2: Solve for `(0,1)`**

* Call `solve(0, 1)`.
* Compute the health needed:
    * Rightward: `solve(0,2)`
    * Downward: `solve(1,1)`

---

**Step 3: Solve for `(0,2)` (Rightmost Column)**

* Call `solve(0, 2)`.
* Compute the health needed:
    * Rightward: **Out of bounds**, return `INT_MAX`.
    * Downward: `solve(1,2)`.

---

**Step 4: Solve for `(1,2)` (Bottom-Right Movement)**

* Call `solve(1, 2)`.
* Compute the health needed:
    * Rightward: **Out of bounds**, return `INT_MAX`.
    * Downward: `solve(2,2)`.

---

**Step 5: Solve for `(2,2)` (Princess's Room)**

* Call `solve(2, 2)`.
* This is the **base case**:
    * Value in the dungeon: `-5`.
    * **Health required**:
      `health required = max(1, 1 - dungeon[i][j]) = max(1, 1 - (-5)) = max(1, 6) = 6`
    * Return `6`.

---

**Step 6: Back to `(1,2)`**

* Now, `solve(2,2)` returned `6`.
* **Health required**:
  `health required = max(1, 6 - dungeon[i][j]) = max(1, 6 - 1) = max(1, 5) = 5`
* Return `5`.

---

**Step 7: Back to `(0,2)`**

* Now, `solve(1,2)` returned `5`.
* **Health required**:
  `health required = max(1, 5 - dungeon[i][j]) = max(1, 5 - 3) = max(1, 2) = 2`
* Return `2`.

---

**Step 8: Solve for `(1,1)`**

* Call `solve(1, 1)`.
* Compute the health needed:
    * Rightward: `solve(1,2)` (already solved, memoized: `5`).
    * Downward: `solve(2,1)`.

---

**Step 9: Solve for `(2,1)`**

* Call `solve(2, 1)`.
* Compute the health needed:
    * Rightward: `solve(2,2)` (already solved, memoized: `6`).
    * Downward: **Out of bounds**, return `INT_MAX`.
* **Health required**:
  `health required = max(1, 6 - dungeon[i][j]) = max(1, 6 - 30) = max(1, -24) = 1`
* Return `1`.

---

**Step 10: Back to `(1,1)`**

* Now, `solve(2,1)` returned `1`.
* **Health required**:
  `health required = max(1, 1 - dungeon[i][j]) = max(1, 1 - (-10)) = max(1, 11) = 11`
* Return `11`.

---

**Step 11: Back to `(0,1)`**

* Now, `solve(1,1)` returned `11`.
* **Health required**:
  `health required = max(1, 11 - dungeon[i][j]) = max(1, 11 - (-3)) = max(1, 14) = 5`
* Return `5`.

---

**Step 12: Solve for `(1,0)`**

* Call `solve(1, 0)`.
* Compute the health needed:
    * Rightward: `solve(1,1)` (already solved, memoized: `11`).
    * Downward: `solve(2,0)`.

---

**Step 13: Solve for `(2,0)`**

* Call `solve(2, 0)`.
* Compute the health needed:
    * Rightward: `solve(2,1)` (already solved, memoized: `1`).
    * Downward: **Out of bounds**, return `INT_MAX`.
* **Health required**:
  `health required = max(1, 1 - dungeon[i][j]) = max(1, 1 - 10) = max(1, -9) = 1`
* Return `1`.

---

**Step 14: Back to `(1,0)`**

* Now, `solve(2,0)` returned `1`.
* **Health required**:
  `health required = max(1, 11 - dungeon[i][j]) = max(1, 1 - (-5)) = max(1, 6) = 6`
* Return `6`.

---

**Step 15: Back to `(0,0)`**

* Now, `solve(1,0)` returned `6`.
* **Health required**:
  `health required = max(1, 6 - dungeon[i][j]) = max(1, 6 - (-2)) = max(1, 8) = 7`
* Return `7`.

---

**Final Output**

The knight needs a minimum initial health of **7**.

**Upvote if you found it helpful.**

**Upvote if you found it helpful.**

**Upvote if you found it helpful.**

_Explanation source: [original post](https://leetcode.com/problems/dungeon-game/solutions/6288826/)_

```java
import java.util.*;

public class Solution0174_DungeonGame {
    public int solve(int i, int j, int[][] dungeon, int[][] dp) {
        int m = dungeon.length;
        int n = dungeon[0].length;

        // Base case: Bottom-right cell (princess's room)
        if (i == m - 1 && j == n - 1) {
            return Math.max(1, 1 - dungeon[i][j]);
        }

        // If out of bounds
        if (i >= m || j >= n) {
            return Integer.MAX_VALUE;
        }

        // If the value is already calculated
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        // Recursive calculation for the minimum health needed
        int right = solve(i, j + 1, dungeon, dp);
        int down = solve(i + 1, j, dungeon, dp);

        // The knight needs at least 1 health point to survive
        int min_health = Math.min(right, down) - dungeon[i][j];
        dp[i][j] = Math.max(1, min_health);

        return dp[i][j];
    }

    public int calculateMinimumHP(int[][] dungeon) {
        int m = dungeon.length;
        int n = dungeon[0].length;

        // Create a memoization table initialized with -1
        int[][] dp = new int[m][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        // Start from the top-left cell
        return solve(0, 0, dungeon, dp);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0174_DungeonGameTest.java`](../../../../../../test/java/leetcode/dp/lc_0174_dungeon_game/java/Solution0174_DungeonGameTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
