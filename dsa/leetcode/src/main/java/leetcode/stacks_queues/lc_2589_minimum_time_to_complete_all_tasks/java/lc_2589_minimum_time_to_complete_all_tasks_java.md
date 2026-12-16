<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2589 — Minimum Time to Complete All Tasks

### *Stacks & Queues · Array, Binary Search, Stack, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2589** | 🔴 Hard | Array, Binary Search, Stack, Greedy, Sorting | [`Solution2589_MinimumTimeToCompleteAllTasks.java`](./Solution2589_MinimumTimeToCompleteAllTasks.java) | [Open Problem](https://leetcode.com/problems/minimum-time-to-complete-all-tasks/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a computer that can run an unlimited number of tasks **at the same time**. You are given a 2D integer array `tasks` where `tasks[i] = [start_i, end_i, duration_i]` indicates that the `i^th` task should run for a total of `duration_i` seconds (not necessarily continuous) within the **inclusive** time range `[start_i, end_i]`.

You may turn on the computer only when it needs to run a task. You can also turn it off if it is idle.

Return _the minimum time during which the computer should be turned on to complete all tasks_.

**Example 1:**
    
    
    **Input:** tasks = [[2,3,1],[4,5,1],[1,5,2]]
    **Output:** 2
    **Explanation:** 
    - The first task can be run in the inclusive time range [2, 2].
    - The second task can be run in the inclusive time range [5, 5].
    - The third task can be run in the two inclusive time ranges [2, 2] and [5, 5].
    The computer will be on for a total of 2 seconds.
    

**Example 2:**
    
    
    **Input:** tasks = [[1,3,2],[2,5,3],[5,6,2]]
    **Output:** 4
    **Explanation:** 
    - The first task can be run in the inclusive time range [2, 3].
    - The second task can be run in the inclusive time ranges [2, 3] and [5, 5].
    - The third task can be run in the two inclusive time range [5, 6].
    The computer will be on for a total of 4 seconds.
    

**Constraints:**

  * `1 <= tasks.length <= 2000`
  * `tasks[i].length == 3`
  * `1 <= start_i, end_i <= 2000`
  * `1 <= duration_i <= end_i - start_i + 1 `

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution2589_MinimumTimeToCompleteAllTasks.java`](./Solution2589_MinimumTimeToCompleteAllTasks.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-complete-all-tasks/solutions/8596526/)_

```java
import java.util.*;

public class Solution2589_MinimumTimeToCompleteAllTasks {
    public int findMinimumTime(int[][] tasks) {
        int n = tasks.length;
        Set<Integer> set = new HashSet<>();
        Arrays.sort(tasks,(a,b)->{
                 if(a[1]==b[1])
                  return Integer.compare(a[0],b[0]);

                return Integer.compare(a[1],b[1]);
        });
        int res = 0;
        for(int arr[] : tasks)
        {
              int time = 0;
              for(int j=arr[0];j<=arr[1];j++)
              {
                  if(set.contains(j))time++;
              }
              int timeLeft = arr[2]-time;
              for(int j=arr[1];timeLeft>0;j--)
              {
                if(set.add(j))
                {
                    res++;
                    timeLeft--;
                }
              }
        }
        return set.size();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2589_MinimumTimeToCompleteAllTasksTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2589_minimum_time_to_complete_all_tasks/java/Solution2589_MinimumTimeToCompleteAllTasksTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
