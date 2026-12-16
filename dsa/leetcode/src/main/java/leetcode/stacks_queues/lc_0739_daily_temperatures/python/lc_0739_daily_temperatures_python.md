[← Back to Stacks & Queues](../../README.md)

# 🧩 #739 — Daily Temperatures (Python)

## 📖 Problem Statement

Given an array of integers `temperatures` represents the daily temperatures, return _an array_ `answer` _such that_ `answer[i]` _is the number of days you have to wait after the_ `i^th` _day to get a warmer temperature_. If there is no future day for which this is possible, keep `answer[i] == 0` instead.

**Example 1:**
    
    
    **Input:** temperatures = [73,74,75,71,69,72,76,73]
    **Output:** [1,1,4,2,1,1,0,0]
    

**Example 2:**
    
    
    **Input:** temperatures = [30,40,50,60]
    **Output:** [1,1,1,0]
    

**Example 3:**
    
    
    **Input:** temperatures = [30,60,90]
    **Output:** [1,1,0]
    

**Constraints:**

  * `1 <= temperatures.length <= 10^5`
  * `30 <= temperatures[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0739_DailyTemperatures_test.py`](../../../../../../test/python/stacks_queues/lc_0739_daily_temperatures/Solution0739_DailyTemperatures_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0739_DailyTemperatures.py`](./Solution0739_DailyTemperatures.py)

```python
class Solution0739_DailyTemperatures:
    def dailyTemperatures(self, temperatures: List[int]) -> List[int]:
        res = [0] * len(temperatures)
        stack = []  # pair: [temp, index]

        for i, t in enumerate(temperatures):
            while stack and t > stack[-1][0]:
                stackT, stackInd = stack.pop()
                res[stackInd] = i - stackInd
            stack.append((t, i))
        return res
```
