<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2402 — Meeting Rooms III

### *Heaps & Priority Queues · Array, Hash Table, Sorting, Heap (Priority Queue), Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2402** | 🔴 Hard | Array, Hash Table, Sorting, Heap (Priority Queue), Simulation | [`Solution2402_MeetingRoomsIii_Approach1.java`](./Solution2402_MeetingRoomsIii_Approach1.java) · [`Solution2402_MeetingRoomsIii_Approach2.java`](./Solution2402_MeetingRoomsIii_Approach2.java) · [`Solution2402_MeetingRoomsIii_Approach3.java`](./Solution2402_MeetingRoomsIii_Approach3.java) | [Open Problem](https://leetcode.com/problems/meeting-rooms-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2402_MeetingRoomsIii_Approach1.java`](./Solution2402_MeetingRoomsIii_Approach1.java)

```java
import java.util.*;

public class Solution2402_MeetingRoomsIii_Approach1 {
    public int mostBooked(int n, int[][] meetings) {
        long[] roomAvailabilityTime = new long[n];
        int[] meetingCount = new int[n];
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));

        for (int[] meeting : meetings) {
            int start = meeting[0], end = meeting[1];
            long minRoomAvailabilityTime = Long.MAX_VALUE;
            int minAvailableTimeRoom = 0;
            boolean foundUnusedRoom = false;

            for (int i = 0; i < n; i++) {
                if (roomAvailabilityTime[i] <= start) {
                    foundUnusedRoom = true;
                    meetingCount[i]++;
                    roomAvailabilityTime[i] = end;
                    break;
                }

                if (minRoomAvailabilityTime > roomAvailabilityTime[i]) {
                    minRoomAvailabilityTime = roomAvailabilityTime[i];
                    minAvailableTimeRoom = i;
                }
            }

            if (!foundUnusedRoom) {
                roomAvailabilityTime[minAvailableTimeRoom] += end - start;
                meetingCount[minAvailableTimeRoom]++;
            }
        }

        int maxMeetingCount = 0, maxMeetingCountRoom = 0;
        for (int i = 0; i < n; i++) {
            if (meetingCount[i] > maxMeetingCount) {
                maxMeetingCount = meetingCount[i];
                maxMeetingCountRoom = i;
            }
        }

        return maxMeetingCountRoom;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2402_MeetingRoomsIii_Approach2.java`](./Solution2402_MeetingRoomsIii_Approach2.java)

```java
import java.util.*;

public class Solution2402_MeetingRoomsIii_Approach2 {
    public int mostBooked(int n, int[][] meetings) {
        var meetingCount = new int[n];
        var usedRooms = new PriorityQueue<long[]>((a, b) -> a[0] != b[0] ? Long.compare(a[0], b[0]) : Long.compare(a[1], b[1]));
        var unusedRooms = new PriorityQueue<Integer>();

        for (int i = 0; i < n; i++) {
            unusedRooms.offer(i);
        }

        Arrays.sort(meetings, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));

        for (int[] meeting : meetings) {
            int start = meeting[0], end = meeting[1];

            while (!usedRooms.isEmpty() && usedRooms.peek()[0] <= start) {
                int room = (int) usedRooms.poll()[1];
                unusedRooms.offer(room);
            }

            if (!unusedRooms.isEmpty()) {
                int room = unusedRooms.poll();
                usedRooms.offer(new long[]{end, room});
                meetingCount[room]++;
            } else {
                long roomAvailabilityTime = usedRooms.peek()[0];
                int room = (int) usedRooms.poll()[1];
                usedRooms.offer(new long[]{roomAvailabilityTime + end - start, room});
                meetingCount[room]++;
            }
        }

        int maxMeetingCount = 0, maxMeetingCountRoom = 0;
        for (int i = 0; i < n; i++) {
            if (meetingCount[i] > maxMeetingCount) {
                maxMeetingCount = meetingCount[i];
                maxMeetingCountRoom = i;
            }
        }

        return maxMeetingCountRoom;
    }
}
```

### 💡 Approach 3:  Two Approach || optimal Solution || Explanation with example — [`Solution2402_MeetingRoomsIii_Approach3.java`](./Solution2402_MeetingRoomsIii_Approach3.java)

#### 📝 Explanation

**LeetCode Solution: Most Booked Meeting Room**

**Problem**

You are given `n` meeting rooms and a list of `meetings`, where each meeting is represented by `[start, end]`. Meetings can be scheduled in any room that is available. If all rooms are busy at a meeting's start time, delay the meeting until the earliest available room is free.

Your task is to return the **room that gets booked the most**. If multiple rooms have the same maximum bookings, return the **smallest index**.

