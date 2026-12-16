[← Back to Trees & Tries](../../README.md)

# 🧩 #690 — Employee Importance (Python)

## 📖 Problem Statement

You have a data structure of employee information, including the employee's unique ID, importance value, and direct subordinates' IDs.

You are given an array of employees `employees` where:

  * `employees[i].id` is the ID of the `i^th` employee.
  * `employees[i].importance` is the importance value of the `i^th` employee.
  * `employees[i].subordinates` is a list of the IDs of the direct subordinates of the `i^th` employee.



Given an integer `id` that represents an employee's ID, return _the**total** importance value of this employee and all their direct and indirect subordinates_.

**Example 1:**

![](../java/images/lc_0690_employee_importance_img1.jpg)
    
    
    **Input:** employees = [[1,5,[2,3]],[2,3,[]],[3,3,[]]], id = 1
    **Output:** 11
    **Explanation:** Employee 1 has an importance value of 5 and has two direct subordinates: employee 2 and employee 3.
    They both have an importance value of 3.
    Thus, the total importance value of employee 1 is 5 + 3 + 3 = 11.
    

**Example 2:**

![](../java/images/lc_0690_employee_importance_img2.jpg)
    
    
    **Input:** employees = [[1,2,[5]],[5,-3,[]]], id = 5
    **Output:** -3
    **Explanation:** Employee 5 has an importance value of -3 and has no direct subordinates.
    Thus, the total importance value of employee 5 is -3.
    

**Constraints:**

  * `1 <= employees.length <= 2000`
  * `1 <= employees[i].id <= 2000`
  * All `employees[i].id` are **unique**.
  * `-100 <= employees[i].importance <= 100`
  * One employee has at most one direct leader and may have several subordinates.
  * The IDs in `employees[i].subordinates` are valid IDs.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0690_EmployeeImportance_Approach1_test.py`](../../../../../../test/python/trees/lc_0690_employee_importance/Solution0690_EmployeeImportance_Approach1_test.py) · [`Solution0690_EmployeeImportance_Approach2_test.py`](../../../../../../test/python/trees/lc_0690_employee_importance/Solution0690_EmployeeImportance_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0690_EmployeeImportance_Approach1.py`](./Solution0690_EmployeeImportance_Approach1.py)

```python
class Solution0690_EmployeeImportance_Approach1(object):
    def getImportance(self, employees, query_id):
        emap = {e.id: e for e in employees}
        def dfs(eid):
            employee = emap[eid]
            return (employee.importance +
                    sum(dfs(eid) for eid in employee.subordinates))
        return dfs(query_id)
```

### 🐍 Python 2: Python 🔥 || BFS Traversal 🧠 || HashMap Lookup 😊 || Beginner Friendly ⛳️ — [`Solution0690_EmployeeImportance_Approach2.py`](./Solution0690_EmployeeImportance_Approach2.py)

#### 📝 Explanation

**👨‍💼 Employee Importance**

---

**💡 Intuition**

Each employee has:

* `id`
* `importance`
* list of `subordinates`

To calculate the **total importance**, we must include:

* The employee’s own importance
* Importance of all **direct and indirect subordinates**

This forms a **hierarchical structure (like a tree/graph)**.

So the idea is:

1. Quickly access employees using their `id`.
2. Traverse all subordinates using **BFS** and accumulate importance.

---

**🚀 Approach**

1. Create a dictionary mapping:

   This allows **O(1) lookup**.

2. Start a **queue** with the given employee `id`.

3. While the queue is not empty:

   * Pop an employee id
   * Add its importance to total
   * Push all its subordinates into the queue

4. Continue until all subordinates are processed.

5. Return the total importance.

---

**⏱️ Complexity**

* **Time Complexity:**

  O(n)

  (Each employee is visited once)

* **Space Complexity:**

  O(n)

  (Dictionary + queue storage)

---

**🧠 Code (Python)**

---

**⭐ Why This Is Good**

✔ Efficient employee lookup using hashmap
✔ Simple BFS traversal
✔ Handles direct and indirect subordinates
✔ Very interview-friendly pattern

---

_Explanation source: [original post](https://leetcode.com/problems/employee-importance/solutions/7626664/)_

```python
class Solution0690_EmployeeImportance_Approach2(object):
    def getImportance(self, employees, id):

        # Map employee id to employee object
        emp_map = {emp.id: emp for emp in employees}

        queue = [id]
        total = 0

        while queue:
            emp_id = queue.pop(0)
            emp = emp_map[emp_id]

            total += emp.importance

            for sub in emp.subordinates:
                queue.append(sub)

        return total
```
