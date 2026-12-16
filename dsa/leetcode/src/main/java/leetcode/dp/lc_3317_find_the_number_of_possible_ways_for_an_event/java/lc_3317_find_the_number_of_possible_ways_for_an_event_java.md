<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3317 — Find the Number of Possible Ways for an Event

### *Dynamic Programming · Math, Dynamic Programming, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3317** | 🔴 Hard | Math, Dynamic Programming, Combinatorics | [`Solution3317_FindTheNumberOfPossibleWaysForAnEvent.java`](./Solution3317_FindTheNumberOfPossibleWaysForAnEvent.java) | [Open Problem](https://leetcode.com/problems/find-the-number-of-possible-ways-for-an-event/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given three integers `n`, `x`, and `y`.

An event is being held for `n` performers. When a performer arrives, they are **assigned** to one of the `x` stages. All performers assigned to the **same** stage will perform together as a band, though some stages _might_ remain **empty**.

After all performances are completed, the jury will **award** each band a score in the range `[1, y]`.

Return the **total** number of possible ways the event can take place.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Note** that two events are considered to have been held **differently** if **either** of the following conditions is satisfied:

  * **Any** performer is _assigned_ a different stage.
  * **Any** band is _awarded_ a different score.



**Example 1:**

**Input:** n = 1, x = 2, y = 3

**Output:** 6

**Explanation:**

  * There are 2 ways to assign a stage to the performer.
  * The jury can award a score of either 1, 2, or 3 to the only band.



**Example 2:**

**Input:** n = 5, x = 2, y = 1

**Output:** 32

**Explanation:**

  * Each performer will be assigned either stage 1 or stage 2.
  * All bands will be awarded a score of 1.



**Example 3:**

**Input:** n = 3, x = 3, y = 4

**Output:** 684

**Constraints:**

  * `1 <= n, x, y <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3317_FindTheNumberOfPossibleWaysForAnEvent.java`](./Solution3317_FindTheNumberOfPossibleWaysForAnEvent.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

Enumerate the number of events `a`:

`perm(x, a)`
From `x` events, pick `a` events.

`s(n, a)`
Assign `n` performers to `a` events,
each event at least one performer.
Stirling number.

`pow(y, a)`
Each event can have score from `1` to `y`

There are `perm(x, a) * s(n, a) * pow(y, a)` for `a` events.
<br>

**Complexity**

`static`
Time `O(n * n)`
Space `O(n * n)`

`numberOfWays(int n, int x, int y)`
Time `O(min(n, x))`
Space `O(1)`
<br>

**Update**

`perm(x, a) * s(n, a) == comb(x, a) * f(n, a)`
where
`f(n, k) = k * (s(n - 1, k) + s(n - 1, k - 1))`
I updated the equation to use pure Stirling number.
The main ideas are the same.

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-possible-ways-for-an-event/solutions/5903810/)_

```java
import java.util.*;

public class Solution3317_FindTheNumberOfPossibleWaysForAnEvent {
    public int numberOfWays(int n, int x, int y) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3317_FindTheNumberOfPossibleWaysForAnEventTest.java`](../../../../../../test/java/leetcode/dp/lc_3317_find_the_number_of_possible_ways_for_an_event/java/Solution3317_FindTheNumberOfPossibleWaysForAnEventTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
