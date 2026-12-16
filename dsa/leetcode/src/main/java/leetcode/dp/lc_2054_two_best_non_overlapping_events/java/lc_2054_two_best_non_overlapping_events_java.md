<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2054 — Two Best Non-Overlapping Events

### *Dynamic Programming · Array, Binary Search, Dynamic Programming, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2054** | 🟡 Medium | Array, Binary Search, Dynamic Programming, Sorting, Heap (Priority Queue) | [`Solution2054_TwoBestNonOverlappingEvents_Approach1.java`](./Solution2054_TwoBestNonOverlappingEvents_Approach1.java) · [`Solution2054_TwoBestNonOverlappingEvents_Approach2.java`](./Solution2054_TwoBestNonOverlappingEvents_Approach2.java) · [`Solution2054_TwoBestNonOverlappingEvents_Approach3.java`](./Solution2054_TwoBestNonOverlappingEvents_Approach3.java) | [Open Problem](https://leetcode.com/problems/two-best-non-overlapping-events/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array of `events` where `events[i] = [startTime_i, endTime_i, value_i]`. The `i^th` event starts at `startTime_i`_ and ends at `endTime_i`, and if you attend this event, you will receive a value of `value_i`. You can choose **at most** **two** **non-overlapping** events to attend such that the sum of their values is **maximized**.

Return _this**maximum** sum._

Note that the start time and end time is **inclusive** : that is, you cannot attend two events where one of them starts and the other ends at the same time. More specifically, if you attend an event with end time `t`, the next event must start at or after `t + 1`.

**Example 1:**

![](./images/lc_2054_two_best_non_overlapping_events_img1.png)
    
    
    **Input:** events = [[1,3,2],[4,5,2],[2,4,3]]
    **Output:** 4
    **Explanation:** Choose the green events, 0 and 1 for a sum of 2 + 2 = 4.
    

**Example 2:**

![Example 1 Diagram](./images/lc_2054_two_best_non_overlapping_events_img2.png)
    
    
    **Input:** events = [[1,3,2],[4,5,2],[1,5,5]]
    **Output:** 5
    **Explanation:** Choose event 2 for a sum of 5.
    

**Example 3:**

![](./images/lc_2054_two_best_non_overlapping_events_img3.png)
    
    
    **Input:** events = [[1,5,3],[1,5,1],[6,6,5]]
    **Output:** 8
    **Explanation:** Choose events 0 and 2 for a sum of 3 + 5 = 8.

