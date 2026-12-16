[← Back to Dynamic Programming](../../README.md)

# 🧩 #464 — Can I Win (Python)

## 📖 Problem Statement

In the "100 game" two players take turns adding, to a running total, any integer from `1` to `10`. The player who first causes the running total to **reach or exceed** 100 wins.

What if we change the game so that players **cannot** re-use integers?

For example, two players might take turns drawing from a common pool of numbers from 1 to 15 without replacement until they reach a total >= 100.

Given two integers `maxChoosableInteger` and `desiredTotal`, return `true` if the first player to move can force a win, otherwise, return `false`. Assume both players play **optimally**.

**Example 1:**
    
    
    **Input:** maxChoosableInteger = 10, desiredTotal = 11
    **Output:** false
    **Explanation:**
    No matter which integer the first player choose, the first player will lose.
    The first player can choose an integer from 1 up to 10.
    If the first player choose 1, the second player can only choose integers from 2 up to 10.
    The second player will win by choosing 10 and get a total = 11, which is >= desiredTotal.
    Same with other integers chosen by the first player, the second player will always win.
    

**Example 2:**
    
    
    **Input:** maxChoosableInteger = 10, desiredTotal = 0
    **Output:** true
    

**Example 3:**
    
    
    **Input:** maxChoosableInteger = 10, desiredTotal = 1
    **Output:** true
    

**Constraints:**

  * `1 <= maxChoosableInteger <= 20`
  * `0 <= desiredTotal <= 300`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0464_CanIWin_test.py`](../../../../../../test/python/dp/lc_0464_can_i_win/Solution0464_CanIWin_test.py)

### 🐍 Python 1: Python3 | Dynamic Programming | Recursive Memoization 🔥🔥🔥 — [`Solution0464_CanIWin.py`](./Solution0464_CanIWin.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this question with recursive memoization.

Before we do any recursion, we check if the sum of the arithmetic sequence from 1 to maxChoosableInteger is greater than the desiredTotal, because if not, we cannot win no matter what. But at the same time, if desiredTotal is less or equal to 0, the first player automatically wins.

In our recursive function, if curr <= 0 we can return false, because that means the player previous to us, has won the game already.

Then we iterate through the values from 1 to maxChoosableInteger. If integer `i` is not used already (We check that by using bit manipulation), we have 3 cases. The integer is greater than the left over values, instantly granting us a win. Otherwise, it would bring us to two cases, where the next player that plays loses, meaning we win, or the next player wins meaning we loses. We store and return accordingly.

To this point, our entire logic is finished, and we can return the result from the recursive function.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(2^n * n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(2^n)$$
**PLEASE UPVOTE IF YOU FOUND THIS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/can-i-win/solutions/7396423/)_

```python
class Solution0464_CanIWin:
    def canIWin(self, maxChoosableInteger: int, desiredTotal: int) -> bool:
        total = sum(i for i in range(1, maxChoosableInteger+1))
        if total < desiredTotal:
            return False
        if desiredTotal <= 0:
            return True

        def dp(used, curr, memo: dict):
            if curr <= 0:
                return False
            if used not in memo:
                for i in range(1, maxChoosableInteger+1):
                    if not (used & (1 << (i - 1))):
                        if i >= curr:
                            memo[used] = True
                            return True
                        else:
                            if not dp(used | (1 << (i - 1)), curr - i, memo):
                                memo[used] = True
                                return True
                            else:
                                memo[used] = False
            return memo[used]
        return dp(0, desiredTotal, {})
```
