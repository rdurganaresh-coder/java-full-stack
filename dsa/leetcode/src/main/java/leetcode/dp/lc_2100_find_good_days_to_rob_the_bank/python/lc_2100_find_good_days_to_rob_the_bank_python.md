[← Back to Dynamic Programming](../../README.md)

# 🧩 #2100 — Find Good Days to Rob the Bank (Python)

## 📖 Problem Statement

You and a gang of thieves are planning on robbing a bank. You are given a **0-indexed** integer array `security`, where `security[i]` is the number of guards on duty on the `i^th` day. The days are numbered starting from `0`. You are also given an integer `time`.

The `i^th` day is a good day to rob the bank if:

  * There are at least `time` days before and after the `i^th` day,
  * The number of guards at the bank for the `time` days **before** `i` are **non-increasing** , and
  * The number of guards at the bank for the `time` days **after** `i` are **non-decreasing**.



More formally, this means day `i` is a good day to rob the bank if and only if `security[i - time] >= security[i - time + 1] >= ... >= security[i] <= ... <= security[i + time - 1] <= security[i + time]`.

Return _a list of**all** days **(0-indexed)** that are good days to rob the bank_._The order that the days are returned in does******not** matter._

**Example 1:**
    
    
    **Input:** security = [5,3,3,3,5,6,2], time = 2
    **Output:** [2,3]
    **Explanation:**
    On day 2, we have security[0] >= security[1] >= security[2] <= security[3] <= security[4].
    On day 3, we have security[1] >= security[2] >= security[3] <= security[4] <= security[5].
    No other days satisfy this condition, so days 2 and 3 are the only good days to rob the bank.
    

**Example 2:**
    
    
    **Input:** security = [1,1,1,1,1], time = 0
    **Output:** [0,1,2,3,4]
    **Explanation:**
    Since time equals 0, every day is a good day to rob the bank, so return every day.
    

**Example 3:**
    
    
    **Input:** security = [1,2,3,4,5,6], time = 2
    **Output:** []
    **Explanation:**
    No day has 2 days before it that have a non-increasing number of guards.
    Thus, no day is a good day to rob the bank, so return an empty list.
    

**Constraints:**

  * `1 <= security.length <= 10^5`
  * `0 <= security[i], time <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2100_FindGoodDaysToRobTheBank_Approach1_test.py`](../../../../../../test/python/dp/lc_2100_find_good_days_to_rob_the_bank/Solution2100_FindGoodDaysToRobTheBank_Approach1_test.py) · [`Solution2100_FindGoodDaysToRobTheBank_Approach2_test.py`](../../../../../../test/python/dp/lc_2100_find_good_days_to_rob_the_bank/Solution2100_FindGoodDaysToRobTheBank_Approach2_test.py) · [`Solution2100_FindGoodDaysToRobTheBank_Approach3_test.py`](../../../../../../test/python/dp/lc_2100_find_good_days_to_rob_the_bank/Solution2100_FindGoodDaysToRobTheBank_Approach3_test.py)

### 🐍 Python 1: ✅ Three Simple Lines of Code — [`Solution2100_FindGoodDaysToRobTheBank_Approach1.py`](./Solution2100_FindGoodDaysToRobTheBank_Approach1.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training mostly)

_Explanation source: [original post](https://leetcode.com/problems/find-good-days-to-rob-the-bank/solutions/6429191/)_

```python
class Solution2100_FindGoodDaysToRobTheBank_Approach1:
    def goodDaysToRobBank(self, a: List[int], t: int) -> List[int]:
        f = lambda a:[*accumulate(pairwise(a),lambda q,p:(q+1)*ge(*p),initial=0)]
        l, r = f(a), f(a[::-1])[::-1]
        return [i for i in range(len(a)) if l[i]>=t<=r[i]]
```

### 🐍 Python 2: Python solution — [`Solution2100_FindGoodDaysToRobTheBank_Approach2.py`](./Solution2100_FindGoodDaysToRobTheBank_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/find-good-days-to-rob-the-bank/solutions/6332060/)_

```python
class Solution2100_FindGoodDaysToRobTheBank_Approach2:
    def goodDaysToRobBank(self, security: List[int], time: int) -> List[int]:
        n = len(security)
        if time == 0:
            return list(range(n))
        non_increasing = [0] * n
        non_decreasing = [0] * n
        for i in range(1, n):
            if security[i] <= security[i - 1]:
                non_increasing[i] = non_increasing[i - 1] + 1
        for i in range(n - 2, -1, -1):
            if security[i] <= security[i + 1]:
                non_decreasing[i] = non_decreasing[i + 1] + 1
        result = []
        for i in range(time, n - time):
            if non_increasing[i] >= time and non_decreasing[i] >= time:
                result.append(i)
        return result
```

### 🐍 Python 3: Increasing & decreasing sub array problem — [`Solution2100_FindGoodDaysToRobTheBank_Approach3.py`](./Solution2100_FindGoodDaysToRobTheBank_Approach3.py)

#### 📝 Explanation

Find the increasing and decreasing array with time + 1 length and get the candidates by using set intersection

_Explanation source: [original post](https://leetcode.com/problems/find-good-days-to-rob-the-bank/solutions/6430998/)_

```python
class Solution2100_FindGoodDaysToRobTheBank_Approach3:
    def goodDaysToRobBank(self, security: List[int], time: int) -> List[int]:
        # before: time days non increasing (sub array)
        # after: time days non decreasing
        # the local min for time days
        # l = 2 * (time + 1)
        # 2 sub (len time) and find the intersection?
        # b: [5,3]: 1, [3,3]: 2, [3,3]: 3  [before array: cand]
        # a: 1 : [3,3], 2: [3,3], 3: [3,5], 4: [5,6]
        time += 1
        # 1. find before candidate
        cand_before_i = set()
        non_inc_stack = [] # len is time
        for i, n in enumerate(security):

            if non_inc_stack and non_inc_stack[-1] < n:
                non_inc_stack = []
            non_inc_stack.append(n)
            if len(non_inc_stack) >= time:
                cand_before_i.add(i)
            if len(non_inc_stack) > time:
                non_inc_stack.pop(0)
        # 2. find after candidate
        cand_after_i = set()
        non_dec_stack = []

        for i, n in enumerate(security):
            if non_dec_stack and non_dec_stack[-1][0] > n:
                non_dec_stack = []
            non_dec_stack.append((n,i))
            if len(non_dec_stack) >= time:
                _, j = non_dec_stack.pop(0)
                cand_after_i.add(j)
        # print(cand_after_i, cand_before_i)
        return list(cand_after_i.intersection(cand_before_i))
```
