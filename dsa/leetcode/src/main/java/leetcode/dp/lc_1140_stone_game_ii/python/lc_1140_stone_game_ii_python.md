[← Back to Dynamic Programming](../../README.md)

# 🧩 #1140 — Stone Game II (Python)

## 📖 Problem Statement

Alice and Bob continue their games with piles of stones. There are a number of piles **arranged in a row** , and each pile has a positive integer number of stones `piles[i]`. The objective of the game is to end with the most stones.

Alice and Bob take turns, with Alice starting first.

On each player's turn, that player can take **all the stones** in the **first** `X` remaining piles, where `1 <= X <= 2M`. Then, we set `M = max(M, X)`. Initially, M = 1.

The game continues until all the stones have been taken.

Assuming Alice and Bob play optimally, return the maximum number of stones Alice can get.

**Example 1:**

**Input:** piles = [2,7,9,4,4]

**Output:** 10

**Explanation:**

  * If Alice takes one pile at the beginning, Bob takes two piles, then Alice takes 2 piles again. Alice can get `2 + 4 + 4 = 10` stones in total.
  * If Alice takes two piles at the beginning, then Bob can take all three piles left. In this case, Alice get `2 + 7 = 9` stones in total.



So we return 10 since it's larger.

**Example 2:**

**Input:** piles = [1,2,3,4,5,100]

**Output:** 104

**Constraints:**

  * `1 <= piles.length <= 100`
  * `1 <= piles[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1140_StoneGameIi_Approach1_test.py`](../../../../../../test/python/dp/lc_1140_stone_game_ii/Solution1140_StoneGameIi_Approach1_test.py) · [`Solution1140_StoneGameIi_Approach2_test.py`](../../../../../../test/python/dp/lc_1140_stone_game_ii/Solution1140_StoneGameIi_Approach2_test.py) · [`Solution1140_StoneGameIi_Approach3_test.py`](../../../../../../test/python/dp/lc_1140_stone_game_ii/Solution1140_StoneGameIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1140_StoneGameIi_Approach1.py`](./Solution1140_StoneGameIi_Approach1.py)

```python
class Solution1140_StoneGameIi_Approach1:
    def stoneGameII(self, piles: List[int]) -> int:
        # Initialize the memoization table
        memo = [[0] * len(piles) for _ in range(len(piles))]
        # Initialize the suffixSum array
        suffix_sum = piles[:]

        # Compute the suffix sums
        for i in range(len(suffix_sum) - 2, -1, -1):
            suffix_sum[i] += suffix_sum[i + 1]

        # Call the recursive function to find the maximum stones Alex can collect
        return self.max_stones(suffix_sum, 1, 0, memo)

    def max_stones(
        self,
        suffix_sum: List[int],
        max_till_now: int,
        curr_index: int,
        memo: List[List[int]],
    ) -> int:
        # If the current index plus twice the maxTillNow exceeds the array size, take all remaining stones
        if curr_index + 2 * max_till_now >= len(suffix_sum):
            return suffix_sum[curr_index]

        # Return the memoized result if it exists
        if memo[curr_index][max_till_now] > 0:
            return memo[curr_index][max_till_now]

        # Initialize the result to a very large number (infinity)
        res = float("inf")

        # Iterate through possible moves and calculate the minimum result for the opponent
        for i in range(1, 2 * max_till_now + 1):
            res = min(
                res,
                self.max_stones(
                    suffix_sum,
                    max(i, max_till_now),
                    curr_index + i,
                    memo,
                ),
            )

        # Memoize the result as the current suffix sum minus the opponent's best outcome
        memo[curr_index][max_till_now] = suffix_sum[curr_index] - res
        return memo[curr_index][max_till_now]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1140_StoneGameIi_Approach2.py`](./Solution1140_StoneGameIi_Approach2.py)

```python
class Solution1140_StoneGameIi_Approach2:
    def stoneGameII(self, piles: List[int]) -> int:
        length = len(piles)
        dp = [[0 for _ in range(length + 1)] for _ in range(length + 1)]

        # Store suffix sum for all possible suffix
        suffix_sum = [0 for _ in range(length + 1)]
        for i in range(length - 1, -1, -1):
            suffix_sum[i] = suffix_sum[i + 1] + piles[i]

        # Initialize the dp array.
        for i in range(length + 1):
            dp[i][length] = suffix_sum[i]

        # Start from the last index to store the future state first.
        for index in range(length - 1, -1, -1):
            for max_till_now in range(length - 1, 0, -1):
                for X in range(1, min(2 * max_till_now, length - index) + 1):
                    dp[index][max_till_now] = max(
                        dp[index][max_till_now],
                        suffix_sum[index] - dp[index + X][max(max_till_now, X)],
                    )
        return dp[0][1]
```

### 🐍 Python 3: Beginner-Friendly + Top Down DP solution — [`Solution1140_StoneGameIi_Approach3.py`](./Solution1140_StoneGameIi_Approach3.py)

#### 📝 Explanation

**Top Down DP**

Stones are taken starting from the left. Since the remaining stones always form a continuous suffix, we can use $i$ to represent the starting index of the remaining stones.

Besides $i$, the number of piles the current player can take is constrained by $M$. Therefore, the current state can be represented by the pair $(i,M)$.

Because both Alice and Bob play optimally, the same state definition can be used for either player.

---

Since the total number of stones is fixed, maximizing the current player's stones is equivalent to minimizing the stones the opponent can obtain.

Define $dfs(i, M)$ as the maximum number of stones the current player can obtain when the game is at index $i$ with the current limit $M$.

If the current player takes $X$ piles, where $1\le X\le2M$, the opponent starts from $i+X$ with

- $$
M'=\max(M,X)
$$

The opponent can then obtain $dfs(i+X,\max(M,X))$ stones.

Therefore, the current player's score for this move is:

- $$
piles[i]-dfs(i+X,\max(M,X))
$$

To maximize the current player's score, we choose the move that minimizes the opponent's maximum score:

$$
\begin{aligned}
dfs(i,M)=piles[i]-\min_{1\le X\le2M}dfs(i+X,\max(M,X))
\end{aligned}
$$

---

{:align=center}

---

To calculate the number of remaining stones in $O(1)$, we first convert `piles` into suffix sums.

After preprocessing,

- $$
piles[i]=\sum_{k=i}^{n-1}piles[k]
$$

Thus, `piles[i]` directly gives the total number of remaining stones.

If:

- $$
i+2M\ge n
$$

the current player can take all remaining stones, so

- $$
dfs(i,M)=piles[i]
$$

Initially, all stones remain and $M=1$, so we call

- $$
dfs(0,1)
$$

---

The same state $(i,M)$ can be reached through different sequences of moves. To avoid recomputing the same state, we cache each result of $dfs(i,M)$.

{:style='width:200px'}

TC: $O(n^3)$ | SC: $O(n^2)$

_Explanation source: [original post](https://leetcode.com/problems/stone-game-ii/solutions/8449845/)_

```python
class Solution1140_StoneGameIi_Approach3:
    def stoneGameII(self, piles: List[int]) -> int:
        for i in range(len(piles) - 2, -1, -1):
            piles[i] += piles[i + 1]

        @cache
        def dfs(i, M):
            if i + M * 2 >= len(piles):
                return piles[i]

            return piles[i] - min(dfs(i + j, max(M, j)) for j in range(1, M * 2 + 1))

        return dfs(0, 1)
```
