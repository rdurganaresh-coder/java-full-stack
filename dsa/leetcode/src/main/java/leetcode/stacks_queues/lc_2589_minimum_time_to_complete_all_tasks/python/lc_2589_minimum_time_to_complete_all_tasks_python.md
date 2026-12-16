[← Back to Stacks & Queues](../../README.md)

# 🧩 #2589 — Minimum Time to Complete All Tasks (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2589_MinimumTimeToCompleteAllTasks_test.py`](../../../../../../test/python/stacks_queues/lc_2589_minimum_time_to_complete_all_tasks/Solution2589_MinimumTimeToCompleteAllTasks_test.py)

### 🐍 Python 1: Python Greedy | Explain in details, easy to understand — [`Solution2589_MinimumTimeToCompleteAllTasks.py`](./Solution2589_MinimumTimeToCompleteAllTasks.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
Firstly, we sort the tasks by end time (ascending). We create the $up\_time$ array to store whether the computer should be up ($1$) or down ($0$) at that time. The constraint here is that the `1 <= start_i, end_i <= 2000`.

Now, we iterate through the sorted $tasks$, for each $task_i$, we will check if there are any time slots (in the range $[start_i, end_i]$ inclusive) that the computer already up for processing previous tasks. If so, we can take advantage of those time slots to process the current task. That is the reason for the line of code:

And if the duration decrease to less than or equals to 0, it means we don't need any additional time slots that the computer has to be up to process this task. Actually, we can you the for loop and break as soon as possible when duration reach to $0$ to optimize the time taken for this code, but I just use $sum(up_time[start:end + 1])$ for more clean.

After checking, if the duration stills greater than $0$, we greedily run the computer in any time slots (from $end_i$ down to $start_i$) if that time slot still not been taken. The reason here is that we want these new taken time slots could be used by the next tasks as much as possible.

Finally, we can return $sum(up\_time)$, and that is total number of time slots we need the computer to be run.

**Complexity**

- Time complexity: $O(NlogN + N * K)$ where $N$ is the number of task and $K$ is the time range ($duration$) for each task. Actually we also need time to travel through the time slots for each tasks, but thanks to the constraints ($time <= 2000$), we can treat it at constant time.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(N)$ depends on sorting algorithm. Because the $up\_time$ always contain $2001$ elements.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-complete-all-tasks/solutions/6908374/)_

```python
class Solution2589_MinimumTimeToCompleteAllTasks:
    def findMinimumTime(self, tasks: List[List[int]]) -> int:
        up_time = [0] * 2001
        tasks.sort(key=lambda t: t[1])
        for task in tasks:
            start, end, duration = task
            duration -= sum(up_time[start:end + 1])
            if duration <= 0:
                continue
            for t in range(end, start - 1, -1):
                if up_time[t] == 1:
                    continue
                up_time[t] = 1
                duration -= 1
                if duration == 0:
                    break
        return sum(up_time)
```
