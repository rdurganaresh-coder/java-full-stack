<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3440 — Reschedule Meetings for Maximum Free Time II

### *Arrays, Hashing & Greedy · Array, Greedy, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3440** | 🟡 Medium | Array, Greedy, Enumeration | [`Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach1.java`](./Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach1.java) · [`Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2.java`](./Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2.java) · [`Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3.java`](./Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/reschedule-meetings-for-maximum-free-time-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `eventTime` denoting the duration of an event. You are also given two integer arrays `startTime` and `endTime`, each of length `n`.

These represent the start and end times of `n` **non-overlapping** meetings that occur during the event between time `t = 0` and time `t = eventTime`, where the `i^th` meeting occurs during the time `[startTime[i], endTime[i]].`

You can reschedule **at most** one meeting by moving its start time while maintaining the **same duration** , such that the meetings remain non-overlapping, to **maximize** the **longest** _continuous period of free time_ during the event.

Return the **maximum** amount of free time possible after rearranging the meetings.

**Note** that the meetings can **not** be rescheduled to a time outside the event and they should remain non-overlapping.

**Note:** _In this version_ , it is **valid** for the relative ordering of the meetings to change after rescheduling one meeting.

**Example 1:**

**Input:** eventTime = 5, startTime = [1,3], endTime = [2,5]

**Output:** 2

**Explanation:**

![](./images/lc_3440_reschedule_meetings_for_maximum_free_time_ii_img1.png)

Reschedule the meeting at `[1, 2]` to `[2, 3]`, leaving no meetings during the time `[0, 2]`.

**Example 2:**

**Input:** eventTime = 10, startTime = [0,7,9], endTime = [1,8,10]

**Output:** 7

**Explanation:**

![](./images/lc_3440_reschedule_meetings_for_maximum_free_time_ii_img2.png)

Reschedule the meeting at `[0, 1]` to `[8, 9]`, leaving no meetings during the time `[0, 7]`.

**Example 3:**

**Input:** eventTime = 10, startTime = [0,3,7,9], endTime = [1,4,8,10]

**Output:** 6

**Explanation:**

**![](./images/lc_3440_reschedule_meetings_for_maximum_free_time_ii_img3.png)**

Reschedule the meeting at `[3, 4]` to `[8, 9]`, leaving no meetings during the time `[1, 7]`.

**Example 4:**

**Input:** eventTime = 5, startTime = [0,1,2,3,4], endTime = [1,2,3,4,5]

**Output:** 0

**Explanation:**

There is no time during the event not occupied by meetings.

**Constraints:**

  * `1 <= eventTime <= 10^9`
  * `n == startTime.length == endTime.length`
  * `2 <= n <= 10^5`
  * `0 <= startTime[i] < endTime[i] <= eventTime`
  * `endTime[i] <= startTime[i + 1]` where `i` lies in the range `[0, n - 2]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach1.java`](./Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach1.java)

```java
import java.util.*;

public class Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach1 {

    public int maxFreeTime(int eventTime, int[] startTime, int[] endTime) {
        int n = startTime.length;
        boolean[] q = new boolean[n];
        for (int i = 0, t1 = 0, t2 = 0; i < n; i++) {
            if (endTime[i] - startTime[i] <= t1) {
                q[i] = true;
            }
            t1 = Math.max(t1, startTime[i] - (i == 0 ? 0 : endTime[i - 1]));

            if (endTime[n - i - 1] - startTime[n - i - 1] <= t2) {
                q[n - i - 1] = true;
            }
            t2 = Math.max(
                t2,
                (i == 0 ? eventTime : startTime[n - i]) - endTime[n - i - 1]
            );
        }

        int res = 0;
        for (int i = 0; i < n; i++) {
            int left = i == 0 ? 0 : endTime[i - 1];
            int right = i == n - 1 ? eventTime : startTime[i + 1];
            if (q[i]) {
                res = Math.max(res, right - left);
            } else {
                res = Math.max(res, right - left - (endTime[i] - startTime[i]));
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2.java`](./Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2.java)

#### 📝 Explanation

---

---

**🧠 Intuition**

We want to find the **maximum possible continuous free time** in an event schedule by possibly removing **one meeting**.
The idea is to look at **gaps between meetings** and consider the scenario of removing a meeting to merge adjacent gaps.
We also consider **if the removed meeting can fit in another free slot**, keeping the total time unchanged.

---

**✅ Approach**

1. **Calculate all gaps** between meetings including:

   * Before the first meeting,
   * Between each consecutive meeting,
   * After the last meeting.
