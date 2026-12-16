<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2432 — The Employee That Worked on the Longest Task

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2432** | 🟢 Easy | Array | [`Solution2432_TheEmployeeThatWorkedOnTheLongestTask.java`](./Solution2432_TheEmployeeThatWorkedOnTheLongestTask.java) | [Open Problem](https://leetcode.com/problems/the-employee-that-worked-on-the-longest-task/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` employees, each with a unique id from `0` to `n - 1`.

You are given a 2D integer array `logs` where `logs[i] = [id_i, leaveTime_i]` where:

  * `id_i` is the id of the employee that worked on the `i^th` task, and
  * `leaveTime_i` is the time at which the employee finished the `i^th` task. All the values `leaveTime_i` are **unique**.



Note that the `i^th` task starts the moment right after the `(i - 1)^th` task ends, and the `0^th` task starts at time `0`.

Return _the id of the employee that worked the task with the longest time._ If there is a tie between two or more employees, return _the**smallest** id among them_.

**Example 1:**
    
    
    **Input:** n = 10, logs = [[0,3],[2,5],[0,9],[1,15]]
    **Output:** 1
    **Explanation:** 
    Task 0 started at 0 and ended at 3 with 3 units of times.
    Task 1 started at 3 and ended at 5 with 2 units of times.
    Task 2 started at 5 and ended at 9 with 4 units of times.
    Task 3 started at 9 and ended at 15 with 6 units of times.
    The task with the longest time is task 3 and the employee with id 1 is the one that worked on it, so we return 1.
    

**Example 2:**
    
    
    **Input:** n = 26, logs = [[1,1],[3,7],[2,12],[7,17]]
    **Output:** 3
    **Explanation:** 
    Task 0 started at 0 and ended at 1 with 1 unit of times.
    Task 1 started at 1 and ended at 7 with 6 units of times.
    Task 2 started at 7 and ended at 12 with 5 units of times.
    Task 3 started at 12 and ended at 17 with 5 units of times.
    The tasks with the longest time is task 1. The employee that worked on it is 3, so we return 3.
    

**Example 3:**
    
    
    **Input:** n = 2, logs = [[0,10],[1,20]]
    **Output:** 0
    **Explanation:** 
    Task 0 started at 0 and ended at 10 with 10 units of times.
    Task 1 started at 10 and ended at 20 with 10 units of times.
    The tasks with the longest time are tasks 0 and 1. The employees that worked on them are 0 and 1, so we return the smallest id 0.
    

**Constraints:**

  * `2 <= n <= 500`
  * `1 <= logs.length <= 500`
  * `logs[i].length == 2`
  * `0 <= id_i <= n - 1`
  * `1 <= leaveTime_i <= 500`
  * `id_i != id_i+1`
  * `leaveTime_i` are sorted in a strictly increasing order.

---

## ☕ Java Solutions

### 💡 Approach 1: 2432. The Employee That Worked on the Longest Task — [`Solution2432_TheEmployeeThatWorkedOnTheLongestTask.java`](./Solution2432_TheEmployeeThatWorkedOnTheLongestTask.java)

#### 📝 Explanation

**Intuition**

- Each log entry represents when an employee finishes a task.
- The actual working time for an employee is the difference between their finish time and the previous log’s finish time.
- The first log is a special case since its working time starts from `0`.
- We want to track the maximum working time and the corresponding employee `id`.
- If two employees have the same longest working time, we choose the one with the smaller `id`.

**Approach**

1. Initialize `longestTime` using the first log’s finish time `logs[0][1]`, since it represents work from time `0`.
2. Initialize `id` as the employee id from the first log `logs[0][0]`.
3. Iterate through the logs starting from index `1`.
   - Compute the current working time as `logs[i][1] - logs[i - 1][1]`.
4. Compare the computed `time` with `longestTime`.
   - If `time` is greater, update `longestTime` and set `id` to `logs[i][0]`.
   - If `time` is equal, update `id` to the smaller value between the current `id` and `logs[i][0]`.
5. After processing all logs, return the final `id` representing the hardest worker.

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/the-employee-that-worked-on-the-longest-task/solutions/7473939/)_

```java
import java.util.*;

public class Solution2432_TheEmployeeThatWorkedOnTheLongestTask {
    public int hardestWorker(int n, int[][] logs) {
        int longestTime = logs[0][1];
        int id = logs[0][0];

        for(int i = 1; i < logs.length; i++){
            int time = logs[i][1] - logs[i-1][1];
            if(time > longestTime){
                longestTime = time;
                id = logs[i][0];
            }
            if(time == longestTime){
                id = Math.min(id,logs[i][0]);
            }
        }
        return id;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2432_TheEmployeeThatWorkedOnTheLongestTaskTest.java`](../../../../../../test/java/leetcode/arrays/lc_2432_the_employee_that_worked_on_the_longest_task/java/Solution2432_TheEmployeeThatWorkedOnTheLongestTaskTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
