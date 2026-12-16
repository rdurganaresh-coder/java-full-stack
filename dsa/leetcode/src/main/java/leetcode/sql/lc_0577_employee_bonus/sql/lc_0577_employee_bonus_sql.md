<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #577 — Employee Bonus

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#577** | 🟢 Easy | Database | [`Solution0577_EmployeeBonus.sql`](./Solution0577_EmployeeBonus.sql) | [Open Problem](https://leetcode.com/problems/employee-bonus/) |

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
    | empId       | int     |
    | name        | varchar |
    | supervisor  | int     |
    | salary      | int     |
    +-------------+---------+
    empId is the column with unique values for this table.
    Each row of this table indicates the name and the ID of an employee in addition to their salary and the id of their manager.
    

Table: `Bonus`
    
    
    +-------------+------+
    | Column Name | Type |
    +-------------+------+
    | empId       | int  |
    | bonus       | int  |
    +-------------+------+
    empId is the column of unique values for this table.
    empId is a foreign key (reference column) to empId from the Employee table.
    Each row of this table contains the id of an employee and their respective bonus.
    

Write a solution to report the name and bonus amount of each employee who satisfies either of the following:

  * The employee has a bonus **less than** `1000`.
  * The employee did not get any bonus.



Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Employee table:
    +-------+--------+------------+--------+
    | empId | name   | supervisor | salary |
    +-------+--------+------------+--------+
    | 3     | Brad   | null       | 4000   |
    | 1     | John   | 3          | 1000   |
    | 2     | Dan    | 3          | 2000   |
    | 4     | Thomas | 3          | 4000   |
    +-------+--------+------------+--------+
    Bonus table:
    +-------+-------+
    | empId | bonus |
    +-------+-------+
    | 2     | 500   |
    | 4     | 2000  |
    +-------+-------+
    **Output:** 
    +------+-------+
    | name | bonus |
    +------+-------+
    | Brad | null  |
    | John | null  |
    | Dan  | 500   |
    +------+-------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: Clean ✅ | Simple ✨ | Easy to Understand 💡 | Efficient ⚡ — [`Solution0577_EmployeeBonus.sql`](./Solution0577_EmployeeBonus.sql)

#### 📝 Explanation

**Intuition**

This SQL problem asks us to find employees who either received no bonus (not in the Bonus table) or received a bonus less than 1000. We need a LEFT JOIN to include all employees, even those without bonus records, then filter for either NULL bonuses or bonuses below the threshold.

**Approach**

We'll use a LEFT JOIN with conditional filtering strategy:
1. **LEFT JOIN operation**: Join Employee with Bonus to include all employees
2. **Preserve unmatched rows**: LEFT JOIN ensures employees without bonuses appear with NULL
3. **Dual condition filter**: Include rows where bonus is NULL OR bonus < 1000
4. **NULL handling**: Explicitly check for NULL to capture employees with no bonus record
5. **Column selection**: Return employee name and their bonus amount (or NULL)

This approach ensures we capture both employees without bonus records and those with low bonuses.

**Complexity**

- Time complexity: $$O(n + m)$$
  Where n is the number of employees and m is the number of bonus records, for the join and filter operations.

- Space complexity: $$O(k)$$
  Where k is the number of qualifying employees in the result set.

_Explanation source: [original post](https://leetcode.com/problems/employee-bonus/solutions/7339464/)_

```sql
# Write your MySQL query statement below
SELECT e.name, b.bonus
FROM Employee e
LEFT JOIN Bonus b
ON e.empID = b.empID
WHERE b.bonus IS NULL OR b.bonus < 1000;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution0577_EmployeeBonusTest.sql`](../../../../../../test/sql/sql/lc_0577_employee_bonus/Solution0577_EmployeeBonusTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
