[← Back to Dynamic Programming](../../README.md)

# 🧩 #435 — Non-overlapping Intervals (Python)

## 📖 Problem Statement

Given an array of intervals `intervals` where `intervals[i] = [start_i, end_i]`, return _the minimum number of intervals you need to remove to make the rest of the intervals non-overlapping_.

**Note** that intervals which only touch at a point are **non-overlapping**. For example, `[1, 2]` and `[2, 3]` are non-overlapping.

**Example 1:**
    
    
    **Input:** intervals = [[1,2],[2,3],[3,4],[1,3]]
    **Output:** 1
    **Explanation:** [1,3] can be removed and the rest of the intervals are non-overlapping.
    

**Example 2:**
    
    
    **Input:** intervals = [[1,2],[1,2],[1,2]]
    **Output:** 2
    **Explanation:** You need to remove two [1,2] to make the rest of the intervals non-overlapping.
    

**Example 3:**
    
    
    **Input:** intervals = [[1,2],[2,3]]
    **Output:** 0
    **Explanation:** You don't need to remove any of the intervals since they're already non-overlapping.
    

**Constraints:**

  * `1 <= intervals.length <= 10^5`
  * `intervals[i].length == 2`
  * `-5 * 10^4 <= start_i < end_i <= 5 * 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0435_NonOverlappingIntervals_Approach1_test.py`](../../../../../../test/python/dp/lc_0435_non_overlapping_intervals/Solution0435_NonOverlappingIntervals_Approach1_test.py) · [`Solution0435_NonOverlappingIntervals_Approach2_test.py`](../../../../../../test/python/dp/lc_0435_non_overlapping_intervals/Solution0435_NonOverlappingIntervals_Approach2_test.py)

### 🐍 Python 1: ✅ 🔥 45 ms Runtime Beats 95% User confirm 🔥|| Step By Steps Solution ✅ ||  Beginner Friendly  ✅ | — [`Solution0435_NonOverlappingIntervals_Approach1.py`](./Solution0435_NonOverlappingIntervals_Approach1.py)

#### 📝 Explanation

**Intuition**

The problem is about finding the minimum number of intervals to remove so that the remaining intervals do not overlap. This can be solved efficiently using a greedy approach by focusing on minimizing overlaps while retaining as many intervals as possible.

**Approach**

1. **Sort Intervals by End Time**:
   - To minimize overlaps, prioritize intervals that end earlier. This ensures we have more room for subsequent intervals.

2. **Iterate Through the Intervals**:
   - Maintain the `end` of the last included interval.
   - If the start of the current interval is less than `end`, there's an overlap. Increment the count of intervals to remove (`rs`).
   - Otherwise, update `end` to the end of the current interval.

3. **Output the Count**:
   - The final result (`rs`) is the minimum number of intervals that need to be removed.

---

**Solving Steps**

1. **Sort the Intervals**:
   - Use a custom comparator to sort the intervals by their end times.

2. **Traverse the Sorted Intervals**:
   - Start with an initial `end` as the minimum possible value.
   - For each interval:
     - If its start is less than `end`, it overlaps with the last retained interval. Increment the removal count.
     - Otherwise, update `end` to the current interval's end.

3. **Return Result**:
   - After processing all intervals, return the count of intervals removed.

---

**Complexity Analysis**

1. **Time Complexity**:
   - Sorting takes \( O(n \log n) \).
   - Traversing the intervals takes \( O(n) \).
   - Overall: \( O(n \log n) \).

2. **Space Complexity**:
   - Sorting may use additional space, but no extra space is explicitly allocated: \( O(1) \) if sorting is in-place.

---

**Java Code**

---

**C++ Code**

---

**Python Code**

_Explanation source: [original post](https://leetcode.com/problems/non-overlapping-intervals/solutions/6066007/)_

```python
class Solution0435_NonOverlappingIntervals_Approach1:
    def eraseOverlapIntervals(self, intervals):
        rs = 0
        intervals.sort(key=lambda x: x[1])
        end = float('-inf')
        for interval in intervals:
            if interval[0] < end:
                rs += 1
            else:
                end = interval[1]
        return rs
```

### 🐍 Python 2: NeetCode Python — [`Solution0435_NonOverlappingIntervals_Approach2.py`](./Solution0435_NonOverlappingIntervals_Approach2.py)

```python
class Solution0435_NonOverlappingIntervals_Approach2:
    def eraseOverlapIntervals(self, intervals: List[List[int]]) -> int:
        intervals.sort()
        res = 0
        prevEnd = intervals[0][1]
        for start, end in intervals[1:]:
            if start >= prevEnd:
                prevEnd = end
            else:
                res += 1
                prevEnd = min(end, prevEnd)
        return res
```
