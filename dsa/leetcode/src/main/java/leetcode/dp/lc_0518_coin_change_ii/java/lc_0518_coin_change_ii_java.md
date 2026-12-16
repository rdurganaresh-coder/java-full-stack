<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #518 — Coin Change II

### *Dynamic Programming · Array, Dynamic Programming, Knapsack Problem, Complete Knapsack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#518** | 🟡 Medium | Array, Dynamic Programming, Knapsack Problem, Complete Knapsack | [`Solution0518_CoinChangeIi_Approach1.java`](./Solution0518_CoinChangeIi_Approach1.java) · [`Solution0518_CoinChangeIi_Approach2.java`](./Solution0518_CoinChangeIi_Approach2.java) · [`Solution0518_CoinChangeIi_Approach3.java`](./Solution0518_CoinChangeIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/coin-change-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `coins` representing coins of different denominations and an integer `amount` representing a total amount of money.

Return _the number of combinations that make up that amount_. If that amount of money cannot be made up by any combination of the coins, return `0`.

You may assume that you have an infinite number of each kind of coin.

The **final** answer is **guaranteed** to fit into a signed **32-bit** integer.

**Example 1:**
    
    
    **Input:** amount = 5, coins = [1,2,5]
    **Output:** 4
    **Explanation:** there are four ways to make up the amount:
    5=5
    5=2+2+1
    5=2+1+1+1
    5=1+1+1+1+1
    

**Example 2:**
    
    
    **Input:** amount = 3, coins = [2]
    **Output:** 0
    **Explanation:** the amount of 3 cannot be made up just with coins of 2.
    

**Example 3:**
    
    
    **Input:** amount = 10, coins = [10]
    **Output:** 1
    

**Constraints:**

  * `1 <= coins.length <= 300`
  * `1 <= coins[i] <= 5000`
  * All the values of `coins` are **unique**.
  * `0 <= amount <= 5000`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Dynamic Programming Solution — [`Solution0518_CoinChangeIi_Approach1.java`](./Solution0518_CoinChangeIi_Approach1.java)

#### 📝 Explanation

**Intuition**

The main concept of this solution is to determine the number of distinct ways to make change for a given "amount" using a set of "coins." It utilizes dynamic programming to calculate this count efficiently by iteratively updating an array dp where dp[i] represents the number of ways to make change for amount i.

This Python solution beats 96%.

---

**Solution Video**

**Subscribe to my channel from here.**

---

**Approach**

This is based on Python. Other might be different a bit.

1. Initialize a list `dp` of length `amount + 1` with all elements set to 0. This list will be used to store the number of ways to make change for each amount up to `amount`.

2. Set `dp[0]` to 1. This step accounts for the base case where there's one way to make change for an amount of 0 (using no coins).

3. Loop through each coin `c` in the given list of `coins`.

4. For each coin `c`, loop through the range of amounts from `c` to `amount + 1`.

5. Inside the inner loop, update `dp[a]` by adding the value of `dp[a - c]` to it. This step represents the dynamic programming recurrence relation, where `dp[a]` is updated by considering the previous number of ways to make change for amount `a - c`.

6. The nested loops will iteratively fill in the `dp` array with the number of ways to make change for each amount using the given set of coins.

7. After both loops complete, the value at `dp[amount]` will represent the total number of ways to make change for the given `amount` using the provided `coins`.

8. Return the value of `dp[amount]` as the final result.

In summary, the algorithm uses dynamic programming to calculate the number of ways to make change for the given `amount` using the provided `coins`. It iteratively builds up solutions for different amounts by considering the combinations of coins available. The `dp` array stores intermediate results, allowing the algorithm to efficiently compute the final result.

**Complexity**

- Time complexity: O(n * amount)
n is number of coins

- Space complexity: O(amount)

_Explanation source: [original post](https://leetcode.com/problems/coin-change-ii/solutions/6756612/)_

```java
import java.util.*;

public class Solution0518_CoinChangeIi_Approach1 {
    public int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        dp[0] = 1;
        
        for (int c : coins) {
            for (int a = c; a <= amount; a++) {
                dp[a] += dp[a - c];
            }
        }
        
        return dp[amount];        
    }
}
```

### 💡 Approach 2: [Using DP🔥] | Easiest Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0518_CoinChangeIi_Approach2.java`](./Solution0518_CoinChangeIi_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

The problem asks for the total number of combinations that make up a specific `amount` using a given set of `coins`. Since we can use each coin an infinite number of times, this is a classic **Unbounded Knapsack Problem**.

The core idea is that for every coin, we have two choices:

1. **Exclude the coin:** The number of ways remains the same as what we could achieve with the previous coins.
2. **Include the coin:** If the coin's value is not more than the current target `j`, we add the number of ways we already found to make the sum `j - coin_value` *using the current coin again*.

The sum of these two choices gives us:
`dp[i][j] = ways_including_it + ways_excluding_it`

---

**🚀 Approach**

1. **State Definition:** Create a 2D DP table `dp[n + 1][amount + 1]`.
* `dp[i][j]` represents the number of ways to make amount `j` using the first `i` types of coins.

2. **Base Case:** There is exactly **1 way** to make an amount of `0`: by choosing no coins at all. So, `dp[i][0] = 1`.
3. **Filling the Table:**
* If `coins[i-1] <= j`:
`dp[i][j] = dp[i][j - coins[i-1]] + dp[i-1][j]`
*(Notice we use `dp[i]` for the including part because the coin can be reused)*.
* Otherwise:
`dp[i][j] = dp[i-1][j]`

4. **Result:** The final answer is stored in `dp[coins.length][amount]`.

---

**📈 Complexity**

* **Time complexity:**  — We iterate through the number of coins  and the target amount.
* **Space complexity:**  — For the 2D DP table. (This can be optimized to  using a 1D array).

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/coin-change-ii/solutions/7555989/)_

```java
import java.util.*;

public class Solution0518_CoinChangeIi_Approach2 {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n + 1][amount + 1];

        // Base case: 1 way to make amount 0 (empty set)
        for (int i = 0; i <= n; i++) dp[i][0] = 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= amount; j++) {
                if (coins[i - 1] <= j) {
                    // Inclusion: use current coin (dp[i]) + Exclusion: skip current coin (dp[i-1])
                    dp[i][j] = dp[i][j - coins[i - 1]] + dp[i - 1][j];
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        return dp[n][amount];
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0518_CoinChangeIi_Approach3.java`](./Solution0518_CoinChangeIi_Approach3.java)

```java
import java.util.*;

// Dynammic Programming - Tabulation
// Time Complexity (n * amount) | Space Complexity (amount) where n is the length of coins
public class Solution0518_CoinChangeIi_Approach3 {

    public int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];

        // if amount is 0, there is only 1 way of making change (no money)
        dp[0] = 1;

        for (int coin : coins) {
            for (int i = 1; i <= amount; i++) {
                if (coin <= i) {
                    dp[i] += dp[i - coin];
                }
            }
        }

        return dp[amount];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0518_CoinChangeIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0518_coin_change_ii/java/Solution0518_CoinChangeIi_Approach1Test.java)
- [`Solution0518_CoinChangeIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0518_coin_change_ii/java/Solution0518_CoinChangeIi_Approach2Test.java)
- [`Solution0518_CoinChangeIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0518_coin_change_ii/java/Solution0518_CoinChangeIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
