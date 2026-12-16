[← Back to Dynamic Programming](../../README.md)

# 🧩 #3320 — Count The Number of Winning Sequences (Python)

## 📖 Problem Statement

Alice and Bob are playing a fantasy battle game consisting of `n` rounds where they summon one of three magical creatures each round: a Fire Dragon, a Water Serpent, or an Earth Golem. In each round, players **simultaneously** summon their creature and are awarded points as follows:

  * If one player summons a Fire Dragon and the other summons an Earth Golem, the player who summoned the **Fire Dragon** is awarded a point.
  * If one player summons a Water Serpent and the other summons a Fire Dragon, the player who summoned the **Water Serpent** is awarded a point.
  * If one player summons an Earth Golem and the other summons a Water Serpent, the player who summoned the **Earth Golem** is awarded a point.
  * If both players summon the same creature, no player is awarded a point.



You are given a string `s` consisting of `n` characters `'F'`, `'W'`, and `'E'`, representing the sequence of creatures Alice will summon in each round:

  * If `s[i] == 'F'`, Alice summons a Fire Dragon.
  * If `s[i] == 'W'`, Alice summons a Water Serpent.
  * If `s[i] == 'E'`, Alice summons an Earth Golem.



Bob’s sequence of moves is unknown, but it is guaranteed that Bob will never summon the same creature in two consecutive rounds. Bob _beats_ Alice if the total number of points awarded to Bob after `n` rounds is **strictly greater** than the points awarded to Alice.

Return the number of distinct sequences Bob can use to beat Alice.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** s = "FFF"

**Output:** 3

**Explanation:**

Bob can beat Alice by making one of the following sequences of moves: `"WFW"`, `"FWF"`, or `"WEW"`. Note that other winning sequences like `"WWE"` or `"EWW"` are invalid since Bob cannot make the same move twice in a row.

**Example 2:**

**Input:** s = "FWEFW"

**Output:** 18

**Explanation:**

Bob can beat Alice by making one of the following sequences of moves: `"FWFWF"`, `"FWFWE"`, `"FWEFE"`, `"FWEWE"`, `"FEFWF"`, `"FEFWE"`, `"FEFEW"`, `"FEWFE"`, `"WFEFE"`, `"WFEWE"`, `"WEFWF"`, `"WEFWE"`, `"WEFEF"`, `"WEFEW"`, `"WEWFW"`, `"WEWFE"`, `"EWFWE"`, or `"EWEWE"`.

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s[i]` is one of `'F'`, `'W'`, or `'E'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3320_CountTheNumberOfWinningSequences_test.py`](../../../../../../test/python/dp/lc_3320_count_the_number_of_winning_sequences/Solution3320_CountTheNumberOfWinningSequences_test.py)

### 🐍 Python 1: TLE Solution to Accepted — [`Solution3320_CountTheNumberOfWinningSequences.py`](./Solution3320_CountTheNumberOfWinningSequences.py)

#### 📝 Explanation

**Time-Limit Exceeded (TLE) Solution**

**Accepted Solution**

**Key Differences**

- **Iteration**: The accepted solution uses `for BobCreature in "FWE"` directly, avoiding the index-based access, which reduces overhead and optimizes the solution.
- **Efficiency**: Both solutions use memoization (`@cache`) to avoid recalculating states, but the direct iteration in the accepted solution makes it more concise and faster.

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-winning-sequences/solutions/5924630/)_

```python
class Solution3320_CountTheNumberOfWinningSequences:
    def countWinningSequences(self, s: str) -> int:
        MOD = int(1e9 + 7)
        n = len(s)

        creatures = ["F", "W", "E"]
        outcome = {
            ("F", "F"): 0,
            ("W", "W"): 0,
            ("E", "E"): 0,
            ("F", "E"): 1,
            ("W", "F"): 1,
            ("E", "W"): 1,
            ("E", "F"): -1,
            ("F", "W"): -1,
            ("W", "E"): -1,
        } # takes (Bob, Alice) as input, w.r.t Bob

        @cache
        def helper(ind, score, previous):
            remaining = n - ind
            if score + remaining <= 0:  # early prediction
                return 0

            if ind == n:
                return 1

            AliceCreature = s[ind]

            count = 0
            for i in range(3):
                if i != previous:
                    BobCreature = creatures[i]
                    result = outcome[(BobCreature, AliceCreature)]
                    count = (count + helper(ind + 1, score + result, i)) % MOD

            return count

        return helper(0, 0, -1)
```
