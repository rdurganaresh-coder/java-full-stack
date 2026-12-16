<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1227 — Airplane Seat Assignment Probability

### *Dynamic Programming · Math, Dynamic Programming, Brainteaser, Probability and Statistics*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1227** | 🟡 Medium | Math, Dynamic Programming, Brainteaser, Probability and Statistics | [`Solution1227_AirplaneSeatAssignmentProbability.java`](./Solution1227_AirplaneSeatAssignmentProbability.java) | [Open Problem](https://leetcode.com/problems/airplane-seat-assignment-probability/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

`n` passengers board an airplane with exactly `n` seats. The first passenger has lost the ticket and picks a seat randomly. But after that, the rest of the passengers will:

  * Take their own seat if it is still available, and
  * Pick other seats randomly when they find their seat occupied



Return _the probability that the_`n^th` _person gets his own seat_.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** 1.00000
    **Explanation:** The first person can only get the first seat.

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** 0.50000
    **Explanation:** The second person has a probability of 0.5 to get the second seat (when first person gets the first seat).
    

**Constraints:**

  * `1 <= n <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1227_AirplaneSeatAssignmentProbability.java`](./Solution1227_AirplaneSeatAssignmentProbability.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please upvote if it is helpful ^_^**

***6Companies30days #ReviseWithArsh Challenge 2023
Day3
Q13. Seat Arrangement in a SpiceJet Problem - Online OA February \u201822***
**Approach**

***Mathematical Induction***

_Explanation source: [original post](https://leetcode.com/problems/airplane-seat-assignment-probability/solutions/3002794/)_

```java
import java.util.*;

public class Solution1227_AirplaneSeatAssignmentProbability {
    public double nthPersonGetsNthSeat(int n) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1227_AirplaneSeatAssignmentProbabilityTest.java`](../../../../../../test/java/leetcode/dp/lc_1227_airplane_seat_assignment_probability/java/Solution1227_AirplaneSeatAssignmentProbabilityTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
