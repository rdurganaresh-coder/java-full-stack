[← Back to Dynamic Programming](../../README.md)

# 🧩 #1690 — Stone Game VII (Python)

## 📖 Problem Statement

Alice and Bob take turns playing a game, with **Alice starting first**.

There are `n` stones arranged in a row. On each player's turn, they can **remove** either the leftmost stone or the rightmost stone from the row and receive points equal to the **sum** of the remaining stones' values in the row. The winner is the one with the higher score when there are no stones left to remove.

Bob found that he will always lose this game (poor Bob, he always loses), so he decided to **minimize the score's difference**. Alice's goal is to **maximize the difference** in the score.

Given an array of integers `stones` where `stones[i]` represents the value of the `i^th` stone **from the left** , return _the**difference** in Alice and Bob's score if they both play **optimally**._

**Example 1:**
    
    
    **Input:** stones = [5,3,1,4,2]
    **Output:** 6
    **Explanation:** 
    - Alice removes 2 and gets 5 + 3 + 1 + 4 = 13 points. Alice = 13, Bob = 0, stones = [5,3,1,4].
    - Bob removes 5 and gets 3 + 1 + 4 = 8 points. Alice = 13, Bob = 8, stones = [3,1,4].
    - Alice removes 3 and gets 1 + 4 = 5 points. Alice = 18, Bob = 8, stones = [1,4].
    - Bob removes 1 and gets 4 points. Alice = 18, Bob = 12, stones = [4].
    - Alice removes 4 and gets 0 points. Alice = 18, Bob = 12, stones = [].
    The score difference is 18 - 12 = 6.
    

**Example 2:**
    
    
    **Input:** stones = [7,90,5,1,100,10,10,2]
    **Output:** 122

**Constraints:**

  * `n == stones.length`
  * `2 <= n <= 1000`
  * `1 <= stones[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1690_StoneGameVii_Approach1_test.py`](../../../../../../test/python/dp/lc_1690_stone_game_vii/Solution1690_StoneGameVii_Approach1_test.py) · [`Solution1690_StoneGameVii_Approach2_test.py`](../../../../../../test/python/dp/lc_1690_stone_game_vii/Solution1690_StoneGameVii_Approach2_test.py)

### 🐍 Python 1: ✅ Two Simple Lines of Code — [`Solution1690_StoneGameVii_Approach1.py`](./Solution1690_StoneGameVii_Approach1.py)

#### 📝 Explanation

(Disclaimer: it is not an example to follow in a real project - it is written for fun and training)

**Code #1.1**

Time complexity: $$O(n^2)$$. Space complexity: $$O(n)$$.

**Code #1.2 - Unwrapped**

---
See also similar solutions:
- [486. Predict the Winner](https://leetcode.com/problems/predict-the-winner/solutions/8434336/two-simple-lines-of-code-by-mikposp)
- [877. Stone Game](https://leetcode.com/problems/stone-game/solutions/5654842/one-line-solution-by-mikposp)
- [1140. Stone Game II](https://leetcode.com/problems/stone-game-ii/solutions/3564846/one-line-solution-by-mikposp)
- [1686. Stone Game VI](https://leetcode.com/problems/stone-game-vi/solutions/3590614/three-simple-lines-of-code-by-mikposp)
- [1690. Stone Game VII](https://leetcode.com/problems/stone-game-vii/solutions/3722249/two-simple-lines-of-code-by-mikposp)
- [2029. Stone Game IX](https://leetcode.com/problems/stone-game-ix/solutions/8464447/two-simple-lines-of-code-by-mikposp)
- [2786. Visit Array Positions to Maximize Score](https://leetcode.com/problems/visit-array-positions-to-maximize-score/solutions/5623456/two-simple-lines-of-code-by-mikposp)

---

_Explanation source: [original post](https://leetcode.com/problems/stone-game-vii/solutions/3722249/)_

```python
class Solution1690_StoneGameVii_Approach1:
    def stoneGameVII(self, a: List[int]) -> int:
        return (f:=lru_cache(1500)(lambda i,j,p=[0,*accumulate(a)]:
            i<j and max(p[j]-p[i]-f(i+1,j),p[j-1]-p[i-1]-f(i,j-1))))(1,len(a))
```

### 🐍 Python 2: Simple solution  C++|Python — [`Solution1690_StoneGameVii_Approach2.py`](./Solution1690_StoneGameVii_Approach2.py)

#### 📝 Explanation

**Intuition**

The scoring here only cares about the **difference** between the two players' final totals — Alice wants to maximize it, Bob wants to minimize it. That reframes the whole problem: instead of tracking each player's absolute score, I can track a single "relative advantage" for whoever is currently moving on the subarray `stones[i..j]`.

Whenever it's your turn, you remove either the leftmost or rightmost stone, and your score for that move is the sum of everything still remaining. After that, your opponent plays optimally on the smaller subarray — and whatever margin *they* build up is effectively subtracted from you. So each state boils down to: "pick the move that maximizes (my immediate gain) minus (opponent's best future margin)."

That's a textbook interval DP / game-theory recursion, and since the same `(i, j)` subarray can be reached through multiple removal orders, memoization turns an exponential search into a polynomial one.

**Approach**

1. **Define the state.** `solver(i, j, sum)` returns the best score margin the current player can force on the subarray `stones[i..j]`, given `sum` is the total of that subarray.
2. **Base case.** If `i == j`, only one stone is left and there's no valid move left to make (a move requires removing a stone and scoring the *remaining* pile), so the margin is `0`.
3. **Transitions.** The current player has two choices:
   - Remove the left stone: score `sum - stones[i]`, then subtract the opponent's best margin on `(i+1, j)` with the reduced sum.
   - Remove the right stone: score `sum - stones[j]`, then subtract the opponent's best margin on `(i, j-1)` with the reduced sum.
   Take the max of the two.
4. **Memoize** on `(i, j)` — the sum for any given `(i, j)` is always the same regardless of how we got there, so caching on the pair alone is safe, and `sum` is just threaded through as a parameter to avoid recomputing it at each call.
5. The answer is `solver(0, n-1, total_sum)` — the score difference Alice can guarantee going first.

**Complexity**

- Time complexity: $$O(n^2)$$
  There are $$O(n^2)$$ distinct `(i, j)` states, each computed in $$O(1)$$ thanks to memoization.

- Space complexity: $$O(n^2)$$
  Dominated by the memoization table; the recursion stack itself only adds $$O(n)$$.

_Explanation source: [original post](https://leetcode.com/problems/stone-game-vii/solutions/8469538/)_

```python
class Solution1690_StoneGameVii_Approach2:
    def stoneGameVII(self, stones: List[int]) -> int:
        n = len(stones)
        prefix = [0] * (n + 1)
        for i in range(n):
            prefix[i + 1] = prefix[i] + stones[i]

        @lru_cache(maxsize=None)
        def solver(i: int, j: int) -> int:
            if i == j:
                return 0

            total = prefix[j + 1] - prefix[i]
            take_left = total - stones[i] - solver(i + 1, j)
            take_right = total - stones[j] - solver(i, j - 1)

            return max(take_left, take_right)

        return solver(0, n - 1)
```
