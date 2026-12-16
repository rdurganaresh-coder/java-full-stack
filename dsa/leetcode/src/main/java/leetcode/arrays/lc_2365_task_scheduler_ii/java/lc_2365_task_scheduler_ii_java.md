<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2365 — Task Scheduler II

### *Arrays, Hashing & Greedy · Array, Hash Table, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2365** | 🟡 Medium | Array, Hash Table, Simulation | [`Solution2365_TaskSchedulerIi.java`](./Solution2365_TaskSchedulerIi.java) | [Open Problem](https://leetcode.com/problems/task-scheduler-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of positive integers `tasks`, representing tasks that need to be completed **in order** , where `tasks[i]` represents the **type** of the `i^th` task.

You are also given a positive integer `space`, which represents the **minimum** number of days that must pass **after** the completion of a task before another task of the **same** type can be performed.

Each day, until all tasks have been completed, you must either:

  * Complete the next task from `tasks`, or
  * Take a break.



Return _the**minimum** number of days needed to complete all tasks_.

**Example 1:**
    
    
    **Input:** tasks = [1,2,1,2,3,1], space = 3
    **Output:** 9
    **Explanation:**
    One way to complete all tasks in 9 days is as follows:
    Day 1: Complete the 0th task.
    Day 2: Complete the 1st task.
    Day 3: Take a break.
    Day 4: Take a break.
    Day 5: Complete the 2nd task.
    Day 6: Complete the 3rd task.
    Day 7: Take a break.
    Day 8: Complete the 4th task.
    Day 9: Complete the 5th task.
    It can be shown that the tasks cannot be completed in less than 9 days.
    

**Example 2:**
    
    
    **Input:** tasks = [5,8,8,5], space = 2
    **Output:** 6
    **Explanation:**
    One way to complete all tasks in 6 days is as follows:
    Day 1: Complete the 0th task.
    Day 2: Complete the 1st task.
    Day 3: Take a break.
    Day 4: Take a break.
    Day 5: Complete the 2nd task.
    Day 6: Complete the 3rd task.
    It can be shown that the tasks cannot be completed in less than 6 days.
    

**Constraints:**

  * `1 <= tasks.length <= 10^5`
  * `1 <= tasks[i] <= 10^9`
  * `1 <= space <= tasks.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2365_TaskSchedulerIi.java`](./Solution2365_TaskSchedulerIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Solution 1**

The last task of type `a` is completed on day `last[a]`.
Currently it takes us `res` day.

For the task `a`,
we can do it on `res + 1` day,
and it need to be bigger than `last[a] + space`.
So this task is completed on `max(res, last[a] + space) + 1`.

We keep doing this for all tasks, and finally return result `res`

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

<br>

**Solution 2**

`m[a]` is the next avaible day for task type of `a`
Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

<br>

_Explanation source: [original post](https://leetcode.com/problems/task-scheduler-ii/solutions/2388301/)_

```java
import java.util.*;

public class Solution2365_TaskSchedulerIi {
    public long taskSchedulerII(int[] tasks, int space) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2365_TaskSchedulerIiTest.java`](../../../../../../test/java/leetcode/arrays/lc_2365_task_scheduler_ii/java/Solution2365_TaskSchedulerIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
