[← Back to Dynamic Programming](../../README.md)

# 🧩 #1986 — Minimum Number of Work Sessions to Finish the Tasks (Python)

## 📖 Problem Statement

There are `n` tasks assigned to you. The task times are represented as an integer array `tasks` of length `n`, where the `i^th` task takes `tasks[i]` hours to finish. A **work session** is when you work for **at most** `sessionTime` consecutive hours and then take a break.

You should finish the given tasks in a way that satisfies the following conditions:

  * If you start a task in a work session, you must complete it in the **same** work session.
  * You can start a new task **immediately** after finishing the previous one.
  * You may complete the tasks in **any order**.



Given `tasks` and `sessionTime`, return _the**minimum** number of **work sessions** needed to finish all the tasks following the conditions above._

The tests are generated such that `sessionTime` is **greater** than or **equal** to the **maximum** element in `tasks[i]`.

**Example 1:**
    
    
    **Input:** tasks = [1,2,3], sessionTime = 3
    **Output:** 2
    **Explanation:** You can finish the tasks in two work sessions.
    - First work session: finish the first and the second tasks in 1 + 2 = 3 hours.
    - Second work session: finish the third task in 3 hours.
    

**Example 2:**
    
    
    **Input:** tasks = [3,1,3,1,1], sessionTime = 8
    **Output:** 2
    **Explanation:** You can finish the tasks in two work sessions.
    - First work session: finish all the tasks except the last one in 3 + 1 + 3 + 1 = 8 hours.
    - Second work session: finish the last task in 1 hour.
    

**Example 3:**
    
    
    **Input:** tasks = [1,2,3,4,5], sessionTime = 15
    **Output:** 1
    **Explanation:** You can finish all the tasks in one work session.
    

**Constraints:**

  * `n == tasks.length`
  * `1 <= n <= 14`
  * `1 <= tasks[i] <= 10`
  * `max(tasks[i]) <= sessionTime <= 15`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks_test.py`](../../../../../../test/python/dp/lc_1986_minimum_number_of_work_sessions_to_finish_the_tasks/Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks_test.py)

### 🐍 Python 1: Python3: Backtracking + Binary Search — [`Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks.py`](./Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks.py)

#### 📝 Explanation

**Backtracking + Binary Search**

Might not be as efficient as some of the bitmasking solutions, but this one is pretty easy to understand.

Some similar questions to look at for developing intuition:
- https://leetcode.com/problems/partition-to-k-equal-sum-subsets/$0 (the feasibility check here is very similar to the solution of this Q)
- https://leetcode.com/problems/split-array-largest-sum/description/
- https://leetcode.com/problems/matchsticks-to-square/description/

If you can do this, try out this recent Google interview Q:

And it's follow up:

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-work-sessions-to-finish-the-tasks/solutions/8396332/)_

```python
class Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks:
    def minSessions(self, tasks: List[int], sessionTime: int) -> int:
        # feasibility:
        # for T tasks, can we fit them in N sessions?
        # partition array s.t. max sum is T.

        tasks.sort(reverse=True)

        def feasibility(N):
            sessions = [0] * N

            def dfs(i):
                if max(sessions) > sessionTime:
                    return False
                if i == len(tasks):
                    return True

                for s in range(N):
                    sessions[s] += tasks[i]

                    if dfs(i+1):
                        return True

                    sessions[s] -= tasks[i]
                    if sessions[s] == 0:
                        return False

                return False

            return dfs(0)

        lo = 1 # all tasks fit in 1 session
        hi = len(tasks) # each task takes 1 session
        res = hi

        while lo <= hi:
            mid = (lo + hi) // 2

            if feasibility(mid):
                res = mid
                hi = mid-1
            else:
                lo = mid + 1

        return res
```
