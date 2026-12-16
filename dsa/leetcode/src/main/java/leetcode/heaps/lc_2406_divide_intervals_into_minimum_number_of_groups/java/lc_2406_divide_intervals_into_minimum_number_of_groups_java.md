<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2406 — Divide Intervals Into Minimum Number of Groups

### *Heaps & Priority Queues · Array, Two Pointers, Greedy, Sorting, Heap (Priority Queue), Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2406** | 🟡 Medium | Array, Two Pointers, Greedy, Sorting, Heap (Priority Queue), Prefix Sum | [`Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach1.java`](./Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach1.java) · [`Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach2.java`](./Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach2.java) · [`Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach3.java`](./Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach3.java) | [Open Problem](https://leetcode.com/problems/divide-intervals-into-minimum-number-of-groups/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `intervals` where `intervals[i] = [left_i, right_i]` represents the **inclusive** interval `[left_i, right_i]`.

You have to divide the intervals into one or more **groups** such that each interval is in **exactly** one group, and no two intervals that are in the same group **intersect** each other.

Return _the**minimum** number of groups you need to make_.

Two intervals **intersect** if there is at least one common number between them. For example, the intervals `[1, 5]` and `[5, 8]` intersect.

**Example 1:**
    
    
    **Input:** intervals = [[5,10],[6,8],[1,5],[2,3],[1,10]]
    **Output:** 3
    **Explanation:** We can divide the intervals into the following groups:
    - Group 1: [1, 5], [6, 8].
    - Group 2: [2, 3], [5, 10].
    - Group 3: [1, 10].
    It can be proven that it is not possible to divide the intervals into fewer than 3 groups.
    

**Example 2:**
    
    
    **Input:** intervals = [[1,3],[5,6],[8,10],[11,13]]
    **Output:** 1
    **Explanation:** None of the intervals overlap, so we can put all of them in one group.
    

**Constraints:**

  * `1 <= intervals.length <= 10^5`
  * `intervals[i].length == 2`
  * `1 <= left_i <= right_i <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach1.java`](./Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Exactly same as meeting rooms.
<br>

**Explanation**

At time point `intervals[i][0]`,
start using a meeting room(group).

At time point `intervals[i][1] + 1`,
end using a meeting room.

Sort all events by time,
and accumulate the number of room(group) used.
<br>

**Complexity**

Time `O(nlogn)`
Space `O(n)`
<br>

**Java**

**C++**
Use verctor.

Use map

**Python**

<br>

**More Sweep Line Problems**

Here are some sweep line problems.
I\'ll make a summary for this method.
Let me know other related problems or my other related posts.
Good luck and have fun.

- [253. Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/)
- [1094. Car Pooling](https://leetcode.com/problems/car-pooling/discuss/317610/JavaC++Python-Meeting-Rooms-III)
- [1109. Corporate Flight Bookings](https://leetcode.com/problems/corporate-flight-bookings/discuss/328856/JavaC%2B%2BPython-Straight-Forward-Solution)
<br>

**More Interval Problem**

More similar intervals problems
- 252. Meeting Rooms
- [253. Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/)
- 495. Teemo Attacking
- 616. Add Bold Tag in String
- 759. Employee Free Time
<br>

_Explanation source: [original post](https://leetcode.com/problems/divide-intervals-into-minimum-number-of-groups/solutions/2560101/)_

```java
import java.util.*;

public class Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach1 {

    public int minGroups(int[][] intervals) {
        // Convert the intervals to two events
        // start as {start, 1} and end as {end + 1, -1}
        List<int[]> events = new ArrayList<>();

        for (int[] interval : intervals) {
            events.add(new int[] { interval[0], 1 }); // Start event
            events.add(new int[] { interval[1] + 1, -1 }); // End event (interval[1] + 1)
        }

        // Sort the events first by time, and then by type (1 for start, -1 for end).
        Collections.sort(events, (a, b) -> {
            if (a[0] == b[0]) {
                return Integer.compare(a[1], b[1]); // Sort by type (1 before -1)
            } else {
                return Integer.compare(a[0], b[0]); // Sort by time
            }
        });

        int concurrentIntervals = 0;
        int maxConcurrentIntervals = 0;

        // Sweep through the events
        for (int[] event : events) {
            concurrentIntervals += event[1]; // Track currently active intervals
            maxConcurrentIntervals = Math.max(
                maxConcurrentIntervals,
                concurrentIntervals
            ); // Update max
        }

        return maxConcurrentIntervals;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach2.java`](./Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach2.java)

```java
import java.util.*;

public class Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach2 {

    public int minGroups(int[][] intervals) {
        // Use a TreeMap to store the points and their counts
        TreeMap<Integer, Integer> pointToCount = new TreeMap<>();

        // Mark the starting and ending points in the TreeMap
        for (int[] interval : intervals) {
            pointToCount.put(
                interval[0],
                pointToCount.getOrDefault(interval[0], 0) + 1
            );
            pointToCount.put(
                interval[1] + 1,
                pointToCount.getOrDefault(interval[1] + 1, 0) - 1
            );
        }

        int concurrentIntervals = 0;
        int maxConcurrentIntervals = 0;

        // Iterate over the entries of the TreeMap in ascending order of keys
        for (Map.Entry<Integer, Integer> entry : pointToCount.entrySet()) {
            concurrentIntervals += entry.getValue(); // Update currently active intervals
            maxConcurrentIntervals = Math.max(
                maxConcurrentIntervals,
                concurrentIntervals
            ); // Update max intervals
        }

        return maxConcurrentIntervals;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach3.java`](./Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach3.java)

```java
import java.util.*;

public class Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach3 {

    public int minGroups(int[][] intervals) {
        // Find the minimum and maximum value in the intervals
        int rangeStart = Integer.MAX_VALUE;
        int rangeEnd = Integer.MIN_VALUE;
        for (int[] interval : intervals) {
            rangeStart = Math.min(rangeStart, interval[0]);
            rangeEnd = Math.max(rangeEnd, interval[1]);
        }

        // Initialize the array with all zeroes
        int[] pointToCount = new int[rangeEnd + 2];
        for (int[] interval : intervals) {
            pointToCount[interval[0]]++; // Increment at the start of the interval
            pointToCount[interval[1] + 1]--; // Decrement right after the end of the interval
        }

        int concurrentIntervals = 0;
        int maxConcurrentIntervals = 0;
        for (int i = rangeStart; i <= rangeEnd; i++) {
            // Update currently active intervals
            concurrentIntervals += pointToCount[i];
            maxConcurrentIntervals = Math.max(
                maxConcurrentIntervals,
                concurrentIntervals
            );
        }

        return maxConcurrentIntervals;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2406_divide_intervals_into_minimum_number_of_groups/java/Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach1Test.java)
- [`Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2406_divide_intervals_into_minimum_number_of_groups/java/Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach2Test.java)
- [`Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_2406_divide_intervals_into_minimum_number_of_groups/java/Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
