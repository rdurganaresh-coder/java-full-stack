<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1834 — Single-Threaded CPU

### *Heaps & Priority Queues · Array, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1834** | 🟡 Medium | Array, Sorting, Heap (Priority Queue) | [`Solution1834_SingleThreadedCpu.java`](./Solution1834_SingleThreadedCpu.java) | [Open Problem](https://leetcode.com/problems/single-threaded-cpu/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given `n`​​​​​​ tasks labeled from `0` to `n - 1` represented by a 2D integer array `tasks`, where `tasks[i] = [enqueueTime_i, processingTime_i]` means that the `i^​​​​​​th`​​​​ task will be available to process at `enqueueTime_i` and will take `processingTime_i`_ to finish processing.

You have a single-threaded CPU that can process **at most one** task at a time and will act in the following way:

  * If the CPU is idle and there are no available tasks to process, the CPU remains idle.
  * If the CPU is idle and there are available tasks, the CPU will choose the one with the **shortest processing time**. If multiple tasks have the same shortest processing time, it will choose the task with the smallest index.
  * Once a task is started, the CPU will **process the entire task** without stopping.
  * The CPU can finish a task then start a new one instantly.



Return the order in which the CPU will process the tasks.

**Example 1:**
    
    
    **Input:** tasks = [[1,2],[2,4],[3,2],[4,1]]
    **Output:** [0,2,3,1]
    **Explanation:** The events go as follows: 
    - At time = 1, task 0 is available to process. Available tasks = {0}.
    - Also at time = 1, the idle CPU starts processing task 0. Available tasks = {}.
    - At time = 2, task 1 is available to process. Available tasks = {1}.
    - At time = 3, task 2 is available to process. Available tasks = {1, 2}.
    - Also at time = 3, the CPU finishes task 0 and starts processing task 2 as it is the shortest. Available tasks = {1}.
    - At time = 4, task 3 is available to process. Available tasks = {1, 3}.
    - At time = 5, the CPU finishes task 2 and starts processing task 3 as it is the shortest. Available tasks = {1}.
    - At time = 6, the CPU finishes task 3 and starts processing task 1. Available tasks = {}.
    - At time = 10, the CPU finishes task 1 and becomes idle.
    

**Example 2:**
    
    
    **Input:** tasks = [[7,10],[7,12],[7,5],[7,4],[7,2]]
    **Output:** [4,3,2,0,1]
    **Explanation****:** The events go as follows:
    - At time = 7, all the tasks become available. Available tasks = {0,1,2,3,4}.
    - Also at time = 7, the idle CPU starts processing task 4. Available tasks = {0,1,2,3}.
    - At time = 9, the CPU finishes task 4 and starts processing task 3. Available tasks = {0,1,2}.
    - At time = 13, the CPU finishes task 3 and starts processing task 2. Available tasks = {0,1}.
    - At time = 18, the CPU finishes task 2 and starts processing task 0. Available tasks = {1}.
    - At time = 28, the CPU finishes task 0 and starts processing task 1. Available tasks = {}.
    - At time = 40, the CPU finishes task 1 and becomes idle.
    

**Constraints:** ​​​​​​​

  * `1 <= tasks.length <= 10^5`
  * `tasks[i] = [enqueueTime_i, processingTime_i]`
  * `1 <= enqueueTime_i, processingTime_i <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1834_SingleThreadedCpu.java`](./Solution1834_SingleThreadedCpu.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

- First of all we should see to it that if enqueue time of a task less than or equal to currentTime, then, all these tasks will be added into our available list.
- So we have to choose from the available list, some tasks that have less amount of required completion time.
- Also if many tasks have same completion time we will have to take the task with least index.
- Since we will be adding task to our available list at anytime, we use a priority queue so that when the task is added, we need not sort the array once again. Add operation in priority queue only takes logN time.

**Required Preprocessing**

- Since we are to consider 3 factors, i.e enqueueTime, requiredTime and index, we will add index to every tasks[i].
- Also we will sort the tasks array based on it\'s enqueueTime, requiredTime and index respectively. We do this so that we can get all available tasks based on its enqueueTime.

**Base Case to Consider**

- Consider the case [[20, 20], [60, 60]].
- Here after the 0th task gets completed, we will not be having any task in our queue.
- So we will ensure that, if our queue is empty, we will add next available task from our tasks list.

_Explanation source: [original post](https://leetcode.com/problems/single-threaded-cpu/solutions/2965290/)_

```java
import java.util.*;

public class Solution1834_SingleThreadedCpu {
    public int[] getOrder(int[][] tasks) {
        
        // Sort based on min task processing time or min task index.
        PriorityQueue<int[]> nextTask = new PriorityQueue<int[]>((a, b) -> (a[1] != b[1] ? (a[1] - b[1]) : (a[2] - b[2])));
        
        // Store task enqueue time, processing time, index.
        int sortedTasks[][] = new int[tasks.length][3];
        for (int i = 0; i < tasks.length; ++i) {
            sortedTasks[i][0] = tasks[i][0];
            sortedTasks[i][1] = tasks[i][1];
            sortedTasks[i][2] = i;
        }
        
        // Sort the tasks based on enqueueTime
        Arrays.sort(sortedTasks, (a, b) -> Integer.compare(a[0], b[0]));
        int tasksProcessingOrder[] = new int[tasks.length];
        
        long currTime = 0;
        int taskIndex = 0;
        int ansIndex = 0;
        
        // Stop when no tasks are left in array and heap.
        while (taskIndex < tasks.length || !nextTask.isEmpty()) {
            if (nextTask.isEmpty() && currTime < sortedTasks[taskIndex][0]) {
                // When the heap is empty, try updating currTime to next task's enqueue time. 
                currTime = sortedTasks[taskIndex][0];
            }
            
            // Push all the tasks whose enqueueTime <= currtTime into the heap.
            while (taskIndex < tasks.length && currTime >= sortedTasks[taskIndex][0]) { 
                nextTask.add(sortedTasks[taskIndex]);
                ++taskIndex;
            }
            
            int[] temp = nextTask.poll();
            
            // Complete this task and increment currTime.
            currTime += temp[1]; 
            tasksProcessingOrder[ansIndex++] = temp[2];
        }
        
        return tasksProcessingOrder;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1834_SingleThreadedCpuTest.java`](../../../../../../test/java/leetcode/heaps/lc_1834_single_threaded_cpu/java/Solution1834_SingleThreadedCpuTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
