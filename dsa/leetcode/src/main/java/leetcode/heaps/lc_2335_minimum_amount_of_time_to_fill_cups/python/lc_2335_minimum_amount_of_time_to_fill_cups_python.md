[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2335 — Minimum Amount of Time to Fill Cups (Python)

## 📖 Problem Statement

You have a water dispenser that can dispense cold, warm, and hot water. Every second, you can either fill up `2` cups with **different** types of water, or `1` cup of any type of water.

You are given a **0-indexed** integer array `amount` of length `3` where `amount[0]`, `amount[1]`, and `amount[2]` denote the number of cold, warm, and hot water cups you need to fill respectively. Return _the**minimum** number of seconds needed to fill up all the cups_.

**Example 1:**
    
    
    **Input:** amount = [1,4,2]
    **Output:** 4
    **Explanation:** One way to fill up the cups is:
    Second 1: Fill up a cold cup and a warm cup.
    Second 2: Fill up a warm cup and a hot cup.
    Second 3: Fill up a warm cup and a hot cup.
    Second 4: Fill up a warm cup.
    It can be proven that 4 is the minimum number of seconds needed.
    

**Example 2:**
    
    
    **Input:** amount = [5,4,4]
    **Output:** 7
    **Explanation:** One way to fill up the cups is:
    Second 1: Fill up a cold cup, and a hot cup.
    Second 2: Fill up a cold cup, and a warm cup.
    Second 3: Fill up a cold cup, and a warm cup.
    Second 4: Fill up a warm cup, and a hot cup.
    Second 5: Fill up a cold cup, and a hot cup.
    Second 6: Fill up a cold cup, and a warm cup.
    Second 7: Fill up a hot cup.
    

**Example 3:**
    
    
    **Input:** amount = [5,0,0]
    **Output:** 5
    **Explanation:** Every second, we fill up a cold cup.
    

**Constraints:**

  * `amount.length == 3`
  * `0 <= amount[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2335_MinimumAmountOfTimeToFillCups_test.py`](../../../../../../test/python/heaps/lc_2335_minimum_amount_of_time_to_fill_cups/Solution2335_MinimumAmountOfTimeToFillCups_test.py)

### 🐍 Python 1: Python: MaxHeap — [`Solution2335_MinimumAmountOfTimeToFillCups.py`](./Solution2335_MinimumAmountOfTimeToFillCups.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need the top 2 cups at any time

**Approach**

<!-- Describe your approach to solving the problem. -->
Use a max heap to keep track of the top 2 types of cup at any second

_Explanation source: [original post](https://leetcode.com/problems/minimum-amount-of-time-to-fill-cups/solutions/6519317/)_

```python
class Solution2335_MinimumAmountOfTimeToFillCups:
    def fillCups(self, amount: List[int]) -> int:
        heap = []
        for i in amount:
            if i != 0:
                heapq.heappush(heap, -i)

        resp = 0
        while heap:
            print(heap)
            if len(heap) >= 2:
                x1 = -heapq.heappop(heap)
                x2 = -heapq.heappop(heap)
                x1 -= 1
                x2 -= 1
                if x1 != 0:
                    heapq.heappush(heap, -x1)
                if x2 != 0:
                    heapq.heappush(heap, -x2)
                resp += 1
            else:
                x1 = -heapq.heappop(heap)
                resp += x1
        return resp
```
