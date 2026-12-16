<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3562 — Maximum Profit from Trading Stocks with Discounts

### *Trees & Tries · Array, Dynamic Programming, Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3562** | 🔴 Hard | Array, Dynamic Programming, Tree, Depth-First Search | [`Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach1.java`](./Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach1.java) · [`Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach2.java`](./Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach2.java) · [`Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3.java`](./Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-profit-from-trading-stocks-with-discounts/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n`, representing the number of employees in a company. Each employee is assigned a unique ID from 1 to `n`, and employee 1 is the CEO, is the direct or indirect boss of every employee. You are given two **1-based** integer arrays, `present` and `future`, each of length `n`, where:

  * `present[i]` represents the **current** price at which the `i^th` employee can buy a stock today.
  * `future[i]` represents the **expected** price at which the `i^th` employee can sell the stock tomorrow.



The company's hierarchy is represented by a 2D integer array `hierarchy`, where `hierarchy[i] = [u_i, v_i]` means that employee `u_i` is the direct boss of employee `v_i`.

Additionally, you have an integer `budget` representing the total funds available for investment.

However, the company has a discount policy: if an employee's direct boss purchases their own stock, then the employee can buy their stock at **half** the original price (`floor(present[v] / 2)`).

Return the **maximum** profit that can be achieved without exceeding the given budget.

**Note:**

  * You may buy each stock at most **once**.
  * You **cannot** use any profit earned from future stock prices to fund additional investments and must buy only from `budget`.



**Example 1:**

**Input:** n = 2, present = [1,2], future = [4,3], hierarchy = [[1,2]], budget = 3

**Output:** 5

**Explanation:**

![](./images/lc_3562_maximum_profit_from_trading_stocks_with_discounts_img1.png)

  * Employee 1 buys the stock at price 1 and earns a profit of `4 - 1 = 3`.
  * Since Employee 1 is the direct boss of Employee 2, Employee 2 gets a discounted price of `floor(2 / 2) = 1`.
  * Employee 2 buys the stock at price 1 and earns a profit of `3 - 1 = 2`.
  * The total buying cost is `1 + 1 = 2 <= budget`. Thus, the maximum total profit achieved is `3 + 2 = 5`.



**Example 2:**

**Input:** n = 2, present = [3,4], future = [5,8], hierarchy = [[1,2]], budget = 4

**Output:** 4

**Explanation:**

![](./images/lc_3562_maximum_profit_from_trading_stocks_with_discounts_img2.png)

  * Employee 2 buys the stock at price 4 and earns a profit of `8 - 4 = 4`.
  * Since both employees cannot buy together, the maximum profit is 4.



**Example 3:**

**Input:** n = 3, present = [4,6,8], future = [7,9,11], hierarchy = [[1,2],[1,3]], budget = 10

**Output:** 10

**Explanation:**

![](./images/lc_3562_maximum_profit_from_trading_stocks_with_discounts_img3.png)

  * Employee 1 buys the stock at price 4 and earns a profit of `7 - 4 = 3`.
  * Employee 3 would get a discounted price of `floor(8 / 2) = 4` and earns a profit of `11 - 4 = 7`.
  * Employee 1 and Employee 3 buy their stocks at a total cost of `4 + 4 = 8 <= budget`. Thus, the maximum total profit achieved is `3 + 7 = 10`.



**Example 4:**

**Input:** n = 3, present = [5,2,3], future = [8,5,6], hierarchy = [[1,2],[2,3]], budget = 7

**Output:** 12

**Explanation:**

![](./images/lc_3562_maximum_profit_from_trading_stocks_with_discounts_img4.png)

  * Employee 1 buys the stock at price 5 and earns a profit of `8 - 5 = 3`.
  * Employee 2 would get a discounted price of `floor(2 / 2) = 1` and earns a profit of `5 - 1 = 4`.
  * Employee 3 would get a discounted price of `floor(3 / 2) = 1` and earns a profit of `6 - 1 = 5`.
  * The total cost becomes `5 + 1 + 1 = 7 <= budget`. Thus, the maximum total profit achieved is `3 + 4 + 5 = 12`.



