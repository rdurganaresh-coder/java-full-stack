<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1378 — Replace Employee ID With The Unique Identifier

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1378** | 🟢 Easy | Database | [`Solution1378_ReplaceEmployeeIdWithTheUniqueIdentifier.sql`](./Solution1378_ReplaceEmployeeIdWithTheUniqueIdentifier.sql) | [Open Problem](https://leetcode.com/problems/replace-employee-id-with-the-unique-identifier/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Employees`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | id            | int     |
    | name          | varchar |
    +---------------+---------+
    id is the primary key (column with unique values) for this table.
    Each row of this table contains the id and the name of an employee in a company.
    

Table: `EmployeeUNI`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | id            | int     |
    | unique_id     | int     |
    +---------------+---------+
    (id, unique_id) is the primary key (combination of columns with unique values) for this table.
    Each row of this table contains the id and the corresponding unique id of an employee in the company.
    

Write a solution to show the **unique ID** of each user, If a user does not have a unique ID replace just show `null`.

Return the result table in **any** order.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Employees table:
    +----+----------+
    | id | name     |
    +----+----------+
    | 1  | Alice    |
    | 7  | Bob      |
    | 11 | Meir     |
    | 90 | Winston  |
    | 3  | Jonathan |
    +----+----------+
    EmployeeUNI table:
    +----+-----------+
    | id | unique_id |
    +----+-----------+
    | 3  | 1         |
    | 11 | 2         |
    | 90 | 3         |
    +----+-----------+
    **Output:** 
    +-----------+----------+
    | unique_id | name     |
    +-----------+----------+
    | null      | Alice    |
    | null      | Bob      |
    | 2         | Meir     |
    | 3         | Winston  |
    | 1         | Jonathan |
    +-----------+----------+
    **Explanation:** 
    Alice and Bob do not have a unique ID, We will show null instead.
    The unique ID of Meir is 2.
    The unique ID of Winston is 3.
    The unique ID of Jonathan is 1.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution1378_ReplaceEmployeeIdWithTheUniqueIdentifier.sql`](./Solution1378_ReplaceEmployeeIdWithTheUniqueIdentifier.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

***The second table was simply joined to the first table***

_Explanation source: [original post](https://leetcode.com/problems/replace-employee-id-with-the-unique-identifier/solutions/3549131/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
