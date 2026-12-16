[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #539 — Minimum Time Difference (Python)

## 📖 Problem Statement

Given a list of 24-hour clock time points in **"HH:MM"** format, return _the minimum**minutes** difference between any two time-points in the list_. 

**Example 1:**
    
    
    **Input:** timePoints = ["23:59","00:00"]
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** timePoints = ["00:00","23:59","00:00"]
    **Output:** 0
    

**Constraints:**

  * `2 <= timePoints.length <= 2 * 10^4`
  * `timePoints[i]` is in the format **"HH:MM"**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0539_MinimumTimeDifference_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0539_minimum_time_difference/Solution0539_MinimumTimeDifference_Approach1_test.py) · [`Solution0539_MinimumTimeDifference_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0539_minimum_time_difference/Solution0539_MinimumTimeDifference_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0539_MinimumTimeDifference_Approach1.py`](./Solution0539_MinimumTimeDifference_Approach1.py)

```python
class Solution0539_MinimumTimeDifference_Approach1:
    def findMinDifference(self, timePoints: List[str]) -> int:
        # convert input to minutes
        minutes = [int(time[:2]) * 60 + int(time[3:]) for time in timePoints]

        # sort times in ascending order
        minutes.sort()

        # find minimum difference across adjacent elements
        ans = min(minutes[i + 1] - minutes[i] for i in range(len(minutes) - 1))

        # consider difference between last and first element
        return min(ans, 24 * 60 - minutes[-1] + minutes[0])
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0539_MinimumTimeDifference_Approach2.py`](./Solution0539_MinimumTimeDifference_Approach2.py)

```python
class Solution0539_MinimumTimeDifference_Approach2:
    def findMinDifference(self, timePoints: List[str]) -> int:
        # create buckets array for the times converted to minutes
        minutes = [False] * (24 * 60)
        for time in timePoints:
            h, m = map(int, time.split(":"))
            min_time = h * 60 + m
            if minutes[min_time]:
                return 0
            minutes[min_time] = True
        prevIndex = float("inf")
        firstIndex = float("inf")
        lastIndex = float("inf")
        ans = float("inf")

        # find differences between adjacent elements in sorted array
        for i in range(24 * 60):
            if minutes[i]:
                if prevIndex != float("inf"):
                    ans = min(ans, i - prevIndex)
                prevIndex = i
                if firstIndex == float("inf"):
                    firstIndex = i
                lastIndex = i

        return min(ans, 24 * 60 - lastIndex + firstIndex)
```
