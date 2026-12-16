<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #322 — Coin Change

### *Dynamic Programming · Array, Dynamic Programming, Breadth-First Search, Knapsack Problem, Complete Knapsack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#322** | 🟡 Medium | Array, Dynamic Programming, Breadth-First Search, Knapsack Problem, Complete Knapsack | [`Solution0322_CoinChange_Approach1.java`](./Solution0322_CoinChange_Approach1.java) · [`Solution0322_CoinChange_Approach2.java`](./Solution0322_CoinChange_Approach2.java) · [`Solution0322_CoinChange_Approach3.java`](./Solution0322_CoinChange_Approach3.java) | [Open Problem](https://leetcode.com/problems/coin-change/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `coins` representing coins of different denominations and an integer `amount` representing a total amount of money.

Return the **fewest** number of coins that you need to make up that amount. If that amount of money cannot be made up by any combination of the coins, return -1.

You may assume that you have an infinite number of each kind of coin.

**Example 1:**
    
    
    **Input:** coins = [1,2,5], amount = 11
    **Output:** 3
    **Explanation:** 11 = 5 + 5 + 1
    

**Example 2:**
    
    
    **Input:** coins = [2], amount = 3
    **Output:** -1
    

**Example 3:**
    
    
    **Input:** coins = [1], amount = 0
    **Output:** 0
    

**Constraints:**

  * `1 <= coins.length <= 12`
  * `1 <= coins[i] <= 2^31 - 1`
  * `0 <= amount <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 3 Methods | Beginner Friendly | DP 🔥 | Easy to Understand — [`Solution0322_CoinChange_Approach1.java`](./Solution0322_CoinChange_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Imagine you're a cashier and need to give someone 11 cents in change, and you only have 1, 2, and 5 cent coins. How would you do it using the fewest coins?

Your first thought might be to use the biggest coin possible. You'd grab a 5, leaving you with 6 cents. Then you'd grab another 5, leaving 1 cent. Finally, you'd grab a 1. That's 5+5+1, a total of 3 coins. This is a greedy approach, and it works for this example.

But what if the coins were [1, 3, 4] and the amount was 6? A greedy approach would pick 4, leaving 2. Now you're stuck! You can't make 2 with 3s so you have to choose two 1s and hence getting a total 3 coins. But the optimal solution is 3+3, which is only 2 coins.

This tells us we need to explore all possibilities. For a given amount, we could try using one of our coins (say, a 1-cent coin), and then the problem becomes "what's the minimum number of coins for amount - 1?". We could do this for every coin we have and then take the best result.

This idea of breaking the main problem down into smaller, identical subproblems is a perfect signal for using recursion or dynamic programming.

**Approach**

<!-- Describe your approach to solving the problem. -->
We will explore three ways to solve this problem, starting with a simple but slow method and gradually improving it to the best solution.

**Approach 1: Brute-Force Recursion (Top-Down)**

The most direct way to translate our intuition is to use recursion. We define a function, let's call it solve(amount), that returns the minimum coins for that amount.

Inside this function, we do the following:

1. Base Cases:

  - If amount is 0, we need 0 coins. Return 0.

  - If amount is less than 0, it's an impossible situation (we overshot). Return -1 (or some other indicator of failure).

2. Recursive Step:

- Initialize a variable min_coins to infinity.

- For each coin in our coins list:

- Recursively call solve(amount - coin).

- If the result of this call is not a failure, it means we found a valid combination. The total coins for this path would be 1 (for the current coin) plus the result.

- Update min_coins = min(min_coins, 1 + result).

- After checking all coins, if min_coins is still infinity, it means no solution was found. Otherwise, it holds our answer.

This approach is correct, but it's very slow because it recalculates the solution for the same amount over and over again. For example, to get to amount = 11, both 11 -> 10 -> 5 and 11 -> 6 -> 5 will try to solve for amount = 5 independently.

**Code (This can give error on leetcode for large n)**

This solution will likely Time Limit Exceed on LeetCode, but it's a great starting point.

**Approach 2: Top-Down Dynamic Programming with Memoization**

To fix the repeated calculations from Approach 1, we can use a technique called memoization. It's just a fancy word for remembering the results of subproblems we've already solved.

We'll use an array (or a map), let's call it memo, to store the answers. memo[i] will store the minimum coins needed for amount i.

The logic is almost the same as before, with one crucial addition:

1. Before calculating solve(amount), we first check if memo[amount] already has an answer.

2. If it does, we just return that stored answer immediately without any further calculation.

3. If it doesn't, we perform the calculation just like in Approach 1.

4. Crucially, before returning the result, we store it in memo[amount] so we don't have to calculate it again later.

This simple optimization dramatically improves the speed, as each subproblem is now solved only once.

**Approach 3: Bottom-Up Dynamic Programming (Tabulation)**

This is the most common and often slightly more efficient way to solve this problem. Instead of starting from the top (amount) and using recursion, we build the solution from the bottom up.

We create an array dp of size amount + 1. The goal is to fill this array, where dp[i] will represent the minimum number of coins to make change for amount i.

1. Initialization:

- dp[0] = 0 because it takes 0 coins to make an amount of 0.

- Fill the rest of the dp array with a placeholder value representing infinity. A good choice is amount + 1, because you can never need more than amount coins (if you used all 1-cent coins).

2. Iteration:

- We loop through all amounts from i = 1 up to amount.

- For each amount i, we loop through each coin.

- If a coin is less than or equal to i, it's possible to use this coin. We can then form amount i by taking this coin and adding it to the optimal solution for the remaining amount, which is i - coin.

- The number of coins for this combination would be 1 + dp[i - coin].

- We want the best (minimum) solution, so we update dp[i] with the formula: dp[i] = min(dp[i], 1 + dp[i - coin]).

3. Result:

- After the loops complete, dp[amount] will hold the answer for our target amount.

- If dp[amount] is still the "infinity" value (amount + 1), it means we were never able to find a combination of coins to make that amount. In this case, we return -1.

**Let's trace coins = [1, 2, 5], amount = 5:**

- dp array of size 6, initialized to [0, 6, 6, 6, 6, 6]

- i = 1: Use coin 1. dp[1] = min(6, 1 + dp[0]) = 1. dp is [0, 1, 6, 6, 6, 6]

- i = 2: Use coin 1. dp[2] = min(6, 1 + dp[1]) = 2. Use coin 2. dp[2] = min(2, 1 + dp[0]) = 1. dp is [0, 1, 1, 6, 6, 6]

- i = 3: Use coin 1. dp[3] = min(6, 1 + dp[2]) = 2. Use coin 2. dp[3] = min(2, 1 + dp[1]) = 2. dp is [0, 1, 1, 2, 6, 6]

- i = 4: Use coin 1. dp[4] = min(6, 1 + dp[3]) = 3. Use coin 2. dp[4] = min(3, 1 + dp[2]) = 2. dp is [0, 1, 1, 2, 2, 6]

- i = 5: Use coin 1. dp[5] = min(6, 1 + dp[4]) = 3. Use coin 2. dp[5] = min(3, 1 + dp[3]) = 3. Use coin 5. dp[5] = min(3, 1 + dp[0]) = 1. dp is [0, 1, 1, 2, 2, 1]

Final answer is dp[5], which is 1.

**Complexity**

- Time complexity: $$O(S⋅n)$$
<!-- Add your time complexity here, e.g. $$O(S⋅n)$$ -->
Where S is the number of coins and n is the target amount. We have an outer loop that runs from 1 to amount (n times), and an inner loop that runs for each coin (S times). This gives us a total of S⋅n operations.

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
We use an extra array dp of size amount + 1 to store the minimum coin counts for all amounts from 0 to amount.

**Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/coin-change/solutions/7228382/)_

```java
import java.util.*;

