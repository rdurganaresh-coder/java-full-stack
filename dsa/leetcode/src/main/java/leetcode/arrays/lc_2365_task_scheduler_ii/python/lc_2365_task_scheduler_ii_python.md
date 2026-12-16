[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2365 — Task Scheduler II (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of positive integers `tasks`, representing tasks that need to be completed **in order** , where `tasks[i]` represents the **type** of the `i^th` task.

You are also given a positive integer `space`, which represents the **minimum** number of days that must pass **after** the completion of a task before another task of the **same** type can be performed.

Each day, until all tasks have been completed, you must either:

  * Complete the next task from `tasks`, or
  * Take a break.



Return _the**minimum** number of days needed to complete all tasks_.

**Example 1:**
    
    
    **Input:** tasks = [1,2,1,2,3,1], space = 3
    **Output:** 9
    **Explanation:**
    One way to complete all tasks in 9 days is as follows:
    Day 1: Complete the 0th task.
    Day 2: Complete the 1st task.
    Day 3: Take a break.
    Day 4: Take a break.
    Day 5: Complete the 2nd task.
    Day 6: Complete the 3rd task.
    Day 7: Take a break.
    Day 8: Complete the 4th task.
    Day 9: Complete the 5th task.
    It can be shown that the tasks cannot be completed in less than 9 days.
    

**Example 2:**
    
    
    **Input:** tasks = [5,8,8,5], space = 2
    **Output:** 6
    **Explanation:**
    One way to complete all tasks in 6 days is as follows:
    Day 1: Complete the 0th task.
    Day 2: Complete the 1st task.
    Day 3: Take a break.
    Day 4: Take a break.
    Day 5: Complete the 2nd task.
    Day 6: Complete the 3rd task.
    It can be shown that the tasks cannot be completed in less than 6 days.
    

**Constraints:**

  * `1 <= tasks.length <= 10^5`
  * `1 <= tasks[i] <= 10^9`
  * `1 <= space <= tasks.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2365_TaskSchedulerIi_test.py`](../../../../../../test/python/arrays/lc_2365_task_scheduler_ii/Solution2365_TaskSchedulerIi_test.py)

### 🐍 Python 1: Easy Peasy solution | Beginner | Must have a look | Python — [`Solution2365_TaskSchedulerIi.py`](./Solution2365_TaskSchedulerIi.py)

```python
from collections import defaultdict
class Solution2365_TaskSchedulerIi:
    def taskSchedulerII(self, tasks: List[int], n: int) -> int:
        i=0
        time = 0
        mp = defaultdict(int)
        while i<len(tasks):
            # if len(mp)==0 or ans>=mp[tasks[i]] or tasks[i] not in mp:
            #     mp[tasks[i]]=ans+n+1
            #     i+=1
            # ans+=1
            if tasks[i] in mp and time<mp[tasks[i]]:
                time = mp[tasks[i]]
            time+=1
            mp[tasks[i]] = time+n
            i+=1
        return time
```
