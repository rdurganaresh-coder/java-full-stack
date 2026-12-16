<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3408 — Design Task Manager

### *Heaps & Priority Queues · Hash Table, Design, Heap (Priority Queue), Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3408** | 🟡 Medium | Hash Table, Design, Heap (Priority Queue), Ordered Set | [`Solution3408_DesignTaskManager_Approach1.java`](./Solution3408_DesignTaskManager_Approach1.java) · [`Solution3408_DesignTaskManager_Approach2.java`](./Solution3408_DesignTaskManager_Approach2.java) · [`Solution3408_DesignTaskManager_Approach3.java`](./Solution3408_DesignTaskManager_Approach3.java) | [Open Problem](https://leetcode.com/problems/design-task-manager/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a task management system that allows users to manage their tasks, each associated with a priority. The system should efficiently handle adding, modifying, executing, and removing tasks.

Implement the `TaskManager` class:

  * `TaskManager(vector<vector<int>>& tasks)` initializes the task manager with a list of user-task-priority triples. Each element in the input list is of the form `[userId, taskId, priority]`, which adds a task to the specified user with the given priority.

  * `void add(int userId, int taskId, int priority)` adds a task with the specified `taskId` and `priority` to the user with `userId`. It is **guaranteed** that `taskId` does not _exist_ in the system.

  * `void edit(int taskId, int newPriority)` updates the priority of the existing `taskId` to `newPriority`. It is **guaranteed** that `taskId` _exists_ in the system.

  * `void rmv(int taskId)` removes the task identified by `taskId` from the system. It is **guaranteed** that `taskId` _exists_ in the system.

  * `int execTop()` executes the task with the **highest** priority across all users. If there are multiple tasks with the same **highest** priority, execute the one with the highest `taskId`. After executing, the****`taskId`**** is **removed** from the system. Return the `userId` associated with the executed task. If no tasks are available, return -1.




**Note** that a user may be assigned multiple tasks.

**Example 1:**

**Input:**  
["TaskManager", "add", "edit", "execTop", "rmv", "add", "execTop"]  
[[[[1, 101, 10], [2, 102, 20], [3, 103, 15]]], [4, 104, 5], [102, 8], [], [101], [5, 105, 15], []]

**Output:**  
[null, null, null, 3, null, null, 5] 

**Explanation**

TaskManager taskManager = new TaskManager([[1, 101, 10], [2, 102, 20], [3, 103, 15]]); // Initializes with three tasks for Users 1, 2, and 3.  
taskManager.add(4, 104, 5); // Adds task 104 with priority 5 for User 4.  
taskManager.edit(102, 8); // Updates priority of task 102 to 8.  
taskManager.execTop(); // return 3. Executes task 103 for User 3.  
taskManager.rmv(101); // Removes task 101 from the system.  
taskManager.add(5, 105, 15); // Adds task 105 with priority 15 for User 5.  
taskManager.execTop(); // return 5. Executes task 105 for User 5.

**Constraints:**

  * `1 <= tasks.length <= 10^5`
  * `0 <= userId <= 10^5`
  * `0 <= taskId <= 10^5`
  * `0 <= priority <= 10^9`
  * `0 <= newPriority <= 10^9`
  * At most `2 * 10^5` calls will be made in **total** to `add`, `edit`, `rmv`, and `execTop` methods.
  * The input is generated such that `taskId` will be valid.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3408_DesignTaskManager_Approach1.java`](./Solution3408_DesignTaskManager_Approach1.java)

```java
import java.util.*;

public class Solution3408_DesignTaskManager_Approach1 {
    class TaskManager {
    
        private Map<Integer, int[]> taskInfo;
        private PriorityQueue<int[]> heap;
    
        public TaskManager(List<List<Integer>> tasks) {
            taskInfo = new HashMap<>();
            heap = new PriorityQueue<>((a, b) -> {
                if (a[0] != b[0]) {
                    return b[0] - a[0];
                }
                return b[1] - a[1];
            });
    
            for (List<Integer> task : tasks) {
                int userId = task.get(0);
                int taskId = task.get(1);
                int priority = task.get(2);
                taskInfo.put(taskId, new int[] { priority, userId });
                heap.offer(new int[] { priority, taskId });
            }
        }
    
        public void add(int userId, int taskId, int priority) {
            taskInfo.put(taskId, new int[] { priority, userId });
            heap.offer(new int[] { priority, taskId });
        }
    
