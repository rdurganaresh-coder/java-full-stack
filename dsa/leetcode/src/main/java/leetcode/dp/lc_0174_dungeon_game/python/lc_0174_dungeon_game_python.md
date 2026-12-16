[← Back to Dynamic Programming](../../README.md)

# 🧩 #174 — Dungeon Game (Python)

## 📖 Problem Statement

The demons had captured the princess and imprisoned her in **the bottom-right corner** of a `dungeon`. The `dungeon` consists of `m x n` rooms laid out in a 2D grid. Our valiant knight was initially positioned in **the top-left room** and must fight his way through `dungeon` to rescue the princess.

The knight has an initial health point represented by a positive integer. If at any point his health point drops to `0` or below, he dies immediately.

Some of the rooms are guarded by demons (represented by negative integers), so the knight loses health upon entering these rooms; other rooms are either empty (represented as 0) or contain magic orbs that increase the knight's health (represented by positive integers).

To reach the princess as quickly as possible, the knight decides to move only **rightward** or **downward** in each step.

Return _the knight's minimum initial health so that he can rescue the princess_.

**Note** that any room can contain threats or power-ups, even the first room the knight enters and the bottom-right room where the princess is imprisoned.

**Example 1:**

![](../java/images/lc_0174_dungeon_game_img1.jpg)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution0174_DungeonGame_Approach1_test.py`](../../../../../../test/python/dp/lc_0174_dungeon_game/Solution0174_DungeonGame_Approach1_test.py) · [`Solution0174_DungeonGame_Approach2_test.py`](../../../../../../test/python/dp/lc_0174_dungeon_game/Solution0174_DungeonGame_Approach2_test.py) · [`Solution0174_DungeonGame_Approach3_test.py`](../../../../../../test/python/dp/lc_0174_dungeon_game/Solution0174_DungeonGame_Approach3_test.py)

### 🐍 Python 1: ✅🔥Detailed Dry Run with Diagram ||✅Beginner-Friendly 🔥|| Memoization ||Step-by-Step Solution ✅ || — [`Solution0174_DungeonGame_Approach1.py`](./Solution0174_DungeonGame_Approach1.py)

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

```python
class Solution0174_DungeonGame_Approach1:
    def solve(self, i, j, dungeon, dp):
        m, n = len(dungeon), len(dungeon[0])

        # Base case: Bottom-right cell (princess's room)
        if i == m - 1 and j == n - 1:
            return max(1, 1 - dungeon[i][j])

        # If out of bounds
        if i >= m or j >= n:
            return float('inf')

        # If the value is already calculated
        if dp[i][j] != -1:
            return dp[i][j]

        # Recursive calculation for the minimum health needed
        right = self.solve(i, j + 1, dungeon, dp)
        down = self.solve(i + 1, j, dungeon, dp)

        # The knight needs at least 1 health point to survive
        min_health = min(right, down) - dungeon[i][j]
        dp[i][j] = max(1, min_health)

        return dp[i][j]

    def calculateMinimumHP(self, dungeon):
        m, n = len(dungeon), len(dungeon[0])

        # Create a memoization table initialized with -1
        dp = [[-1] * n for _ in range(m)]

        # Start from the top-left cell
        return self.solve(0, 0, dungeon, dp)
```

### 🐍 Python 2: ✅ 🔥 Python3 || ⚡easy solution — [`Solution0174_DungeonGame_Approach2.py`](./Solution0174_DungeonGame_Approach2.py)

```python
from typing import List

class Solution0174_DungeonGame_Approach2:
    def calculateMinimumHP(self, dungeon: List[List[int]]) -> int:

        rows, cols = len(dungeon), len(dungeon[0])

        dp = [[0] * cols for _ in range(rows)]
        dp[-1][-1] = max(1, 1 - dungeon[-1][-1])

        for i in range(rows - 2, -1, -1):
            dp[i][-1] = max(1, dp[i + 1][-1] - dungeon[i][-1])

        for j in range(cols - 2, -1, -1):
            dp[-1][j] = max(1, dp[-1][j + 1] - dungeon[-1][j])

        for i in range(rows - 2, -1, -1):
            for j in range(cols - 2, -1, -1):
                min_health_needed = min(dp[i + 1][j], dp[i][j + 1])
                dp[i][j] = max(1, min_health_needed - dungeon[i][j])
        return dp[0][0]
```

### 🐍 Python 3: Dynamic Programming (Bottom-Up) — [`Solution0174_DungeonGame_Approach3.py`](./Solution0174_DungeonGame_Approach3.py)

#### 📝 Explanation

**Intuition**

Instead of tracking the knight's health from the start, we reverse the thinking.
We compute the minimum health required to enter each cell such that the knight can still reach the princess without dying.

At every step, the knight can only move right or down, so we choose the path that requires the least initial health.

**Approach**

We use bottom-up dynamic programming starting from the bottom-right cell.

Let dp[r][c] be the minimum health needed before entering cell (r, c).

Transition:

From (r, c) we can go either right (r, c+1) or down (r+1, c)
We pick the better option:

We use max(1, ...) because health must always be at least 1.

To simplify boundary conditions, we create a DP table of size (m+1) x (n+1) initialized with infinity, and set:

This allows uniform computation without extra checks.

**Complexity**

- Time complexity:
$$O(m \times n)$$

- Space complexity:
$$O(m \times n)$$

_Explanation source: [original post](https://leetcode.com/problems/dungeon-game/solutions/8119176/)_

```python
class Solution0174_DungeonGame_Approach3:
    def calculateMinimumHP(self, dungeon: List[List[int]]) -> int:
        rows, cols = len(dungeon), len(dungeon[0])

        dp = [[float("inf")] * (cols + 1) for _ in range(rows + 1)]

        dp[rows][cols - 1] = 1
        dp[rows - 1][cols] = 1

        for r in range(rows - 1, -1, -1):
            for c in range(cols - 1, -1, -1):
                need = min(dp[r + 1][c], dp[r][c + 1]) - dungeon[r][c]
                dp[r][c] = max(1, need)

        return dp[0][0]
```
