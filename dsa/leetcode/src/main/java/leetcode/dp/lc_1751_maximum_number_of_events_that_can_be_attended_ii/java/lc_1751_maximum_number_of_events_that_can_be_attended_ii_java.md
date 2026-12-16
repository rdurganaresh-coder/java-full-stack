<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1751 — Maximum Number of Events That Can Be Attended II

### *Dynamic Programming · Array, Binary Search, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1751** | 🔴 Hard | Array, Binary Search, Dynamic Programming, Sorting | [`Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1.java`](./Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1.java) · [`Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2.java`](./Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2.java) · [`Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach3.java`](./Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of `events` where `events[i] = [startDay_i, endDay_i, value_i]`. The `i^th` event starts at `startDay_i`_ and ends at `endDay_i`, and if you attend this event, you will receive a value of `value_i`. You are also given an integer `k` which represents the maximum number of events you can attend.

You can only attend one event at a time. If you choose to attend an event, you must attend the **entire** event. Note that the end day is **inclusive** : that is, you cannot attend two events where one of them starts and the other ends on the same day.

Return _the**maximum sum** of values that you can receive by attending events._

**Example 1:**

![](./images/lc_1751_maximum_number_of_events_that_can_be_attended_ii_img1.png)
    
    
    **Input:** events = [[1,2,4],[3,4,3],[2,3,1]], k = 2
    **Output:** 7
    **Explanation:** Choose the green events, 0 and 1 (0-indexed) for a total value of 4 + 3 = 7.

**Example 2:**

![](./images/lc_1751_maximum_number_of_events_that_can_be_attended_ii_img2.png)
    
    
    **Input:** events = [[1,2,4],[3,4,3],[2,3,10]], k = 2
    **Output:** 10
    **Explanation:** Choose event 2 for a total value of 10.
    Notice that you cannot attend any other event as they overlap, and that you do **not** have to attend k events.

**Example 3:**

**![](./images/lc_1751_maximum_number_of_events_that_can_be_attended_ii_img3.png)**
    
    
    **Input:** events = [[1,1,1],[2,2,2],[3,3,3],[4,4,4]], k = 3
    **Output:** 9
    **Explanation:** Although the events do not overlap, you can only attend 3 events. Pick the highest valued three.

**Constraints:**

  * `1 <= k <= events.length`
  * `1 <= k * events.length <= 10^6`
  * `1 <= startDay_i <= endDay_i <= 10^9`
  * `1 <= value_i <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1.java`](./Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
we can see there are 2 choices we  attend the meeting or we do not attend the meeting if the meeting interval do not overlap or not in the previous meeting range  and if the previous meeting end is greater than or equal to start we have only one option we cant attend the meeting.

 or link in my profile.Here,you can find any solution in playlists monthwise from June 2023 with detailed explanation.i upload daily leetcode solution video with short and precise explanation (5-10) minutes.
or

**Approach**

<!-- Describe your approach to solving the problem. -->

1. The `maxValue` function is the entry point of the solution. It takes a vector of events and the value of k as input. The events are sorted in ascending order based on their start time.

2. The variable `n` is assigned the total number of events.

3. The `dp` vector is resized to have `n` rows and `k + 1` columns. It is used for memoization, where `dp[i][j]` represents the maximum value that can be achieved by considering events from index `i` onwards with `j` remaining slots.

4. The `solve` function is a recursive helper function that calculates the maximum value by considering different combinations of events.

5. The base cases of the recursion are as follows:
   - If we have considered all events (` i== events.size()`), we return 0.
   - If we have used up all available slots (`k == 0`), we return 0.
   - If the current event\'s start time is less than or equal to the previous event\'s end time (`events[i][0] <= end`), we skip this event and move to the next one.

6. If the maximum value for the current state (`dp[i][k]`) has already been calculated, we return it.

7. Otherwise, we calculate the maximum value by considering two possibilities:
   - Attend the current event and recursively solve for the remaining events with `k-1` slots, updating the end time to the end time of the current event.
   - Skip the current event and recursively solve for the remaining events with `k` slots, keeping the end time unchanged.

8. We take the maximum of the above two possibilities and store it in `choices`. Finally, we update `dp[i][k]` with the calculated result and return `choices`.

This approach effectively explores all possible combinations of events while considering the constraints of the problem, and it uses memoization to avoid redundant calculations. The overall result is the maximum value that can be achieved by attending the events.

Note :-For those who are not understanding code `
 if( events[i][0] <= end ) return solve( events, i + 1 , k , end )` here \uD83D\uDC49 solve function ensures that we only consider valid events that can be attended after the previous event ends. This is accomplished by checking if prev_ending_time is smaller than the start time of the next event. If it is not, we skip the calculation of solve (i+ 1, k+1, events[i][1]) and only consider the option of skipping the current event.

**Complexity**

- Time complexity:$$O(n*k)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n*k)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended-ii/solutions/3766471/)_

