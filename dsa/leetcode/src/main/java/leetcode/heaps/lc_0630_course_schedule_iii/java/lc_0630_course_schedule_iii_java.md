<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #630 — Course Schedule III

### *Heaps & Priority Queues · Array, Greedy, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#630** | 🔴 Hard | Array, Greedy, Sorting, Heap (Priority Queue) | [`Solution0630_CourseScheduleIii.java`](./Solution0630_CourseScheduleIii.java) | [Open Problem](https://leetcode.com/problems/course-schedule-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` different online courses numbered from `1` to `n`. You are given an array `courses` where `courses[i] = [duration_i, lastDay_i]` indicate that the `i^th` course should be taken **continuously** for `duration_i` days and must be finished before or on `lastDay_i`.

You will start on the `1^st` day and you cannot take two or more courses simultaneously.

Return _the maximum number of courses that you can take_.

**Example 1:**
    
    
    **Input:** courses = [[100,200],[200,1300],[1000,1250],[2000,3200]]
    **Output:** 3
    Explanation: 
    There are totally 4 courses, but you can take 3 courses at most:
    First, take the 1^st course, it costs 100 days so you will finish it on the 100^th day, and ready to take the next course on the 101^st day.
    Second, take the 3^rd course, it costs 1000 days so you will finish it on the 1100^th day, and ready to take the next course on the 1101^st day. 
    Third, take the 2^nd course, it costs 200 days so you will finish it on the 1300^th day. 
    The 4^th course cannot be taken now, since you will finish it on the 3300^th day, which exceeds the closed date.
    

**Example 2:**
    
    
    **Input:** courses = [[1,2]]
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** courses = [[3,2],[4,3]]
    **Output:** 0
    

**Constraints:**

  * `1 <= courses.length <= 10^4`
  * `1 <= duration_i, lastDay_i <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0630_CourseScheduleIii.java`](./Solution0630_CourseScheduleIii.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

If we think of this problem in a larger sense, we can envision a slightly more simplistic situation without the issues of the last day cutoff for each course. In that scenario, we could quite easily add up all the course durations, then selectively remove the courses with the longest remaining duration until we\'ve found the ideal number of courses that will fit into our desired timeframe.

The trouble here, of course, is that we _do_ have cutoffs for each course, which means we can no longer fill the entire time before removing courses. Instead, we\'ll have to selectively backtrack and remove courses as we iterate through the input array (**C**).

As is often the case in a scheduling-type problem, this leads to a particular issue: we\'ll want to sort the data in two distinctly different ways. Since we\'ll be progressing through **C** as if we\'re progressing through time, we\'ll want to sort **C** based on the courses\' cutoffs (**end**), but when we backtrack to potentially remove a course, we\'ll want to sort the courses we\'ve accepted by their duration (**dur**).

The need for a data structure that will maintain its sort through insertions and max value removals means that we\'re looking for a **max priority queue** or **max-heap**.

Once we\'ve sorted **C** and set up our max priority queue or heap (**pq**/**heap**), it\'s simply a matter of iterating through **C**, adding the courses to **pq**/**heap**, and then removing the max duration course as necessary to stay underneath the current **end** value with our accumulated duration (**total**).

In order to minimize unnecessary insertions/removals, we can perform a few basic conditional checks to tell if they\'re necessary. If the current course will already fit, we can just add it, or if the current course is a better fit than our longest course, then we can swap them.

Then, once we reach the end of **C**, **pq**/**heap** should contain all the non-discarded courses, so we can **return** its size as our answer.

  - _**Time Complexity: O(N * log N)** where **N** is the length of **C**, due to both the sort and the priority queue / heap implementation_
  - _**Space Complexity: O(N)** due to the priority queue / heap data_

---

**Implementation**

In this instance, the **MaxPriorityQueue()** npm for Javascript was actually competitively performant compared to a **custom max-heap** structure.

To avoid having to use a **custom comparator** for Python, which defaults to a **min heap**, we can just switch the sign before insertion and after extraction to mimic a **max heap**.

---

**Javascript Code**

The best result for the code below is **156ms / 47.9MB** (beats 96% / 19%).

---

**Python Code**

The best result for the code below is **640ms / 19.1MB** (beats 100% / 100%).

---

**Java Code**

The best result for the code below is **27ms / 47.4MB** (beats 100% / 55%).

---

**C++ Code**

The best result for the code below is **176ms / 56.2MB** (beats 97% / 85%).

_Explanation source: [original post](https://leetcode.com/problems/course-schedule-iii/solutions/1187504/)_

```java
import java.util.*;

public class Solution0630_CourseScheduleIii {
    public int scheduleCourse(int[][] courses) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0630_CourseScheduleIiiTest.java`](../../../../../../test/java/leetcode/heaps/lc_0630_course_schedule_iii/java/Solution0630_CourseScheduleIiiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
