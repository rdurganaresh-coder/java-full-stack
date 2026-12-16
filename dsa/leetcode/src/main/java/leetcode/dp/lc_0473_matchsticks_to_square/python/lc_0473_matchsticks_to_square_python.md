[← Back to Dynamic Programming](../../README.md)

# 🧩 #473 — Matchsticks to Square (Python)

## 📖 Problem Statement

You are given an integer array `matchsticks` where `matchsticks[i]` is the length of the `i^th` matchstick. You want to use **all the matchsticks** to make one square. You **should not break** any stick, but you can link them up, and each matchstick must be used **exactly one time**.

Return `true` if you can make this square and `false` otherwise.

**Example 1:**

![](../java/images/lc_0473_matchsticks_to_square_img1.jpg)
    
    
    **Input:** matchsticks = [1,1,2,2,2]
    **Output:** true
    **Explanation:** You can form a square with length 2, one side of the square came two sticks with length 1.
    

**Example 2:**
    
    
    **Input:** matchsticks = [3,3,3,3,4]
    **Output:** false
    **Explanation:** You cannot find a way to form a square with all the matchsticks.
    

**Constraints:**

  * `1 <= matchsticks.length <= 15`
  * `1 <= matchsticks[i] <= 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0473_MatchsticksToSquare_Approach1_test.py`](../../../../../../test/python/dp/lc_0473_matchsticks_to_square/Solution0473_MatchsticksToSquare_Approach1_test.py) · [`Solution0473_MatchsticksToSquare_Approach2_test.py`](../../../../../../test/python/dp/lc_0473_matchsticks_to_square/Solution0473_MatchsticksToSquare_Approach2_test.py)

### 🐍 Python 1: Python3 | Dynamic Programming | Recursive Memoization + Backtracking!!🔥🔥 — [`Solution0473_MatchsticksToSquare_Approach1.py`](./Solution0473_MatchsticksToSquare_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I used recursive memoization + backtracking to solve this problem.

Before begining this question, we first sort the list, and then see if the sum of this list is divisable by 4, we can immediately return False if it cannot. Then we create the length of each side.

In our function, we have `used` which is an bitmask that tracks used numbers, `curr` which is the current value that we have accumulated, and `memo` a dictionary for memoization.

If `curr` exceeds `side` that is a fail, if we finished one side, we go on to the next, if we finished all sides, then we check if there are no more values left in `curr`, if so, we return true.

Then in our memoization checks, we iterate from 0 to `n`, and check if the number isn't used and it's recursive calls returns true, then we can assign `(used, curr)` in `memo` to be true, and return true.

Otherwise it will be false. We return the result from the `dp` function in the end.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(4^n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
**PLEASE UPVOTE IF YOU FIND THIS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/matchsticks-to-square/solutions/7401401/)_

```python
class Solution0473_MatchsticksToSquare_Approach1:
    def makesquare(self, matchsticks: List[int]) -> bool:
        matchsticks.sort(reverse=True)
        n = len(matchsticks)
        total = sum(matchsticks)
        if total % 4 != 0:
            return False
        side = total // 4

        def dp(used, curr, memo: dict):
            if curr > side:
                return False
            if curr == side:
                return dp(used, 0, memo)
            if used == (1 << n) - 1:
                return curr == 0

            if (used, curr) not in memo:
                for i in range(n):
                    if not (used & (1 << i)):
                        if dp(used | (1 << i), curr + matchsticks[i], memo):
                            memo[(used, curr)] = True
                            return True
            memo[(used, curr)] = False
            return memo[(used, curr)]
        return dp(0, 0, {})
```

### 🐍 Python 2: NeetCode Python — [`Solution0473_MatchsticksToSquare_Approach2.py`](./Solution0473_MatchsticksToSquare_Approach2.py)

```python
class Solution0473_MatchsticksToSquare_Approach2:
    def makesquare(self, matchsticks: List[int]) -> bool:
        length = sum(matchsticks) // 4
        sides = [0] * 4

        if sum(matchsticks) / 4 != length:
            return False
        matchsticks.sort(reverse=True)

        def backtrack(i):
            if i == len(matchsticks):
                return True

            for j in range(4):
                if sides[j] + matchsticks[i] <= length:
                    sides[j] += matchsticks[i]
                    if backtrack(i + 1):
                        return True
                    sides[j] -= matchsticks[i]
            return False

        return backtrack(0)
```
