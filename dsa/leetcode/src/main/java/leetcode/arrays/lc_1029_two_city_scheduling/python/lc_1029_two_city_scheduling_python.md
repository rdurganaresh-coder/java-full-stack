[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1029 — Two City Scheduling (Python)

## 📖 Problem Statement

A company is planning to interview `2n` people. Given the array `costs` where `costs[i] = [aCost_i, bCost_i]`, the cost of flying the `i^th` person to city `a` is `aCost_i`, and the cost of flying the `i^th` person to city `b` is `bCost_i`.

Return _the minimum cost to fly every person to a city_ such that exactly `n` people arrive in each city.

**Example 1:**
    
    
    **Input:** costs = [[10,20],[30,200],[400,50],[30,20]]
    **Output:** 110
    **Explanation:**
    The first person goes to city A for a cost of 10.
    The second person goes to city A for a cost of 30.
    The third person goes to city B for a cost of 50.
    The fourth person goes to city B for a cost of 20.
    
    The total minimum cost is 10 + 30 + 50 + 20 = 110 to have half the people interviewing in each city.
    

**Example 2:**
    
    
    **Input:** costs = [[259,770],[448,54],[926,667],[184,139],[840,118],[577,469]]
    **Output:** 1859
    

**Example 3:**
    
    
    **Input:** costs = [[515,563],[451,713],[537,709],[343,819],[855,779],[457,60],[650,359],[631,42]]
    **Output:** 3086
    

**Constraints:**

  * `2 * n == costs.length`
  * `2 <= costs.length <= 100`
  * `costs.length` is even.
  * `1 <= aCost_i, bCost_i <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1029_TwoCityScheduling_test.py`](../../../../../../test/python/arrays/lc_1029_two_city_scheduling/Solution1029_TwoCityScheduling_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution1029_TwoCityScheduling.py`](./Solution1029_TwoCityScheduling.py)

```python
class Solution1029_TwoCityScheduling:
    def twoCitySchedCost(self, costs: List[List[int]]) -> int:
        diffs = []
        for c1, c2 in costs:
            diffs.append([c2 - c1, c1, c2])
        diffs.sort()
        res = 0
        for i in range(len(diffs)):
            if i < len(diffs) / 2:
                res += diffs[i][2]
            else:
                res += diffs[i][1]
        return res
```
