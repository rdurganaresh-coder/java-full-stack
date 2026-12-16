[← Back to Dynamic Programming](../../README.md)

# 🧩 #877 — Stone Game (Python)

## 📖 Problem Statement

Alice and Bob play a game with piles of stones. There are an **even** number of piles arranged in a row, and each pile has a **positive** integer number of stones `piles[i]`.

The objective of the game is to end with the most stones. The **total** number of stones across all the piles is **odd** , so there are no ties.

Alice and Bob take turns, with **Alice starting first**. Each turn, a player takes the entire pile of stones either from the **beginning** or from the **end** of the row. This continues until there are no more piles left, at which point the person with the **most stones wins**.

Assuming Alice and Bob play optimally, return `true` _if Alice wins the game, or_`false` _if Bob wins_.

**Example 1:**
    
    
    **Input:** piles = [5,3,4,5]
    **Output:** true
    **Explanation:** 
    Alice starts first, and can only take the first 5 or the last 5.
    Say she takes the first 5, so that the row becomes [3, 4, 5].
    If Bob takes 3, then the board is [4, 5], and Alice takes 5 to win with 10 points.
    If Bob takes the last 5, then the board is [3, 4], and Alice takes 4 to win with 9 points.
    This demonstrated that taking the first 5 was a winning move for Alice, so we return true.
    

**Example 2:**
    
    
    **Input:** piles = [3,7,2,3]
    **Output:** true
    

**Constraints:**

  * `2 <= piles.length <= 500`
  * `piles.length` is **even**.
  * `1 <= piles[i] <= 500`
  * `sum(piles[i])` is **odd**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0877_StoneGame_Approach1_test.py`](../../../../../../test/python/dp/lc_0877_stone_game/Solution0877_StoneGame_Approach1_test.py) · [`Solution0877_StoneGame_Approach2_test.py`](../../../../../../test/python/dp/lc_0877_stone_game/Solution0877_StoneGame_Approach2_test.py) · [`Solution0877_StoneGame_Approach3_test.py`](../../../../../../test/python/dp/lc_0877_stone_game/Solution0877_StoneGame_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0877_StoneGame_Approach1.py`](./Solution0877_StoneGame_Approach1.py)

```python
from functools import lru_cache

class Solution0877_StoneGame_Approach1:
    def stoneGame(self, piles):
        N = len(piles)

        @lru_cache(None)
        def dp(i, j):
            # The value of the game [piles[i], piles[i+1], ..., piles[j]].
            if i > j: return 0
            parity = (j - i - N) % 2
            if parity == 1:  # first player
                return max(piles[i] + dp(i+1,j), piles[j] + dp(i,j-1))
            else:
                return min(-piles[i] + dp(i+1,j), -piles[j] + dp(i,j-1))

        return dp(0, N - 1) > 0
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0877_StoneGame_Approach2.py`](./Solution0877_StoneGame_Approach2.py)

```python
class Solution0877_StoneGame_Approach2:
    def stoneGame(self, piles):
        return True
```

### 🐍 Python 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0877_StoneGame_Approach3.py`](./Solution0877_StoneGame_Approach3.py)

#### 📝 Explanation

---

**Approach**

I used the mathematical observation instead of dynamic programming.

First, I noticed that the number of piles is always even.

This allows Alice to force herself to pick either all even-indexed piles or all odd-indexed piles.

Since the total number of stones is odd, the total stones in even and odd positions cannot be equal.

Alice simply follows the group with the larger total, which guarantees that she finishes with more stones than Bob.

Because this is always possible, the answer is always `true`.

---

_Explanation source: [original post](https://leetcode.com/problems/stone-game/solutions/8435690/)_

```python
class Solution0877_StoneGame_Approach3:
    def stoneGame(self, piles: List[int]) -> bool:
        return True
```
