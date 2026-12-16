<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #185 — Department Top Three Salaries

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#185** | 🔴 Hard | Database | [`Solution0185_DepartmentTopThreeSalaries.sql`](./Solution0185_DepartmentTopThreeSalaries.sql) | [Open Problem](https://leetcode.com/problems/department-top-three-salaries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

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
    departmentId is a foreign key (reference column) of the ID from the Department table.
    Each row of this table indicates the ID, name, and salary of an employee. It also contains the ID of their department.
    

Table: `Department`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | id          | int     |
    | name        | varchar |
    +-------------+---------+
    id is the primary key (column with unique values) for this table.
    Each row of this table indicates the ID of a department and its name.
    

A company's executives are interested in seeing who earns the most money in each of the company's departments. A **high earner** in a department is an employee who has a salary in the **top three unique** salaries for that department.

Write a solution to find the employees who are **high earners** in each of the departments.

Return the result table **in any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Employee table:
    +----+-------+--------+--------------+
    | id | name  | salary | departmentId |
    +----+-------+--------+--------------+
    | 1  | Joe   | 85000  | 1            |
    | 2  | Henry | 80000  | 2            |
    | 3  | Sam   | 60000  | 2            |
    | 4  | Max   | 90000  | 1            |
    | 5  | Janet | 69000  | 1            |
    | 6  | Randy | 85000  | 1            |
    | 7  | Will  | 70000  | 1            |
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
    | IT         | Max      | 90000  |
    | IT         | Joe      | 85000  |
    | IT         | Randy    | 85000  |
    | IT         | Will     | 70000  |
    | Sales      | Henry    | 80000  |
    | Sales      | Sam      | 60000  |
    +------------+----------+--------+
    **Explanation:** 
    In the IT department:
    - Max earns the highest unique salary
    - Both Randy and Joe earn the second-highest unique salary
    - Will earns the third-highest unique salary
    
    In the Sales department:
    - Henry earns the highest salary
    - Sam earns the second-highest salary
    - There is no third-highest salary as there are only two employees
    

**Constraints:**

  * There are no employees with the **exact** same name, salary _and_ department.

---

## 🗄️ SQL Queries

### 💡 Approach 1: MySQL ||🫅Database ||👍100% beat ||😊easy to understand  — [`Solution0185_DepartmentTopThreeSalaries.sql`](./Solution0185_DepartmentTopThreeSalaries.sql)

#### 📝 Explanation

**Intuition**

We need to find the employees who have the **top 3 highest salaries in each department**.

Since the ranking needs to restart for every department, we can use the window function `DENSE_RANK()` with `PARTITION BY`.

`DENSE_RANK()` is useful here because employees with the same salary should receive the same rank. For example, if the salaries are:

Their dense ranks are:

So all employees with a salary belonging to the top 3 distinct salary levels will be included.
---
**Approach**

1. Join the `Employee` and `Department` tables using `departmentId`.

2. Select:

   * Department name
   * Employee name
   * Employee salary

3. Use:

This ranks employees independently inside each department, with the highest salary receiving rank `1`.

4. Store the result in a Common Table Expression (`new_table`).

5. Finally, select only employees whose rank is less than or equal to `3`:

---
**Complexity**

* Time complexity:

$$O(n \log n)$$

The window function requires ranking employees within departments, which generally involves sorting by salary.

* Space complexity:

$$O(n)$$

The CTE and window-function processing may require storage proportional to the number of employees.

_Explanation source: [original post](https://leetcode.com/problems/department-top-three-salaries/solutions/8463301/)_

```sql
# Write your MySQL query statement below

WITH new_table AS (
    SELECT
        d.name AS Department,
        e.name AS Employee,
        e.salary AS Salary,
        DENSE_RANK() OVER (
            PARTITION BY d.name
            ORDER BY e.salary DESC
        ) AS Ranking
    FROM Employee e
    LEFT JOIN Department d
        ON e.departmentId = d.id
)

SELECT
    Department,
    Employee,
    Salary
FROM new_table
WHERE Ranking <= 3;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution0185_DepartmentTopThreeSalariesTest.sql`](../../../../../../test/sql/sql/lc_0185_department_top_three_salaries/Solution0185_DepartmentTopThreeSalariesTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