        public void edit(int taskId, int newPriority) {
            if (taskInfo.containsKey(taskId)) {
                taskInfo.get(taskId)[0] = newPriority;
                heap.offer(new int[] { newPriority, taskId });
            }
        }
    
        public void rmv(int taskId) {
            taskInfo.remove(taskId);
        }
    
        public int execTop() {
            while (!heap.isEmpty()) {
                int[] task = heap.poll();
                int priority = task[0];
                int taskId = task[1];
    
                if (
                    taskInfo.containsKey(taskId) &&
                    taskInfo.get(taskId)[0] == priority
                ) {
                    int userId = taskInfo.get(taskId)[1];
                    taskInfo.remove(taskId);
                    return userId;
                }
            }
            return -1;
        }
    }
}
```

### 💡 Approach 2: ✅Clean Explanation & Code [C++/Python/Java] — [`Solution3408_DesignTaskManager_Approach2.java`](./Solution3408_DesignTaskManager_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We need to design a Task Manager which can
1. **Assign** a task to a user
2. Give each task a **priority**
3. Allow us to **add**, **edit**, **remove** and **execute the top** priority task & remove it.
- We've used a priority queue here, so anyone **unfamiliar** with priority queues kindly go through this first : [All About Priority Queues or Heaps](https://leetcode.com/discuss/post/6533263/all-about-priority-queues-or-heaps-by-sa-3pd3/).
---
**💡 Intuition**

- Whenever we come across such `design` problems, our minds should instantly shift towards using `maps` if possible, well why..?
    - This is so because such problems usually ask for operations such as `remove`, `add`, `edit` which can be performed & tracked in $$O(1)$$ time in a map.
- As the tasks are supposed to be **stored and sorted** based on some `priority`, so using a **priority queue** would be optimal here as it would provide us a time complexity of $$O(log \ n)$$ for **inserting and maintaining order**.
- As said above, inorder to track the operations `add`, `remove`, `edit` & `execute`, we can simply use a **hashmap**.
---
**🚀 Approach →**

**1️⃣ Initialization**

- We're maintaing 3 things here, `tasks` the priority queue as discussed above, as well as `taskPriority` and `taskOwner` **maps** to perform the operations optimally.

---
**2️⃣ Add**

- We firstly add the task in our priority queue `tasks`, with keeping **priority as the first parameter**, so it gets stored in terms of **increasing priority**.
- We then map the `taskId` to its `priority` and `taskId` to its `userId`, these things will come in handy later.
---
**3️⃣ Edit**

- As we only need to update the priority of some element here, we simply add it with its **new priority** in the heap and update its priority in the `priority map`. (Why this works is later explained in the solution)
- We do not update the `taskOwner` map as the `userId` remains the same.
---
**4️⃣ Remove**

- We simply mark the task priority as `-1`, which is used to indicate that the task has been removed.
---
**5️⃣ Execute Top**

- Lastly for this operation, where we need to remove the task with the **maximum priority** and print its `userId`.
- Here what we do is that, we **keep popping the queue** until we find an element with valid priority, or an element which has its **priority marked as its current priority** in the `taskPriority` map.
- As soon as we find that, we return it.
- Here is an example for this loop :
- Say we push an element with `priority = 5` into the queue, and `taskId = 17`.

- Now let's say we want to **update the priority** of this `taskId` to `3`. So after we push it again into the queue using the `add` function and update its priority in the map, this is how our data looks like :

- So now when we check for the top of the priority queue, is its `priority = the priority mentioned in the map taskPriority`?
- Its not, so we continue popping the priority queue until this condition is satisfied (which is once for this example as the next element `{3, 17}` satisfies the condition).
---

**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/design-task-manager/solutions/7200885/)_

```java
import java.util.*;