**Constraints:**

  * `2 <= events.length <= 10^5`
  * `events[i].length == 3`
  * `1 <= startTime_i <= endTime_i <= 10^9`
  * `1 <= value_i <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2054_TwoBestNonOverlappingEvents_Approach1.java`](./Solution2054_TwoBestNonOverlappingEvents_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Solution Explanation: Maximizing the Sum of Two Non-overlapping Events \uD83C\uDF1F**

**Intuition \uD83D\uDCA1**

The problem asks us to select at most two non-overlapping events such that the sum of their values is maximized. The key challenge is ensuring that the two selected events do not overlap. We need an approach that allows us to efficiently find the best combination of two events.

**Thought Process \uD83E\uDDE0**

1. **Event Structure**: Each event is represented by three values: the **start time**, the **end time**, and the **value**. The goal is to choose two events where one starts strictly after the other ends. The more valuable the event, the better, so we want to maximize the sum of their values.

2. **Sorting by Start Time** \uD83D\uDCC5: One of the first things we can do to organize the events is to sort them by their start time. This makes it easier to look ahead at events that may be a valid candidate for pairing.

3. **Avoid Redundancy with a Suffix Array** \uD83D\uDD04: Instead of searching for the best second event for every single event, we can create a **suffix array** that stores the maximum possible value for non-overlapping events that occur after a given event. This allows us to quickly get the best possible event for pairing, saving us from redundant checks.

4. **Efficient Searching with Binary Search** \uD83D\uDD0D: After sorting the events, we can use **binary search** to find the next valid event that starts after the current event ends. This ensures that we can efficiently check for valid pairs without having to iterate over all subsequent events.

---

**Approach \uD83D\uDD27**

**1. Sort Events by Start Time \uD83D\uDCCA**

The first step is to sort the events based on their **start time**. This way, we process each event in chronological order, making it easy to find the subsequent event that starts after the current event ends. Sorting ensures that we can quickly identify events that may or may not overlap with the current one.

**2. Create a Suffix Array \uD83D\uDDC2**

We create a **suffix array** to keep track of the maximum possible value of non-overlapping events from the current event to the last event. The idea behind the suffix array is simple:
- Start by initializing the last event\u2019s value as the maximum value.
- Then, working backwards through the list of events, update the suffix array with the highest event value encountered so far.
- This array allows us to quickly access the best possible future event without needing to repeatedly check all future events.

**3. Binary Search for Non-overlapping Events \uD83D\uDD0D**

For each event, we need to find the first event that starts after the current event ends. Since the events are sorted by start time, we can use **binary search** to efficiently find this next valid event. If no such event exists, we just move on to the next one. If a valid event is found, we can easily retrieve its value from the suffix array and calculate the total value.

**4. Maximize the Total Value \uD83D\uDCB8**

For each event:
- First, we check if attending only this event yields a higher value than the current maximum sum.
- Then, if a valid second event is found (using the binary search), we calculate the sum of the current event\u2019s value and the best possible future event value (from the suffix array).
- We update the maximum sum accordingly, ensuring that we track the best combination of non-overlapping events.

---

**Complexity \uD83D\uDCC8**

- **Time Complexity** \u23F1\uFE0F:
    - **Sorting** the events by their start time takes \\(O(n \\log n)\\).
    - For each event, **binary search** is used to find the next event that starts after the current event ends, which takes \\(O(\\log n)\\).
    - Therefore, the overall time complexity is \\(O(n \\log n)\\), where \\(n\\) is the number of events.

- **Space Complexity** \uD83D\uDCE6:
    - We use an array of size \\(n\\) to store the **suffix maximum values**. This space is necessary to store the maximum values of non-overlapping events starting from each index.
    - Therefore, the space complexity is \\(O(n)\\).

---

**Key Insights \u2728**

**Sorting by Start Time \uD83D\uDDD3\uFE0F**

By sorting the events by their start time, we ensure that we can efficiently look ahead for the next valid event. This helps us structure the problem in a way that allows for efficient searching and avoids unnecessary checks.

**Binary Search for Next Event \uD83D\uDD0D**

Binary search helps us find the first event that starts after the current event ends in **logarithmic time**. This ensures that we are not wasting time checking each event one by one.

**Suffix Array for Max Values \uD83D\uDC8E**

The suffix array provides a quick way to access the best possible non-overlapping event from the current event onward. It allows us to avoid recalculating the maximum for every event, which saves time and makes the solution efficient.

**Efficient Pairing of Events \uD83D\uDD17**

The combination of sorting, binary search, and the suffix array makes the solution very efficient in finding the best pair of non-overlapping events. It allows us to maximize the sum of the values in \\(O(n \\log n)\\) time, which is optimal for this problem.

---

This approach efficiently solves the problem while ensuring that we minimize unnecessary computations. The use of sorting, binary search, and the suffix array ensures that the solution is both time-efficient and easy to understand. \uD83C\uDF89

_Explanation source: [original post](https://leetcode.com/problems/two-best-non-overlapping-events/solutions/6124334/)_

```java
import java.util.*;

public class Solution2054_TwoBestNonOverlappingEvents_Approach1 {

    public int maxTwoEvents(int[][] events) {
        Arrays.sort(events, (a, b) -> a[0] - b[0]);
        int[][] dp = new int[events.length][3];
        for (int[] d : dp) Arrays.fill(d, -1);
        return findEvents(events, 0, 0, dp);
    }

    // Recursive function to find the greatest sum for the pairs.
    int findEvents(int[][] events, int idx, int cnt, int[][] dp) {
        if (cnt == 2 || idx >= events.length) return 0;
        if (dp[idx][cnt] == -1) {
            int end = events[idx][1];
            int lo = idx + 1, hi = events.length - 1;
            while (lo < hi) {
                int mid = lo + ((hi - lo) >> 1);
                if (events[mid][0] > end) hi = mid;
                else lo = mid + 1;
            }
            int include =
                events[idx][2] +
                (lo < events.length && events[lo][0] > end
                        ? findEvents(events, lo, cnt + 1, dp)
                        : 0);
            int exclude = findEvents(events, idx + 1, cnt, dp);
            dp[idx][cnt] = Math.max(include, exclude);
        }
        return dp[idx][cnt];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2054_TwoBestNonOverlappingEvents_Approach2.java`](./Solution2054_TwoBestNonOverlappingEvents_Approach2.java)

```java
import java.util.*;

public class Solution2054_TwoBestNonOverlappingEvents_Approach2 {

    public int maxTwoEvents(int[][] events) {
        //Create a PriorityQueue to store the pair ending time and value.
        PriorityQueue<Pair<Integer, Integer>> pq = new PriorityQueue<>(
            Comparator.comparingInt(Pair::getKey)
        );

        //Sort the array in ascending order
        Arrays.sort(events, (a, b) -> a[0] - b[0]);

        int maxVal = 0, maxSum = 0;

        for (int[] event : events) {
            // Poll all valid events from queue and take their maximum.
            while (!pq.isEmpty() && pq.peek().getKey() < event[0]) {
                maxVal = Math.max(maxVal, pq.peek().getValue());
                pq.poll();
            }

            maxSum = Math.max(maxSum, maxVal + event[2]);
            pq.add(new Pair<>(event[1], event[2]));
        }

        return maxSum;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2054_TwoBestNonOverlappingEvents_Approach3.java`](./Solution2054_TwoBestNonOverlappingEvents_Approach3.java)

```java
import java.util.*;

public class Solution2054_TwoBestNonOverlappingEvents_Approach3 {

    public int maxTwoEvents(int[][] events) {
        List<int[]> times = new ArrayList<>();

        // Convert events into start and end times with their values
        for (int[] event : events) {
            // 1 denotes start time
            times.add(new int[] { event[0], 1, event[2] });
            // 0 denotes end time
            times.add(new int[] { event[1] + 1, 0, event[2] });
        }

        // Sort the times: first by time, then by type (end before start for same time)
        times.sort((a, b) ->
            a[0] == b[0]
                ? Integer.compare(a[1], b[1])
                : Integer.compare(a[0], b[0])
        );

        int ans = 0, maxValue = 0;

        // Process the sorted times
        for (int[] timeValue : times) {
            if (timeValue[1] == 1) {
                // Start time: Calculate the maximum sum
                ans = Math.max(ans, timeValue[2] + maxValue);
            } else {
                // End time: Update the maximum value seen so far
                maxValue = Math.max(maxValue, timeValue[2]);
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2054_TwoBestNonOverlappingEvents_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2054_two_best_non_overlapping_events/java/Solution2054_TwoBestNonOverlappingEvents_Approach1Test.java)
- [`Solution2054_TwoBestNonOverlappingEvents_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2054_two_best_non_overlapping_events/java/Solution2054_TwoBestNonOverlappingEvents_Approach2Test.java)
- [`Solution2054_TwoBestNonOverlappingEvents_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2054_two_best_non_overlapping_events/java/Solution2054_TwoBestNonOverlappingEvents_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
