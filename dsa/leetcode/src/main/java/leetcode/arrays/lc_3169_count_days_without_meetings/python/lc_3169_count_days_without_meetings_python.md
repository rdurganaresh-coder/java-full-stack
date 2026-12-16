[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3169 — Count Days Without Meetings (Python)

## 📖 Problem Statement

You are given a positive integer `days` representing the total number of days an employee is available for work (starting from day 1). You are also given a 2D array `meetings` of size `n` where, `meetings[i] = [start_i, end_i]` represents the starting and ending days of meeting `i` (inclusive).

Return the count of days when the employee is available for work but no meetings are scheduled.

**Note:** The meetings may overlap.

**Example 1:**

**Input:** days = 10, meetings = [[5,7],[1,3],[9,10]]

**Output:** 2

**Explanation:**

There is no meeting scheduled on the 4^th and 8^th days.

**Example 2:**

**Input:** days = 5, meetings = [[2,4],[1,3]]

**Output:** 1

**Explanation:**

There is no meeting scheduled on the 5^th day.

**Example 3:**

**Input:** days = 6, meetings = [[1,6]]

**Output:** 0

**Explanation:**

Meetings are scheduled for all working days.

**Constraints:**

  * `1 <= days <= 10^9`
  * `1 <= meetings.length <= 10^5`
  * `meetings[i].length == 2`
  * `1 <= meetings[i][0] <= meetings[i][1] <= days`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3169_CountDaysWithoutMeetings_Approach1_test.py`](../../../../../../test/python/arrays/lc_3169_count_days_without_meetings/Solution3169_CountDaysWithoutMeetings_Approach1_test.py) · [`Solution3169_CountDaysWithoutMeetings_Approach2_test.py`](../../../../../../test/python/arrays/lc_3169_count_days_without_meetings/Solution3169_CountDaysWithoutMeetings_Approach2_test.py) · [`Solution3169_CountDaysWithoutMeetings_Approach3_test.py`](../../../../../../test/python/arrays/lc_3169_count_days_without_meetings/Solution3169_CountDaysWithoutMeetings_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3169_CountDaysWithoutMeetings_Approach1.py`](./Solution3169_CountDaysWithoutMeetings_Approach1.py)

```python
class Solution3169_CountDaysWithoutMeetings_Approach1:
    def countDays(self, days: int, meetings: list[list[int]]) -> int:
        day_map = defaultdict(int)
        prefix_sum = 0
        free_days = 0
        previous_day = days

        for meeting in meetings:
            # Set first day of meetings
            previous_day = min(previous_day, meeting[0])

            # Process start and end of meeting
            day_map[meeting[0]] += 1
            day_map[meeting[1] + 1] -= 1

        # Add all days before the first day of meetings
        free_days += previous_day - 1
        for current_day in sorted(day_map.keys()):
            # Add current range of days without a meeting
            if prefix_sum == 0:
                free_days += current_day - previous_day
            prefix_sum += day_map[current_day]
            previous_day = current_day

        # Add all days after the last day of meetings
        free_days += days - previous_day + 1
        return free_days
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3169_CountDaysWithoutMeetings_Approach2.py`](./Solution3169_CountDaysWithoutMeetings_Approach2.py)

```python
class Solution3169_CountDaysWithoutMeetings_Approach2:
    def countDays(self, days: int, meetings: list[list[int]]) -> int:
        free_days = 0
        latest_end = 0

        # Sort meetings based on starting times
        meetings.sort()

        for start, end in meetings:
            # Add current range of days without a meeting
            if start > latest_end + 1:
                free_days += start - latest_end - 1

            # Update latest meeting end
            latest_end = max(latest_end, end)

        # Add all days after the last day of meetings
        free_days += days - latest_end

        return free_days
```

### 🐍 Python 3: Greedy || Merge Intervals — [`Solution3169_CountDaysWithoutMeetings_Approach3.py`](./Solution3169_CountDaysWithoutMeetings_Approach3.py)

#### 📝 Explanation

**Approach**

- Sort the meetings array based on the starting days of the meetings.
- Iterate through the sorted meetings array to calculate the count of available days.
- Handle the overlapping meetings by adjusting the ending day of the current meeting if needed. ([2,10][5,8]) --> [2,10]
- The count of available days is calculated by considering the gaps between consecutive meetings and the boundaries of the available days.
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(nlogn)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
**Similar Questions**

- [Leetcode 56](https://leetcode.com/problems/merge-intervals/description/)
- [Leetcode 57](https://leetcode.com/problems/insert-interval/)
- [Leetcode 986](https://leetcode.com/problems/interval-list-intersections/description/)

**Edit**

- Above was the solution I posted almost an year ago, and the SC of above solution ain't $$O(1)$$ nor $$O(sort)$$ as I modified the input:
- `if(m[i][1] < m[i-1][1]) m[i][1] = m[i - 1][1];`
- Here is a better solution based on same idea with SC $$O(sort)$$

_Explanation source: [original post](https://leetcode.com/problems/count-days-without-meetings/solutions/5243315/)_

```python
class Solution3169_CountDaysWithoutMeetings_Approach3:
    def countDays(self, days: int, meetings: List[List[int]]) -> int:
        meetings.sort(key=lambda x: x[0])
        count = meetings[0][0] - 1
        n = len(meetings)
        for i in range(1, n):
            if meetings[i][0] <= meetings[i - 1][1]:
                if meetings[i][1] < meetings[i - 1][1]:
                    meetings[i][1] = meetings[i - 1][1]
            else:
                dy = meetings[i][0] - meetings[i - 1][1]
                count += dy - 1
        count += days - meetings[n - 1][1]
        return count
```