---

**Approach & Intuition**

To efficiently assign rooms for meetings and determine the most booked one:

**Key Observations**

* We always prefer the **smallest index room** when multiple rooms are free.
* If no room is free at the meeting's start time, we must **delay** the meeting until a room becomes available.

**Two Approaches**

**1. **Brute Force (Greedy Loop)**

* Track room end times in an array `busy[]`.
* For each meeting:

  * Try assigning it to a room free at `start`.
  * If none are free, find the earliest finishing room and delay the meeting.
* Count how many times each room is used.

**2. **Optimized with Heaps**

* Use two heaps:

  * `free`: min-heap of available room indices.
  * `busy`: min-heap of `(endTime, roomIndex)`.
* Efficiently release and assign rooms.
* Reduces time complexity from **O(m × n)** to **O(m log n)**.

---

**Example Walkthrough**

**Input:** `n = 3`, `meetings = [[1,20],[2,10],[3,5],[4,9],[6,8]]`

**Step-by-step (using brute-force logic)**

1. Sort meetings by start → Already sorted.
2. Track room end times: `[0, 0, 0]`.

* Meeting \[1, 20] → Room 0 is free → assign → `busy = [20, 0, 0]`, `count = [1, 0, 0]`
* Meeting \[2, 10] → Room 1 is free → assign → `busy = [20, 10, 0]`, `count = [1, 1, 0]`
* Meeting \[3, 5] → Room 2 is free → assign → `busy = [20, 10, 5]`, `count = [1, 1, 1]`
* Meeting \[4, 9] → All rooms busy → earliest free = room 2 (5) → delay 1 unit → new end = 10 → `busy = [20, 10, 10]`, `count = [1, 1, 2]`
* Meeting \[6, 8] → All rooms busy → earliest = room 1 or 2 (10) → delay 4 units → new end = 12 → pick smaller index → room 1 → `busy = [20, 12, 10]`, `count = [1, 2, 2]`

**Final `count` = `[1, 2, 2]` → Return **1** (lowest index among max count).**

---
**🙌 Found this helpful?**

**Give it an upvote!**

 ---
**Alternate Approach (Optimized with Heaps)**

Instead of scanning every room linearly for each meeting, we can optimize using two priority queues:

1. **Free rooms**: A min-heap of available room indices.
2. **Busy rooms**: A min-heap of (endTime, roomIndex) pairs.

At each meeting:

* Free up rooms whose end time <= current meeting's start.
* Assign the meeting to the smallest indexed free room.
* If no free room is available, delay the meeting to the earliest ending room.

This brings down complexity to `O(m log n)` where `m = number of meetings`.

**Code (Heap Version)**

---

**Time Complexity**

* Brute-force: **O(m \* n)** where m = number of meetings.
* Optimized with heap: **O(m log n)**

**Space Complexity**

* **O(n)** for tracking room states.

---

**🙌 Found this helpful?**

**Give it an upvote!**

_Explanation source: [original post](https://leetcode.com/problems/meeting-rooms-iii/solutions/6944753/)_

```java
import java.util.*;

public class Solution2402_MeetingRoomsIii_Approach3 {
    public int mostBooked(int n, int[][] meetings) {
        int[] count = new int[n];       // Count of meetings per room
        long[] busy = new long[n];      // When each room becomes free

        Arrays.sort(meetings, (a, b) -> a[0] - b[0]);

        for (int[] meeting : meetings) {
            int start = meeting[0], end = meeting[1];
            long earliest = Long.MAX_VALUE;
            int roomIndex = -1;
            boolean assigned = false;

            for (int i = 0; i < n; i++) {
                if (busy[i] < earliest) {
                    earliest = busy[i];
                    roomIndex = i;
                }
                if (busy[i] <= start) {
                    busy[i] = end;
                    count[i]++;
                    assigned = true;
                    break;
                }
            }

            if (!assigned) {
                busy[roomIndex] += (end - start);
                count[roomIndex]++;
            }
        }

        int max = 0, res = 0;
        for (int i = 0; i < n; i++) {
            if (count[i] > max) {
                max = count[i];
                res = i;
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2402_MeetingRoomsIii_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2402_meeting_rooms_iii/java/Solution2402_MeetingRoomsIii_Approach1Test.java)
- [`Solution2402_MeetingRoomsIii_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2402_meeting_rooms_iii/java/Solution2402_MeetingRoomsIii_Approach2Test.java)
- [`Solution2402_MeetingRoomsIii_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_2402_meeting_rooms_iii/java/Solution2402_MeetingRoomsIii_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
