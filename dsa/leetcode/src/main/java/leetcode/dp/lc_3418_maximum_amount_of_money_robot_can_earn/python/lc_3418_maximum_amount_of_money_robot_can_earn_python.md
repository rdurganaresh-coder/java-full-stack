[← Back to Dynamic Programming](../../README.md)

# 🧩 #3418 — Maximum Amount of Money Robot Can Earn (Python)

## 📖 Problem Statement

You are given an `m x n` grid. A robot starts at the top-left corner of the grid `(0, 0)` and wants to reach the bottom-right corner `(m - 1, n - 1)`. The robot can move either right or down at any point in time.

The grid contains a value `coins[i][j]` in each cell:

  * If `coins[i][j] >= 0`, the robot gains that many coins.
  * If `coins[i][j] < 0`, the robot encounters a robber, and the robber steals the **absolute** value of `coins[i][j]` coins.



The robot has a special ability to **neutralize robbers** in at most **2 cells** on its path, preventing them from stealing coins in those cells.

**Note:** The robot's total coins can be negative.

Return the **maximum** profit the robot can gain on the route.

**Example 1:**

**Input:** coins = [[0,1,-1],[1,-2,3],[2,-3,4]]

**Output:** 8

**Explanation:**

An optimal path for maximum coins is:

  1. Start at `(0, 0)` with `0` coins (total coins = `0`).
  2. Move to `(0, 1)`, gaining `1` coin (total coins = `0 + 1 = 1`).
  3. Move to `(1, 1)`, where there's a robber stealing `2` coins. The robot uses one neutralization here, avoiding the robbery (total coins = `1`).
  4. Move to `(1, 2)`, gaining `3` coins (total coins = `1 + 3 = 4`).
  5. Move to `(2, 2)`, gaining `4` coins (total coins = `4 + 4 = 8`).



**Example 2:**

**Input:** coins = [[10,10,10],[10,10,10]]

**Output:** 40

**Explanation:**

An optimal path for maximum coins is:

  1. Start at `(0, 0)` with `10` coins (total coins = `10`).
  2. Move to `(0, 1)`, gaining `10` coins (total coins = `10 + 10 = 20`).
  3. Move to `(0, 2)`, gaining another `10` coins (total coins = `20 + 10 = 30`).
  4. Move to `(1, 2)`, gaining the final `10` coins (total coins = `30 + 10 = 40`).



**Constraints:**

  * `m == coins.length`
  * `n == coins[i].length`
  * `1 <= m, n <= 500`
  * `-1000 <= coins[i][j] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach1_test.py`](../../../../../../test/python/dp/lc_3418_maximum_amount_of_money_robot_can_earn/Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach1_test.py) · [`Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2_test.py`](../../../../../../test/python/dp/lc_3418_maximum_amount_of_money_robot_can_earn/Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2_test.py) · [`Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3_test.py`](../../../../../../test/python/dp/lc_3418_maximum_amount_of_money_robot_can_earn/Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach1.py`](./Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach1.py)

```python
class Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach1:
    def maximumAmount(self, coins: List[List[int]]) -> int:
        m, n = len(coins), len(coins[0])
        memo = [[[-inf] * 3 for _ in range(n)] for _ in range(m)]

        def dfs(i: int, j: int, k: int) -> int:
            if i >= m or j >= n:
                return -inf

            x = coins[i][j]
            # arrive at the destination
            if i == m - 1 and j == n - 1:
                return max(0, x) if k > 0 else x

            if memo[i][j][k] != -inf:
                return memo[i][j][k]

            # not neutralize
            res = max(dfs(i + 1, j, k), dfs(i, j + 1, k)) + x
            if k > 0 and x < 0:
                # neutralize
                res = max(res, dfs(i + 1, j, k - 1), dfs(i, j + 1, k - 1))

            memo[i][j][k] = res
            return res

        return dfs(0, 0, 2)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2.py`](./Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2.py)

```python
class Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2:
    def maximumAmount(self, coins: List[List[int]]) -> int:
        m, n = len(coins), len(coins[0])
        dp = [[[-inf] * 3 for _ in range(n)] for _ in range(m)]

        dp[0][0][0] = coins[0][0]
        for k in range(1, 3):
            dp[0][0][k] = max(coins[0][0], 0)

        for j in range(1, n):
            dp[0][j][0] = dp[0][j - 1][0] + coins[0][j]
            x = max(coins[0][j], 0)
            for k in range(1, 3):
                dp[0][j][k] = max(
                    dp[0][j - 1][k] + coins[0][j], dp[0][j - 1][k - 1] + x
                )

        for i in range(1, m):
            dp[i][0][0] = dp[i - 1][0][0] + coins[i][0]
            x = max(coins[i][0], 0)
            for k in range(1, 3):
                dp[i][0][k] = max(
                    dp[i - 1][0][k] + coins[i][0], dp[i - 1][0][k - 1] + x
                )

        for i in range(1, m):
            for j in range(1, n):
                x = coins[i][j]
                dp[i][j][2] = max(
                    dp[i - 1][j][2] + x,
                    dp[i][j - 1][2] + x,
                    dp[i - 1][j][1],
                    dp[i][j - 1][1],
                )
                dp[i][j][1] = max(
                    dp[i - 1][j][1] + x,
                    dp[i][j - 1][1] + x,
                    dp[i - 1][j][0],
                    dp[i][j - 1][0],
                )
                dp[i][j][0] = max(dp[i - 1][j][0], dp[i][j - 1][0]) + x

        return dp[m - 1][n - 1][2]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3.py`](./Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3.py)

```python
class Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3:
    def maximumAmount(self, coins: List[List[int]]) -> int:
        n = len(coins[0])
        dp = [[-inf] * 3 for _ in range(n + 1)]

        dp[1] = [0] * 3
        for row in coins:
            for j, x in enumerate(row):
                dp[j + 1][2] = max(
                    dp[j][2] + x, dp[j + 1][2] + x, dp[j][1], dp[j + 1][1]
                )
                dp[j + 1][1] = max(
                    dp[j][1] + x, dp[j + 1][1] + x, dp[j][0], dp[j + 1][0]
                )
                dp[j + 1][0] = max(dp[j][0], dp[j + 1][0]) + x

        return dp[n][2]
```
