<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3573 — Best Time to Buy and Sell Stock V

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3573** | 🟡 Medium | Array, Dynamic Programming | [`Solution3573_BestTimeToBuyAndSellStockV_Approach1.java`](./Solution3573_BestTimeToBuyAndSellStockV_Approach1.java) · [`Solution3573_BestTimeToBuyAndSellStockV_Approach2.java`](./Solution3573_BestTimeToBuyAndSellStockV_Approach2.java) · [`Solution3573_BestTimeToBuyAndSellStockV_Approach3.java`](./Solution3573_BestTimeToBuyAndSellStockV_Approach3.java) | [Open Problem](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-v/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `prices` where `prices[i]` is the price of a stock in dollars on the `i^th` day, and an integer `k`.

You are allowed to make at most `k` transactions, where each transaction can be either of the following:

  * **Normal transaction** : Buy on day `i`, then sell on a later day `j` where `i < j`. You profit `prices[j] - prices[i]`.

  * **Short selling transaction** : Sell on day `i`, then buy back on a later day `j` where `i < j`. You profit `prices[i] - prices[j]`.




**Note** that you must complete each transaction before starting another. Additionally, you can't buy or sell on the same day you are selling or buying back as part of a previous transaction.

Return the **maximum** total profit you can earn by making **at most** `k` transactions.

**Example 1:**

**Input:** prices = [1,7,9,8,2], k = 2

**Output:** 14

**Explanation:**

We can make $14 of profit through 2 transactions: 

  * A normal transaction: buy the stock on day 0 for $1 then sell it on day 2 for $9.
  * A short selling transaction: sell the stock on day 3 for $8 then buy back on day 4 for $2.



**Example 2:**

**Input:** prices = [12,16,19,19,8,1,19,13,9], k = 3

**Output:** 36

**Explanation:**

We can make $36 of profit through 3 transactions: 

  * A normal transaction: buy the stock on day 0 for $12 then sell it on day 2 for $19.
  * A short selling transaction: sell the stock on day 3 for $19 then buy back on day 4 for $8.
  * A normal transaction: buy the stock on day 5 for $1 then sell it on day 6 for $19.



**Constraints:**

  * `2 <= prices.length <= 10^3`
  * `1 <= prices[i] <= 10^9`
  * `1 <= k <= prices.length / 2`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3573_BestTimeToBuyAndSellStockV_Approach1.java`](./Solution3573_BestTimeToBuyAndSellStockV_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**🚀 Maximum Profit with At Most K Transactions (Including Short Selling)**

---

**📋 **Problem Statement**

* **Input:** Integer array `prices[]`, where `prices[i]` is the stock price on day `i`, and integer `k`.
* **Goal:** Make at most `k` **transactions**, where a transaction is either:

  * **Normal:** Buy on day `i`, sell on day `j (i < j)` → profit `prices[j] - prices[i]`.
  * **Short Sell:** Sell on day `i`, buy back on day `j (i < j)` → profit `prices[i] - prices[j]`.
* **Constraints:** Must complete one transaction before starting another; no simultaneous buy/sell on same day.
* **Output:** Maximum total profit.

---

**⚙️ **Solution Approach**

We use a **3D DP** with **memoization** (top‑down).

1. **State Definition**: `dp[i][t][s]` = maximum profit from **day `i`** with **`t` transactions** remaining and **state `s`**:

   * `s = 0` → **No position** (free to buy or short-sell).
   * `s = 1` → **Holding long** (we have bought and waiting to sell).
   * `s = 2` → **Holding short** (we have sold first, waiting to buy back).

2. **Transitions**:

   * **If `s = 0` (flat)**:

     * **Buy long**: `-prices[i] + solve(i+1, t, 1)`
     * **Short sell**: `+prices[i] + solve(i+1, t, 2)`
     * **Skip**: `solve(i+1, t, 0)`
   * **If `s = 1` (long)**:

     * **Sell**: `+prices[i] + solve(i+1, t-1, 0)`
     * **Hold**: `solve(i+1, t, 1)`
   * **If `s = 2` (short)**:

     * **Buy back**: `-prices[i] + solve(i+1, t-1, 0)`
     * **Hold**: `solve(i+1, t, 2)`

3. **Memoization**:

   * Use a 3D array `Long dp[n][k+1][3]` to store intermediate results and avoid recomputation.

4. **Base Case**:

   * If `i == n` (past last day):

     * If `s == 0` → 0 profit; else `-∞` (invalid).

---

**💻 **Code for reference**

---

**📊 **Time & Space Complexity**

* **Time:** `O(n * k * 3)` states × O(1) transition = **O(nk)**.
* **Space:** `O(n * k * 3)` for DP + recursion stack = **O(nk)**.

---

---
**Tabulation (Bottom-up)**

---

**✅ Step 1: **3D Tabulation DP (No Space Optimization)**

---

**✅ Step 2: **Space Optimized (from 3D to 2D)**

You’ll notice we only access `dp[i + 1]` to fill `dp[i]`. So we can keep only **2 layers**, reducing space from `O(n * k * 3)` to `O(2 * k * 3)` =>  space complexity.

---

_Explanation source: [original post](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-v/solutions/6821355/)_

```java
import java.util.*;

public class Solution3573_BestTimeToBuyAndSellStockV_Approach1 {

    private int[] prices;
    private long[][][] memo;

    public long maximumProfit(int[] prices, int k) {
        this.prices = prices;
        int n = prices.length;
        memo = new long[n][k + 1][3];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= k; j++) {
                for (int s = 0; s < 3; s++) {
                    memo[i][j][s] = -1;
                }
            }
        }
        return dfs(n - 1, k, 0);
    }

    private long dfs(int i, int j, int state) {
        if (j == 0) {
            return 0;
        }
        if (i == 0) {
            return state == 0 ? 0 : (state == 1 ? -prices[0] : prices[0]);
        }
        if (memo[i][j][state] != -1) {
            return memo[i][j][state];
        }

        int p = prices[i];
        long res;
        if (state == 0) {
            res = Math.max(
                dfs(i - 1, j, 0),
                Math.max(dfs(i - 1, j, 1) + p, dfs(i - 1, j, 2) - p)
            );
        } else if (state == 1) {
            res = Math.max(dfs(i - 1, j, 1), dfs(i - 1, j - 1, 0) - p);
        } else {
            res = Math.max(dfs(i - 1, j, 2), dfs(i - 1, j - 1, 0) + p);
        }
        memo[i][j][state] = res;
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3573_BestTimeToBuyAndSellStockV_Approach2.java`](./Solution3573_BestTimeToBuyAndSellStockV_Approach2.java)

```java
import java.util.*;

public class Solution3573_BestTimeToBuyAndSellStockV_Approach2 {

    public long maximumProfit(int[] prices, int k) {
        int n = prices.length;
        long[][][] dp = new long[n][k + 1][3];

        // initialize the state on day 0
        for (int j = 1; j <= k; j++) {
            dp[0][j][1] = -prices[0];
            dp[0][j][2] = prices[0];
        }
        for (int i = 1; i < n; i++) {
            for (int j = 1; j <= k; j++) {
                dp[i][j][0] = Math.max(
                    dp[i - 1][j][0],
                    Math.max(
                        dp[i - 1][j][1] + prices[i],
                        dp[i - 1][j][2] - prices[i]
                    )
                );
                dp[i][j][1] = Math.max(
                    dp[i - 1][j][1],
                    dp[i - 1][j - 1][0] - prices[i]
                );
                dp[i][j][2] = Math.max(
                    dp[i - 1][j][2],
                    dp[i - 1][j - 1][0] + prices[i]
                );
            }
        }

        return dp[n - 1][k][0];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3573_BestTimeToBuyAndSellStockV_Approach3.java`](./Solution3573_BestTimeToBuyAndSellStockV_Approach3.java)

```java
import java.util.*;

public class Solution3573_BestTimeToBuyAndSellStockV_Approach3 {

    public long maximumProfit(int[] prices, int k) {
        int n = prices.length;
        long[][] dp = new long[k + 1][3];
        // initialize the state on day 0
        for (int j = 1; j <= k; j++) {
            dp[j][1] = -prices[0];
            dp[j][2] = prices[0];
        }
        for (int i = 1; i < n; i++) {
            for (int j = k; j > 0; j--) {
                dp[j][0] = Math.max(
                    dp[j][0],
                    Math.max(dp[j][1] + prices[i], dp[j][2] - prices[i])
                );
                dp[j][1] = Math.max(dp[j][1], dp[j - 1][0] - prices[i]);
                dp[j][2] = Math.max(dp[j][2], dp[j - 1][0] + prices[i]);
            }
        }

        return dp[k][0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3573_BestTimeToBuyAndSellStockV_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3573_best_time_to_buy_and_sell_stock_v/java/Solution3573_BestTimeToBuyAndSellStockV_Approach1Test.java)
- [`Solution3573_BestTimeToBuyAndSellStockV_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3573_best_time_to_buy_and_sell_stock_v/java/Solution3573_BestTimeToBuyAndSellStockV_Approach2Test.java)
- [`Solution3573_BestTimeToBuyAndSellStockV_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3573_best_time_to_buy_and_sell_stock_v/java/Solution3573_BestTimeToBuyAndSellStockV_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
