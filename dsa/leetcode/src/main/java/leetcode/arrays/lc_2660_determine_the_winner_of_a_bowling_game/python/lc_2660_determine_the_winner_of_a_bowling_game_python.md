[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2660 — Determine the Winner of a Bowling Game (Python)

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `player1` and `player2`, representing the number of pins that player 1 and player 2 hit in a bowling game, respectively.

The bowling game consists of `n` turns, and the number of pins in each turn is exactly 10.

Assume a player hits `x_i` pins in the i^th turn. The value of the i^th turn for the player is:

  * `2x_i` if the player hits 10 pins **in either (i - 1)^th or (i - 2)^th turn**.
  * Otherwise, it is `x_i`.



The **score** of the player is the sum of the values of their `n` turns.

Return

  * 1 if the score of player 1 is more than the score of player 2,
  * 2 if the score of player 2 is more than the score of player 1, and
  * 0 in case of a draw.



**Example 1:**

**Input:** player1 = [5,10,3,2], player2 = [6,5,7,3]

**Output:** 1

**Explanation:**

The score of player 1 is 5 + 10 + 2*3 + 2*2 = 25.

The score of player 2 is 6 + 5 + 7 + 3 = 21.

**Example 2:**

**Input:** player1 = [3,5,7,6], player2 = [8,10,10,2]

**Output:** 2

**Explanation:**

The score of player 1 is 3 + 5 + 7 + 6 = 21.

The score of player 2 is 8 + 10 + 2*10 + 2*2 = 42.

**Example 3:**

**Input:** player1 = [2,3], player2 = [4,1]

**Output:** 0

**Explanation:**

The score of player1 is 2 + 3 = 5.

The score of player2 is 4 + 1 = 5.

**Example 4:**

**Input:** player1 = [1,1,1,10,10,10,10], player2 = [10,10,10,10,1,1,1]

**Output:** 2

**Explanation:**

The score of player1 is 1 + 1 + 1 + 10 + 2*10 + 2*10 + 2*10 = 73.

The score of player2 is 10 + 2*10 + 2*10 + 2*10 + 2*1 + 2*1 + 1 = 75.

**Constraints:**

  * `n == player1.length == player2.length`
  * `1 <= n <= 1000`
  * `0 <= player1[i], player2[i] <= 10`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2660_DetermineTheWinnerOfABowlingGame_Approach1_test.py`](../../../../../../test/python/arrays/lc_2660_determine_the_winner_of_a_bowling_game/Solution2660_DetermineTheWinnerOfABowlingGame_Approach1_test.py) · [`Solution2660_DetermineTheWinnerOfABowlingGame_Approach2_test.py`](../../../../../../test/python/arrays/lc_2660_determine_the_winner_of_a_bowling_game/Solution2660_DetermineTheWinnerOfABowlingGame_Approach2_test.py)

### 🐍 Python 1: 2660. Determine the Winner of a Bowling Ga..., Time complexity: O(N), Space complexity: O(1) — [`Solution2660_DetermineTheWinnerOfABowlingGame_Approach1.py`](./Solution2660_DetermineTheWinnerOfABowlingGame_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/determine-the-winner-of-a-bowling-game/solutions/6176956/)_

```python
class Solution2660_DetermineTheWinnerOfABowlingGame_Approach1:
    def isWinner(self, player_1_scores, player_2_scores):
        len_player_1_scores = len(player_1_scores)
        len_player_2_scores = len(player_2_scores)
        sum_player_1_scores = 0
        sum_player_2_scores = 0
        i = 0
        while (i < len_player_1_scores):
            sum_player_1_scores += 2 * player_1_scores[i] if (i >= 1 and player_1_scores[i-1] == 10) or (i >= 2 and player_1_scores[i-2] == 10) else player_1_scores[i]
            sum_player_2_scores += 2 * player_2_scores[i] if (i >= 1 and player_2_scores[i-1] == 10) or (i >= 2 and player_2_scores[i-2] == 10) else player_2_scores[i]
            i += 1

        if (sum_player_1_scores == sum_player_2_scores):
            return 0
        elif (sum_player_1_scores > sum_player_2_scores):
            return 1
        elif (sum_player_1_scores < sum_player_2_scores):
            return 2
```

### 🐍 Python 2: Python Elegant & Short — [`Solution2660_DetermineTheWinnerOfABowlingGame_Approach2.py`](./Solution2660_DetermineTheWinnerOfABowlingGame_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n+m)$$
- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/determine-the-winner-of-a-bowling-game/solutions/3469409/)_

```python
class Solution2660_DetermineTheWinnerOfABowlingGame_Approach2:
    def isWinner(self, player_a: list[int], player_b: list[int]) -> int:
        score_a = self.get_score(player_a)
        score_b = self.get_score(player_b)

        if score_a > score_b:
            return 1
        elif score_a < score_b:
            return 2
        else:
            return 0

    @staticmethod
    def get_score(player: list[int]) -> int:
        total_score = 0

        for i, score in enumerate(player):
            if i > 0 and player[i - 1] == 10:
                total_score += 2 * score
            elif i > 1 and player[i - 2] == 10:
                total_score += 2 * score
            else:
                total_score += score

        return total_score
```
