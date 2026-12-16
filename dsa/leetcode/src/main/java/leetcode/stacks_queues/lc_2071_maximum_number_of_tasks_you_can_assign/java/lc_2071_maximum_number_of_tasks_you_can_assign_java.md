<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2071 — Maximum Number of Tasks You Can Assign

### *Stacks & Queues · Array, Two Pointers, Binary Search, Greedy, Queue, Sorting, Monotonic Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2071** | 🔴 Hard | Array, Two Pointers, Binary Search, Greedy, Queue, Sorting, Monotonic Queue | [`Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1.java`](./Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1.java) · [`Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2.java`](./Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2.java) · [`Solution2071_MaximumNumberOfTasksYouCanAssign_Approach3.java`](./Solution2071_MaximumNumberOfTasksYouCanAssign_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-tasks-you-can-assign/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `n` tasks and `m` workers. Each task has a strength requirement stored in a **0-indexed** integer array `tasks`, with the `i^th` task requiring `tasks[i]` strength to complete. The strength of each worker is stored in a **0-indexed** integer array `workers`, with the `j^th` worker having `workers[j]` strength. Each worker can only be assigned to a **single** task and must have a strength **greater than or equal** to the task's strength requirement (i.e., `workers[j] >= tasks[i]`).

Additionally, you have `pills` magical pills that will **increase a worker's strength** by `strength`. You can decide which workers receive the magical pills, however, you may only give each worker **at most one** magical pill.

Given the **0-indexed** integer arrays `tasks` and `workers` and the integers `pills` and `strength`, return _the**maximum** number of tasks that can be completed._

**Example 1:**
    
    
    **Input:** tasks = [_**3**_ ,_**2**_ ,_**1**_], workers = [_**0**_ ,_**3**_ ,_**3**_], pills = 1, strength = 1
    **Output:** 3
    **Explanation:**
    We can assign the magical pill and tasks as follows:
    - Give the magical pill to worker 0.
    - Assign worker 0 to task 2 (0 + 1 >= 1)
    - Assign worker 1 to task 1 (3 >= 2)
    - Assign worker 2 to task 0 (3 >= 3)
    

**Example 2:**
    
    
    **Input:** tasks = [_**5**_ ,4], workers = [_**0**_ ,0,0], pills = 1, strength = 5
    **Output:** 1
    **Explanation:**
    We can assign the magical pill and tasks as follows:
    - Give the magical pill to worker 0.
    - Assign worker 0 to task 0 (0 + 5 >= 5)
    

**Example 3:**
    
    
    **Input:** tasks = [_**10**_ ,_**15**_ ,30], workers = [_**0**_ ,_**10**_ ,10,10,10], pills = 3, strength = 10
    **Output:** 2
    **Explanation:**
    We can assign the magical pills and tasks as follows:
    - Give the magical pill to worker 0 and worker 1.
    - Assign worker 0 to task 0 (0 + 10 >= 10)
    - Assign worker 1 to task 1 (10 + 10 >= 15)
    The last pill is not given because it will not make any worker strong enough for the last task.
    

**Constraints:**

  * `n == tasks.length`
  * `m == workers.length`
  * `1 <= n, m <= 5 * 10^4`
  * `0 <= pills <= m`
  * `0 <= tasks[i], workers[j], strength <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1.java`](./Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1.java)

```java
import java.util.*;

public class Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1 {

    public int maxTaskAssign(
        int[] tasks,
        int[] workers,
        int pills,
        int strength
    ) {
        Arrays.sort(tasks);
        Arrays.sort(workers);
        int n = tasks.length, m = workers.length;
        int left = 1, right = Math.min(m, n), ans = 0;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (check(tasks, workers, pills, strength, mid)) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    private boolean check(
        int[] tasks,
        int[] workers,
        int pills,
        int strength,
        int mid
    ) {
        int p = pills;
        TreeMap<Integer, Integer> ws = new TreeMap<>();
        for (int i = workers.length - mid; i < workers.length; ++i) {
            ws.put(workers[i], ws.getOrDefault(workers[i], 0) + 1);
        }
        for (int i = mid - 1; i >= 0; --i) {
            Integer key = ws.lastKey();
            if (key >= tasks[i]) {
                ws.put(key, ws.get(key) - 1);
                if (ws.get(key) == 0) {
                    ws.remove(key);
                }
            } else {
                if (p == 0) {
                    return false;
                }
                key = ws.ceilingKey(tasks[i] - strength);
                if (key == null) {
                    return false;
                }
                ws.put(key, ws.get(key) - 1);
                if (ws.get(key) == 0) {
                    ws.remove(key);
                }
                --p;
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2.java`](./Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2.java)

