<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3439 — Reschedule Meetings for Maximum Free Time I

### *Sliding Window & Two Pointers · Array, Greedy, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3439** | 🟡 Medium | Array, Greedy, Sliding Window | [`Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1.java`](./Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1.java) · [`Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2.java`](./Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2.java) · [`Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach3.java`](./Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach3.java) | [Open Problem](https://leetcode.com/problems/reschedule-meetings-for-maximum-free-time-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

![](./images/lc_3439_reschedule_meetings_for_maximum_free_time_i_img1.png)

Reschedule the meeting at `[1, 2]` to `[2, 3]`, leaving no meetings during the time `[0, 2]`.

**Example 2:**

**Input:** eventTime = 10, k = 1, startTime = [0,2,9], endTime = [1,4,10]

**Output:** 6

**Explanation:**

![](./images/lc_3439_reschedule_meetings_for_maximum_free_time_i_img2.png)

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1.java`](./Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1.java)

```java
import java.util.*;

public class Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1 {

    public int maxFreeTime(
        int eventTime,
        int k,
        int[] startTime,
        int[] endTime
    ) {
        int n = startTime.length;
        int res = 0;
        int[] sum = new int[n + 1];
        for (int i = 0; i < n; i++) {
            sum[i + 1] = sum[i] + endTime[i] - startTime[i];
        }
        for (int i = k - 1; i < n; i++) {
            int right = i == n - 1 ? eventTime : startTime[i + 1];
            int left = i == k - 1 ? 0 : endTime[i - k];
            res = Math.max(res, right - left - (sum[i + 1] - sum[i - k + 1]));
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2.java`](./Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2.java)

```java
import java.util.*;

public class Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2 {

    public int maxFreeTime(
        int eventTime,
        int k,
        int[] startTime,
        int[] endTime
    ) {
        int n = startTime.length;
        int res = 0;
        int t = 0;
        for (int i = 0; i < n; i++) {
            t += endTime[i] - startTime[i];
            int left = i <= k - 1 ? 0 : endTime[i - k];
            int right = i == n - 1 ? eventTime : startTime[i + 1];
            res = Math.max(res, right - left - t);
            if (i >= k - 1) {
                t -= endTime[i - k + 1] - startTime[i - k + 1];
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: Merge k + 1 Gaps — [`Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach3.java`](./Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach3.java)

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

```java
import java.util.*;

public class Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach3 {
    public int ansTime(int eventTime, int k, int[] startTime, int[] endTime) {
        int n = startTime.length;
        int[] gaps = new int[n + 1];

        // Calculate the first and last gap separately
        gaps[0] = startTime[0];  // Free time before the first meeting
        gaps[n] = eventTime - endTime[n - 1];  // Free time after the last meeting

        // Compute gaps between meetings
        for (int i = 1; i < n; i++) {
            gaps[i] = startTime[i] - endTime[i - 1];
        }

        // Compute prefix sum for efficient range sum calculation
        int[] pref = new int[n + 2];
        for (int i = 1; i <= n + 1; i++) {
            pref[i] = pref[i - 1] + gaps[i - 1];
        }

        // Sliding window to find the maximum sum of k+1 consecutive gaps
        int ans = 0;
        for (int i = k + 1; i <= n + 1; i++) {
            ans = Math.max(ans, pref[i] - pref[i - (k + 1)]);
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3439_reschedule_meetings_for_maximum_free_time_i/java/Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1Test.java)
- [`Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3439_reschedule_meetings_for_maximum_free_time_i/java/Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2Test.java)
- [`Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3439_reschedule_meetings_for_maximum_free_time_i/java/Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
