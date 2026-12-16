<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3169 — Count Days Without Meetings

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3169** | 🟡 Medium | Array, Sorting | [`Solution3169_CountDaysWithoutMeetings_Approach1.java`](./Solution3169_CountDaysWithoutMeetings_Approach1.java) · [`Solution3169_CountDaysWithoutMeetings_Approach2.java`](./Solution3169_CountDaysWithoutMeetings_Approach2.java) · [`Solution3169_CountDaysWithoutMeetings_Approach3.java`](./Solution3169_CountDaysWithoutMeetings_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-days-without-meetings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3169_CountDaysWithoutMeetings_Approach1.java`](./Solution3169_CountDaysWithoutMeetings_Approach1.java)

```java
import java.util.*;

public class Solution3169_CountDaysWithoutMeetings_Approach1 {

    public int countDays(int days, int[][] meetings) {
        TreeMap<Integer, Integer> dayMap = new TreeMap<>();
        int prefixSum = 0, freeDays = 0, previousDay = days;

        for (int[] meeting : meetings) {
            // Set first day of meetings
            previousDay = Math.min(previousDay, meeting[0]);

            // Process start and end of meeting
            dayMap.put(meeting[0], dayMap.getOrDefault(meeting[0], 0) + 1);
            dayMap.put(
                meeting[1] + 1,
                dayMap.getOrDefault(meeting[1] + 1, 0) - 1
            );
        }

        // Add all days before the first day of meetings
        freeDays += (previousDay - 1);
        for (Map.Entry<Integer, Integer> day : dayMap.entrySet()) {
            int currentDay = day.getKey();

            // Add current range of days without a meeting
            if (prefixSum == 0) {
                freeDays += (currentDay - previousDay);
            }
            prefixSum += day.getValue();
            previousDay = currentDay;
        }

        // Add all days after the last day of meetings
        freeDays += days - previousDay + 1;
        return freeDays;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3169_CountDaysWithoutMeetings_Approach2.java`](./Solution3169_CountDaysWithoutMeetings_Approach2.java)

```java
import java.util.*;

public class Solution3169_CountDaysWithoutMeetings_Approach2 {

    public int countDays(int days, int[][] meetings) {
        int freeDays = 0, latestEnd = 0;

        // Sort meetings based on starting times
        Arrays.sort(meetings, Comparator.comparingInt(a -> a[0]));

        for (int[] meeting : meetings) {
            int start = meeting[0], end = meeting[1];

            // Add current range of days without a meeting
            if (start > latestEnd + 1) {
                freeDays += start - latestEnd - 1;
            }

            // Update latest meeting end
            latestEnd = Math.max(latestEnd, end);
        }

        // Add all days after the last day of meetings
        freeDays += days - latestEnd;

        return freeDays;
    }
}
```

### 💡 Approach 3: Greedy || Merge Intervals — [`Solution3169_CountDaysWithoutMeetings_Approach3.java`](./Solution3169_CountDaysWithoutMeetings_Approach3.java)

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

```java
import java.util.*;

public class Solution3169_CountDaysWithoutMeetings_Approach3 {
    public int countDays(int days, int[][] meetings) {
        Arrays.sort(meetings, (a, b) -> a[0] - b[0]);
        int count = meetings[0][0] - 1;
        int n = meetings.length;
        for (int i = 1; i < n; i++) {
            if (meetings[i][0] <= meetings[i - 1][1]) {
                if (meetings[i][1] < meetings[i - 1][1]) {
                    meetings[i][1] = meetings[i - 1][1];
                }
            } else {
                int dy = meetings[i][0] - meetings[i - 1][1];
                count += dy - 1;
            }
        }
        count += days - meetings[n - 1][1];
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3169_CountDaysWithoutMeetings_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3169_count_days_without_meetings/java/Solution3169_CountDaysWithoutMeetings_Approach1Test.java)
- [`Solution3169_CountDaysWithoutMeetings_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3169_count_days_without_meetings/java/Solution3169_CountDaysWithoutMeetings_Approach2Test.java)
- [`Solution3169_CountDaysWithoutMeetings_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3169_count_days_without_meetings/java/Solution3169_CountDaysWithoutMeetings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
