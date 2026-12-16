<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #690 — Employee Importance

### *Trees & Tries · Array, Hash Table, Tree, Depth-First Search, Breadth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#690** | 🟡 Medium | Array, Hash Table, Tree, Depth-First Search, Breadth-First Search | [`Solution0690_EmployeeImportance.java`](./Solution0690_EmployeeImportance.java) | [Open Problem](https://leetcode.com/problems/employee-importance/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a data structure of employee information, including the employee's unique ID, importance value, and direct subordinates' IDs.

You are given an array of employees `employees` where:

  * `employees[i].id` is the ID of the `i^th` employee.
  * `employees[i].importance` is the importance value of the `i^th` employee.
  * `employees[i].subordinates` is a list of the IDs of the direct subordinates of the `i^th` employee.



Given an integer `id` that represents an employee's ID, return _the**total** importance value of this employee and all their direct and indirect subordinates_.

**Example 1:**

![](./images/lc_0690_employee_importance_img1.jpg)
    
    
    **Input:** employees = [[1,5,[2,3]],[2,3,[]],[3,3,[]]], id = 1
    **Output:** 11
    **Explanation:** Employee 1 has an importance value of 5 and has two direct subordinates: employee 2 and employee 3.
    They both have an importance value of 3.
    Thus, the total importance value of employee 1 is 5 + 3 + 3 = 11.
    

**Example 2:**

![](./images/lc_0690_employee_importance_img2.jpg)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0690_EmployeeImportance.java`](./Solution0690_EmployeeImportance.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Its like a tree with many childs

**Approach**

<!-- Describe your approach to solving the problem. -->
Breadth first search

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n)

1. Map the id with the node as we will need the Node to perform the BFS.
2. Directly perform BFS/DFS and add the importance

**java solution Code**

**C++ solution Code**

_Explanation source: [original post](https://leetcode.com/problems/employee-importance/solutions/3031634/)_

```java
import java.util.*;

public class Solution0690_EmployeeImportance {
    Map<Integer, Employee> emap;
    public int getImportance(List<Employee> employees, int queryid) {
        emap = new HashMap();
        for (Employee e: employees) {
            emap.put(e.id, e);
        }
        return dfs(queryid);
    }
    public int dfs(int eid) {
        Employee employee = emap.get(eid);
        int ans = employee.importance;
        for (Integer subid: employee.subordinates) {
            ans += dfs(subid);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0690_EmployeeImportanceTest.java`](../../../../../../test/java/leetcode/trees/lc_0690_employee_importance/java/Solution0690_EmployeeImportanceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