```java
import java.util.*;

public class Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2 {

    public int maxTaskAssign(
        int[] tasks,
        int[] workers,
        int pills,
        int strength
    ) {
        int n = tasks.length, m = workers.length;
        Arrays.sort(tasks);
        Arrays.sort(workers);
        int left = 1, right = Math.min(m, n), ans = 0;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (check(tasks, workers, pills, strength, mid)) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    // Check if pills and strength can be used in mid tasks
    private boolean check(
        int[] tasks,
        int[] workers,
        int pills,
        int strength,
        int mid
    ) {
        int p = pills;
        int m = workers.length;
        Deque<Integer> ws = new ArrayDeque<>();
        int ptr = m - 1;
        // Enumerate each task from largest to smallest
        for (int i = mid - 1; i >= 0; --i) {
            while (ptr >= m - mid && workers[ptr] + strength >= tasks[i]) {
                ws.addFirst(workers[ptr]);
                --ptr;
            }
            if (ws.isEmpty()) {
                return false;
            } else if (ws.getLast() >= tasks[i]) {
                // If the largest element in the deque is greater than or equal to tasks[i]
                ws.pollLast();
            } else {
                if (p == 0) {
                    return false;
                }
                --p;
                ws.pollFirst();
            }
        }
        return true;
    }
}
```

### 💡 Approach 3: Binary Search + Greedy |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution2071_MaximumNumberOfTasksYouCanAssign_Approach3.java`](./Solution2071_MaximumNumberOfTasksYouCanAssign_Approach3.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We're given two arrays `tasks` and `workers` where
    - `tasks[i]` stores the **strength of each task** and
    - `workers[i]` stores the **strength of each worker** where `i` is any index such that `0 <= i < n`.
- Each worker from the `tasks` array can only be assigned a single task and we need to find the maximum number of tasks that can be completed by the workers.
- A task can only be completed by a worker is `workers[i] >= tasks[j]`, that is, the `strength of the worker is >= the strength of the task`.
- We're also provided with some `magicalPills` where in some cases if `workers[i] < tasks[i]` then we can feed them a magical pill or use a magical pill to **increase their strength** such that they'll be able to perform the task if `workers[i] + strength >= tasks[i]`, as each magic pill increases the strength of the worker by the given variable `strength`.
- **For example :** for `workers = [3, 4, 5]`, `tasks = [2,3,4]` and `pills = 0`.

- So the workers can be assigned tasks as →

* In this arrangement all the tasks have been assigned a worker who has `strength >= the task`.
* So all the tasks are possible, **answer = 3**.
---
**🚀 Using Binary Search + Greedy**

- The approach here is to assign the `k` weakest tasks to the `k` strongest workers and check how many of them will be able to complete these tasks.
- The variables we'll use here are →
    - `usedPills` → to track the number of **magical pills we've used** so far, its value is always `<= Total pills`
    - `workersFree` → A multiset to **store** the available / free workers left while assigning tasks
    - `canAssign` → A flag we flip to `false` the moment any of the `k` tasks can't be matched **under our pill limit**.
**1️⃣ Step 1 → Sorting**

- We firstly sort both the arrays `tasks` and `workers` so that we can assign the `k` weakest tasks to the `k` strongest workers.
---
**2️⃣ Step 2 → Binary Search**

- We secondly use binary search to check for the workers and tasks within the particular window / range from `[left, right]`
- From this particular range, all the elements are **stored in a multiset** `workersFree` which is used to keep a track of the **free / avaiable** workers in the current window.
---
**3️⃣ Step 3 → With great strength comes great responsibility**

- We start checking from the end of the `workers` & `tasks` array to check whether the `k` strongest workers can perform the `k` weakest tasks.
- They can do the tasks if `workers[i] >= tasks[j]`. So,
    - If `workers[i] >= tasks[j]`, the **worker can do the task**, remove him from the set of available workers (as one worker can only do one task).
    - If `workers[i] < tasks[j]`, then we’re looking for someone whose `base strength >= tasks[j] – strength` (so that after the pill boost they meet the strength of `tasks[j]`)
    - If **no such worker** exists,
        - Check whether we have **magical pills left** to use?
            - If we have a magical pill, we **use it** and increment the count of `usedPills`
            - Else we **terminate the loop**
- So here is how our **general flow** of condition checking goes if the `tasks[i]` is not possible by `workers[i]`,

---
**4️⃣ Step 4 → Returning the Answer**

