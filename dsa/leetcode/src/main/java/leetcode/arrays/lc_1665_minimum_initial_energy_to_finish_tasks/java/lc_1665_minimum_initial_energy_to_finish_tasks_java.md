<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1665 — Minimum Initial Energy to Finish Tasks

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1665** | 🔴 Hard | Array, Greedy, Sorting | [`Solution1665_MinimumInitialEnergyToFinishTasks_Approach1.java`](./Solution1665_MinimumInitialEnergyToFinishTasks_Approach1.java) · [`Solution1665_MinimumInitialEnergyToFinishTasks_Approach2.java`](./Solution1665_MinimumInitialEnergyToFinishTasks_Approach2.java) · [`Solution1665_MinimumInitialEnergyToFinishTasks_Approach3.java`](./Solution1665_MinimumInitialEnergyToFinishTasks_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-initial-energy-to-finish-tasks/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `tasks` where `tasks[i] = [actual_i, minimum_i]`:

  * `actual_i` is the actual amount of energy you **spend to finish** the `i^th` task.
  * `minimum_i` is the **minimum** amount of energy you **require to begin** the `i^th` task.



For example, if the task is `[10, 12]` and your current energy is 11, you cannot start this task. However, if your current energy is 13, you can complete this task, and your energy will be 3 after finishing it.

You can finish the tasks in **any order** you like.

Return the **minimum** initial amount of energy you will need to finish all the tasks.

**Example 1:**
    
    
    **Input:** tasks = [[1,2],[2,4],[4,8]]
    **Output:** 8
    **Explanation:**
    Starting with 8 energy, we finish the tasks in the following order:
        - 3rd task. Now energy = 8 - 4 = 4.
        - 2nd task. Now energy = 4 - 2 = 2.
        - 1st task. Now energy = 2 - 1 = 1.
    Notice that even though we have leftover energy, starting with 7 energy does not work because we cannot do the 3rd task.

**Example 2:**
    
    
    **Input:** tasks = [[1,3],[2,4],[10,11],[10,12],[8,9]]
    **Output:** 32
    **Explanation:**
    Starting with 32 energy, we finish the tasks in the following order:
        - 1st task. Now energy = 32 - 1 = 31.
        - 2nd task. Now energy = 31 - 2 = 29.
        - 3rd task. Now energy = 29 - 10 = 19.
        - 4th task. Now energy = 19 - 10 = 9.
        - 5th task. Now energy = 9 - 8 = 1.

**Example 3:**
    
    
    **Input:** tasks = [[1,7],[2,8],[3,9],[4,10],[5,11],[6,12]]
    **Output:** 27
    **Explanation:**
    Starting with 27 energy, we finish the tasks in the following order:
        - 5th task. Now energy = 27 - 5 = 22.
        - 2nd task. Now energy = 22 - 2 = 20.
        - 3rd task. Now energy = 20 - 3 = 17.
        - 1st task. Now energy = 17 - 1 = 16.
        - 4th task. Now energy = 16 - 4 = 12.
        - 6th task. Now energy = 12 - 6 = 6.
    

**Constraints:**

  * `1 <= tasks.length <= 10^5`
  * `1 <= actual_​i <= minimum_i <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1665_MinimumInitialEnergyToFinishTasks_Approach1.java`](./Solution1665_MinimumInitialEnergyToFinishTasks_Approach1.java)

```java
import java.util.*;

public class Solution1665_MinimumInitialEnergyToFinishTasks_Approach1 {

    public int minimumEffort(int[][] tasks) {
        Arrays.sort(tasks, (a, b) -> a[1] - a[0] - (b[1] - b[0]));
        int ans = 0;
        for (int[] task : tasks) {
            ans = Math.max(ans + task[0], task[1]);
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1665_MinimumInitialEnergyToFinishTasks_Approach2.java`](./Solution1665_MinimumInitialEnergyToFinishTasks_Approach2.java)

```java
import java.util.*;

public class Solution1665_MinimumInitialEnergyToFinishTasks_Approach2 {

    public int minimumEffort(int[][] tasks) {
        Arrays.sort(tasks, (a, b) -> (b[1] - b[0]) - (a[1] - a[0]));
        int ans = 0;
        int remain = 0;
        for (int[] task : tasks) {
            if (remain <= task[1]) {
                ans += task[1] - remain;
            }
            remain = Math.max(task[1] - task[0], remain - task[0]);
        }
        return ans;
    }
}
```

### 💡 Approach 3: greedy | Sort by (minimum − actual) in Descending Order | video solution available — [`Solution1665_MinimumInitialEnergyToFinishTasks_Approach3.java`](./Solution1665_MinimumInitialEnergyToFinishTasks_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1. sort all the tasks by (minium-actual) to get the order of execution.
**(watch video to understand mathematically why minimum-actual)**

2. once we get the order we need to find the minimum energy
- first way is to apply binary search on answer
We binary search the minimum starting energy and check whether all tasks can be completed in the sorted order.
- second way is greedy simulation
Maintain:
energy => current available energy
ans => minimum initial energy required
For every task:
if current energy is smaller than the required minimum, increase the initial energy then perform the task and reduce energy by actual
3. return the ans

_Explanation source: [original post](https://leetcode.com/problems/minimum-initial-energy-to-finish-tasks/solutions/8197015/)_

```java
import java.util.*;

public class Solution1665_MinimumInitialEnergyToFinishTasks_Approach3 {

    public int minimumEffort(int[][] tasks) {

        // sort by (minimum - actual) in descending order
        Arrays.sort(tasks, (a, b) ->
            (b[1] - b[0]) - (a[1] - a[0])
        );

        long ans = 0;
        long energy = 0;

        for (int i = 0; i < tasks.length; i++) {

            int actual = tasks[i][0];
            int minimum = tasks[i][1];

            // increase initial energy if needed
            if (energy < minimum) {
                ans += (minimum - energy);
                energy = minimum;
            }

            // perform task
            energy -= actual;
        }

        return (int) ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1665_MinimumInitialEnergyToFinishTasks_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1665_minimum_initial_energy_to_finish_tasks/java/Solution1665_MinimumInitialEnergyToFinishTasks_Approach1Test.java)
- [`Solution1665_MinimumInitialEnergyToFinishTasks_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1665_minimum_initial_energy_to_finish_tasks/java/Solution1665_MinimumInitialEnergyToFinishTasks_Approach2Test.java)
- [`Solution1665_MinimumInitialEnergyToFinishTasks_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1665_minimum_initial_energy_to_finish_tasks/java/Solution1665_MinimumInitialEnergyToFinishTasks_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
