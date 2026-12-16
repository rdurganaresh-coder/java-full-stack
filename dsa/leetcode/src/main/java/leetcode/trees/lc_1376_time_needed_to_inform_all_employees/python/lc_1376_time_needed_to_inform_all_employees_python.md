[← Back to Trees & Tries](../../README.md)

# 🧩 #1376 — Time Needed to Inform All Employees (Python)

## 📖 Problem Statement

A company has `n` employees with a unique ID for each employee from `0` to `n - 1`. The head of the company is the one with `headID`.

Each employee has one direct manager given in the `manager` array where `manager[i]` is the direct manager of the `i-th` employee, `manager[headID] = -1`. Also, it is guaranteed that the subordination relationships have a tree structure.

The head of the company wants to inform all the company employees of an urgent piece of news. He will inform his direct subordinates, and they will inform their subordinates, and so on until all employees know about the urgent news.

The `i-th` employee needs `informTime[i]` minutes to inform all of his direct subordinates (i.e., After informTime[i] minutes, all his direct subordinates can start spreading the news).

Return _the number of minutes_ needed to inform all the employees about the urgent news.

**Example 1:**
    
    
    **Input:** n = 1, headID = 0, manager = [-1], informTime = [0]
    **Output:** 0
    **Explanation:** The head of the company is the only employee in the company.
    

**Example 2:**

![](../java/images/lc_1376_time_needed_to_inform_all_employees_img1.png)
    
    
    **Input:** n = 6, headID = 2, manager = [2,2,-1,2,2,2], informTime = [0,0,1,0,0,0]
    **Output:** 1
    **Explanation:** The head of the company with id = 2 is the direct manager of all the employees in the company and needs 1 minute to inform them all.
    The tree structure of the employees in the company is shown.
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `0 <= headID < n`
  * `manager.length == n`
  * `0 <= manager[i] < n`
  * `manager[headID] == -1`
  * `informTime.length == n`
  * `0 <= informTime[i] <= 1000`
  * `informTime[i] == 0` if employee `i` has no subordinates.
  * It is **guaranteed** that all the employees can be informed.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1376_TimeNeededToInformAllEmployees_test.py`](../../../../../../test/python/trees/lc_1376_time_needed_to_inform_all_employees/Solution1376_TimeNeededToInformAllEmployees_test.py)

### 🐍 Python 1: BFS Solution Made Easy — [`Solution1376_TimeNeededToInformAllEmployees.py`](./Solution1376_TimeNeededToInformAllEmployees.py)

#### 📝 Explanation

**Intuition**

The intuition for the problem is that the maximum time to inform the employees is the maximum that it takes to any of the leaves. Thus, we can get to the leaves using either BFS or DFS.

**Approach**

1)  First, convert the tree into a list `manager_to_subordinates`, mapping each manager to its direct subordinates (without the headID).
2) Next, initialize a queue with the headID and initial total time to 0.
3) Finally, for each node, we update the `max_time` if it's higher and recursively add all the children to the queue with the current inform time.

**Complexity**

- Time complexity:
O(n) - we visit each child once

- Space complexity:
O(n) - all employees in the queue, and we store the manager to employees mapping

_Explanation source: [original post](https://leetcode.com/problems/time-needed-to-inform-all-employees/solutions/6305858/)_

```python
from collections import defaultdict, deque

class Solution1376_TimeNeededToInformAllEmployees:
    def numOfMinutes(self, n: int, headID: int, manager: List[int], informTime: List[int]) -> int:
        # convert list to graph with children
        manager_to_subordinates = defaultdict(list)
        for employee, manager_id in enumerate(manager):
            if employee != headID:
                manager_to_subordinates[manager_id].append(employee)

        # Step 2: Perform BFS
        queue = deque([(headID, 0)])  # (current_employee, time_taken_so_far)
        max_time = 0

        while queue:
            current, time_so_far = queue.popleft()
            # check if the sum is bigger (if we get to a leaf we skip the for loop)
            max_time = max(max_time, time_so_far)

            for child in manager_to_subordinates[current]:
                queue.append((child, time_so_far + informTime[current]))

        return max_time
```