2. **Precompute the maximum gap to the right of each position** to enable checking if a meeting can be rescheduled.
3. For each potential meeting to remove:

   * Calculate the combined gap if that meeting is removed.
   * Check if the meeting can fit into any previously seen left or upcoming right gap.
4. Track the maximum such free time obtained.

---

**📊 Complexity**

* **Time complexity:** $O(n)$
  We traverse the meetings and gap arrays linearly.

* **Space complexity:** $O(n)$
  For storing gaps and auxiliary arrays like `largestRight`.

---

---

**✅ Dart**

---

---

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/reschedule-meetings-for-maximum-free-time-ii/solutions/6941677/)_

```java
import java.util.*;

public class Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2 {
    public int maxFreeTime(int eventTime, int[] startTime, int[] endTime) {
        int n = startTime.length;
        if (n == 0) return eventTime;

        int[] gaps = new int[n + 1];
        gaps[0] = startTime[0];

        for (int i = 1; i < n; i++) {
            gaps[i] = startTime[i] - endTime[i - 1];
        }
        gaps[n] = eventTime - endTime[n - 1];

        int[] largestRight = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            largestRight[i] = Math.max(largestRight[i + 1], gaps[i + 1]);
        }

        int maxFree = 0, largestLeft = 0;
        for (int i = 1; i <= n; i++) {
            int duration = endTime[i - 1] - startTime[i - 1];
            boolean canFitLeft = largestLeft >= duration;
            boolean canFitRight = largestRight[i] >= duration;

            if (canFitLeft || canFitRight) {
                int merged = gaps[i - 1] + gaps[i] + duration;
                maxFree = Math.max(maxFree, merged);
            }

            maxFree = Math.max(maxFree, gaps[i - 1] + gaps[i]);
            largestLeft = Math.max(largestLeft, gaps[i - 1]);
        }

        return maxFree;
    }
}
```

### 💡 Approach 3: Optimal Solution || beats 100%|| Easy Approach  — [`Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3.java`](./Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3.java)

#### 📝 Explanation

**LeetCode Solution: Maximize Free Time Between Events**

**Problem**

You are given:

* An integer `eventTime` representing the total time available.
* Two arrays `startTime` and `endTime` of equal length, where each `startTime[i]` and `endTime[i]` represent the start and end times of the i-th event.

Your task is to **maximize the total free time** by possibly combining adjacent free gaps. A valid combination occurs when the event between two gaps is small enough to fit within the maximum of gaps on either side.

---

**Intuition**

This problem revolves around the idea of analyzing gaps before, between, and after events. The goal is to combine two gaps (left and right) if the event between them is not longer than the bigger of the two gaps.

---

**Approach**

1. Compute the gaps between the timeline:

   * Before the first event.
   * Between two consecutive events.
   * After the last event.

2. Precompute the largest gap on the right for every position.

3. Traverse through the list and for each position:

   * Try to merge the gap before and after the current event if possible.
   * Track the largest gap encountered on the left.

4. Return the maximum free time obtained.

---

**🙌 Found this helpful?**

**Give it an upvote!**

 ---
**Time Complexity**

* **O(n)** where `n` is the number of events.

**Space Complexity**

* **O(n)** for storing gaps and auxiliary arrays.

---

**🙌 Found this helpful?**

**Give it an upvote!**

_Explanation source: [original post](https://leetcode.com/problems/reschedule-meetings-for-maximum-free-time-ii/solutions/6941184/)_

```java
import java.util.*;

public class Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3 {
    public int maxFreeTime(int eventTime, int[] startTime, int[] endTime) {
        int[] gap = new int[startTime.length + 1];
        gap[0] = startTime[0];
        for (int i = 1; i < startTime.length; i++) {
            gap[i] = startTime[i] - endTime[i - 1];
        }
        gap[startTime.length] = eventTime - endTime[endTime.length - 1];

        int[] largestRight = new int[gap.length];
        for (int i = gap.length - 2; i >= 0; i--) {
            largestRight[i] = Math.max(largestRight[i + 1], gap[i + 1]);
        }

        int ans = 0, largestLeft = 0;
        for (int i = 1; i < gap.length; i++) {
            int curGap = endTime[i - 1] - startTime[i - 1];
            if (curGap <= Math.max(largestLeft, largestRight[i])) {
                ans = Math.max(ans, gap[i - 1] + gap[i] + curGap);
            }
            ans = Math.max(ans, gap[i - 1] + gap[i]);
            largestLeft = Math.max(largestLeft, gap[i - 1]);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3440_reschedule_meetings_for_maximum_free_time_ii/java/Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach1Test.java)
- [`Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3440_reschedule_meetings_for_maximum_free_time_ii/java/Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2Test.java)
- [`Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3440_reschedule_meetings_for_maximum_free_time_ii/java/Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
