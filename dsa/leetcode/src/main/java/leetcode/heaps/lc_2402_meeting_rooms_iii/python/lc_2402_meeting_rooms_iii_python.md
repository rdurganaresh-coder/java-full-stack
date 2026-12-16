[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2402 — Meeting Rooms III (Python)

## 📖 Problem Statement

You are given an integer `n`. There are `n` rooms numbered from `0` to `n - 1`.

You are given a 2D integer array `meetings` where `meetings[i] = [start_i, end_i]` means that a meeting will be held during the **half-closed** time interval `[start_i, end_i)`. All the values of `start_i` are **unique**.

Meetings are allocated to rooms in the following manner:

  1. Each meeting will take place in the unused room with the **lowest** number.
  2. If there are no available rooms, the meeting will be delayed until a room becomes free. The delayed meeting should have the **same** duration as the original meeting.
  3. When a room becomes unused, meetings that have an earlier original **start** time should be given the room.



Return _the**number** of the room that held the most meetings. _If there are multiple rooms, return _the room with the**lowest** number._

A **half-closed interval** `[a, b)` is the interval between `a` and `b` **including** `a` and **not including** `b`.

**Example 1:**
    
    
    **Input:** n = 2, meetings = [[0,10],[1,5],[2,7],[3,4]]
    **Output:** 0
    **Explanation:**
    - At time 0, both rooms are not being used. The first meeting starts in room 0.
    - At time 1, only room 1 is not being used. The second meeting starts in room 1.
    - At time 2, both rooms are being used. The third meeting is delayed.
    - At time 3, both rooms are being used. The fourth meeting is delayed.
    - At time 5, the meeting in room 1 finishes. The third meeting starts in room 1 for the time period [5,10).
    - At time 10, the meetings in both rooms finish. The fourth meeting starts in room 0 for the time period [10,11).
    Both rooms 0 and 1 held 2 meetings, so we return 0. 
    

**Example 2:**
    
    
    **Input:** n = 3, meetings = [[1,20],[2,10],[3,5],[4,9],[6,8]]
    **Output:** 1
    **Explanation:**
    - At time 1, all three rooms are not being used. The first meeting starts in room 0.
    - At time 2, rooms 1 and 2 are not being used. The second meeting starts in room 1.
    - At time 3, only room 2 is not being used. The third meeting starts in room 2.
    - At time 4, all three rooms are being used. The fourth meeting is delayed.
    - At time 5, the meeting in room 2 finishes. The fourth meeting starts in room 2 for the time period [5,10).
    - At time 6, all three rooms are being used. The fifth meeting is delayed.
    - At time 10, the meetings in rooms 1 and 2 finish. The fifth meeting starts in room 1 for the time period [10,12).
    Room 0 held 1 meeting while rooms 1 and 2 each held 2 meetings, so we return 1. 
    

**Constraints:**

  * `1 <= n <= 100`
  * `1 <= meetings.length <= 10^5`
  * `meetings[i].length == 2`
  * `0 <= start_i < end_i <= 5 * 10^5`
  * All the values of `start_i` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2402_MeetingRoomsIii_Approach1_test.py`](../../../../../../test/python/heaps/lc_2402_meeting_rooms_iii/Solution2402_MeetingRoomsIii_Approach1_test.py) · [`Solution2402_MeetingRoomsIii_Approach2_test.py`](../../../../../../test/python/heaps/lc_2402_meeting_rooms_iii/Solution2402_MeetingRoomsIii_Approach2_test.py) · [`Solution2402_MeetingRoomsIii_Approach3_test.py`](../../../../../../test/python/heaps/lc_2402_meeting_rooms_iii/Solution2402_MeetingRoomsIii_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2402_MeetingRoomsIii_Approach1.py`](./Solution2402_MeetingRoomsIii_Approach1.py)

```python
class Solution2402_MeetingRoomsIii_Approach1:
    def mostBooked(self, n: int, meetings: List[List[int]]) -> int:
        room_availability_time = [0] * n
        meeting_count = [0] * n
        for start, end in sorted(meetings):
            min_room_availability_time = inf
            min_available_time_room = 0
            found_unused_room = False
            for i in range(n):
                if room_availability_time[i] <= start:
                    found_unused_room = True
                    meeting_count[i] += 1
                    room_availability_time[i] = end
                    break
                if min_room_availability_time > room_availability_time[i]:
                    min_room_availability_time = room_availability_time[i]
                    min_available_time_room = i
            if not found_unused_room:
                room_availability_time[min_available_time_room] += end - start
                meeting_count[min_available_time_room] += 1

        return meeting_count.index(max(meeting_count))
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2402_MeetingRoomsIii_Approach2.py`](./Solution2402_MeetingRoomsIii_Approach2.py)

```python
class Solution2402_MeetingRoomsIii_Approach2:
    def mostBooked(self, n: int, meetings: List[List[int]]) -> int:
        unused_rooms, used_rooms = list(range(n)), []
        heapify(unused_rooms)
        meeting_count = [0] * n
        for start, end in sorted(meetings):
            while used_rooms and used_rooms[0][0] <= start:
                _, room = heappop(used_rooms)
                heappush(unused_rooms, room)
            if unused_rooms:
                room = heappop(unused_rooms)
                heappush(used_rooms, [end, room])
            else:
                room_availability_time, room = heappop(used_rooms)
                heappush(
                    used_rooms,
                    [room_availability_time + end - start, room]
                )
            meeting_count[room] += 1
        return meeting_count.index(max(meeting_count))
```

### 🐍 Python 3: ✅ BEATS 💯 ✅  LOGICAL EXPLANATION  — [`Solution2402_MeetingRoomsIii_Approach3.py`](./Solution2402_MeetingRoomsIii_Approach3.py)

#### 📝 Explanation

**Core Idea**

Instead of simulating time step-by-step, track when each room becomes free.

- timer[i] = absolute time when room i is free
- No ticking, no decrementing, no modifying meetings

**Steps**

1) Sort meetings: Process meetings in increasing order of start time.
2) For each meeting
- Let:
start = meeting[0]
end = meeting[1]
duration = end - start

- Scan all rooms:
If timer[i] <= start, the room is free assign meeting immediately
Otherwise, track the room with the smallest timer[i] this is the earliest room to free
3) Assign meeting

- If a free room exists:
timer[room] = end

- Else:
delay meeting to earliest free room
timer[room] += duration

Increment that room’s meeting count.

4) Final answer
Return the room with the highest meeting count. If tied, return the lowest index.

**Time & Space Complexity**

Time: **O(m * n)**
Space: **O(n)**

Where:

m = number of meetings
n = number of rooms

_Explanation source: [original post](https://leetcode.com/problems/meeting-rooms-iii/solutions/7441943/)_

```python
class Solution2402_MeetingRoomsIii_Approach3(object):
    def mostBooked(self, n, meetings):
        meetings.sort()

        count = [0] * n
        timer = [0] * n

        itr = 0

        while itr < len(meetings):
            start, end = meetings[itr]
            dur = end - start

            room = -1
            earliest = float('inf')
            earliestRoom = -1

            for i in range(n):
                if timer[i] < earliest:
                    earliest = timer[i]
                    earliestRoom = i
                if timer[i] <= start:
                    room = i
                    break

            if room != -1:
                timer[room] = end
                count[room] += 1
            else:
                timer[earliestRoom] += dur
                count[earliestRoom] += 1

            itr += 1

        maxv = 0
        idx = 0
        for i in range(n):
            if count[i] > maxv:
                maxv = count[i]
                idx = i

        return idx
```
