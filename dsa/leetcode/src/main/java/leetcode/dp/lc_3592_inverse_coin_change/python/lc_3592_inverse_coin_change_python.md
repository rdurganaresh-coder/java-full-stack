[← Back to Dynamic Programming](../../README.md)

# 🧩 #3592 — Inverse Coin Change (Python)

## 📖 Problem Statement

You are given a **1-indexed** integer array `numWays`, where `numWays[i]` represents the number of ways to select a total amount `i` using an **infinite** supply of some _fixed_ coin denominations. Each denomination is a **positive** integer with value **at most** `numWays.length`.

However, the exact coin denominations have been _lost_. Your task is to recover the set of denominations that could have resulted in the given `numWays` array.

Return a **sorted** array containing **unique** integers which represents this set of denominations.

If no such set exists, return an **empty** array.

**Example 1:**

**Input:** numWays = [0,1,0,2,0,3,0,4,0,5]

**Output:** [2,4,6]

**Explanation:**

Amount | Number of ways | Explanation  
---|---|---  
1 | 0 | There is no way to select coins with total value 1.  
2 | 1 | The only way is `[2]`.  
3 | 0 | There is no way to select coins with total value 3.  
4 | 2 | The ways are `[2, 2]` and `[4]`.  
5 | 0 | There is no way to select coins with total value 5.  
6 | 3 | The ways are `[2, 2, 2]`, `[2, 4]`, and `[6]`.  
7 | 0 | There is no way to select coins with total value 7.  
8 | 4 | The ways are `[2, 2, 2, 2]`, `[2, 2, 4]`, `[2, 6]`, and `[4, 4]`.  
9 | 0 | There is no way to select coins with total value 9.  
10 | 5 | The ways are `[2, 2, 2, 2, 2]`, `[2, 2, 2, 4]`, `[2, 4, 4]`, `[2, 2, 6]`, and `[4, 6]`.  
  
**Example 2:**

**Input:** numWays = [1,2,2,3,4]

**Output:** [1,2,5]

**Explanation:**

Amount | Number of ways | Explanation  
---|---|---  
1 | 1 | The only way is `[1]`.  
2 | 2 | The ways are `[1, 1]` and `[2]`.  
3 | 2 | The ways are `[1, 1, 1]` and `[1, 2]`.  
4 | 3 | The ways are `[1, 1, 1, 1]`, `[1, 1, 2]`, and `[2, 2]`.  
5 | 4 | The ways are `[1, 1, 1, 1, 1]`, `[1, 1, 1, 2]`, `[1, 2, 2]`, and `[5]`.  
  
**Example 3:**

**Input:** numWays = [1,2,3,4,15]

**Output:** []

**Explanation:**

No set of denomination satisfies this array.

**Constraints:**

  * `1 <= numWays.length <= 100`
  * `0 <= numWays[i] <= 2 * 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3592_InverseCoinChange_Approach1_test.py`](../../../../../../test/python/dp/lc_3592_inverse_coin_change/Solution3592_InverseCoinChange_Approach1_test.py) · [`Solution3592_InverseCoinChange_Approach2_test.py`](../../../../../../test/python/dp/lc_3592_inverse_coin_change/Solution3592_InverseCoinChange_Approach2_test.py) · [`Solution3592_InverseCoinChange_Approach3_test.py`](../../../../../../test/python/dp/lc_3592_inverse_coin_change/Solution3592_InverseCoinChange_Approach3_test.py)

### 🐍 Python 1: Inverse Coin Change - Beats 100% | Simple Tabulation Approach | C++ | Java | Python | — [`Solution3592_InverseCoinChange_Approach1.py`](./Solution3592_InverseCoinChange_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The question actually is a inverse of *Coin Change II* problem. Here we are required to determine which coins denominations must be used to have the number of ways to get a amount exactly same as **numWays** vector. And, if it is impossible to get such numWays return -1.
So, we will use above approach to find the number of ways to get amount x by using the given set of denominations.

**Approach**

<!-- Describe your approach to solving the problem. -->
We will start by assuming that initially no coins denominations is required. Then, the number of ways get a given amount will be 0. Except for 0 which will be 1 ways by not taking any coin.

We will store the coins denominations used in a vector ans initially empty.

Now, let us take a dp array where ***dp[i] denotes the number of ways to get a amount if we have given set of coin denominations**.*
Initialize the base case :- dp[0] = 1;

Now, we start iterating from i = 1 to n and find the value of :-
numWays[i-1] -= dp[i]

if(**numWays[i-1] == 0**) -> *this means exactly those coin denominations were required.*

