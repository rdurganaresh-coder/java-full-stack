<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #621 — Task Scheduler

### *Heaps & Priority Queues · Array, Hash Table, Greedy, Sorting, Heap (Priority Queue), Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#621** | 🟡 Medium | Array, Hash Table, Greedy, Sorting, Heap (Priority Queue), Counting | [`Solution0621_TaskScheduler_Approach1.java`](./Solution0621_TaskScheduler_Approach1.java) · [`Solution0621_TaskScheduler_Approach2.java`](./Solution0621_TaskScheduler_Approach2.java) · [`Solution0621_TaskScheduler_Approach3.java`](./Solution0621_TaskScheduler_Approach3.java) | [Open Problem](https://leetcode.com/problems/task-scheduler/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of CPU `tasks`, each labeled with a letter from A to Z, and a number `n`. Each CPU interval can be idle or allow the completion of one task. Tasks can be completed in any order, but there's a constraint: there has to be a gap of **at least** `n` intervals between two tasks with the same label.

Return the **minimum** number of CPU intervals required to complete all tasks.

**Example 1:**

**Input:** tasks = ["A","A","A","B","B","B"], n = 2

**Output:** 8

**Explanation:** A possible sequence is: A -> B -> idle -> A -> B -> idle -> A -> B.

After completing task A, you must wait two intervals before doing A again. The same applies to task B. In the 3^rd interval, neither A nor B can be done, so you idle. By the 4^th interval, you can do A again as 2 intervals have passed.

**Example 2:**

**Input:** tasks = ["A","C","A","B","D","B"], n = 1

**Output:** 6

**Explanation:** A possible sequence is: A -> B -> C -> D -> A -> B.

With a cooling interval of 1, you can repeat a task after just one other task.

**Example 3:**

**Input:** tasks = ["A","A","A", "B","B","B"], n = 3

**Output:** 10

**Explanation:** A possible sequence is: A -> B -> idle -> idle -> A -> B -> idle -> idle -> A -> B.

There are only two types of tasks, A and B, which need to be separated by 3 intervals. This leads to idling twice between repetitions of these tasks.

