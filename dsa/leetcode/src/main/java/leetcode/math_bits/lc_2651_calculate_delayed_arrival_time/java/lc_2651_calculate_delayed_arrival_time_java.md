<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2651 — Calculate Delayed Arrival Time

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2651** | 🟢 Easy | Math | [`Solution2651_CalculateDelayedArrivalTime.java`](./Solution2651_CalculateDelayedArrivalTime.java) | [Open Problem](https://leetcode.com/problems/calculate-delayed-arrival-time/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `arrivalTime` denoting the arrival time of a train in hours, and another positive integer `delayedTime` denoting the amount of delay in hours.

Return _the time when the train will arrive at the station._

Note that the time in this problem is in 24-hours format.

**Example 1:**
    
    
    **Input:** arrivalTime = 15, delayedTime = 5 
    **Output:** 20 
    **Explanation:** Arrival time of the train was 15:00 hours. It is delayed by 5 hours. Now it will reach at 15+5 = 20 (20:00 hours).
    

**Example 2:**
    
    
    **Input:** arrivalTime = 13, delayedTime = 11
    **Output:** 0
    **Explanation:** Arrival time of the train was 13:00 hours. It is delayed by 11 hours. Now it will reach at 13+11=24 (Which is denoted by 00:00 in 24 hours format so return 0).
    

**Constraints:**

  * `1 <= arrivaltime < 24`
  * `1 <= delayedTime <= 24`

---

## ☕ Java Solutions

### 💡 Approach 1: Modulo 24 Clock Wrap | C++ Java Python JS — [`Solution2651_CalculateDelayedArrivalTime.java`](./Solution2651_CalculateDelayedArrivalTime.java)

#### 📝 Explanation

**Intuition**

**A 24-hour clock is arithmetic mod 24.** Adding hours is plain addition, and hour 24 is hour 0 of the next day, hour 25 is 1:00, and so on. So the arrival time is `(arrivalTime + delayedTime) % 24`.

**Approach**

The whole solution is one line: `return (arrivalTime+delayedTime)%24;`.

For `arrivalTime = 13` and `delayedTime = 11`, ten hours of delay bring the train to 23:00, and the eleventh hour reaches 24, which wraps to midnight. The answer is `24 % 24 =` **0**.

For `arrivalTime = 15` and `delayedTime = 5`, the sum is 20, below 24, so `% 24` leaves it alone and the answer is 20.

*Can the sum wrap more than once?* No. `arrivalTime < 24` and `delayedTime <= 24`, so the sum is at most 47 and lands at most one day later. The `% 24` would handle any number of wraps anyway, so no special case is needed.

*Why not subtract 24 when the sum reaches 24?* That works for these constraints too, but `% 24` says exactly what the clock does and has no branch to get wrong.

**Complexity**

- Time complexity: $O(1)$
- Space complexity: $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/calculate-delayed-arrival-time/solutions/8639711/)_

```java
import java.util.*;

public class Solution2651_CalculateDelayedArrivalTime {
    public int findDelayedArrivalTime(int arrivalTime, int delayedTime) {
        return (arrivalTime + delayedTime) % 24;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2651_CalculateDelayedArrivalTimeTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2651_calculate_delayed_arrival_time/java/Solution2651_CalculateDelayedArrivalTimeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
