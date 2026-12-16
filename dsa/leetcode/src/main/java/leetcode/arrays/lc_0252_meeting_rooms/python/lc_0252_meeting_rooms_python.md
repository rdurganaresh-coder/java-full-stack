[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #252 — Meeting Rooms (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/meeting-rooms/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution0252_MeetingRooms_test.py`](../../../../../../test/python/arrays/lc_0252_meeting_rooms/Solution0252_MeetingRooms_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0252_MeetingRooms.py`](./Solution0252_MeetingRooms.py)

```python
class Solution0252_MeetingRooms:
    """
    @param intervals: an array of meeting time intervals
    @return: if a person could attend all meetings
    """

    def canAttendMeetings(self, intervals):
        intervals.sort(key=lambda i: i[0])

        for i in range(1, len(intervals)):
            i1 = intervals[i - 1]
            i2 = intervals[i]

            if i1[1] > i2[0]:
                return False
        return True
```