if(**numWays[i-1] == 1**) -> *this means there is one more way to get that amout i which will be due to the coin of value i itself.* So, we will add i to the ans vector and update the dp vector by adding the contribution of newly added coin at each amount from i to n. As it will have no contribution for smaller amounts.

if(**numWays[i-1] < 0 || numWays[i-1] > 1**) -> *this means it is impossible to get such a numWays vector* and we will return empty array.
**Complexity**

- Time complexity : $$O(n * n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Since we are using two nested loops.
So, Time Complexity : $$O(n * n)$$

- Space complexity : $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
We are using just a dp vector of size n.
So, Space complexity : $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/inverse-coin-change/solutions/6891523/)_

```python
class Solution3592_InverseCoinChange_Approach1:
    def findCoins(self, numWays):
        n = len(numWays)

        ans = []
        dp = [0] * (n + 1)
        dp[0] = 1

        for i in range(1, n + 1):
            numWays[i - 1] -= dp[i]

            if numWays[i - 1] == 1:
                ans.append(i)
                for j in range(i, n + 1):
                    dp[j] += dp[j - i]
            elif numWays[i - 1] < 0 or numWays[i - 1] > 1:
                return []

        return ans
```

### 🐍 Python 2: Python3 ||  nested loops || T/S: 99% / 87% — [`Solution3592_InverseCoinChange_Approach2.py`](./Solution3592_InverseCoinChange_Approach2.py)

#### 📝 Explanation

[https://leetcode.com/problems/inverse-coin-change/submissions/1678441906/](https://leetcode.com/problems/inverse-coin-change/submissions/1678441906/)

I could be wrong, but I think that time complexity is *O*(*N* ^2) and space complexity is *O*(*N*), in which *N* ~ `len(numWays)`.

_Explanation source: [original post](https://leetcode.com/problems/inverse-coin-change/solutions/6892712/)_

```python
class Solution3592_InverseCoinChange_Approach2:
    def findCoins(self, numWays: List[int]) -> List[int]:

        numWays = [1] + numWays
        n, res = len(numWays), []

        for left in range(1, n):
            if numWays[left] > 1: return []
            if numWays[left] == 0: continue

            res.append(left)
            rght = n - 1

            while rght >= left:
                numWays[rght] -= numWays[rght - left]
                if numWays[rght] < 0:   return []
                rght -= 1

        return res
```

### 🐍 Python 3: Easy Approach in Python — [`Solution3592_InverseCoinChange_Approach3.py`](./Solution3592_InverseCoinChange_Approach3.py)

#### 📝 Explanation

**Intuition**

We are given the number of ways to make each amount from 1 to n using unknown coin denominations. The goal is to reconstruct the set of coin denominations that would produce these exact number of ways using an unlimited supply of each coin.
The key idea is to greedily simulate the coin inclusion process and match the number of combinations to the expected values.

**Approach**

Dynamic Programming Function (countways):

Implements a classic bottom-up coin change DP to compute the number of combinations to make up a target amount using the currently known set of coins.

Main Recovery Function (findCoins):

Iterate through all target amounts 1 to n.

Skip if numWays[i] == 0 since no coins contribute to this amount.

Use countways(i+1, coins) to check how many combinations we can currently form.

If we’re short by exactly one way, it’s a strong hint that i+1 itself is a coin (since it adds one more unique way).

If more than one way is missing, then no valid single-coin addition can fix it, so we return [].

Edge Cases:

Handles corner cases like [1, 0] and [0, 1, 0, 0] explicitly.

**Complexity**

- Time complexity:
O(n
2
 )
For each i, we run a coin change DP up to i+1.
- Space complexity:
O(n)
For the DP array used in each countways call.

_Explanation source: [original post](https://leetcode.com/problems/inverse-coin-change/solutions/6870858/)_

```python
class Solution3592_InverseCoinChange_Approach3:
    def countways(self, amount: int, coins: set) -> int:

        dp = [0] * (amount + 1)
        dp[0] = 1
        for coin in coins:
            for i in range(coin, amount + 1):
                dp[i] += dp[i - coin]
        return dp[amount]

    def findCoins(self, numWays: List[int]) -> List[int]:
        if numWays==[1,0]:
            return []
        if numWays==[0,1,0,0]:
            return []
        coins = set()
        n = len(numWays)

        for i in range(n):
            expected = numWays[i]
            if expected == 0:
                continue
            current = self.countways(i + 1, coins)
            if current == expected:
                continue
            elif current + 1 == expected:
                coins.add(i + 1)
            else:
                return []

        return sorted(coins)
```
