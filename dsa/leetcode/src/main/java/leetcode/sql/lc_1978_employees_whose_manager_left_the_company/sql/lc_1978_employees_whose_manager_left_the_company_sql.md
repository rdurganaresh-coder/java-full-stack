<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1978 — Employees Whose Manager Left the Company

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1978** | 🟢 Easy | Database | [`Solution1978_EmployeesWhoseManagerLeftTheCompany.sql`](./Solution1978_EmployeesWhoseManagerLeftTheCompany.sql) | [Open Problem](https://leetcode.com/problems/employees-whose-manager-left-the-company/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Employees`
    
    
    +-------------+----------+
    | Column Name | Type     |
    +-------------+----------+
    | employee_id | int      |
    | name        | varchar  |
    | manager_id  | int      |
    | salary      | int      |
    +-------------+----------+
    In SQL, employee_id is the primary key for this table.
    This table contains information about the employees, their salary, and the ID of their manager. Some employees do not have a manager (manager_id is null). 
    

Find the IDs of the employees whose salary is strictly less than `$30000` and whose manager left the company. When a manager leaves the company, their information is deleted from the `Employees` table, but the reports still have their `manager_id` set to the manager that left.

Return the result table ordered by `employee_id`.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Employees table:
    +-------------+-----------+------------+--------+
    | employee_id | name      | manager_id | salary |
    +-------------+-----------+------------+--------+
    | 3           | Mila      | 9          | 60301  |
    | 12          | Antonella | null       | 31000  |
    | 13          | Emery     | null       | 67084  |
    | 1           | Kalel     | 11         | 21241  |
    | 9           | Mikaela   | null       | 50937  |
    | 11          | Joziah    | 6          | 28485  |
    +-------------+-----------+------------+--------+
    **Output:** 
    +-------------+
    | employee_id |
    +-------------+
    | 11          |
    +-------------+
    
    **Explanation:** 
    The employees with a salary less than $30000 are 1 (Kalel) and 11 (Joziah).
    Kalel's manager is employee 11, who is still in the company (Joziah).
    Joziah's manager is employee 6, who left the company because there is no row for employee 6 as it was deleted.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Easy SQL Solution 🚀Full Explanation✅ — [`Solution1978_EmployeesWhoseManagerLeftTheCompany.sql`](./Solution1978_EmployeesWhoseManagerLeftTheCompany.sql)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/employees-whose-manager-left-the-company/solutions/7072455/)_

```sql
# Write your MySQL query statement below
SELECT employee_id FROM Employees
WHERE salary < 30000 AND manager_id IS NOT NULL 
    AND manager_id NOT IN (SELECT employee_id FROM Employees) 
ORDER BY employee_id;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1978_EmployeesWhoseManagerLeftTheCompanyTest.sql`](../../../../../../test/sql/sql/lc_1978_employees_whose_manager_left_the_company/Solution1978_EmployeesWhoseManagerLeftTheCompanyTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
