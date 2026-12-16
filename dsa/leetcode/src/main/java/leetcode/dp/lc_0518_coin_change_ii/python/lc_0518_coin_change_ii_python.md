[← Back to Dynamic Programming](../../README.md)

# 🧩 #518 — Coin Change II (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0518_CoinChangeIi_Approach1_test.py`](../../../../../../test/python/dp/lc_0518_coin_change_ii/Solution0518_CoinChangeIi_Approach1_test.py) · [`Solution0518_CoinChangeIi_Approach2_test.py`](../../../../../../test/python/dp/lc_0518_coin_change_ii/Solution0518_CoinChangeIi_Approach2_test.py) · [`Solution0518_CoinChangeIi_Approach3_test.py`](../../../../../../test/python/dp/lc_0518_coin_change_ii/Solution0518_CoinChangeIi_Approach3_test.py)

### 🐍 Python 1: 【Video】Dynamic Programming Solution — [`Solution0518_CoinChangeIi_Approach1.py`](./Solution0518_CoinChangeIi_Approach1.py)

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

```python
class Solution0518_CoinChangeIi_Approach1:
    def change(self, amount: int, coins: List[int]) -> int:

        dp = [0] * (amount + 1)
        dp[0] = 1

        for c in coins:
            for a in range(c, amount + 1): # I updated my code here. (start from c and remove if statement. In the video, start from 1).
                dp[a] += dp[a-c]

        return dp[amount]
```

### 🐍 Python 2: [Using DP🔥] | Easiest Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0518_CoinChangeIi_Approach2.py`](./Solution0518_CoinChangeIi_Approach2.py)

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

```python
class Solution0518_CoinChangeIi_Approach2:
    def change(self, amount: int, coins: List[int]) -> int:
        n = len(coins)
        dp = [[0] * (amount + 1) for _ in range(n + 1)]

        for i in range(n + 1):
            dp[i][0] = 1

        for i in range(1, n + 1):
            for j in range(1, amount + 1):
                if coins[i-1] <= j:
                    dp[i][j] = dp[i][j - coins[i-1]] + dp[i-1][j]
                else:
                    dp[i][j] = dp[i-1][j]

        return dp[n][amount]
```

### 🐍 Python 3: NeetCode Python — [`Solution0518_CoinChangeIi_Approach3.py`](./Solution0518_CoinChangeIi_Approach3.py)

```python
class Solution0518_CoinChangeIi_Approach3:
    def change(self, amount: int, coins: List[int]) -> int:
        # MEMOIZATION
        # Time: O(n*m)
        # Memory: O(n*m)
        cache = {}

        def dfs(i, a):
            if a == amount:
                return 1
            if a > amount:
                return 0
            if i == len(coins):
                return 0
            if (i, a) in cache:
                return cache[(i, a)]

            cache[(i, a)] = dfs(i, a + coins[i]) + dfs(i + 1, a)
            return cache[(i, a)]

        return dfs(0, 0)

        # DYNAMIC PROGRAMMING
        # Time: O(n*m)
        # Memory: O(n*m)
        dp = [[0] * (len(coins) + 1) for i in range(amount + 1)]
        dp[0] = [1] * (len(coins) + 1)
        for a in range(1, amount + 1):
            for i in range(len(coins) - 1, -1, -1):
                dp[a][i] = dp[a][i + 1]
                if a - coins[i] >= 0:
                    dp[a][i] += dp[a - coins[i]][i]
        return dp[amount][0]

        # DYNAMIC PROGRAMMING
        # Time: O(n*m)
        # Memory: O(n) where n = amount
        dp = [0] * (amount + 1)
        dp[0] = 1
        for i in range(len(coins) - 1, -1, -1):
            nextDP = [0] * (amount + 1)
            nextDP[0] = 1

            for a in range(1, amount + 1):
                nextDP[a] = dp[a]
                if a - coins[i] >= 0:
                    nextDP[a] += nextDP[a - coins[i]]
            dp = nextDP
        return dp[amount]
```