- We keep **increasing the window size** if the **tasks are possible** else we **terminate the loop** so,
- As we move, we keep **increasing** the size of our window or jumping the `mid`. This is because let's say we have the starting window size of `3` and it satisfies the condition, so we then **increase the window size** to `5` and check whether the condition is still satisfied and then to `7` and then `9` and so on... We gradually keep **expanding the window size** until all the workers and tasks are included or one of the ranges is not possible.
- We can return the answer as the **largest window size** where the loop gets terminated or till where the `k` tasks can be assigned to the `k` workers.
---
**🚶‍♂️ Example Walkthrough**

- For `tasks = [3, 2, 1]`, `workers = [0, 3, 3]`, `pills = 1`, `strength = 1`

- We firstly **sort** both the arrays in **increasing order** here to get the setup as,

- We then start our binary search from `left = 0` and `right = 3`.
- The first value of our `mid = (3 + 0 + 1) / 2 = 2`
- So now we take the **2 weakest tasks** and the **2 strongest workers**.
- So our current window is `workers = [3, 3]`, therefore before performing any tasks / initially the multiset `workersFree` is `[3, 3]`.
- And the `tasks are [0, 2]` or the **two weakest tasks**.
- Here is how our setup looks like for the first range / window.

- So as here both the `workers` have `strength >= both the tasks`.
- Therefore we need not use any pills and can simply consider this setup as possible.
- The image below shows how the tasks will be assigned to both the workers →

- Now we'll expland the window / jump our `mid` and move up to the case of **3 workers** and **3 tasks**.
- Here is how our initial setup looks like for this case →

- Now we start checking from the `mid - 1`, that is, whether the **strongest workers** can perform the **weakest tasks**.
- At `i = 2`,
- The `workers[2] = 3` can perform the `tasks[2] = 3` as in this case `workers[i] >= tasks[i]`.
- This is shown in the image below,

- Similarly At `i = 1`,
- The `workers[1] = 3` can perform the `tasks[1] = 2` as in this case `workers[i] >= tasks[i]`.
- This is shown in the image below,

- At `i = 0`,
- The `workers[0] = 0` cannot perform the `tasks[0] = 0` as now `workers[i] < tasks[i]`.

- So now we firstly check if there are any **workers left** in the multiset / free workers list?
    - The **only worker left** is `0`, so **No**.
- Now we check if we have any pills remaining?
    - Yes, we've one magic pill remaining.
- Now we check whether after using that magic pill `workers[i]` could have a strength greater than equal to `tasks[i]`, that is, `workers[i] + strength >= tasks[i]`.
- **Yes**, as `workers[i] + strength >= tasks[i]` → `1 + 1 >= 2` → `2 >= 2`
- Therefore, this task is possible as well.
- So here is how our **general flow** of condition checking goes if the `tasks[i]` is not possible by `workers[i]`,

- As in this case using a pill works.
- Therefore we count this task also as **performable** and state this setup as **possible**.
- As the final setup of **3 workers** was the **last possible setup** therefore we return the **final answer as 3**.
---
**💻 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-tasks-you-can-assign/solutions/6703695/)_

```java
import java.util.*;

public class Solution2071_MaximumNumberOfTasksYouCanAssign_Approach3 {
    public int maxTaskAssign(int[] tasks, int[] workers, int pills, int strength) {
        int left = 0, right = Math.min(tasks.length, workers.length);
        Arrays.sort(tasks);
        Arrays.sort(workers);

        while (left < right) {
            int mid = (left + right + 1) / 2;
            int usedPills = 0;
            TreeMap<Integer, Integer> avail = new TreeMap<>();
            for (int i = workers.length - mid; i < workers.length; ++i)
                avail.put(workers[i], avail.getOrDefault(workers[i], 0) + 1);

            boolean canAssign = true;
            for (int i = mid - 1; i >= 0; --i) {
                int t = tasks[i];
                int w = avail.lastKey();
                if (w >= t) {
                    decrement(avail, w);
                } else {
                    Integer key = avail.ceilingKey(t - strength);
                    if (key == null || ++usedPills > pills) {
                        canAssign = false;
                        break;
                    }
                    decrement(avail, key);
                }
            }

            if (canAssign)
                left = mid;
            else
                right = mid - 1;
        }

        return left;
    }

    private void decrement(TreeMap<Integer, Integer> m, int k) {
        int c = m.get(k);
        if (c == 1) m.remove(k);
        else m.put(k, c - 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2071_maximum_number_of_tasks_you_can_assign/java/Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1Test.java)
- [`Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2071_maximum_number_of_tasks_you_can_assign/java/Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2Test.java)
- [`Solution2071_MaximumNumberOfTasksYouCanAssign_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2071_maximum_number_of_tasks_you_can_assign/java/Solution2071_MaximumNumberOfTasksYouCanAssign_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
