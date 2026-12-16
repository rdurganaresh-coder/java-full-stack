[← Back to Dynamic Programming](../../README.md)

# 🧩 #1553 — Minimum Number of Days to Eat N Oranges (Python)

## 📖 Problem Statement

There are `n` oranges in the kitchen and you decided to eat some of these oranges every day as follows:

  * Eat one orange.
  * If the number of remaining oranges `n` is divisible by `2` then you can eat `n / 2` oranges.
  * If the number of remaining oranges `n` is divisible by `3` then you can eat `2 * (n / 3)` oranges.



You can only choose one of the actions per day.

Given the integer `n`, return _the minimum number of days to eat_ `n` _oranges_.

**Example 1:**
    
    
    **Input:** n = 10
    **Output:** 4
    **Explanation:** You have 10 oranges.
    Day 1: Eat 1 orange,  10 - 1 = 9.  
    Day 2: Eat 6 oranges, 9 - 2*(9/3) = 9 - 6 = 3. (Since 9 is divisible by 3)
    Day 3: Eat 2 oranges, 3 - 2*(3/3) = 3 - 2 = 1. 
    Day 4: Eat the last orange  1 - 1  = 0.
    You need at least 4 days to eat the 10 oranges.
    

**Example 2:**
    
    
    **Input:** n = 6
    **Output:** 3
    **Explanation:** You have 6 oranges.
    Day 1: Eat 3 oranges, 6 - 6/2 = 6 - 3 = 3. (Since 6 is divisible by 2).
    Day 2: Eat 2 oranges, 3 - 2*(3/3) = 3 - 2 = 1. (Since 3 is divisible by 3)
    Day 3: Eat the last orange  1 - 1  = 0.
    You need at least 3 days to eat the 6 oranges.
    

**Constraints:**

  * `1 <= n <= 2 * 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1553_MinimumNumberOfDaysToEatNOranges_test.py`](../../../../../../test/python/dp/lc_1553_minimum_number_of_days_to_eat_n_oranges/Solution1553_MinimumNumberOfDaysToEatNOranges_test.py)

### 🐍 Python 1: Minimum Number of Days to Eat N Oranges — DP & Greedy Reduction Optimization. — [`Solution1553_MinimumNumberOfDaysToEatNOranges.py`](./Solution1553_MinimumNumberOfDaysToEatNOranges.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-days-to-eat-n-oranges/solutions/8096244/)_

```python
class Solution1553_MinimumNumberOfDaysToEatNOranges:
    def minDays(self, n: int) -> int:
        ans = 0
        queue = [n]
        seen = set()
        while queue: #bfs 
            newq = []
            for x in queue: 
                if x == 0: return ans 
                seen.add(x)
                if x-1 not in seen: newq.append(x-1)
                if x % 2 == 0 and x//2 not in seen: newq.append(x//2)
                if x % 3 == 0 and x//3 not in seen: newq.append(x//3)
            ans += 1
            queue = newq
```
