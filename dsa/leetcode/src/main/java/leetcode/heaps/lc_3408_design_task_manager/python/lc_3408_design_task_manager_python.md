[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #3408 — Design Task Manager (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3408_DesignTaskManager_Approach1_test.py`](../../../../../../test/python/heaps/lc_3408_design_task_manager/Solution3408_DesignTaskManager_Approach1_test.py) · [`Solution3408_DesignTaskManager_Approach2_test.py`](../../../../../../test/python/heaps/lc_3408_design_task_manager/Solution3408_DesignTaskManager_Approach2_test.py) · [`Solution3408_DesignTaskManager_Approach3_test.py`](../../../../../../test/python/heaps/lc_3408_design_task_manager/Solution3408_DesignTaskManager_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3408_DesignTaskManager_Approach1.py`](./Solution3408_DesignTaskManager_Approach1.py)

```python
class TaskManager:

    def __init__(self, tasks: List[List[int]]):
        self.taskInfo = {}
        self.heap = []
        for userId, taskId, priority in tasks:
            self.taskInfo[taskId] = [priority, userId]
            heappush(self.heap, [-priority, -taskId])

    def add(self, userId: int, taskId: int, priority: int) -> None:
        self.taskInfo[taskId] = [priority, userId]
        heappush(self.heap, [-priority, -taskId])

    def edit(self, taskId: int, newPriority: int) -> None:
        self.taskInfo[taskId][0] = newPriority
        heappush(self.heap, [-newPriority, -taskId])

    def rmv(self, taskId: int) -> None:
        self.taskInfo.pop(taskId)

    def execTop(self) -> int:
        while self.heap:
            priority, taskId = heappop(self.heap)
            priority, taskId = -priority, -taskId
            if priority == self.taskInfo.get(taskId, [-1, -1])[0]:
                return self.taskInfo.pop(taskId)[1]
        return -1
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution3408_DesignTaskManager_Approach2.py`](./Solution3408_DesignTaskManager_Approach2.py)

#### 📝 Explanation

----
-----

---

**Intuition**

We need a system that can:

1. Insert new tasks with `(userId, taskId, priority)`.
2. Edit an existing task’s priority.
3. Remove a task.
4. Always execute the task with the **highest priority**, breaking ties by **larger taskId**.

Since tasks can be updated or removed, we must handle **lazy deletions** — meaning outdated or removed tasks may still sit inside the priority queue but are ignored during execution.

---

**Approach**

1. Use a **priority queue** to always fetch the task with:

   * Higher priority first.
   * If same priority, larger taskId first.
2. Maintain a **map of taskId → Manager** (latest version of each task).

   * When editing, insert a new task version into the queue and update the map.
   * When removing, delete from the map only (lazy deletion).
3. During execution (`execTop`):

   * Pop from the queue until finding a valid task (exists in map and priority matches latest).
   * Remove it from the map and return its `userId`.
   * If none valid, return `-1`.

---

**Complexity**

* **Time Complexity:**

  * Insert/edit/remove: $O(\log n)$ due to heap operations.
  * Execute: amortized $O(\log n)$ (may skip outdated entries).
* **Space Complexity:**

  * $O(n)$ for map and priority queue.

---

_Explanation source: [original post](https://leetcode.com/problems/design-task-manager/solutions/7201572/)_

```python
import heapq

class Manager:
    def __init__(self, userId, taskId, priority):
        self.userId = userId
        self.taskId = taskId
        self.priority = priority

    def __lt__(self, other):
        if self.priority == other.priority:
            return self.taskId > other.taskId  # higher taskId wins
        return self.priority > other.priority  # higher priority wins


class TaskManager:
    def __init__(self, tasks):
        self.heap = []
        self.record = {}  # taskId -> Manager
        for userId, taskId, priority in tasks:
            m = Manager(userId, taskId, priority)
            heapq.heappush(self.heap, m)
            self.record[taskId] = m

    def add(self, userId, taskId, priority):
        m = Manager(userId, taskId, priority)
        heapq.heappush(self.heap, m)
        self.record[taskId] = m

    def edit(self, taskId, newPriority):
        if taskId not in self.record:
            return
        old = self.record[taskId]
        updated = Manager(old.userId, taskId, newPriority)
        heapq.heappush(self.heap, updated)
        self.record[taskId] = updated

    def rmv(self, taskId):
        if taskId in self.record:
            del self.record[taskId]  # lazy delete

    def execTop(self):
        while self.heap:
            top = heapq.heappop(self.heap)
            latest = self.record.get(top.taskId)
            if latest is None:
                continue  # removed
            if latest.priority != top.priority:
                continue  # outdated
            del self.record[top.taskId]
            return top.userId
        return -1
```

### 🐍 Python 3: ✅✅Easy to Understand Solution || Using HashMaps + PQ || C++ || Java || Python — [`Solution3408_DesignTaskManager_Approach3.py`](./Solution3408_DesignTaskManager_Approach3.py)

#### 📝 Explanation

**Intuition**

The problem requires us to design a `TaskManager` that can efficiently handle tasks with priorities and associated users.
We need to support adding, editing, removing, and executing the highest priority task.

A `map` is used to store task information (`taskId -> {userId, priority}`), and a `set` is used to maintain tasks ordered by `(priority, taskId)` so we can quickly access the highest priority.

**Approach**

- Use a `map<int, pair<int, int>>` (`mp`) to keep track of tasks by their `taskId`. This allows quick lookup and updates.
- Use a `set<pair<int, int>>` (`st`) to maintain ordering of tasks by `(priority, taskId)`. Since `set` keeps elements sorted, the last element will always represent the task with the highest priority (and if tie, smallest `taskId`).
- `add`: Insert into both `map` and `set`.
- `edit`: Remove the old `(priority, taskId)` from `set`, update priority in `map`, then re-insert into `set`.
- `rmv`: Remove task from both `map` and `set`.
- `execTop`: Extract the last element in the `set` (highest priority), return its `userId`, and remove it from both `map` and `set`.

**Complexity**

- **Time complexity:**
  - Each operation (`add`, `edit`, `rmv`, `execTop`) involves `set`/`map` insert, erase, or find → **O(log n)**.
- **Space complexity:**
  - We store each task once in `map` and once in `set` → **O(n)**.

_Explanation source: [original post](https://leetcode.com/problems/design-task-manager/solutions/7201104/)_

```python
import bisect

class TaskManager:
    def __init__(self, tasks):
        self.mp = {}  # taskId -> (userId, priority)
        self.st = []  # sorted list of (priority, taskId)

        for userId, taskId, priority in tasks:
            self.mp[taskId] = (userId, priority)
            bisect.insort(self.st, (priority, taskId))

    def add(self, userId, taskId, priority):
        self.mp[taskId] = (userId, priority)
        bisect.insort(self.st, (priority, taskId))

    def edit(self, taskId, newPriority):
        userId, oldPriority = self.mp[taskId]
        idx = bisect.bisect_left(self.st, (oldPriority, taskId))
        self.st.pop(idx)
        self.mp[taskId] = (userId, newPriority)
        bisect.insort(self.st, (newPriority, taskId))

    def rmv(self, taskId):
        userId, priority = self.mp[taskId]
        idx = bisect.bisect_left(self.st, (priority, taskId))
        self.st.pop(idx)
        del self.mp[taskId]

    def execTop(self):
        if not self.mp:
            return -1
        priority, taskId = self.st.pop()  # highest priority
        userId, _ = self.mp[taskId]
        del self.mp[taskId]
        return userId
```
