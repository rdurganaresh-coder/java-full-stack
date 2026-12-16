[← Back to Dynamic Programming](../../README.md)

# 🧩 #2787 — Ways to Express an Integer as Sum of Powers (Python)

## 📖 Problem Statement

Given two **positive** integers `n` and `x`.

Return _the number of ways_`n` _can be expressed as the sum of the_`x^th` _power of**unique** positive integers, in other words, the number of sets of unique integers _`[n_1, n_2, ..., n_k]`_where_`n = n_1^x + n_2^x + ... + n_k^x` _._

Since the result can be very large, return it modulo `10^9 + 7`.

For example, if `n = 160` and `x = 3`, one way to express `n` is `n = 2^3 + 3^3 + 5^3`.

**Example 1:**
    
    
    **Input:** n = 10, x = 2
    **Output:** 1
    **Explanation:** We can express n as the following: n = 3^2 + 1^2 = 10.
    It can be shown that it is the only way to express 10 as the sum of the 2^nd power of unique integers.
    

**Example 2:**
    
    
    **Input:** n = 4, x = 1
    **Output:** 2
    **Explanation:** We can express n in the following ways:
    - n = 4^1 = 4.
    - n = 3^1 + 1^1 = 4.
    

**Constraints:**

  * `1 <= n <= 300`
  * `1 <= x <= 5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach1_test.py`](../../../../../../test/python/dp/lc_2787_ways_to_express_an_integer_as_sum_of_powers/Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach1_test.py) · [`Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach2_test.py`](../../../../../../test/python/dp/lc_2787_ways_to_express_an_integer_as_sum_of_powers/Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach2_test.py) · [`Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach3_test.py`](../../../../../../test/python/dp/lc_2787_ways_to_express_an_integer_as_sum_of_powers/Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach1.py`](./Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach1.py)

```python
class Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach1:
    def numberOfWays(self, n: int, x: int) -> int:
        MOD = 10**9 + 7
        dp = [[0] * (n + 1) for _ in range(n + 1)]
        dp[0][0] = 1
        for i in range(1, n + 1):
            val = i**x
            for j in range(n + 1):
                dp[i][j] = dp[i - 1][j]
                if j >= val:
                    dp[i][j] = (dp[i][j] + dp[i - 1][j - val]) % MOD
        return dp[n][n]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach2.py`](./Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach2.py)

```python
class Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach2:
    def numberOfWays(self, n: int, x: int) -> int:
        MOD = 10**9 + 7
        dp = [0] * (n + 1)
        dp[0] = 1

        for i in range(1, n + 1):
            val = i**x
            if val > n:
                break
            for j in range(n, val - 1, -1):
                dp[j] = (dp[j] + dp[j - val]) % MOD

        return dp[n]
```

### 🐍 Python 3: ✅ Simple Trick 💡🚀| 100% Runtime Beat 🚀 | 🧩 Optimal Sum of Powers using 1D DP 💡         — [`Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach3.py`](./Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach3.py)

#### 📝 Explanation

**🔥 100% Runtime | 🧩 Ways to Express an Integer as Sum of Powers | Cleanest O(n) Space DP 💡**

**Intuition 🧠**

We are asked:
> How many different sets of **unique** positive integers, when each is raised to the power `x`, sum up exactly to `n`?

This is basically a **subset sum problem** —
but instead of directly using the integers themselves,
we use their `x`-th powers.

Example:
- `n = 10`, `x = 2`
- Possible powers:
  - 1² = 1
  - 2² = 4
  - 3² = 9
  (4² = 16 > 10, so stop here)
- Only one valid combination exists:
  **9 + 1** → `(3² + 1²)`

---

**Approach 🚀**

We can solve this using **1D Dynamic Programming**, similar to **0/1 Knapsack**.

**Step 1: Precompute possible powers**

Loop over integers starting from 1,
raise each to the `x`-th power,
stop when the power exceeds `n`.

---

**Step 2: DP definition**

Let:
dp[s] = number of ways to form sum s
using the powers considered so far

- `dp[0] = 1` → one way to make sum 0 (choose nothing)
- `dp[1..n] = 0` initially

---

**Step 3: Iterate over each power**

For each power `p`:
- Loop **backwards** from `n` down to `p`
- Update:dp[sum] += dp[sum - p]

Backward looping ensures each power is used **at most once**.

---

**Step 4: Answer**

`dp[n]` will contain the total number of valid combinations.

---

**Example Walkthrough 📝**

**n = 10, x = 2**
Powers = [1, 4, 9]
Initial:dp = [1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]

**Using power 1:**
We update from sum = 10 → 1:
Now dp = `[1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1]`

**Using power 4:**
Update from sum = 10 → 4:
dp[4] = dp[4] + dp[0] = 2 (either 4 alone or four 1’s)
... updates continue.

**Using power 9:**
Only affects dp[9] and dp[10]:
dp[9] = dp[9] + dp[0] = 2
dp[10] = dp[10] + dp[1] = 1

Final:dp[10] = 1 → Only one valid combination: 9 + 1

---

**Complexity Analysis 📊**

Let `m` be the number of powers ≤ `n`
(`m` ≤ 14 for given constraints)

- **Time:** O(m·n) → At most ~4200 operations for n=300
- **Space:** O(n) → Only a single dp array

---

_Explanation source: [original post](https://leetcode.com/problems/ways-to-express-an-integer-as-sum-of-powers/solutions/7069656/)_

```python
MOD = 1_000_000_007

class Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach3:
    def numberOfWays(self, n: int, x: int) -> int:
        # precompute powers
        powers = []
        i = 1
        while True:
            p = pow(i, x)
            if p > n:
                break
            powers.append(p)
            i += 1

        dp = [0] * (n + 1)
        dp[0] = 1
        for p in powers:
            for s in range(n, p - 1, -1):
                dp[s] = (dp[s] + dp[s - p]) % MOD

        return dp[n]
```
