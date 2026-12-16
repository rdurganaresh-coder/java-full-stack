<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1731 — The Number of Employees Which Report to Each Employee

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1731** | 🟢 Easy | Database | [`Solution1731_TheNumberOfEmployeesWhichReportToEachEmployee.sql`](./Solution1731_TheNumberOfEmployeesWhichReportToEachEmployee.sql) | [Open Problem](https://leetcode.com/problems/the-number-of-employees-which-report-to-each-employee/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Employees`
    
    
    +-------------+----------+
    | Column Name | Type     |
    +-------------+----------+
    | employee_id | int      |
    | name        | varchar  |
    | reports_to  | int      |
    | age         | int      |
    +-------------+----------+
    employee_id is the column with unique values for this table.
    This table contains information about the employees and the id of the manager they report to. Some employees do not report to anyone (reports_to is null). 
    

For this problem, we will consider a **manager** an employee who has at least 1 other employee reporting to them.

Write a solution to report the ids and the names of all **managers** , the number of employees who report **directly** to them, and the average age of the reports rounded to the nearest integer.

Return the result table ordered by `employee_id`.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Employees table:
    +-------------+---------+------------+-----+
    | employee_id | name    | reports_to | age |
    +-------------+---------+------------+-----+
    | 9           | Hercy   | null       | 43  |
    | 6           | Alice   | 9          | 41  |
    | 4           | Bob     | 9          | 36  |
    | 2           | Winston | null       | 37  |
    +-------------+---------+------------+-----+
    **Output:** 
    +-------------+-------+---------------+-------------+
    | employee_id | name  | reports_count | average_age |
    +-------------+-------+---------------+-------------+
    | 9           | Hercy | 2             | 39          |
    +-------------+-------+---------------+-------------+
    **Explanation:** Hercy has 2 people report directly to him, Alice and Bob. Their average age is (41+36)/2 = 38.5, which is 39 after rounding it to the nearest integer.
    

**Example 2:**
    
    
    **Input:** 
    Employees table:
    +-------------+---------+------------+-----+ 
    | employee_id | name    | reports_to | age |
    |-------------|---------|------------|-----|
    | 1           | Michael | null       | 45  |
    | 2           | Alice   | 1          | 38  |
    | 3           | Bob     | 1          | 42  |
    | 4           | Charlie | 2          | 34  |
    | 5           | David   | 2          | 40  |
    | 6           | Eve     | 3          | 37  |
    | 7           | Frank   | null       | 50  |
    | 8           | Grace   | null       | 48  |
    +-------------+---------+------------+-----+ 
    **Output:** 
    +-------------+---------+---------------+-------------+
    | employee_id | name    | reports_count | average_age |
    | ----------- | ------- | ------------- | ----------- |
    | 1           | Michael | 2             | 40          |
    | 2           | Alice   | 2             | 37          |
    | 3           | Bob     | 1             | 37          |
    +-------------+---------+---------------+-------------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution1731_TheNumberOfEmployeesWhichReportToEachEmployee.sql`](./Solution1731_TheNumberOfEmployeesWhichReportToEachEmployee.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

- We need to find managers (employees who have others reporting to them) and calculate:
 1. Number of direct reports
 2. Average age of their direct reports (rounded to nearest integer)
- This requires a self-join to connect managers with their reports

**Approach**

 1. Self-join the Employees table to connect managers with their direct reports
 2. Use INNER JOIN to only include employees who have reports (managers)
 3. Group by manager details to aggregate report counts and average age
 4. Round the average age and order by employee_id

**Logic**

 - Self-join: e (employees) and m (managers)
 - JOIN condition: e.reports_to = m.employee_id connects reports to their managers
 - COUNT(e.employee_id) counts direct reports for each manager
 - AVG(e.age) calculates average age of reports, ROUND() to nearest integer
 - GROUP BY m.employee_id, m.name aggregates data per manager

**Complexity**

 Time: O(n²) in worst case for self-join, but optimized with indexes
 Space: O(k) where k is number of managers

_Explanation source: [original post](https://leetcode.com/problems/the-number-of-employees-which-report-to-each-employee/solutions/7354748/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