**Constraints:**

  * `1 <= n <= 160`
  * `present.length, future.length == n`
  * `1 <= present[i], future[i] <= 50`
  * `hierarchy.length == n - 1`
  * `hierarchy[i] == [u_i, v_i]`
  * `1 <= u_i, v_i <= n`
  * `u_i != v_i`
  * `1 <= budget <= 160`
  * There are no duplicate edges.
  * Employee 1 is the direct or indirect boss of every employee.
  * The input graph `hierarchy `is **guaranteed** to have no cycles.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach1.java`](./Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach1.java)

```java
import java.util.*;

class Result {

    int[] dp0;
    int[] dp1;
    int size;

    Result(int[] dp0, int[] dp1, int size) {
        this.dp0 = dp0;
        this.dp1 = dp1;
        this.size = size;
    }
}

public class Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach1 {

    public int maxProfit(
        int n,
        int[] present,
        int[] future,
        int[][] hierarchy,
        int budget
    ) {
        List<Integer>[] g = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            g[i] = new ArrayList<>();
        }
        for (int[] e : hierarchy) {
            g[e[0] - 1].add(e[1] - 1);
        }

        return dfs(0, present, future, g, budget).dp0[budget];
    }

    private Result dfs(
        int u,
        int[] present,
        int[] future,
        List<Integer>[] g,
        int budget
    ) {
        int cost = present[u];
        int dCost = present[u] / 2;
        // dp[u][state][budget]
        // state = 0: Do not purchase parent node, state = 1: Must purchase parent node
        int[] dp0 = new int[budget + 1];
        int[] dp1 = new int[budget + 1];

        // subProfit[state][budget]
        // state = 0: discount not available, state = 1: discount available
        int[] subProfit0 = new int[budget + 1];
        int[] subProfit1 = new int[budget + 1];
        int uSize = cost;

        for (int v : g[u]) {
            Result childResult = dfs(v, present, future, g, budget);
            uSize += childResult.size;

            for (int i = budget; i >= 0; i--) {
                for (int sub = 0; sub <= Math.min(childResult.size, i); sub++) {
                    if (i - sub >= 0) {
                        subProfit0[i] = Math.max(
                            subProfit0[i],
                            subProfit0[i - sub] + childResult.dp0[sub]
                        );
                        subProfit1[i] = Math.max(
                            subProfit1[i],
                            subProfit1[i - sub] + childResult.dp1[sub]
                        );
                    }
                }
            }
        }

        for (int i = 0; i <= budget; i++) {
            dp0[i] = subProfit0[i];
            dp1[i] = subProfit0[i];
            if (i >= dCost) {
                dp1[i] = Math.max(
                    subProfit0[i],
                    subProfit1[i - dCost] + future[u] - dCost
                );
            }
            if (i >= cost) {
                dp0[i] = Math.max(
                    subProfit0[i],
                    subProfit1[i - cost] + future[u] - cost
                );
            }
        }

        return new Result(dp0, dp1, uSize);
    }
}
```

### 💡 Approach 2: 🌟 1159ms | Beats 33.34% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach2.java`](./Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach2.java)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

I solve the problem using **DFS + DP**.

For every employee `u`, I maintain:

At each node, I consider two choices:

**1. Skip buying this stock**

* Spend `0` budget
* Children do NOT get discount
* Merge children using knapsack

**2. Buy this stock**

* Spend `present[u]` or `present[u]/2`
* Gain `future[u] - cost`
* Children DO get discount
* Merge children with discounted state

I take the **maximum** of these two choices for each budget.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-profit-from-trading-stocks-with-discounts/solutions/7416718/)_

