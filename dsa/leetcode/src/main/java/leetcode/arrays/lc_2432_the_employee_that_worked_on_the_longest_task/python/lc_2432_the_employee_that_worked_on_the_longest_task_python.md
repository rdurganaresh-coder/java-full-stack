[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2432 — The Employee That Worked on the Longest Task (Python)

## 📖 Problem Statement

There are `n` employees, each with a unique id from `0` to `n - 1`.

You are given a 2D integer array `logs` where `logs[i] = [id_i, leaveTime_i]` where:

  * `id_i` is the id of the employee that worked on the `i^th` task, and
  * `leaveTime_i` is the time at which the employee finished the `i^th` task. All the values `leaveTime_i` are **unique**.



Note that the `i^th` task starts the moment right after the `(i - 1)^th` task ends, and the `0^th` task starts at time `0`.

Return _the id of the employee that worked the task with the longest time._ If there is a tie between two or more employees, return _the**smallest** id among them_.

**Example 1:**
    
    
    **Input:** n = 10, logs = [[0,3],[2,5],[0,9],[1,15]]
    **Output:** 1
    **Explanation:** 
    Task 0 started at 0 and ended at 3 with 3 units of times.
    Task 1 started at 3 and ended at 5 with 2 units of times.
    Task 2 started at 5 and ended at 9 with 4 units of times.
    Task 3 started at 9 and ended at 15 with 6 units of times.
    The task with the longest time is task 3 and the employee with id 1 is the one that worked on it, so we return 1.
    

**Example 2:**
    
    
    **Input:** n = 26, logs = [[1,1],[3,7],[2,12],[7,17]]
    **Output:** 3
    **Explanation:** 
    Task 0 started at 0 and ended at 1 with 1 unit of times.
    Task 1 started at 1 and ended at 7 with 6 units of times.
    Task 2 started at 7 and ended at 12 with 5 units of times.
    Task 3 started at 12 and ended at 17 with 5 units of times.
    The tasks with the longest time is task 1. The employee that worked on it is 3, so we return 3.
    

**Example 3:**
    
    
    **Input:** n = 2, logs = [[0,10],[1,20]]
    **Output:** 0
    **Explanation:** 
    Task 0 started at 0 and ended at 10 with 10 units of times.
    Task 1 started at 10 and ended at 20 with 10 units of times.
    The tasks with the longest time are tasks 0 and 1. The employees that worked on them are 0 and 1, so we return the smallest id 0.
    

**Constraints:**

  * `2 <= n <= 500`
  * `1 <= logs.length <= 500`
  * `logs[i].length == 2`
  * `0 <= id_i <= n - 1`
  * `1 <= leaveTime_i <= 500`
  * `id_i != id_i+1`
  * `leaveTime_i` are sorted in a strictly increasing order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach1_test.py`](../../../../../../test/python/arrays/lc_2432_the_employee_that_worked_on_the_longest_task/Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach1_test.py) · [`Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach2_test.py`](../../../../../../test/python/arrays/lc_2432_the_employee_that_worked_on_the_longest_task/Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach2_test.py) · [`Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach3_test.py`](../../../../../../test/python/arrays/lc_2432_the_employee_that_worked_on_the_longest_task/Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach3_test.py)

### 🐍 Python 1: Python Elegant & Short | No indexes | 99.32% faster — [`Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach1.py`](./Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach1.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/the-employee-that-worked-on-the-longest-task/solutions/2693491/)_

```python
class Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach1:
    def hardestWorker(self, n: int, logs: list[list[int]]) -> int:
        best_id = best_time = 0
        start = 0

        for emp_id, end in logs:
            time = end - start

            if time > best_time or (time == best_time and best_id > emp_id):
                best_id = emp_id
                best_time = time

            start = end

        return best_id
```

### 🐍 Python 2: 2432. The Employee That Worked on the Lo..., Time complexity: O(N), Space complexity: O(1) — [`Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach2.py`](./Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/the-employee-that-worked-on-the-longest-task/solutions/6171962/)_

```python
class Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach2:
    def hardestWorker(self, n: int, logs):
        len_logs = len(logs)

        max_duration = None
        employee_with_max_duration = None
        i = 0
        while (i < len_logs):
            if (i == 0):
                start_time = 0
                end_time = logs[i][1]
            else:
                start_time = logs[i-1][1]
                end_time = logs[i][1]
            if (max_duration is None or end_time - start_time >= max_duration):
                employee_with_max_duration = min(employee_with_max_duration, logs[i][0]) if max_duration == end_time - start_time else logs[i][0]
                max_duration = end_time - start_time
            i += 1

        return employee_with_max_duration
```

### 🐍 Python 3: Simple Math — [`Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach3.py`](./Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach3.py)

#### 📝 Explanation

**Complexity**

- Time complexity:
$$O(n)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/the-employee-that-worked-on-the-longest-task/solutions/7391803/)_

```python
class Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach3:
    def hardestWorker(self, _: int, logs: List[List[int]]) -> int:
        res = logs[0]  # [id, duration]
        for i in range(1, len(logs)):
            d = logs[i][1] - logs[i - 1][1]
            if d > res[1] or d == res[1] and logs[i][0] < res[0]:
                res = [logs[i][0], d]
        return res[0]
```
