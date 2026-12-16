<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1873 — Calculate Special Bonus

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1873** | 🟢 Easy | Database | [`Solution1873_CalculateSpecialBonus.sql`](./Solution1873_CalculateSpecialBonus.sql) | [Open Problem](https://leetcode.com/problems/calculate-special-bonus/) |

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
    | salary      | int     |
    +-------------+---------+
    employee_id is the primary key (column with unique values) for this table.
    Each row of this table indicates the employee ID, employee name, and salary.
    

Write a solution to calculate the bonus of each employee. The bonus of an employee is `100%` of their salary if the ID of the employee is **an odd number** and **the employee's name does not start with the character**`'M'`. The bonus of an employee is `0` otherwise.

Return the result table ordered by `employee_id`.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Employees table:
    +-------------+---------+--------+
    | employee_id | name    | salary |
    +-------------+---------+--------+
    | 2           | Meir    | 3000   |
    | 3           | Michael | 3800   |
    | 7           | Addilyn | 7400   |
    | 8           | Juan    | 6100   |
    | 9           | Kannon  | 7700   |
    +-------------+---------+--------+
    **Output:** 
    +-------------+-------+
    | employee_id | bonus |
    +-------------+-------+
    | 2           | 0     |
    | 3           | 0     |
    | 7           | 7400  |
    | 8           | 0     |
    | 9           | 7700  |
    +-------------+-------+
    **Explanation:** 
    The employees with IDs 2 and 8 get 0 bonus because they have an even employee_id.
    The employee with ID 3 gets 0 bonus because their name starts with 'M'.
    The rest of the employees get a 100% bonus.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution1873_CalculateSpecialBonus.sql`](./Solution1873_CalculateSpecialBonus.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**solution 1  ( union statement)**

**solution 2 ( simple )**

**explanation**

Here  \'*\' means simply multiply
if employeeid is even then ( employee id %2 return 1 )
if( name is not start with M then it return 1
else return 0
if return value is zero , then on multiplying with salary bonus become 0
else bonus is equal to salary

**solution 3 ( case statement )**

_Explanation source: [original post](https://leetcode.com/problems/calculate-special-bonus/solutions/2489979/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