```java
import java.util.*;

public class Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach2 {

    int B;
    List<Integer>[] tree;
    int[] present, future;
    int[][][] dp; // dp[node][parentBought][budget]

    public int maxProfit(int n, int[] present, int[] future,
            int[][] hierarchy, int budget) {

        this.B = budget;
        this.present = present;
        this.future = future;

        tree = new ArrayList[n];
        for (int i = 0; i < n; i++)
            tree[i] = new ArrayList<>();

        for (int[] e : hierarchy) {
            tree[e[0] - 1].add(e[1] - 1);
        }

        dp = new int[n][2][B + 1];

        dfs(0);

        int ans = 0;
        for (int b = 0; b <= B; b++) {
            ans = Math.max(ans, dp[0][0][b]);
        }
        return ans;
    }

    // Merge two knapsack arrays
    private int[] merge(int[] A, int[] B2) {
        int[] C = new int[B + 1];
        Arrays.fill(C, Integer.MIN_VALUE / 2);

        for (int i = 0; i <= B; i++) {
            if (A[i] < 0)
                continue;
            for (int j = 0; i + j <= B; j++) {
                C[i + j] = Math.max(C[i + j], A[i] + B2[j]);
            }
        }
        return C;
    }

    private void dfs(int u) {
        for (int v : tree[u]) {
            dfs(v);
        }

        for (int parentBought = 0; parentBought <= 1; parentBought++) {

            int price = parentBought == 1 ? present[u] / 2 : present[u];
            int profit = future[u] - price;

            // Option 1: skip buying u
            int[] skip = new int[B + 1];
            for (int v : tree[u]) {
                skip = merge(skip, dp[v][0]);
            }

            // Option 2: buy u
            int[] take = new int[B + 1];
            Arrays.fill(take, Integer.MIN_VALUE / 2);

            if (price <= B) {
                int[] base = new int[B + 1];
                for (int v : tree[u]) {
                    base = merge(base, dp[v][1]);
                }
                for (int b = price; b <= B; b++) {
                    take[b] = base[b - price] + profit;
                }
            }

            // Best of take / skip
            for (int b = 0; b <= B; b++) {
                dp[u][parentBought][b] = Math.max(skip[b], take[b]);
            }
        }
    }
}
```

### 💡 Approach 3: Detailed Editorial | Tree DP | DFS | C++ | Python | Java — [`Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3.java`](./Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3.java)

#### 📝 Explanation

Here’s a **detailed editorial** aimed at helping readers **learn problem-solving and dynamic programming on trees (Tree DP)** from first principles. We'll walk through:

* Problem understanding
* Brute-force approach
* Observations and improvements
* Tree DP strategy
* Complexity analysis
* Code explanation

---

**Problem Understanding**

You’re managing a company with `n` employees (numbered `1` to `n`, where `1` is the CEO). Each employee:

* Can **buy** a stock today at `present[i]`
* Can **sell** the stock tomorrow at `future[i]`
* Has a **boss** defined via a `hierarchy` tree
* Can get a **discount**: If their direct boss buys a stock, the employee buys at **floor(present\[i] / 2)**

Given a `budget`, you want to buy a subset of employee stocks (at most once each), possibly using the discount policy, to **maximize total profit**:

**Constraints**

* You **can’t exceed the budget**
* You **can’t reuse profits** for buying
* The structure is a **tree rooted at 1**

---

**Step 1: Brute Force**

Try all subsets of employees to see which give the best profit under the given conditions.

**Brute Force Strategy**

* Try every subset of employees (2ⁿ combinations)
* For each subset:

  * Determine if the boss bought (to apply discount)
  * Calculate cost with discounts
  * Calculate profit
  * Check if cost ≤ budget
* Track the max profit

**This gives TLE?**

* `2^n` subsets → exponential time (too slow for `n > 15`)
* Each check takes time to propagate discount rules

🕒 **Time Complexity**: `O(2^n * n)`
💾 **Space Complexity**: `O(n)` for subset check

---

**👀 Step 2: Observations & Intuition**

**🔍 Observation 1: The hierarchy is a tree**

* Only one boss per employee
* No cycles → can traverse with DFS

**🔍 Observation 2: Local decisions affect children**

* If you buy a node → children get a discount
* Need to carry this state while traversing

So… the problem becomes:

> For each node: decide whether to buy or skip, and compute the **maximum profit in the subtree** under budget

That’s a classic setup for **Tree DP**!

---

**Step 3: Dynamic Programming on Trees**

Let’s define:

**For each node `u`**

We consider **two options**:

**1. Don’t buy stock of `u`**

* No cost
* Total profit = best profit from children assuming **parent not bought**

**2. Buy stock of `u`**

* Cost = `present[u]` or `floor(present[u]/2)` (if parent bought)
* Profit = `future[u] - cost`
* Now, children get a discount — compute child profits from `dp[1]`
* Combine profits using knapsack merge

> This builds a **0/1 Knapsack DP over tree** structure.
> We use a DP array of size `budget+1` per node per state (parent bought or not).

Merging all children DP states. Finally, if the total cost b can accommodate this node's price, update:

