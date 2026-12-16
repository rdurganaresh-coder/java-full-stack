<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3386 — Button with Longest Push Time

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3386** | 🟢 Easy | Array | [`Solution3386_ButtonWithLongestPushTime.java`](./Solution3386_ButtonWithLongestPushTime.java) | [Open Problem](https://leetcode.com/problems/button-with-longest-push-time/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D array `events` which represents a sequence of events where a child pushes a series of buttons on a keyboard.

Each `events[i] = [index_i, time_i]` indicates that the button at index `index_i` was pressed at time `time_i`.

  * The array is **sorted** in increasing order of `time`.
  * The time taken to press a button is the difference in time between consecutive button presses. The time for the first button is simply the time at which it was pressed.



Return the `index` of the button that took the **longest** time to push. If multiple buttons have the same longest time, return the button with the **smallest** `index`.

**Example 1:**

**Input:** events = [[1,2],[2,5],[3,9],[1,15]]

**Output:** 1

**Explanation:**

  * Button with index 1 is pressed at time 2.
  * Button with index 2 is pressed at time 5, so it took `5 - 2 = 3` units of time.
  * Button with index 3 is pressed at time 9, so it took `9 - 5 = 4` units of time.
  * Button with index 1 is pressed again at time 15, so it took `15 - 9 = 6` units of time.



**Example 2:**

**Input:** events = [[10,5],[1,7]]

**Output:** 10

**Explanation:**

  * Button with index 10 is pressed at time 5.
  * Button with index 1 is pressed at time 7, so it took `7 - 5 = 2` units of time.



**Constraints:**

  * `1 <= events.length <= 1000`
  * `events[i] == [index_i, time_i]`
  * `1 <= index_i, time_i <= 10^5`
  * The input is generated such that `events` is sorted in increasing order of `time_i`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3386_ButtonWithLongestPushTime.java`](./Solution3386_ButtonWithLongestPushTime.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The problem requires determining the button (represented by its ID) that was pressed for the longest time based on the event intervals. The key observation is that we need to calculate the time between successive button presses and determine which press duration is the longest.

**Approach**

1. Initialize the first button press duration as the maximum time.
2. Loop through all the button press events.
3. For each event, calculate the press time as the difference between the current and previous event\'s second value (representing the end time).
4. If the current press time is greater than the maximum time so far, update the maximum time and store the corresponding button ID.
5. If the press times are equal, choose the button with the smaller ID.
6. Return the ID of the button with the longest press time.

**Complexity**

- Time complexity:O(n), where
n is the number of events, because we only iterate through the array once.

- Space complexity:O(1), since we only use a few extra variables regardless of the input size.

_Explanation source: [original post](https://leetcode.com/problems/button-with-longest-push-time/solutions/6147732/)_

```java
import java.util.*;

public class Solution3386_ButtonWithLongestPushTime {
    public int buttonWithLongestTime(int[][] events) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3386_ButtonWithLongestPushTimeTest.java`](../../../../../../test/java/leetcode/arrays/lc_3386_button_with_longest_push_time/java/Solution3386_ButtonWithLongestPushTimeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
