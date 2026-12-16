[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3238 — Find the Number of Winning Players (Python)

## 📖 Problem Statement

You are given an integer `n` representing the number of players in a game and a 2D array `pick` where `pick[i] = [x_i, y_i]` represents that the player `x_i` picked a ball of color `y_i`.

Player `i` **wins** the game if they pick **strictly more** than `i` balls of the **same** color. In other words,

  * Player 0 wins if they pick any ball.
  * Player 1 wins if they pick at least two balls of the _same_ color.
  * ...
  * Player `i` wins if they pick at least `i + 1` balls of the _same_ color.



Return the number of players who **win** the game.

**Note** that _multiple_ players can win the game.

**Example 1:**

**Input:** n = 4, pick = [[0,0],[1,0],[1,0],[2,1],[2,1],[2,0]]

**Output:** 2

**Explanation:**

Player 0 and player 1 win the game, while players 2 and 3 do not win.

**Example 2:**

**Input:** n = 5, pick = [[1,1],[1,2],[1,3],[1,4]]

**Output:** 0

**Explanation:**

No player wins the game.

**Example 3:**

**Input:** n = 5, pick = [[1,1],[2,4],[2,4],[2,4]]

**Output:** 1

**Explanation:**

Player 2 wins the game by picking 3 balls with color 4.

**Constraints:**

  * `2 <= n <= 10`
  * `1 <= pick.length <= 100`
  * `pick[i].length == 2`
  * `0 <= x_i <= n - 1 `
  * `0 <= y_i <= 10`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3238_FindTheNumberOfWinningPlayers_test.py`](../../../../../../test/python/arrays/lc_3238_find_the_number_of_winning_players/Solution3238_FindTheNumberOfWinningPlayers_test.py)

### 🐍 Python 1: winningPlayerCount: easy O(m+n) solution. BEAT 100%. ✅ — [`Solution3238_FindTheNumberOfWinningPlayers.py`](./Solution3238_FindTheNumberOfWinningPlayers.py)

#### 📝 Explanation

**Intuition**

The goal is to determine the number of players who have won based on their color picks. Each player can pick a color multiple times. A player is considered a winner if they have picked any color more times than their own ID.

**Approach**

1. Initialize a counter `winning` to zero to keep track of the number of winners.
2. Create a hashmap to store the count of each color picked by each player. The keys are player IDs, and the values are arrays of size 11 initialized to zero.
3. Iterate through each pick and update the corresponding color count for each player in the hashmap.
4. Iterate through each player and check if they have picked any color more times than their own ID. If so, increment the `winning` counter.
5. Return the `winning` counter.

**Complexity**

- Time complexity:
O(m+n)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-winning-players/solutions/6340492/)_

```python
class Solution3238_FindTheNumberOfWinningPlayers:
    def winningPlayerCount(self, n: int, pick: List[List[int]]) -> int:
        winning=0
        hashmap={Id:[0]*11 for Id in range(n)}
        for Id,color in pick:
            hashmap[Id][color]+=1
        for Id in range(n):
            if(max(hashmap[Id])>Id): winning+=1
        return winning
```
