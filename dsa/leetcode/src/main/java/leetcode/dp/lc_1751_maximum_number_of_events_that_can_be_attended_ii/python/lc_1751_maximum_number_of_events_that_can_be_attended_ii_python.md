[← Back to Dynamic Programming](../../README.md)

# 🧩 #1751 — Maximum Number of Events That Can Be Attended II (Python)

## 📖 Problem Statement

You are given an array of `events` where `events[i] = [startDay_i, endDay_i, value_i]`. The `i^th` event starts at `startDay_i`_ and ends at `endDay_i`, and if you attend this event, you will receive a value of `value_i`. You are also given an integer `k` which represents the maximum number of events you can attend.

You can only attend one event at a time. If you choose to attend an event, you must attend the **entire** event. Note that the end day is **inclusive** : that is, you cannot attend two events where one of them starts and the other ends on the same day.

Return _the**maximum sum** of values that you can receive by attending events._

**Example 1:**

![](../java/images/lc_1751_maximum_number_of_events_that_can_be_attended_ii_img1.png)
    
    
    **Input:** events = [[1,2,4],[3,4,3],[2,3,1]], k = 2
    **Output:** 7
    **Explanation:** Choose the green events, 0 and 1 (0-indexed) for a total value of 4 + 3 = 7.

**Example 2:**

![](../java/images/lc_1751_maximum_number_of_events_that_can_be_attended_ii_img2.png)
    
    
    **Input:** events = [[1,2,4],[3,4,3],[2,3,10]], k = 2
    **Output:** 10
    **Explanation:** Choose event 2 for a total value of 10.
    Notice that you cannot attend any other event as they overlap, and that you do **not** have to attend k events.

**Example 3:**

**![](../java/images/lc_1751_maximum_number_of_events_that_can_be_attended_ii_img3.png)**
    
    
    **Input:** events = [[1,1,1],[2,2,2],[3,3,3],[4,4,4]], k = 3
    **Output:** 9
    **Explanation:** Although the events do not overlap, you can only attend 3 events. Pick the highest valued three.

**Constraints:**

  * `1 <= k <= events.length`
  * `1 <= k * events.length <= 10^6`
  * `1 <= startDay_i <= endDay_i <= 10^9`
  * `1 <= value_i <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1_test.py`](../../../../../../test/python/dp/lc_1751_maximum_number_of_events_that_can_be_attended_ii/Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1_test.py) · [`Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2_test.py`](../../../../../../test/python/dp/lc_1751_maximum_number_of_events_that_can_be_attended_ii/Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2_test.py) · [`Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach3_test.py`](../../../../../../test/python/dp/lc_1751_maximum_number_of_events_that_can_be_attended_ii/Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1.py`](./Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1.py)

```python
class Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1:
    def maxValue(self, events: List[List[int]], k: int) -> int:        
        events.sort()
        n = len(events)
        starts = [start for start, end, value in events]
        dp = [[-1] * n for _ in range(k + 1)]

        def dfs(cur_index, count):
            if count == 0 or cur_index == n:
                return 0
            if dp[count][cur_index] != -1:
                return dp[count][cur_index]

            # Find the nearest available event after attending event 0.

            next_index = bisect_right(starts, events[cur_index][1])
            dp[count][cur_index] = max(dfs(cur_index + 1, count), events[cur_index][2] + dfs(next_index, count - 1))
            return dp[count][cur_index]

        return dfs(0, k)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2.py`](./Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2.py)

```python
class Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2:
    def maxValue(self, events: List[List[int]], k: int) -> int:        
        n = len(events)
        dp = [[0] * (n + 1) for _ in range(k + 1)]
        events.sort()
        starts = [start for start, end, value in events]

        for cur_index in range(n - 1, -1, -1):
            for count in range(1, k + 1):
                next_index = bisect_right(starts, events[cur_index][1])
                dp[count][cur_index] = max(dp[count][cur_index + 1], events[cur_index][2] + dp[count - 1][next_index])

        return dp[k][0]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach3.py`](./Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach3.py)

```python
class Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach3:
    def maxValue(self, events: List[List[int]], k: int) -> int:        
        events.sort()
        n = len(events)
        starts = [start for start, end, value in events]
        next_indices = [bisect_right(starts, events[cur_index][1]) for cur_index in range(n)]
        dp = [[-1] * n for _ in range(k)]

        def dfs(cur_index, count):
            if count == k or cur_index == n:
                return 0
            if dp[count][cur_index] != -1:
                return dp[count][cur_index]
            next_index = next_indices[cur_index]
            dp[count][cur_index] = max(dfs(cur_index + 1, count), events[cur_index][2] + dfs(next_index, count + 1))
            return dp[count][cur_index]

        return dfs(0, 0)
```
