<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3418 — Maximum Amount of Money Robot Can Earn

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3418** | 🟡 Medium | Array, Dynamic Programming, Matrix | [`Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach1.java`](./Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach1.java) · [`Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2.java`](./Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2.java) · [`Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3.java`](./Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-amount-of-money-robot-can-earn/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach1.java`](./Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**🧠 DP State**

- We're given 2 moves using which we can neutralize the robbers we encounter atmost 2 times.
- So let's say `dp[i][j][k]`: **Maximum amount** of coins we can collect upon reaching cell `(i, j)` after using **exactly** `k` neutralizations.
---
**💡Approach**

- Let's use the below case to understand the approach  :
- `Input: coins = [[0, 1, -1], [1, 2, 3], [2, -3, 4]]`
- `Output: 8` (The input is not the same as **Test Case 1**)
- Since we can **only move down or right**, let's compute the maximum coins it is possible to collect for each cell and each number of neutralizations used:
**1️⃣ Case 1 : Moved to this cell from the Above (No Neutralizations Used)**

**2️⃣ Case 2 : Moved to this cell from the Above + Used Neutralization**

- As `-3` is a negative value (robber), we can use a neutralization move at this cell.

**3️⃣ Case 3 : Moved to this cell from the Left (No Neutralization Used)**

**4️⃣ Case 4 : Moved to this cell from the Left + Used Neutralization**

---
**🚶 Example Walkthrough**

- For the above test case, here's what our dp vector would look like:

- For cells where the value of `k` isn't mentioned, it has the same value for all `k = 0...2`
---
**🛠️ Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-amount-of-money-robot-can-earn/solutions/7745609/)_

```java
import java.util.*;

public class Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach1 {

    public int maximumAmount(int[][] coins) {
        int m = coins.length;
        int n = coins[0].length;
        int[][][] memo = new int[m][n][3];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                Arrays.fill(memo[i][j], Integer.MIN_VALUE);
            }
        }

        return dfs(coins, memo, 0, 0, 2);
    }

    private int dfs(int[][] coins, int[][][] memo, int i, int j, int k) {
        int m = coins.length;
        int n = coins[0].length;
        if (i >= m || j >= n) {
            return Integer.MIN_VALUE;
        }

        int x = coins[i][j];
        // arrive at the destination
        if (i == m - 1 && j == n - 1) {
            return k > 0 ? Math.max(0, x) : x;
        }

        if (memo[i][j][k] != Integer.MIN_VALUE) {
            return memo[i][j][k];
        }

        // not neutralize
        int res =
            Math.max(
                dfs(coins, memo, i + 1, j, k),
                dfs(coins, memo, i, j + 1, k)
            ) +
            x;

        if (k > 0 && x < 0) {
            // neutralize
            res = Math.max(
                res,
                Math.max(
                    dfs(coins, memo, i + 1, j, k - 1),
                    dfs(coins, memo, i, j + 1, k - 1)
                )
            );
        }

        memo[i][j][k] = res;
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2.java`](./Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2.java)

```java
import java.util.*;

public class Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2 {

    public int maximumAmount(int[][] coins) {
        int m = coins.length;
        int n = coins[0].length;

        int[][][] dp = new int[m][n][3];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                Arrays.fill(dp[i][j], Integer.MIN_VALUE / 2);
            }
        }

        dp[0][0][0] = coins[0][0];
        for (int k = 1; k <= 2; k++) {
            dp[0][0][k] = Math.max(coins[0][0], 0);
        }

        for (int j = 1; j < n; j++) {
            dp[0][j][0] = dp[0][j - 1][0] + coins[0][j];
            for (int k = 1; k <= 2; k++) {
                dp[0][j][k] = Math.max(
                    dp[0][j - 1][k] + coins[0][j],
                    dp[0][j - 1][k - 1] + Math.max(coins[0][j], 0)
                );
            }
        }

        for (int i = 1; i < m; i++) {
            dp[i][0][0] = dp[i - 1][0][0] + coins[i][0];
            for (int k = 1; k <= 2; k++) {
                dp[i][0][k] = Math.max(
                    dp[i - 1][0][k] + coins[i][0],
                    dp[i - 1][0][k - 1] + Math.max(coins[i][0], 0)
                );
            }
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j][0] =
                    Math.max(dp[i - 1][j][0], dp[i][j - 1][0]) + coins[i][j];

                for (int k = 1; k <= 2; k++) {
                    dp[i][j][k] = Math.max(
                        Math.max(dp[i - 1][j][k], dp[i][j - 1][k]) +
                        coins[i][j],
                        Math.max(dp[i - 1][j][k - 1], dp[i][j - 1][k - 1])
                    );
                }
            }
        }

        return dp[m - 1][n - 1][2];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3.java`](./Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3.java)

```java
import java.util.*;

public class Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3 {

    public int maximumAmount(int[][] coins) {
        int n = coins[0].length;
        int[][] dp = new int[n + 1][3];
        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], Integer.MIN_VALUE / 2);
        }

        for (int i = 0; i < 3; i++) {
            dp[1][i] = 0;
        }
        for (int[] row : coins) {
            for (int j = 1; j <= n; j++) {
                int x = row[j - 1];
                dp[j][2] = Math.max(
                    Math.max(dp[j - 1][2] + x, dp[j][2] + x),
                    Math.max(dp[j - 1][1], dp[j][1])
                );
                dp[j][1] = Math.max(
                    Math.max(dp[j - 1][1] + x, dp[j][1] + x),
                    Math.max(dp[j - 1][0], dp[j][0])
                );
                dp[j][0] = Math.max(dp[j - 1][0], dp[j][0]) + x;
            }
        }

        return dp[n][2];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3418_maximum_amount_of_money_robot_can_earn/java/Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach1Test.java)
- [`Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3418_maximum_amount_of_money_robot_can_earn/java/Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2Test.java)
- [`Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3418_maximum_amount_of_money_robot_can_earn/java/Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