```java
import java.util.*;

public class Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1 {
    public int maxValue(int[][] events, int k) {
        Arrays.sort(events, (a, b) -> a[0] - b[0]);
        int n = events.length;
        
        dp = new int[k + 1][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        
        return dfs(0, k, events);
    }    
    
    private int[][] dp;
    private int dfs(int curIndex, int count, int[][] events) {
        if (count == 0 || curIndex == events.length) {
            return 0;
        }
        if (dp[count][curIndex] != -1) {
            return dp[count][curIndex];
        }
        int nextIndex = bisectRight(events, events[curIndex][1]);
        dp[count][curIndex] = Math.max(dfs(curIndex + 1, count, events), events[curIndex][2] + dfs(nextIndex, count - 1, events));
        return dp[count][curIndex];
    }
    
    public static int bisectRight(int[][] events, int target) {
        int left = 0, right = events.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (events[mid][0] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }   
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2.java`](./Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2.java)

```java
import java.util.*;

public class Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2 {
    public static int bisectRight(int[][] events, int target) {
        int left = 0, right = events.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (events[mid][0] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    } 
    
    public int maxValue(int[][] events, int k) {
        int n = events.length;
        int[][] dp = new int[k + 1][n + 1];
        Arrays.sort(events, (a, b) -> a[0] - b[0]);

        for (int curIndex = n - 1; curIndex >= 0; --curIndex) {
            for (int count = 1; count <= k; count++) {
                int nextIndex = bisectRight(events, events[curIndex][1]);
                dp[count][curIndex] = Math.max(dp[count][curIndex + 1], events[curIndex][2] + dp[count - 1][nextIndex]);
            }
        }
        return dp[k][0];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach3.java`](./Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach3.java)

```java
import java.util.*;

public class Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach3 {
    public int maxValue(int[][] events, int k) {
        Arrays.sort(events, (a, b) -> a[0] - b[0]);
        int n = events.length;
        nextIndices = new int[n];
        for (int curIndex = 0; curIndex < n; ++curIndex) {
            nextIndices[curIndex] = bisectRight(events, events[curIndex][1]);
        }
        
        dp = new int[k + 1][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        
        return dfs(0, k, events);
    }    
    
    private int[][] dp;
    private int[] nextIndices;
    private int dfs(int curIndex, int count, int[][] events) {
        if (count == 0 || curIndex == events.length) {
            return 0;
        }
        if (dp[count][curIndex] != -1) {
            return dp[count][curIndex];
        }
        int nextIndex = nextIndices[curIndex];
        dp[count][curIndex] = Math.max(dfs(curIndex + 1, count, events), events[curIndex][2] + dfs(nextIndex, count - 1, events));
        return dp[count][curIndex];
    }
    
    public static int bisectRight(int[][] events, int target) {
        int left = 0, right = events.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (events[mid][0] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }   
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1751_maximum_number_of_events_that_can_be_attended_ii/java/Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1Test.java)
- [`Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1751_maximum_number_of_events_that_can_be_attended_ii/java/Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2Test.java)
- [`Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1751_maximum_number_of_events_that_can_be_attended_ii/java/Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