**Constraints:**

  * `1 <= tasks.length <= 10^4`
  * `tasks[i]` is an uppercase English letter.
  * `0 <= n <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0621_TaskScheduler_Approach1.java`](./Solution0621_TaskScheduler_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition:**
To solve this problem, we need to find the minimum number of intervals required to complete all tasks while following the cooling time constraint. One way to approach this is to first count the frequency of each task. Then, we can sort the frequencies in descending order to prioritize tasks with higher frequency. After sorting, we can calculate the number of intervals needed by considering the task with the maximum frequency.

**Approach:**
1. Count the frequency of each task using an array `freq`.
2. Sort the `freq` array in descending order.
3. Calculate the number of intervals needed based on the task with the maximum frequency.
4. Return the total number of intervals required.

**Complexity:**
- **Time complexity:** Sorting the `freq` array takes O(26 log 26), which simplifies to O(1) as it\'s a constant time operation. The loop to calculate intervals takes O(26), which is again a constant. So overall, the time complexity is O(1).
- **Space complexity:** We use an array of size 26 for frequency, so the space complexity is O(1).

**Dry Run**

Let\'s dry run the first test case: `tasks = ["A","A","A","B","B","B"], n = 2`

1. Count the frequency of each task:
   - Frequency of A = 3
   - Frequency of B = 3
   - All other tasks have frequency 0.
2. Sort the `freq` array: `[0, 0, 0, ..., 3, 3]`
3. Calculate `chunk` as `3 - 1 = 2`.
4. Calculate `idle` as `2 * 2 = 4`.
5. Iterate from index 24 to 0 in the `freq` array:
   - For index 24 (B\'s frequency), `idel -= min(2, 3)` => `idel -= 2`.
   - For index 23 (A\'s frequency), `idel -= min(2, 3)` => `idel -= 2`.
   - Other frequencies are 0, so no changes to `idel`.
6. Return `idel < 0 ? tasks.size() : tasks.size() + idel`, which is `8`.

Thus, the output is 8, which matches the expected result.

_Explanation source: [original post](https://leetcode.com/problems/task-scheduler/solutions/4894956/)_

```java
import java.util.*;

public class Solution0621_TaskScheduler_Approach1 {
    public int leastInterval(char[] tasks, int n) {
        // Build frequency map
        int[] freq = new int[26];
        for (char ch : tasks) {
            freq[ch - 'A']++;
        }
        
        // Max heap to store frequencies
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                pq.offer(freq[i]);
            }
        }

        int time = 0;
        // Process tasks until the heap is empty
        while (!pq.isEmpty()) {
            int cycle = n + 1;
            List<Integer> store = new ArrayList<>();
            int taskCount = 0;
            // Execute tasks in each cycle
            while (cycle-- > 0 && !pq.isEmpty()) {
                int currentFreq = pq.poll();
                if (currentFreq > 1) {
                    store.add(currentFreq - 1);
                }
                taskCount++;
            }
            // Restore updated frequencies to the heap
            store.forEach(pq::offer);
            // Add time for the completed cycle
            time += (pq.isEmpty() ? taskCount : n + 1);
        }
        return time;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0621_TaskScheduler_Approach2.java`](./Solution0621_TaskScheduler_Approach2.java)

```java
import java.util.*;

public class Solution0621_TaskScheduler_Approach2 {
    public int leastInterval(char[] tasks, int n) {
        // Create a frequency array to keep track of the count of each task
        int[] freq = new int[26];
        for (char task : tasks) {
            freq[task - 'A']++;
        }

        // Sort the frequency array in non-decreasing order
        Arrays.sort(freq);
        // Calculate the maximum frequency of any task
        int maxFreq = freq[25] - 1;
        // Calculate the number of idle slots that will be required
        int idleSlots = maxFreq * n;

        // Iterate over the frequency array from the second highest frequency to the lowest frequency
        for (int i = 24; i >= 0 && freq[i] > 0; i--) {
            // Subtract the minimum of the maximum frequency and the current frequency from the idle slots
            idleSlots -= Math.min(maxFreq, freq[i]);
        }

        // If there are any idle slots left, add them to the total number of tasks
        return idleSlots > 0 ? idleSlots + tasks.length : tasks.length;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0621_TaskScheduler_Approach3.java`](./Solution0621_TaskScheduler_Approach3.java)

```java
import java.util.*;

public class Solution0621_TaskScheduler_Approach3 {
    public int leastInterval(char[] tasks, int n) {
        // Counter array to store the frequency of each task
        int[] counter = new int[26];
        int maximum = 0;
        int maxCount = 0;

        // Traverse through tasks to calculate task frequencies
        for (char task : tasks) {
            counter[task - 'A']++;
            if (maximum == counter[task - 'A']) {
                maxCount++;
            }
            else if (maximum < counter[task - 'A']) {
                maximum = counter[task - 'A'];
                maxCount = 1;
            }
        }
        
        // Calculate empty slots, available tasks, and idles needed
        int partCount = maximum - 1;
        int partLength = n - (maxCount - 1);
        int emptySlots = partCount * partLength;
        int availableTasks = tasks.length - maximum * maxCount;
        int idles = Math.max(0, emptySlots - availableTasks);
        
        return tasks.length + idles;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0621_TaskScheduler_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_0621_task_scheduler/java/Solution0621_TaskScheduler_Approach1Test.java)
- [`Solution0621_TaskScheduler_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_0621_task_scheduler/java/Solution0621_TaskScheduler_Approach2Test.java)
- [`Solution0621_TaskScheduler_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_0621_task_scheduler/java/Solution0621_TaskScheduler_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
