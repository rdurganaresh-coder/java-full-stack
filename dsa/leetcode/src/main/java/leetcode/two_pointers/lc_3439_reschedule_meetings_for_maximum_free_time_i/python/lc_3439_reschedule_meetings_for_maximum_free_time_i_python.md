[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3439 — Reschedule Meetings for Maximum Free Time I (Python)

## 📖 Problem Statement

You are given an integer `eventTime` denoting the duration of an event, where the event occurs from time `t = 0` to time `t = eventTime`.

You are also given two integer arrays `startTime` and `endTime`, each of length `n`. These represent the start and end time of `n` **non-overlapping** meetings, where the `i^th` meeting occurs during the time `[startTime[i], endTime[i]]`.

You can reschedule **at most** `k` meetings by moving their start time while maintaining the **same duration** , to **maximize** the **longest** _continuous period of free time_ during the event.

The **relative** order of all the meetings should stay the _same_ and they should remain non-overlapping.

Return the **maximum** amount of free time possible after rearranging the meetings.

**Note** that the meetings can **not** be rescheduled to a time outside the event.

**Example 1:**

**Input:** eventTime = 5, k = 1, startTime = [1,3], endTime = [2,5]

**Output:** 2

**Explanation:**

![](../java/images/lc_3439_reschedule_meetings_for_maximum_free_time_i_img1.png)

Reschedule the meeting at `[1, 2]` to `[2, 3]`, leaving no meetings during the time `[0, 2]`.

**Example 2:**

**Input:** eventTime = 10, k = 1, startTime = [0,2,9], endTime = [1,4,10]

**Output:** 6

**Explanation:**

![](../java/images/lc_3439_reschedule_meetings_for_maximum_free_time_i_img2.png)

Reschedule the meeting at `[2, 4]` to `[1, 3]`, leaving no meetings during the time `[3, 9]`.

**Example 3:**

**Input:** eventTime = 5, k = 2, startTime = [0,1,2,3,4], endTime = [1,2,3,4,5]

**Output:** 0

**Explanation:**

There is no time during the event not occupied by meetings.

**Constraints:**

  * `1 <= eventTime <= 10^9`
  * `n == startTime.length == endTime.length`
  * `2 <= n <= 10^5`
  * `1 <= k <= n`
  * `0 <= startTime[i] < endTime[i] <= eventTime`
  * `endTime[i] <= startTime[i + 1]` where `i` lies in the range `[0, n - 2]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3439_reschedule_meetings_for_maximum_free_time_i/Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1_test.py) · [`Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3439_reschedule_meetings_for_maximum_free_time_i/Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2_test.py) · [`Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_3439_reschedule_meetings_for_maximum_free_time_i/Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1.py`](./Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1.py)

```python
class Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1:
    def maxFreeTime(
        self, eventTime: int, k: int, startTime: List[int], endTime: List[int]
    ) -> int:
        n = len(startTime)
        res = 0
        total = [0] * (n + 1)
        for i in range(n):
            total[i + 1] = total[i] + endTime[i] - startTime[i]
        for i in range(k - 1, n):
            right = eventTime if i == n - 1 else startTime[i + 1]
            left = 0 if i == k - 1 else endTime[i - k]
            res = max(res, right - left - (total[i + 1] - total[i - k + 1]))
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2.py`](./Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2.py)

```python
class Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2:
    def maxFreeTime(
        self, eventTime: int, k: int, startTime: List[int], endTime: List[int]
    ) -> int:
        n = len(startTime)
        res = 0
        t = 0
        for i in range(n):
            t += endTime[i] - startTime[i]
            left = 0 if i <= k - 1 else endTime[i - k]
            right = eventTime if i == n - 1 else startTime[i + 1]
            res = max(res, right - left - t)
            if i >= k - 1:
                t -= endTime[i - k + 1] - startTime[i - k + 1]
        return res
```

### 🐍 Python 3: Merge k + 1 Gaps — [`Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach3.py`](./Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach3.py)

#### 📝 Explanation

**Intuition**

- The problem requires us to maximize the longest continuous free time by rescheduling at most **k** meetings.
- Since we are modifying at most **k** meetings, we are allowed to merge at most **k + 1** gaps into a single continuous period.

**Approach**

- If we can shift up to k meetings, then we can combine up to **k + 1** gaps.

- This means we are looking for the largest contiguous segment of **k + 1** gaps (Since order of meetings should be preserved).
- To efficiently find the maximum sum of any contiguous segment of **k + 1** gaps, we can use **prefix sum** or a **sliding window**.
**Complexity**

- Time Complexity: $$O(n)$$

- Space Complexity: $$O(n)$$

**Additional Space can be further reduced using sliding window**

- We maintain a current sum of the window and update it dynamically by:
  -  Adding the new gap entering the window.
   - Removing the old gap leaving the window.

_Explanation source: [original post](https://leetcode.com/problems/reschedule-meetings-for-maximum-free-time-i/solutions/6357735/)_

```python
class Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach3:
    def ansTime(self, eventTime: int, k: int, startTime: List[int], endTime: List[int]) -> int:
        n = len(startTime)
        gaps = [0] * (n + 1)

        # Calculate the first and last gap separately
        gaps[0] = startTime[0]  # Free time before the first meeting
        gaps[n] = eventTime - endTime[-1]  # Free time after the last meeting

        # Compute gaps between meetings
        for i in range(1, n):
            gaps[i] = startTime[i] - endTime[i - 1]

        # Compute prefix sum for efficient range sum calculation
        pref = [0] * (n + 2)
        for i in range(1, n + 2):
            pref[i] = pref[i - 1] + gaps[i - 1]

        # Sliding window to find the maximum sum of k+1 consecutive gaps
        ans = 0
        for i in range(k + 1, n + 2):
            ans = max(ans, pref[i] - pref[i - (k + 1)])

        return ans
```