public class Solution3408_DesignTaskManager_Approach2 {
    public void add(int userId, int taskId, int priority) {
        pq.add(new int[]{priority, taskId});
        taskPriority.put(taskId, priority);
        taskOwner.put(taskId, userId);
    }
}
```

### 💡 Approach 3: ✅Easy using Map and Priority || 100% beats🔥 — [`Solution3408_DesignTaskManager_Approach3.java`](./Solution3408_DesignTaskManager_Approach3.java)

#### 📝 Explanation

**Intuition**

We need a task management system where we can:
1. Add tasks with a priority to users.
2. Edit the priority of existing tasks.
3. Remove tasks.
4. Execute the highest-priority task (with ties broken by the taskId).

A straightforward approach is to use a PriorityQueue or a TreeMap for efficient access to the highest-priority task. However, both of these solutions have trade-offs when it comes to removing tasks or editing priorities. Therefore, a combination of TreeMap for priority-based sorting and **HashMap** for quick lookup can solve the problem efficiently.

**Approach**

1. Task Representation:->
* We'll define a Task class that stores userId, taskId, and priority. This class will implement the Comparable interface so that tasks can be sorted by priority (descending order) and by taskId (descending order) in case of ties.

2. Data Structures:->
* A TreeMap will be used to maintain tasks sorted by priority and taskId. This allows us to access the highest-priority task in O(logN) time.
* A HashMap will be used to quickly access a task by its taskId in constant time O(1).

3. Operations:
* add: Add a new task to both the TreeMap (for sorting) and HashMap (for quick lookup).
* edit: Change the priority of a task, requiring removal and re-insertion in the TreeMap.
* rmv: Remove a task from both the TreeMap and HashMap.
* execTop: Retrieve and remove the highest-priority task from the **TreeMap.

4. Edge Case Handling:
* Ensure that if there are no tasks, we return -1 when calling execTop.

**Complexity**

**Time complexity**

* Initialization (constructor):O(MlogM), where M is the number of tasks. Each insertion into the TreeMap takes O(logN) time, and there are M tasks to process.
* add: O(logN), where N is the number of tasks in the TreeMap because insertion requires balancing the tree.
* edit:O(logN), because removing a task and inserting it again in the TreeMap takes O(logN).
* rmv: O(logN), because removal from the TreeMap takes O(logN).
execTop: O(logN), because retrieving and removing the top element from the TreeMap takes O(logN).

**Space complexity**

O(N), where N is the number of tasks, because we are storing tasks in both the TreeMap and HashMap.

_Explanation source: [original post](https://leetcode.com/problems/design-task-manager/solutions/6230174/)_

```java
public class Solution3408_DesignTaskManager_Approach3 {
    import java.util.*;
    
    class TaskManager {
        private static class Task implements Comparable<Task> {
            int userId, taskId, priority;
    
            Task(int userId, int taskId, int priority) {
                this.userId = userId;
                this.taskId = taskId;
                this.priority = priority;
            }
    
            @Override
            public int compareTo(Task other) {
                if (this.priority != other.priority) {
                    return Integer.compare(other.priority, this.priority);
                }
                return Integer.compare(other.taskId, this.taskId);
            }
        }
    
        private final TreeMap<Task, Integer> sortedTasks;
        private final Map<Integer, Task> taskMap; 
    
        public TaskManager(List<List<Integer>> tasks) {
            sortedTasks = new TreeMap<>();
            taskMap = new HashMap<>();
    
            for (List<Integer> task : tasks) {
                int userId = task.get(0), taskId = task.get(1), priority = task.get(2);
                add(userId, taskId, priority);
            }
        }
    
        public void add(int userId, int taskId, int priority) {
            Task task = new Task(userId, taskId, priority);
            sortedTasks.put(task, userId);
            taskMap.put(taskId, task);
        }
    
        public void edit(int taskId, int newPriority) {
            Task task = taskMap.get(taskId);
            if (task != null) {
                sortedTasks.remove(task);
                task.priority = newPriority;
                sortedTasks.put(task, task.userId);
            }
        }
    
        public void rmv(int taskId) {
            Task task = taskMap.get(taskId);
            if (task != null) {
                sortedTasks.remove(task);
                taskMap.remove(taskId);
            }
        }
    
        public int execTop() {
            if (sortedTasks.isEmpty()) {
                return -1;
            }
            Task topTask = sortedTasks.firstKey();
            sortedTasks.remove(topTask);
            taskMap.remove(topTask.taskId);
            return topTask.userId;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3408_DesignTaskManager_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_3408_design_task_manager/java/Solution3408_DesignTaskManager_Approach1Test.java)
- [`Solution3408_DesignTaskManager_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_3408_design_task_manager/java/Solution3408_DesignTaskManager_Approach2Test.java)
- [`Solution3408_DesignTaskManager_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_3408_design_task_manager/java/Solution3408_DesignTaskManager_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
