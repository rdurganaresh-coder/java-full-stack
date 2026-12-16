[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #57 — Insert Interval (Python)

## 📖 Problem Statement

You are given an array of non-overlapping intervals `intervals` where `intervals[i] = [start_i, end_i]` represent the start and the end of the `i^th` interval and `intervals` is sorted in ascending order by `start_i`. You are also given an interval `newInterval = [start, end]` that represents the start and end of another interval.

Two intervals are considered overlapping if they share **at least** one point.

Insert `newInterval` into `intervals` such that `intervals` is still sorted in ascending order by `start_i` and `intervals` still does not have any overlapping intervals (merge overlapping intervals if necessary).

Return `intervals` _after the insertion_.

**Note** that you don't need to modify `intervals` in-place. You can make a new array and return it.

**Example 1:**
    
    
    **Input:** intervals = [[1,3],[6,9]], newInterval = [2,5]
    **Output:** [[1,5],[6,9]]
    

**Example 2:**
    
    
    **Input:** intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8]
    **Output:** [[1,2],[3,10],[12,16]]
    **Explanation:** Because the new interval [4,8] overlaps with [3,5],[6,7],[8,10].
    

**Constraints:**

  * `0 <= intervals.length <= 10^4`
  * `intervals[i].length == 2`
  * `0 <= start_i <= end_i <= 10^5`
  * `intervals` is sorted by `start_i` in **ascending** order.
  * `newInterval.length == 2`
  * `0 <= start <= end <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0057_InsertInterval_Approach1_test.py`](../../../../../../test/python/arrays/lc_0057_insert_interval/Solution0057_InsertInterval_Approach1_test.py) · [`Solution0057_InsertInterval_Approach2_test.py`](../../../../../../test/python/arrays/lc_0057_insert_interval/Solution0057_InsertInterval_Approach2_test.py) · [`Solution0057_InsertInterval_Approach3_test.py`](../../../../../../test/python/arrays/lc_0057_insert_interval/Solution0057_InsertInterval_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0057_InsertInterval_Approach1.py`](./Solution0057_InsertInterval_Approach1.py)

```python
class Solution0057_InsertInterval_Approach1:
    def insert(
        self, intervals: List[List[int]], newInterval: List[int]
    ) -> List[List[int]]:
        n = len(intervals)
        i = 0
        res = []

        # Case 1: No overlapping before merging intervals
        while i < n and intervals[i][1] < newInterval[0]:
            res.append(intervals[i])
            i += 1

        # Case 2: Overlapping and merging intervals
        while i < n and newInterval[1] >= intervals[i][0]:
            newInterval[0] = min(newInterval[0], intervals[i][0])
            newInterval[1] = max(newInterval[1], intervals[i][1])
            i += 1
        res.append(newInterval)

        # Case 3: No overlapping after merging newInterval
        while i < n:
            res.append(intervals[i])
            i += 1

        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0057_InsertInterval_Approach2.py`](./Solution0057_InsertInterval_Approach2.py)

```python
class Solution0057_InsertInterval_Approach2:
    def insert(
        self, intervals: List[List[int]], newInterval: List[int]
    ) -> List[List[int]]:
        # If the intervals vector is empty, return a vector containing the newInterval
        if not intervals:
            return [newInterval]

        n = len(intervals)
        target = newInterval[0]
        left, right = 0, n - 1

        # Binary search to find the position to insert newInterval
        while left <= right:
            mid = (left + right) // 2
            if intervals[mid][0] < target:
                left = mid + 1
            else:
                right = mid - 1

        # Insert newInterval at the found position
        intervals.insert(left, newInterval)

        # Merge overlapping intervals
        res = []
        for interval in intervals:
            # If res is empty or there is no overlap, add the interval to the result
            if not res or res[-1][1] < interval[0]:
                res.append(interval)
            # If there is an overlap, merge the intervals by updating the end of the last interval in res
            else:
                res[-1][1] = max(res[-1][1], interval[1])
        return res
```

### 🐍 Python 3: NeetCode Python — [`Solution0057_InsertInterval_Approach3.py`](./Solution0057_InsertInterval_Approach3.py)

```python
class Solution0057_InsertInterval_Approach3:
    def insert(
        self, intervals: List[List[int]], newInterval: List[int]
    ) -> List[List[int]]:
        res = []

        for i in range(len(intervals)):
            if newInterval[1] < intervals[i][0]:
                res.append(newInterval)
                return res + intervals[i:]
            elif newInterval[0] > intervals[i][1]:
                res.append(intervals[i])
            else:
                newInterval = [
                    min(newInterval[0], intervals[i][0]),
                    max(newInterval[1], intervals[i][1]),
                ]
        res.append(newInterval)
        return res
```