> dp[u][parentBought][b] = max(dp, baseBuy[b − price] + profit)`

---
**Why Knapsack Merge?**

We are doing this:

Because we are trying all combinations of:
> b1 = budget used in previous children,
> b2 = budget used in this child,

and only keeping total usage ≤ budget.
This is classic DP merge (convolution) when combining subtrees with limited resources.

**Step 4: Complexity Analysis**

Let `n = number of nodes`, `B = budget`

* At each node:

  * We perform knapsack-like merge of children's DP
  * Each merge is `O(B^2)` (naïve)
  * Merging `k` children = `O(k * B^2)` per node

**🕒 Time Complexity**

* Worst case: `O(n * B^2)`
* Can be optimized further with:

  * `HashMap` instead of full budget arrays
  * Pruning unused states
  * Greedy approximations for larger B

**💾 Space Complexity**

* `O(n * B)` total space for DP

---

**Step 5: Approach**

Here’s what’s happening in our Java code:

We perform a **post-order DFS**:

* For each node, collect DP results from children
* Merge child DP arrays using knapsack logic
* Then:

  * Try not buying `u` → use `dp[0]` from children
  * Try buying `u` → cost + profit + merge with `dp[1]` from children

Finally, at the **root node**, take the best `dp[0][b]` for all `b ≤ budget`.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-profit-from-trading-stocks-with-discounts/solutions/6778488/)_

```java
import java.util.*;

public class Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3 {

    public int maxProfit(int n, int[] present, int[] future, int[][] hierarchy, int budget) {
        // Build tree
        List<Integer>[] tree = new List[n];
        for (int i = 0; i < n; i++) tree[i] = new ArrayList<>();
        for (int[] edge : hierarchy) {
            tree[edge[0] - 1].add(edge[1] - 1);
        }

        int[][][] dp = new int[n][2][budget + 1];  // [node][parentBought][budget]
        dfs(0, present, future, tree, dp, budget);

        // Answer is the max profit in dp[0][0][b] for any b <= budget
        int ans = 0;
        for (int b = 0; b <= budget; b++) {
            ans = Math.max(ans, dp[0][0][b]);
        }
        return ans;
    }

    private void dfs(int u, int[] present, int[] future, List<Integer>[] tree,
                            int[][][] dp, int budget) {
        // Base case: no children, init to 0
        for (int b = 0; b <= budget; b++) dp[u][0][b] = dp[u][1][b] = 0;

        // For each child, process recursively
        List<int[][]> childDPs = new ArrayList<>();
        for (int v : tree[u]) {
            dfs(v, present, future, tree, dp, budget);
            childDPs.add(new int[][]{dp[v][0], dp[v][1]});
        }

        // For parentNotBought and parentBought
        for (int parentBought = 0; parentBought <= 1; parentBought++) {
            int price = parentBought == 1 ? present[u] / 2 : present[u];
            int profit = future[u] - price;

            // Create DP array to fill for this u
            int[] curr = new int[budget + 1];

            // Option 1: don't buy u
            int[] base = new int[budget + 1];
            base[0] = 0;
            for (int[][] child : childDPs) {
                int[] next = new int[budget + 1];
                for (int b1 = 0; b1 <= budget; b1++) {
                    for (int b2 = 0; b1 + b2 <= budget; b2++) {
                        next[b1 + b2] = Math.max(next[b1 + b2], base[b1] + child[0][b2]);
                    }
                }
                base = next;
            }

            for (int b = 0; b <= budget; b++) {
                curr[b] = Math.max(curr[b], base[b]); // not buying u
            }

            // Option 2: buy u
            if (price <= budget) {
                int[] baseBuy = new int[budget + 1];
                baseBuy[0] = 0;
                for (int[][] child : childDPs) {
                    int[] next = new int[budget + 1];
                    for (int b1 = 0; b1 <= budget; b1++) {
                        for (int b2 = 0; b1 + b2 <= budget; b2++) {
                            next[b1 + b2] = Math.max(next[b1 + b2], baseBuy[b1] + child[1][b2]);
                        }
                    }
                    baseBuy = next;
                }

                for (int b = price; b <= budget; b++) {
                    curr[b] = Math.max(curr[b], baseBuy[b - price] + profit);
                }
            }

            dp[u][parentBought] = curr;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3562_maximum_profit_from_trading_stocks_with_discounts/java/Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach1Test.java)
- [`Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3562_maximum_profit_from_trading_stocks_with_discounts/java/Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach2Test.java)
- [`Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3562_maximum_profit_from_trading_stocks_with_discounts/java/Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
