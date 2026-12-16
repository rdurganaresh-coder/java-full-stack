[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3222 — Find the Winning Player in Coin Game (Python)

## 📖 Problem Statement

You are given two **positive** integers `x` and `y`, denoting the number of coins with values 75 and 10 _respectively_.

Alice and Bob are playing a game. Each turn, starting with **Alice** , the player must pick up coins with a **total** value 115. If the player is unable to do so, they **lose** the game.

Return the _name_ of the player who wins the game if both players play **optimally**.

**Example 1:**

**Input:** x = 2, y = 7

**Output:** "Alice"

**Explanation:**

The game ends in a single turn:

  * Alice picks 1 coin with a value of 75 and 4 coins with a value of 10.



**Example 2:**

**Input:** x = 4, y = 11

**Output:** "Bob"

**Explanation:**

The game ends in 2 turns:

  * Alice picks 1 coin with a value of 75 and 4 coins with a value of 10.
  * Bob picks 1 coin with a value of 75 and 4 coins with a value of 10.



**Constraints:**

  * `1 <= x, y <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3222_FindTheWinningPlayerInCoinGame_test.py`](../../../../../../test/python/math_bits/lc_3222_find_the_winning_player_in_coin_game/Solution3222_FindTheWinningPlayerInCoinGame_test.py)

### 🐍 Python 1: Find the Winning Player in Coin Game — [`Solution3222_FindTheWinningPlayerInCoinGame.py`](./Solution3222_FindTheWinningPlayerInCoinGame.py)

#### 📝 Explanation

**Intuition**

Because the available coin denominations are 75 and 10, there is mathematically only one way to form the target sum of 115: exactly one 75-value coin and four 10-value coins (75 + 40 = 115). Any other combination either falls short or exceeds the sum without hitting it exactly.

Because there are no alternative moves to choose from, the game is completely deterministic. We simply need to calculate the maximum number of turns the players can make before running out of the required coins. This limit is dictated by the bottleneck of either the 75-value coins (x) or the 10-value coins (y // 4). If the total number of turns is odd, Alice (the first player) takes the last valid turn and wins. If it is even, Bob takes the last turn and wins.

---

**Approach**

1. Calculate the maximum number of valid moves that can be played using min(x, y // 4).
2. Evaluate the parity of this number. An odd number means Alice wins, while an even number (or 0) means Bob wins.

---

**Complexity**

- Time complexity: $\mathcal{O}(1)$. The solution consists of a single arithmetic operation and conditional check, taking constant time.

- Space complexity: $\mathcal{O}(1)$. We require strictly zero auxiliary space.

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-winning-player-in-coin-game/solutions/8488405/)_

```python
class Solution3222_FindTheWinningPlayerInCoinGame:
    def winningPlayer(self, x: int, y: int) -> str:
        max_turns = min(x, y // 4)

        if max_turns % 2 == 1:
            return "Alice"
        else:
            return "Bob"
```
