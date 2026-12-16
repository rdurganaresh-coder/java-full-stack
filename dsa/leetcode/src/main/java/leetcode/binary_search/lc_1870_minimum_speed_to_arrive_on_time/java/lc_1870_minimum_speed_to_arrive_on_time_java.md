<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1870 — Minimum Speed to Arrive on Time

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1870** | 🟡 Medium | Array, Binary Search | [`Solution1870_MinimumSpeedToArriveOnTime.java`](./Solution1870_MinimumSpeedToArriveOnTime.java) | [Open Problem](https://leetcode.com/problems/minimum-speed-to-arrive-on-time/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a floating-point number `hour`, representing the amount of time you have to reach the office. To commute to the office, you must take `n` trains in sequential order. You are also given an integer array `dist` of length `n`, where `dist[i]` describes the distance (in kilometers) of the `i^th` train ride.

Each train can only depart at an integer hour, so you may need to wait in between each train ride.

  * For example, if the `1^st` train ride takes `1.5` hours, you must wait for an additional `0.5` hours before you can depart on the `2^nd` train ride at the 2 hour mark.



Return _the**minimum positive integer** speed **(in kilometers per hour)** that all the trains must travel at for you to reach the office on time, or _`-1` _if it is impossible to be on time_.

Tests are generated such that the answer will not exceed `10^7` and `hour` will have **at most two digits after the decimal point**.

**Example 1:**
    
    
    **Input:** dist = [1,3,2], hour = 6
    **Output:** 1
    **Explanation:** At speed 1:
    - The first train ride takes 1/1 = 1 hour.
    - Since we are already at an integer hour, we depart immediately at the 1 hour mark. The second train takes 3/1 = 3 hours.
    - Since we are already at an integer hour, we depart immediately at the 4 hour mark. The third train takes 2/1 = 2 hours.
    - You will arrive at exactly the 6 hour mark.
    

**Example 2:**
    
    
    **Input:** dist = [1,3,2], hour = 2.7
    **Output:** 3
    **Explanation:** At speed 3:
    - The first train ride takes 1/3 = 0.33333 hours.
    - Since we are not at an integer hour, we wait until the 1 hour mark to depart. The second train ride takes 3/3 = 1 hour.
    - Since we are already at an integer hour, we depart immediately at the 2 hour mark. The third train takes 2/3 = 0.66667 hours.
    - You will arrive at the 2.66667 hour mark.
    

**Example 3:**
    
    
    **Input:** dist = [1,3,2], hour = 1.9
    **Output:** -1
    **Explanation:** It is impossible because the earliest the third train can depart is at the 2 hour mark.
    

**Constraints:**

  * `n == dist.length`
  * `1 <= n <= 10^5`
  * `1 <= dist[i] <= 10^5`
  * `1 <= hour <= 10^9`
  * There will be at most two digits after the decimal point in `hour`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1870_MinimumSpeedToArriveOnTime.java`](./Solution1870_MinimumSpeedToArriveOnTime.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
By linearly checking from speed 1 to 1^7 we will get tle its better to check by binary search because from binary search we can ignore the range which can not be answer.This will  help in finding efficiently.

or link in my profile.Here,you can find any solution in playlists monthwise from June 2023 with detailed explanation.i upload daily leetcode solution video with short and precise explanation (5-10) minutes.

**Approach**

<!-- Describe your approach to solving the problem. -->
time=distance/speed;
if speed increase time will decrease.

1. We will perform a binary search to find Minimum Speed to Arrive on Time .

2. Initialize two pointers, `i` and `j`, where `i` points to the minimum possible speed (1) and `j` points to the maximum possible speed (1e7 or 10^7).

3. In each iteration of the binary search:
   - Calculate the mid-point `mid` between `i` and `j`.
   - Check if it is possible to reach office in time `hour` at the speed `mid`. If yes, update the minimum speed candidate and continue the search in the lower half by updating `j = mid - 1`.
   - If it is not possible to reach office at the current speed i.e taking time more than given hour then increase the speed so time will decrease , continue the search in the upper half by updating `i = mid + 1`.

4. The binary search continues until `i` becomes greater than `j`.

5. The function returns the minimum speed to arrive on time

**Complexity**

- Time complexity:$$O(nlogk)$$
(where k is 10^7)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-speed-to-arrive-on-time/solutions/3816882/)_

```java
import java.util.*;

public class Solution1870_MinimumSpeedToArriveOnTime {
    public int minSpeedOnTime(int[] dist, double hour) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1870_MinimumSpeedToArriveOnTimeTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1870_minimum_speed_to_arrive_on_time/java/Solution1870_MinimumSpeedToArriveOnTimeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
