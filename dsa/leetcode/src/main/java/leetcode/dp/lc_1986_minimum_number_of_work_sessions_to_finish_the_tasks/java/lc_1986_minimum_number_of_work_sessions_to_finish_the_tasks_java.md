<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1986 — Minimum Number of Work Sessions to Finish the Tasks

### *Dynamic Programming · Array, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1986** | 🟡 Medium | Array, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask | [`Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks.java`](./Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-work-sessions-to-finish-the-tasks/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` tasks assigned to you. The task times are represented as an integer array `tasks` of length `n`, where the `i^th` task takes `tasks[i]` hours to finish. A **work session** is when you work for **at most** `sessionTime` consecutive hours and then take a break.

You should finish the given tasks in a way that satisfies the following conditions:

  * If you start a task in a work session, you must complete it in the **same** work session.
  * You can start a new task **immediately** after finishing the previous one.
  * You may complete the tasks in **any order**.



Given `tasks` and `sessionTime`, return _the**minimum** number of **work sessions** needed to finish all the tasks following the conditions above._

The tests are generated such that `sessionTime` is **greater** than or **equal** to the **maximum** element in `tasks[i]`.

**Example 1:**
    
    
    **Input:** tasks = [1,2,3], sessionTime = 3
    **Output:** 2
    **Explanation:** You can finish the tasks in two work sessions.
    - First work session: finish the first and the second tasks in 1 + 2 = 3 hours.
    - Second work session: finish the third task in 3 hours.
    

**Example 2:**
    
    
    **Input:** tasks = [3,1,3,1,1], sessionTime = 8
    **Output:** 2
    **Explanation:** You can finish the tasks in two work sessions.
    - First work session: finish all the tasks except the last one in 3 + 1 + 3 + 1 = 8 hours.
    - Second work session: finish the last task in 1 hour.
    

**Example 3:**
    
    
    **Input:** tasks = [1,2,3,4,5], sessionTime = 15
    **Output:** 1
    **Explanation:** You can finish all the tasks in one work session.
    

**Constraints:**

  * `n == tasks.length`
  * `1 <= n <= 14`
  * `1 <= tasks[i] <= 10`
  * `max(tasks[i]) <= sessionTime <= 15`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks.java`](./Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

dp[mask] = {a, b} where
a - minimum number of session
b - minimum time of last session
The idea is to go through all tasks who belong to mask and optimally choose the last task \'t\' that was added to last session.

Similar problem: CSES Problem Set - Elevator Rides https://cses.fi/problemset/task/1653
This is exactly the same problem if you change the capacity of elevator to \'sessionTime\' and weights of people to \'task\'.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-work-sessions-to-finish-the-tasks/solutions/1431820/)_

```java
import java.util.*;

public class Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks {
    public int minSessions(int[] tasks, int sessionTime) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasksTest.java`](../../../../../../test/java/leetcode/dp/lc_1986_minimum_number_of_work_sessions_to_finish_the_tasks/java/Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasksTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
