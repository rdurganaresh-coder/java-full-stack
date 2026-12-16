<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1965 — Employees With Missing Information

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1965** | 🟢 Easy | Database | [`Solution1965_EmployeesWithMissingInformation.sql`](./Solution1965_EmployeesWithMissingInformation.sql) | [Open Problem](https://leetcode.com/problems/employees-with-missing-information/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Employees`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | employee_id | int     |
    | name        | varchar |
    +-------------+---------+
    employee_id is the column with unique values for this table.
    Each row of this table indicates the name of the employee whose ID is employee_id.
    

Table: `Salaries`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | employee_id | int     |
    | salary      | int     |
    +-------------+---------+
    employee_id is the column with unique values for this table.
    Each row of this table indicates the salary of the employee whose ID is employee_id.
    

Write a solution to report the IDs of all the employees with **missing information**. The information of an employee is missing if:

  * The employee's **name** is missing, or
  * The employee's **salary** is missing.



Return the result table ordered by `employee_id` **in ascending order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Employees table:
    +-------------+----------+
    | employee_id | name     |
    +-------------+----------+
    | 2           | Crew     |
    | 4           | Haven    |
    | 5           | Kristian |
    +-------------+----------+
    Salaries table:
    +-------------+--------+
    | employee_id | salary |
    +-------------+--------+
    | 5           | 76071  |
    | 1           | 22517  |
    | 4           | 63539  |
    +-------------+--------+
    **Output:** 
    +-------------+
    | employee_id |
    +-------------+
    | 1           |
    | 2           |
    +-------------+
    **Explanation:** 
    Employees 1, 2, 4, and 5 are working at this company.
    The name of employee 1 is missing.
    The salary of employee 2 is missing.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution1965_EmployeesWithMissingInformation.sql`](./Solution1965_EmployeesWithMissingInformation.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

* There is no natively implemented Outer Join in MySQL.
* But we can implement **OUTER JOIN** in MySQL by taking a LEFT JOIN and RIGHT JOIN union.
* If column names of two tables are identical, we can use the USING clause instead of the ON clause.
```
SELECT T.employee_id
FROM
  (SELECT * FROM Employees LEFT JOIN Salaries USING(employee_id)
   UNION
   SELECT * FROM Employees RIGHT JOIN Salaries USING(employee_id))
AS T
WHERE T.salary IS NULL OR T.name IS NULL
ORDER BY employee_id;

_Explanation source: [original post](https://leetcode.com/problems/employees-with-missing-information/solutions/1946042/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