public class Solution0322_CoinChange_Approach1 {
    public int coinChange(int[] coins, int amount) {
        if (amount < 0) return -1;
        if (amount == 0) return 0;

        int minCount = Integer.MAX_VALUE;

        for (int coin : coins) {
            int res = coinChange(coins, amount - coin);
            if (res >= 0 && res < minCount) {
                minCount = 1 + res;
            }
        }

        return (minCount == Integer.MAX_VALUE) ? -1 : minCount;
    }
}
```

### 💡 Approach 2: 【Video】Keep minimum number of coins to make up each amount — [`Solution0322_CoinChange_Approach2.java`](./Solution0322_CoinChange_Approach2.java)

#### 📝 Explanation

**Intuition**

Keep minimum number of coins to make up each amount

**Solution Video**

**I explain the topic while drawing, so I believe the video is very easy to follow.**

**[⭐️ 322. Coin Change video is available from here.](https://youtu.be/IrHPiwWUTKw)**

Thank you for your support!

---

**Approach**

There are several ways to create amount with coins and we need to find minimum number of coins to make up amount. This is my rule of thumbs. When we have many ways to do something and find minimum(or maximum) number of something, there is possibility that the question is solved by Dynamic Programming.

I'll explain how to solve this question by Dynamic Programming.

First of all, I create array for Dynamic Programing.

We use each index number as amount. index `1` means amount `1`. index `5` means amount `5`.

**We will keep minimum number of coins to make up each amount.**

We initialize each value with `12` which is `amount + 1`. You can put any number greater than `amount` or negative number such as `-1`(impossible number). In the end, if we still have `12`, **that means we didn't find combination to make up the target amount, so return `-1`.**

At index `0`, I put `0` as a value, because to make up amount `0`, we don't need any coins, so we can start from index `1`(= amount `1`)

Let's see one by one.

At index `1`, we try to create amount `1` with the coins and check all possible combinations and find minimum number of coins.

If we use `coin 1` to make up amount `1`, what amount should we have before we use **one coin 1**? It's `zero`.

---

⭐️ Points

Formula is

---
In this case,

So, we should check index `0`, but no coin because we don't need to use any coins to make up amount `0`.

That's why total of coins to make up `amount 1` this time is

We need `one coin 1` to make up `amount 1`. In the end,

which is minimum number of coins? it's `1`, so update `index 1`.

We have to check cases where we use `coin 2` and `coin 5` this time but obviously we cannot create `amount 1` with `coin 2` and `coin 5`, so skip them. That means we need to check this condition below before we update the array.

Let's think about `amount 2`. Every time we check all possible cases.

If we use `coin 1` this time, we need

So, it's time to update the array.

We use `one coin 1` this time and we should have `amount 1` if we create `amount 2` with `one coin 1`.

We need `amount 1` **that means we need mininum number of coins to make up amount 1.** Check `index 1` and we have one coin as minimum number of coins to make up `amount 1`, then add `one coin 1` this time to make up `amount 2`. Total should be

Update `index 2`

The next coin is `coin 2`. If we use **one coin 2** this time, we need

Check `0 amount`. No coin to make up `amount 0` **that means we need only one coin 2 to make up amount 2.**

Check `index 2` and take minimum number of coins to make up `amount 2`.

The next coin is `coin 5`, skip it because we cannot create `amount 2` with `coin 5`. We don't meet this condition.

I hope you can understand how it works. I will stop my explanation because too long.

In the end, target amount is `11` which is the last index. If the value of the last index is `12`, that means we didn't find combination to make up `amount 11`. If we have different number from `12`, that is minimum number of coins to make up `amount 11`.

Easy!😄
Let's see solution codes and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(a * c)$$
`a` is number of amount and `c` is number of coins

- Space complexity: $$O(a)$$

**Step by Step Algorithm**

1. **Initialize `min_coins` array**:
   - Create an array `min_coins` of length `amount + 1`, initialized with each element set to `amount + 1`.
   - Set `min_coins[0]` to `0`, as it takes zero coins to make up an amount of zero.

2. **Iterate over each amount**:
   - Start a loop from 1 to `amount` (inclusive) to represent each amount from 1 to `amount`.
   - For each amount `i`, iterate over each coin denomination `c` in the `coins` list.

3. **Calculate the minimum number of coins**:
   - Check if the current amount `i` minus the coin denomination `c` is greater than or equal to 0.
   - If it is, update `min_coins[i]` to the minimum of its current value and `1 + min_coins[i - c]`.
     - `1 + min_coins[i - c]` represents taking one coin of denomination `c` and the minimum number of coins required to make up the remaining amount `i - c`.

4. **Return the result**:
   - After updating `min_coins` for all amounts from 1 to `amount`, return `min_coins[-1]` if it's not equal to `amount + 1`.
   - If `min_coins[-1]` is still `amount + 1`, it means the amount cannot be made up by any combination of coins, so return `-1`.

This algorithm uses dynamic programming to compute the minimum number of coins required to make up each amount from 1 to `amount`, ultimately providing the minimum number of coins required to make up the total amount.

---

Thank you for reading my post.

**[⭐️ 9. Palindrome Number video is available from here](https://youtu.be/CijisxopxqM)**

_Explanation source: [original post](https://leetcode.com/problems/coin-change/solutions/8509799/)_

```java
import java.util.*;

