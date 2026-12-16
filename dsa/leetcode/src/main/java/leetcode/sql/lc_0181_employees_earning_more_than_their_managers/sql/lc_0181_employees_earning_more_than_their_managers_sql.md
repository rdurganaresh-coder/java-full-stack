<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #181 — Employees Earning More Than Their Managers

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#181** | 🟢 Easy | Database | [`Solution0181_EmployeesEarningMoreThanTheirManagers.sql`](./Solution0181_EmployeesEarningMoreThanTheirManagers.sql) | [Open Problem](https://leetcode.com/problems/employees-earning-more-than-their-managers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Employee`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | id          | int     |
    | name        | varchar |
    | salary      | int     |
    | managerId   | int     |
    +-------------+---------+
    id is the primary key (column with unique values) for this table.
    Each row of this table indicates the ID of an employee, their name, salary, and the ID of their manager.
    

Write a solution to find the employees who earn more than their managers.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Employee table:
    +----+-------+--------+-----------+
    | id | name  | salary | managerId |
    +----+-------+--------+-----------+
    | 1  | Joe   | 70000  | 3         |
    | 2  | Henry | 80000  | 4         |
    | 3  | Sam   | 60000  | Null      |
    | 4  | Max   | 90000  | Null      |
    +----+-------+--------+-----------+
    **Output:** 
    +----------+
    | Employee |
    +----------+
    | Joe      |
    +----------+
    **Explanation:** Joe is the only employee who earns more than his manager.

---

## 🗄️ SQL Queries

### 💡 Approach 1: 181. Employees Earning More Than Their Managers || Easy to Understand — [`Solution0181_EmployeesEarningMoreThanTheirManagers.sql`](./Solution0181_EmployeesEarningMoreThanTheirManagers.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1) The first thing we want to do is look at the output. We can see that the column name is Employee. But there is no column in the original table with that name. So we know we have to rename it.

2) There\'s only one table we can use, so lets add that.

3) Now, we know we have to compare internal values within the table. How do we do that? With an INNER JOIN of course! Think of it as creating a duplicate table.

4. Now here comes the tricky part. Looking at the employee table, we have to ask ourselves: who are the managers and who are the employees? (Hint: look at the managerID column). Thats right, Joe and Henry are employees, and Sam and Max are the managers. We need to somehow let our query know that Sam and Max are the managers. Let\'s do that by joining the ID column to the managerID column.

5. What did this do? It specified any e1 value as a manager value. The query looks at the tables and notices that the id\'s of 3 and 4 are also managerID values. Now that we know e1 are the managers, lets compare the salaries:

6. We know that e1 are the managers, and e2 are the employees. Last step is to specify the column name in the SELECT clause (remember: e1 is manager and e2 is employee).
Let\'s do that now:

_Explanation source: [original post](https://leetcode.com/problems/employees-earning-more-than-their-managers/solutions/2515468/)_

```sql
# Write your MySQL query statement below

select e1.name as Employee
from employee e1 join employee e2
on e1.managerid=e2.id and e1.salary>e2.salary;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution0181_EmployeesEarningMoreThanTheirManagersTest.sql`](../../../../../../test/sql/sql/lc_0181_employees_earning_more_than_their_managers/Solution0181_EmployeesEarningMoreThanTheirManagersTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
