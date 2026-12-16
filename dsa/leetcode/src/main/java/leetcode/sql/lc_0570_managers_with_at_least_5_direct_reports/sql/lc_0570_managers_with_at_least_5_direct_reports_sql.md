<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #570 — Managers with at Least 5 Direct Reports

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#570** | 🟡 Medium | Database | [`Solution0570_ManagersWithAtLeast5DirectReports.sql`](./Solution0570_ManagersWithAtLeast5DirectReports.sql) | [Open Problem](https://leetcode.com/problems/managers-with-at-least-5-direct-reports/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Employee`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | id          | int     |
    | name        | varchar |
    | department  | varchar |
    | managerId   | int     |
    +-------------+---------+
    id is the primary key (column with unique values) for this table.
    Each row of this table indicates the name of an employee, their department, and the id of their manager.
    If managerId is null, then the employee does not have a manager.
    No employee will be the manager of themself.
    

Write a solution to find managers with at least **five direct reports**.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Employee table:
    +-----+-------+------------+-----------+
    | id  | name  | department | managerId |
    +-----+-------+------------+-----------+
    | 101 | John  | A          | null      |
    | 102 | Dan   | A          | 101       |
    | 103 | James | A          | 101       |
    | 104 | Amy   | A          | 101       |
    | 105 | Anne  | A          | 101       |
    | 106 | Ron   | B          | 101       |
    +-----+-------+------------+-----------+
    **Output:** 
    +------+
    | name |
    +------+
    | John |
    +------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0570_ManagersWithAtLeast5DirectReports.sql`](./Solution0570_ManagersWithAtLeast5DirectReports.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

**We need to find managers with at least five direct reports, which can be done by counting the number of employees who have a particular manager**.

*There might be several approaches to solve this problem, but the logic behind all is similar *

**Hello, fellow LeetCode enthusiasts,**

*I\'ve provided a solution to the problem  (570. Managers with at Least 5 Direct Reports) above.
If you find it useful or informative,
I kindly request your support.

_Explanation source: [original post](https://leetcode.com/problems/managers-with-at-least-5-direct-reports/solutions/4177373/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
