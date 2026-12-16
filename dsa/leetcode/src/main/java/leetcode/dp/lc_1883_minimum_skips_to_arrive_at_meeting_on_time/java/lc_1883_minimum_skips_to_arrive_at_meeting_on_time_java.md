<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1883 — Minimum Skips to Arrive at Meeting On Time

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1883** | 🔴 Hard | Array, Dynamic Programming | [`Solution1883_MinimumSkipsToArriveAtMeetingOnTime.java`](./Solution1883_MinimumSkipsToArriveAtMeetingOnTime.java) | [Open Problem](https://leetcode.com/problems/minimum-skips-to-arrive-at-meeting-on-time/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `hoursBefore`, the number of hours you have to travel to your meeting. To arrive at your meeting, you have to travel through `n` roads. The road lengths are given as an integer array `dist` of length `n`, where `dist[i]` describes the length of the `i^th` road in **kilometers**. In addition, you are given an integer `speed`, which is the speed (in **km/h**) you will travel at.

After you travel road `i`, you must rest and wait for the **next integer hour** before you can begin traveling on the next road. Note that you do not have to rest after traveling the last road because you are already at the meeting.

  * For example, if traveling a road takes `1.4` hours, you must wait until the `2` hour mark before traveling the next road. If traveling a road takes exactly `2` hours, you do not need to wait.



However, you are allowed to **skip** some rests to be able to arrive on time, meaning you do not need to wait for the next integer hour. Note that this means you may finish traveling future roads at different hour marks.

  * For example, suppose traveling the first road takes `1.4` hours and traveling the second road takes `0.6` hours. Skipping the rest after the first road will mean you finish traveling the second road right at the `2` hour mark, letting you start traveling the third road immediately.



Return _the**minimum number of skips required** to arrive at the meeting on time, or_ `-1` _if it is**impossible**_.

**Example 1:**
    
    
    **Input:** dist = [1,3,2], speed = 4, hoursBefore = 2
    **Output:** 1
    **Explanation:**
    Without skipping any rests, you will arrive in (1/4 + 3/4) + (3/4 + 1/4) + (2/4) = 2.5 hours.
    You can skip the first rest to arrive in ((1/4 + _0_) + (3/4 + 0)) + (2/4) = 1.5 hours.
    Note that the second rest is shortened because you finish traveling the second road at an integer hour due to skipping the first rest.
    

**Example 2:**
    
    
    **Input:** dist = [7,3,5,5], speed = 2, hoursBefore = 10
    **Output:** 2
    **Explanation:**
    Without skipping any rests, you will arrive in (7/2 + 1/2) + (3/2 + 1/2) + (5/2 + 1/2) + (5/2) = 11.5 hours.
    You can skip the first and third rest to arrive in ((7/2 + _0_) + (3/2 + 0)) + ((5/2 + _0_) + (5/2)) = 10 hours.
    

**Example 3:**
    
    
    **Input:** dist = [7,3,5,5], speed = 1, hoursBefore = 10
    **Output:** -1
    **Explanation:** It is impossible to arrive at the meeting on time even if you skip all the rests.
    

**Constraints:**

  * `n == dist.length`
  * `1 <= n <= 1000`
  * `1 <= dist[i] <= 10^5`
  * `1 <= speed <= 10^6`
  * `1 <= hoursBefore <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1883_MinimumSkipsToArriveAtMeetingOnTime.java`](./Solution1883_MinimumSkipsToArriveAtMeetingOnTime.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**What the question is**

I had to rephrase the question to be able to come up with an approach.
This is the question I end up solving:
> Given an array, we are allowed to group elements in a subarray together, with a cost of "num of element in the group -1". And the score (hour spent) of a group is the (sum of them rounded up to a multple of speed) divided by speed. Find the minimum cost required so that the score is no greater than "hoursBefore"
>
I think this version is so much easier to solve. We can use 1D bottom-up DP.
Let `dp[i][j]` be the min time to with subarray ending in `ith` element with `j` cost.
`dp[i][j] = min(ceil(dp[i-1][j])+dist[i], dp[i-1][j-1]+dist[i])`

Notce that `dp[i][j]` is only dependent on previous indexes, so we will use 1D DP with the same dp array (no next dp array).
**Some other details**

Please don\'t use double when we can just round it up to an integer.
Double loses percision the more computation we throw at it and may result in something like `30.00001 <= 30` returning false, when it should in fact be true.

**Time Complexity O(N^2)**

**Space Complexity O(1 * N)**

oh wow, my implementation scores 100% speed on my first try
I know LeetCode runtime is funny but it is still fun to see.

_Explanation source: [original post](https://leetcode.com/problems/minimum-skips-to-arrive-at-meeting-on-time/solutions/2269919/)_

```java
import java.util.*;

public class Solution1883_MinimumSkipsToArriveAtMeetingOnTime {
    public int minSkips(int[] dist, int speed, int hoursBefore) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1883_MinimumSkipsToArriveAtMeetingOnTimeTest.java`](../../../../../../test/java/leetcode/dp/lc_1883_minimum_skips_to_arrive_at_meeting_on_time/java/Solution1883_MinimumSkipsToArriveAtMeetingOnTimeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
