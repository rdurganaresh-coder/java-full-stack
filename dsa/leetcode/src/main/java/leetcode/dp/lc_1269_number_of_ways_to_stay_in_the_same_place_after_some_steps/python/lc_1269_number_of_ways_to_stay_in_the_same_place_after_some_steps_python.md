[← Back to Dynamic Programming](../../README.md)

# 🧩 #1269 — Number of Ways to Stay in the Same Place After Some Steps (Python)

## 📖 Problem Statement

You have a pointer at index `0` in an array of size `arrLen`. At each step, you can move 1 position to the left, 1 position to the right in the array, or stay in the same place (The pointer should not be placed outside the array at any time).

Given two integers `steps` and `arrLen`, return the number of ways such that your pointer is still at index `0` after **exactly** `steps` steps. Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** steps = 3, arrLen = 2
    **Output:** 4
    **Explanation:** There are 4 different ways to stay at index 0 after 3 steps.
    Right, Left, Stay
    Stay, Right, Left
    Right, Stay, Left
    Stay, Stay, Stay
    

**Example 2:**
    
    
    **Input:** steps = 2, arrLen = 4
    **Output:** 2
    **Explanation:** There are 2 different ways to stay at index 0 after 2 steps
    Right, Left
    Stay, Stay
    

**Example 3:**
    
    
    **Input:** steps = 4, arrLen = 2
    **Output:** 8
    

**Constraints:**

  * `1 <= steps <= 500`
  * `1 <= arrLen <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1_test.py`](../../../../../../test/python/dp/lc_1269_number_of_ways_to_stay_in_the_same_place_after_some_steps/Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1_test.py) · [`Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach2_test.py`](../../../../../../test/python/dp/lc_1269_number_of_ways_to_stay_in_the_same_place_after_some_steps/Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach2_test.py) · [`Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3_test.py`](../../../../../../test/python/dp/lc_1269_number_of_ways_to_stay_in_the_same_place_after_some_steps/Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1.py`](./Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1.py)

```python
class Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1:
    def numWays(self, steps: int, arrLen: int) -> int:
        @cache
        def dp(curr, remain):
            if remain == 0:
                if curr == 0:
                    return 1

                return 0

            ans = dp(curr, remain - 1)
            if curr > 0:
                ans = (ans + dp(curr - 1, remain - 1)) % MOD

            if curr < arrLen - 1:
                ans = (ans + dp(curr + 1, remain - 1)) % MOD

            return ans

        MOD = 10 ** 9 + 7
        return dp(0, steps)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach2.py`](./Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach2.py)

```python
class Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach2:
    def numWays(self, steps: int, arrLen: int) -> int:
        MOD = 10 ** 9 + 7
        arrLen = min(arrLen, steps)
        dp = [[0] * (steps + 1) for _ in range(arrLen)]
        dp[0][0] = 1

        for remain in range(1, steps + 1):
            for curr in range(arrLen - 1, -1, -1):
                ans = dp[curr][remain - 1]

                if curr > 0:
                    ans = (ans + dp[curr - 1][remain - 1]) % MOD

                if curr < arrLen - 1:
                    ans = (ans + dp[curr + 1][remain - 1]) % MOD

                dp[curr][remain] = ans

        return dp[0][steps]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3.py`](./Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3.py)

```python
class Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3:
    def numWays(self, steps: int, arrLen: int) -> int:
        MOD = 10 ** 9 + 7
        arrLen = min(arrLen, steps)
        dp = [0] * (arrLen)
        prevDp = [0] * (arrLen)
        prevDp[0] = 1

        for remain in range(1, steps + 1):
            dp = [0] * (arrLen)

            for curr in range(arrLen - 1, -1, -1):
                ans = prevDp[curr]

                if curr > 0:
                    ans = (ans + prevDp[curr - 1]) % MOD

                if curr < arrLen - 1:
                    ans = (ans + prevDp[curr + 1]) % MOD

                dp[curr] = ans

            prevDp = dp

        return dp[0]
```
