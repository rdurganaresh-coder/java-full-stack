<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #2886 — Change Data Type

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2886** | 🟢 Easy | Database | _None_ | [Open Problem](https://leetcode.com/problems/change-data-type/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

DataFrame students
    +-------------+--------+
    | Column Name | Type   |
    +-------------+--------+
    | student_id  | int    |
    | name        | object |
    | age         | int    |
    | grade       | float  |
    +-------------+--------+
    

Write a solution to correct the errors:

The `grade` column is stored as floats, convert it to integers.

The result format is in the following example.
    
    
    **Example 1:**
    **Input:** DataFrame students:
    +------------+------+-----+-------+
    | student_id | name | age | grade |
    +------------+------+-----+-------+
    | 1          | Ava  | 6   | 73.0  |
    | 2          | Kate | 15  | 87.0  |
    +------------+------+-----+-------+
    **Output:** +------------+------+-----+-------+
    | student_id | name | age | grade |
    +------------+------+-----+-------+
    | 1          | Ava  | 6   | 73    |
    | 2          | Kate | 15  | 87    |
    +------------+------+-----+-------+
    **Explanation:** 
    The data types of the column grade is converted to int.

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
