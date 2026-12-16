[← Back to Dynamic Programming](../../README.md)

# 🧩 #2719 — Count of Integers (Python)

## 📖 Problem Statement

You are given two numeric strings `num1` and `num2` and two integers `max_sum` and `min_sum`. We denote an integer `x` to be _good_ if:

  * `num1 <= x <= num2`
  * `min_sum <= digit_sum(x) <= max_sum`.



Return _the number of good integers_. Since the answer may be large, return it modulo `10^9 + 7`.

Note that `digit_sum(x)` denotes the sum of the digits of `x`.

**Example 1:**
    
    
    **Input:** num1 = "1", num2 = "12", min_sum = 1, max_sum = 8
    **Output:** 11
    **Explanation:** There are 11 integers whose sum of digits lies between 1 and 8 are 1,2,3,4,5,6,7,8,10,11, and 12. Thus, we return 11.
    

**Example 2:**
    
    
    **Input:** num1 = "1", num2 = "5", min_sum = 1, max_sum = 5
    **Output:** 5
    **Explanation:** The 5 integers whose sum of digits lies between 1 and 5 are 1,2,3,4, and 5. Thus, we return 5.
    

**Constraints:**

  * `1 <= num1 <= num2 <= 10^22`
  * `1 <= min_sum <= max_sum <= 400`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2719_CountOfIntegers_Approach1_test.py`](../../../../../../test/python/dp/lc_2719_count_of_integers/Solution2719_CountOfIntegers_Approach1_test.py) · [`Solution2719_CountOfIntegers_Approach2_test.py`](../../../../../../test/python/dp/lc_2719_count_of_integers/Solution2719_CountOfIntegers_Approach2_test.py)

### 🐍 Python 1: Easy Digit Dp Python  Solution . — [`Solution2719_CountOfIntegers_Approach1.py`](./Solution2719_CountOfIntegers_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
O(n*max_sum*10)

- Space complexity:
O(n*max_sum*10)

_Explanation source: [original post](https://leetcode.com/problems/count-of-integers/solutions/8313952/)_

```python
class Solution2719_CountOfIntegers_Approach1:
    def count(self, num1: str, num2: str, min_sum: int, max_sum: int) -> int:

        self.mod=10**9+7

        def solve(no):

            num=str(no)
            n=len(num)
            memo={}

            def dfs(idx,curr_sum,tight):

                if (idx,curr_sum,tight) in memo:
                    return memo[(idx,curr_sum,tight)]

                if curr_sum>max_sum:
                    return 0

                if idx==n:
                    return 1 if min_sum<=curr_sum<=max_sum else 0

                upper_bound=int(num[idx]) if tight else 9

                res=0

                for i in range(upper_bound+1):
                    new_tight=tight and (i==upper_bound)
                    res=(res+dfs(idx+1,i+curr_sum,new_tight))%self.mod

                memo[(idx,curr_sum,tight)]=res
                return res%self.mod

            return dfs(0,0,True)

        return (solve(int(num2))-solve(int(num1)-1))%self.mod
```

### 🐍 Python 2: DP O(4*max_sum*log_10(num2)) — [`Solution2719_CountOfIntegers_Approach2.py`](./Solution2719_CountOfIntegers_Approach2.py)

```python
class Solution2719_CountOfIntegers_Approach2:
    def count(self, num1: str, num2: str, min_sum: int, max_sum: int) -> int:
        n = max(len(num1), len(num2))
        num1, num2 = num1.zfill(n), num2.zfill(n)

        class State:
            PREFIX_MATCH = "PREFIX_MATCH"
            PREFIX_MATCH_MAX = "PREFIX_MATCH_MAX"
            PREFIX_MATCH_MIN = "PREFIX_MATCH_MIN"
            PREFIX_WITHIN = "PREFIX_WITHIN"

        @cache
        def dp(dig_index, dig_sum, state):
            if dig_sum > max_sum:
                return 0
            if dig_index == n:
                return 1 if dig_sum >= min_sum else 0

            a, b = int(num1[dig_index]), int(num2[dig_index])

            match state:
                case State.PREFIX_MATCH:
                    if a == b:
                        return dp(dig_index + 1, dig_sum + a, State.PREFIX_MATCH)
                    at_a = dp(dig_index + 1, dig_sum + a, State.PREFIX_MATCH_MIN)
                    at_b = dp(dig_index + 1, dig_sum + b, State.PREFIX_MATCH_MAX)
                    between = 0
                    for x in range(a + 1, b):
                        between += dp(dig_index + 1, dig_sum + x, State.PREFIX_WITHIN)
                    return at_a + at_b + between
                case State.PREFIX_MATCH_MAX:
                    between = dp(dig_index + 1, dig_sum + b, State.PREFIX_MATCH_MAX)
                    for x in range(0, b):
                        between += dp(dig_index + 1, dig_sum + x, State.PREFIX_WITHIN)
                    return between
                case State.PREFIX_MATCH_MIN:
                    between = dp(dig_index + 1, dig_sum + a, State.PREFIX_MATCH_MIN)
                    for x in range(a + 1, 10):
                        between += dp(dig_index + 1, dig_sum + x, State.PREFIX_WITHIN)
                    return between
                case State.PREFIX_WITHIN:
                    between = 0
                    for x in range(0, 10):
                        between += dp(dig_index + 1, dig_sum + x, State.PREFIX_WITHIN)
                    return between
        return dp(0, 0, State.PREFIX_MATCH) % (10 ** 9 + 7)
```
