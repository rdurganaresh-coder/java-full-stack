[← Back to Strings](../../README.md)

# 🧩 #2446 — Determine if Two Events Have Conflict (Python)

## 📖 Problem Statement

You are given two arrays of strings that represent two inclusive events that happened **on the same day** , `event1` and `event2`, where:

  * `event1 = [startTime_1, endTime_1]` and
  * `event2 = [startTime_2, endTime_2]`.



Event times are valid 24 hours format in the form of `HH:MM`.

A **conflict** happens when two events have some non-empty intersection (i.e., some moment is common to both events).

Return `true` _if there is a conflict between two events. Otherwise, return_`false`.

**Example 1:**
    
    
    **Input:** event1 = ["01:15","02:00"], event2 = ["02:00","03:00"]
    **Output:** true
    **Explanation:** The two events intersect at time 2:00.
    

**Example 2:**
    
    
    **Input:** event1 = ["01:00","02:00"], event2 = ["01:20","03:00"]
    **Output:** true
    **Explanation:** The two events intersect starting from 01:20 to 02:00.
    

**Example 3:**
    
    
    **Input:** event1 = ["10:00","11:00"], event2 = ["14:00","15:00"]
    **Output:** false
    **Explanation:** The two events do not intersect.
    

**Constraints:**

  * `event1.length == event2.length == 2`
  * `event1[i].length == event2[i].length == 5`
  * `startTime_1 <= endTime_1`
  * `startTime_2 <= endTime_2`
  * All the event times follow the `HH:MM` format.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2446_DetermineIfTwoEventsHaveConflict_Approach1_test.py`](../../../../../../test/python/strings/lc_2446_determine_if_two_events_have_conflict/Solution2446_DetermineIfTwoEventsHaveConflict_Approach1_test.py) · [`Solution2446_DetermineIfTwoEventsHaveConflict_Approach2_test.py`](../../../../../../test/python/strings/lc_2446_determine_if_two_events_have_conflict/Solution2446_DetermineIfTwoEventsHaveConflict_Approach2_test.py)

### 🐍 Python 1: 2446. Determine if Two Events Have Conflict, Time complexity: O(1), Space complexity: O(1) — [`Solution2446_DetermineIfTwoEventsHaveConflict_Approach1.py`](./Solution2446_DetermineIfTwoEventsHaveConflict_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/determine-if-two-events-have-conflict/solutions/6172088/)_

```python
class Solution2446_DetermineIfTwoEventsHaveConflict_Approach1:
    def haveConflict(self, event_1, event_2) -> bool:
        def get_hour_and_minute(hh_mm):
            hour, minute = hh_mm.split(':')
            hour = int(hour)
            minute = int(minute)

            return (hour, minute)

        if (get_hour_and_minute(event_1[0]) <= get_hour_and_minute(event_2[0]) <= get_hour_and_minute(event_1[1]) <= get_hour_and_minute(event_2[1])):
            return True
        elif (get_hour_and_minute(event_1[0]) <= get_hour_and_minute(event_1[1]) < get_hour_and_minute(event_2[0]) <= get_hour_and_minute(event_2[1])):
            return False
        elif (get_hour_and_minute(event_2[0]) <= get_hour_and_minute(event_2[1]) < get_hour_and_minute(event_1[0]) <= get_hour_and_minute(event_1[1])):
            return False
        elif (get_hour_and_minute(event_2[0]) <= get_hour_and_minute(event_1[0]) <= get_hour_and_minute(event_1[1]) <= get_hour_and_minute(event_2[1])):
            return True
        elif (get_hour_and_minute(event_2[0]) <= get_hour_and_minute(event_1[0]) <= get_hour_and_minute(event_2[1]) <= get_hour_and_minute(event_1[1])):
            return True
        elif (get_hour_and_minute(event_1[0]) <= get_hour_and_minute(event_2[0]) <= get_hour_and_minute(event_2[1]) <= get_hour_and_minute(event_1[1])):
            return True
```

### 🐍 Python 2: Python Elegant & Short | Four Cases — [`Solution2446_DetermineIfTwoEventsHaveConflict_Approach2.py`](./Solution2446_DetermineIfTwoEventsHaveConflict_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(1)$$
- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/determine-if-two-events-have-conflict/solutions/2744018/)_

```python
class Solution2446_DetermineIfTwoEventsHaveConflict_Approach2:
    def haveConflict(self, a: list[str], b: list[str]) -> bool:
        a_start, a_end = a
        b_start, b_end = b

        # First event starts before second ends or ends after second starts
        if b_start <= a_start <= b_end or b_start <= a_end <= b_end:
            return True

        # Second event starts before first ends or ends after first starts
        if a_start <= b_start <= a_end or a_start <= b_end <= a_end:
            return True

        return False
```
