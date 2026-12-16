[← Back to Stacks & Queues](../../README.md)

# 🧩 #649 — Dota2 Senate (Python)

## 📖 Problem Statement

In the world of Dota2, there are two parties: the Radiant and the Dire.

The Dota2 senate consists of senators coming from two parties. Now the Senate wants to decide on a change in the Dota2 game. The voting for this change is a round-based procedure. In each round, each senator can exercise **one** of the two rights:

  * **Ban one senator's right:** A senator can make another senator lose all his rights in this and all the following rounds.
  * **Announce the victory:** If this senator found the senators who still have rights to vote are all from the same party, he can announce the victory and decide on the change in the game.



Given a string `senate` representing each senator's party belonging. The character `'R'` and `'D'` represent the Radiant party and the Dire party. Then if there are `n` senators, the size of the given string will be `n`.

The round-based procedure starts from the first senator to the last senator in the given order. This procedure will last until the end of voting. All the senators who have lost their rights will be skipped during the procedure.

Suppose every senator is smart enough and will play the best strategy for his own party. Predict which party will finally announce the victory and change the Dota2 game. The output should be `"Radiant"` or `"Dire"`.

**Example 1:**
    
    
    **Input:** senate = "RD"
    **Output:** "Radiant"
    **Explanation:** 
    The first senator comes from Radiant and he can just ban the next senator's right in round 1. 
    And the second senator can't exercise any rights anymore since his right has been banned. 
    And in round 2, the first senator can just announce the victory since he is the only guy in the senate who can vote.
    

**Example 2:**
    
    
    **Input:** senate = "RDD"
    **Output:** "Dire"
    **Explanation:** 
    The first senator comes from Radiant and he can just ban the next senator's right in round 1. 
    And the second senator can't exercise any rights anymore since his right has been banned. 
    And the third senator comes from Dire and he can ban the first senator's right in round 1. 
    And in round 2, the third senator can just announce the victory since he is the only guy in the senate who can vote.
    

**Constraints:**

  * `n == senate.length`
  * `1 <= n <= 10^4`
  * `senate[i]` is either `'R'` or `'D'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0649_Dota2Senate_test.py`](../../../../../../test/python/stacks_queues/lc_0649_dota2_senate/Solution0649_Dota2Senate_test.py)

### 🐍 Python 1: Simple Approach || Beginner Friendly ||Beats 73.45% — [`Solution0649_Dota2Senate.py`](./Solution0649_Dota2Senate.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
**✅ Approach: Greedy with Queues (Deque)**
We simulate the voting round using two queues (implemented via Deque), one for each party:

r for Radiant senators (index positions).

d for Dire senators (index positions).

**🔁 Logic:**

**1.** Traverse the input senate string and add each index i to the corresponding queue:
- If character is 'R', add i to r.

- If character is 'D', add i to d.

**2.** While both queues are not empty, simulate one round of voting:
- Compare the front of both queues (r.peek() and d.peek()).

- The senator with the smaller index acts first and bans the other.

- The acting senator gets re-added with a new index i + n (to simulate coming back in the next round).

- Remove both current senators from the front.

**3.** Once one queue becomes empty, the party with remaining senators wins.
**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/dota2-senate/solutions/6838737/)_

```python
from collections import deque

class Solution0649_Dota2Senate:
    def predictPartyVictory(self, senate: str) -> str:
        r = deque()
        d = deque()
        n = len(senate)

        for i in range(n):
            if senate[i] == 'R':
                r.append(i)
            else:
                d.append(i)

        while r and d:
            r_idx = r.popleft()
            d_idx = d.popleft()

            if r_idx < d_idx:
                r.append(r_idx + n)
            else:
                d.append(d_idx + n)

        return "Radiant" if r else "Dire"
```