public class Solution0322_CoinChange_Approach2 {
    public int coinChange(int[] coins, int amount) {
        int[] minCoins = new int[amount + 1];
        Arrays.fill(minCoins, amount + 1);
        minCoins[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int j = 0; j < coins.length; j++) {
                if (i - coins[j] >= 0) {
                    minCoins[i] = Math.min(minCoins[i], 1 + minCoins[i - coins[j]]);
                }
            }
        }

        return minCoins[amount] != amount + 1 ? minCoins[amount] : -1;        
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0322_CoinChange_Approach3.java`](./Solution0322_CoinChange_Approach3.java)

```java
import java.util.*;

import java.util.Arrays;

public class Solution0322_CoinChange_Approach3 {

    public int coinChange(int[] coins, int amount) {
        if (amount < 0 || coins.length == 0 || coins == null) {
            return 0;
        }
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (i - coin >= 0) {
                    dp[i] = Math.min(dp[i], 1 + dp[i - coin]);
                }
            }
        }

        return dp[amount] != amount + 1 ? dp[amount] : -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0322_CoinChange_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0322_coin_change/java/Solution0322_CoinChange_Approach1Test.java)
- [`Solution0322_CoinChange_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0322_coin_change/java/Solution0322_CoinChange_Approach2Test.java)
- [`Solution0322_CoinChange_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0322_coin_change/java/Solution0322_CoinChange_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
