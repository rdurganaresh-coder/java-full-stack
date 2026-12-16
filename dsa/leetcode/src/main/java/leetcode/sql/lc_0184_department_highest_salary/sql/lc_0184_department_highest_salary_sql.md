<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #184 — Department Highest Salary

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#184** | 🟡 Medium | Database | [`Solution0184_DepartmentHighestSalary.sql`](./Solution0184_DepartmentHighestSalary.sql) | [Open Problem](https://leetcode.com/problems/department-highest-salary/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Employee`
    
    
    +--------------+---------+
    | Column Name  | Type    |
    +--------------+---------+
    | id           | int     |
    | name         | varchar |
    | salary       | int     |
    | departmentId | int     |
    +--------------+---------+
    id is the primary key (column with unique values) for this table.
    departmentId is a foreign key (reference columns) of the ID from the Department table.
    Each row of this table indicates the ID, name, and salary of an employee. It also contains the ID of their department.
    

Table: `Department`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | id          | int     |
    | name        | varchar |
    +-------------+---------+
    id is the primary key (column with unique values) for this table. It is guaranteed that department name is not NULL.
    Each row of this table indicates the ID of a department and its name.
    

Write a solution to find employees who have the highest salary in each of the departments.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Employee table:
    +----+-------+--------+--------------+
    | id | name  | salary | departmentId |
    +----+-------+--------+--------------+
    | 1  | Joe   | 70000  | 1            |
    | 2  | Jim   | 90000  | 1            |
    | 3  | Henry | 80000  | 2            |
    | 4  | Sam   | 60000  | 2            |
    | 5  | Max   | 90000  | 1            |
    +----+-------+--------+--------------+
    Department table:
    +----+-------+
    | id | name  |
    +----+-------+
    | 1  | IT    |
    | 2  | Sales |
    +----+-------+
    **Output:** 
    +------------+----------+--------+
    | Department | Employee | Salary |
    +------------+----------+--------+
    | IT         | Jim      | 90000  |
    | Sales      | Henry    | 80000  |
    | IT         | Max      | 90000  |
    +------------+----------+--------+
    **Explanation:** Max and Jim both have the highest salary in the IT department and Henry has the highest salary in the Sales department.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0184_DepartmentHighestSalary.sql`](./Solution0184_DepartmentHighestSalary.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Each department may have many employees, but only the one(s) with the highest salary should be selected. The key is filtering based on the maximum salary within each department.

**Approach**

- Join the `Employee` and `Department` tables using `departmentId`.
- For each employee, use a correlated subquery to check if their salary matches the max in their department.
- Filter only those who match.

**Complexity**

**Time Complexity:**
- \(O(n^2)\) — for each employee, a subquery scans their department.

**Space Complexity:**
- \(O(n)\) — temporary space used by the database engine.

_Explanation source: [original post](https://leetcode.com/problems/department-highest-salary/solutions/6626988/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
