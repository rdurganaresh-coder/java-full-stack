<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #252 — Meeting Rooms

### *Arrays, Hashing & Greedy · Array, Sorting, Quicksort*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#252** | 🟢 Easy | Array, Sorting, Quicksort | [`Solution0252_MeetingRooms.java`](./Solution0252_MeetingRooms.java) | [Open Problem](https://leetcode.com/problems/meeting-rooms/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/meeting-rooms/)._

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0252_MeetingRooms.java`](./Solution0252_MeetingRooms.java)

```java
import java.util.*;

/**
 * Definition of Interval:
 * public class Interval {
 *     int start, end;
 *     Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

public class Solution0252_MeetingRooms {

    /**
     * @param intervals: an array of meeting time intervals
     * @return: if a person could attend all meetings
     */
    public boolean canAttendMeetings(List<Interval> intervals) {
        int length = intervals.size();
        if (intervals.size() == 0 || length == 1) return true;
        // Write your code here

        int[] start = new int[length];
        int[] end = new int[length];
        for (int i = 0; i < length; i++) {
            start[i] = intervals.get(i).start;
            end[i] = intervals.get(i).end;
        }

        Arrays.sort(start);
        Arrays.sort(end);

        int j = 0;
        while (j + 1 < length) {
            if (end[j] > start[j + 1]) return false;
            j++;
        }

        return true;
    }
}

public class Solution {

    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals, (a, b) -> a.start - b.start);

        for (int i = 0; i + 1 < intervals.size(); i++) {
            if (intervals.get(i).end > intervals.get(i + 1).start) {
                return false;
            }
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0252_MeetingRoomsTest.java`](../../../../../../test/java/leetcode/arrays/lc_0252_meeting_rooms/java/Solution0252_MeetingRoomsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
