[← Back to Stacks & Queues](../../README.md)

# 🧩 #2071 — Maximum Number of Tasks You Can Assign (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_2071_maximum_number_of_tasks_you_can_assign/Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1_test.py) · [`Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_2071_maximum_number_of_tasks_you_can_assign/Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2_test.py) · [`Solution2071_MaximumNumberOfTasksYouCanAssign_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_2071_maximum_number_of_tasks_you_can_assign/Solution2071_MaximumNumberOfTasksYouCanAssign_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1.py`](./Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1.py)

```python
from sortedcontainers import SortedList


class Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1:
    def maxTaskAssign(
        self, tasks: List[int], workers: List[int], pills: int, strength: int
    ) -> int:
        n, m = len(tasks), len(workers)
        tasks.sort()
        workers.sort()

        def check(mid: int) -> bool:
            p = pills
            # Ordered set of workers
            ws = SortedList(workers[m - mid :])
            # Enumerate each task from largest to smallest
            for i in range(mid - 1, -1, -1):
                # If the largest element in the ordered set is greater than or equal to tasks[i]
                if ws[-1] >= tasks[i]:
                    ws.pop()
                else:
                    if p == 0:
                        return False
                    rep = ws.bisect_left(tasks[i] - strength)
                    if rep == len(ws):
                        return False
                    p -= 1
                    ws.pop(rep)
            return True

        left, right, ans = 1, min(m, n), 0
        while left <= right:
            mid = (left + right) // 2
            if check(mid):
                ans = mid
                left = mid + 1
            else:
                right = mid - 1

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2.py`](./Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2.py)

```python
from sortedcontainers import SortedList


class Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2:
    def maxTaskAssign(
        self, tasks: List[int], workers: List[int], pills: int, strength: int
    ) -> int:
        n, m = len(tasks), len(workers)
        tasks.sort()
        workers.sort()

        def check(mid: int) -> bool:
            p = pills
            ws = deque()
            ptr = m - 1
            # Enumerate each task from largest to smallest
            for i in range(mid - 1, -1, -1):
                while ptr >= m - mid and workers[ptr] + strength >= tasks[i]:
                    ws.appendleft(workers[ptr])
                    ptr -= 1
                if not ws:
                    return False
                # If the largest element in the deque is greater than or equal to tasks[i]
                elif ws[-1] >= tasks[i]:
                    ws.pop()
                else:
                    if p == 0:
                        return False
                    p -= 1
                    ws.popleft()
            return True

        left, right, ans = 1, min(m, n), 0
        while left <= right:
            mid = (left + right) // 2
            if check(mid):
                ans = mid
                left = mid + 1
            else:
                right = mid - 1

        return ans
```

### 🐍 Python 3: ⚡Beats 100% 🌐 || 🧠💪 Maximize Task Assignments with Pills and Strength Boosts 💊📋 — [`Solution2071_MaximumNumberOfTasksYouCanAssign_Approach3.py`](./Solution2071_MaximumNumberOfTasksYouCanAssign_Approach3.py)

#### 📝 Explanation

**🧠 Intuition**

The key is to figure out the **maximum number of tasks** that can be assigned with the available number of pills.
Tasks have difficulty, workers have strength, and pills can boost strength temporarily.
This naturally leads to **binary search** — test how many tasks we can assign and adjust accordingly.

---

**🔍 Approach**

1. **Sort** both `tasks` and `workers` in ascending order.
2. Use **binary search** to find the maximum `mid` number of tasks that can be completed.
3. For each `mid`, check if it is possible to assign `mid` tasks using a helper function `canAssign()`.
4. Inside `canAssign()`:
   - Try to assign from the hardest task down.
   - First, try a worker without a pill.
   - If not strong enough, try boosting weaker workers with a pill using a deque.
   - If none can do the task, return false.
5. Continue until the optimal number of tasks is found.

---

**📊 Complexity**

- **Time complexity:** $$O(n \log n + m \log m + \log(\min(n,m)) \cdot (n + m))$$
  - Sorting takes $$O(n \log n + m \log m)$$
  - Binary search runs $$\log(\min(n,m))$$ times with each check costing $$O(n + m)$$

- **Space complexity:** $$O(n + m)$$
  Due to auxiliary data structures like deque and sorting.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-tasks-you-can-assign/solutions/6703789/)_

```python
from collections import deque

class Solution2071_MaximumNumberOfTasksYouCanAssign_Approach3:
    def maxTaskAssign(self, tasks, workers, pills, strength):
        tasks.sort()
        workers.sort()

        def can_assign(mid):
            boosted = deque()
            w = len(workers) - 1
            free_pills = pills

            for t in reversed(tasks[:mid]):
                if boosted and boosted[0] >= t:
                    boosted.popleft()
                elif w >= 0 and workers[w] >= t:
                    w -= 1
                else:
                    while w >= 0 and workers[w] + strength >= t:
                        boosted.append(workers[w])
                        w -= 1
                    if not boosted or free_pills == 0:
                        return False
                    boosted.pop()
                    free_pills -= 1
            return True

        low, high = 0, min(len(tasks), len(workers))
        while low < high:
            mid = (low + high + 1) // 2
            if can_assign(mid):
                low = mid
            else:
                high = mid - 1
        return low
```
