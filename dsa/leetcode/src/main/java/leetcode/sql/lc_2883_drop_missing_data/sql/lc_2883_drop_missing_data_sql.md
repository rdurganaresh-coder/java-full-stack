<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #2883 — Drop Missing Data

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2883** | 🟢 Easy | Database | _None_ | [Open Problem](https://leetcode.com/problems/drop-missing-data/) |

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
    +-------------+--------+
    

There are some rows having missing values in the `name` column.

Write a solution to remove the rows with missing values.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** +------------+---------+-----+
    | student_id | name    | age |
    +------------+---------+-----+
    | 32         | Piper   | 5   |
    | 217        | None    | 19  |
    | 779        | Georgia | 20  |
    | 849        | Willow  | 14  |
    +------------+---------+-----+
    **Output:** +------------+---------+-----+
    | student_id | name    | age |
    +------------+---------+-----+
    | 32         | Piper   | 5   |
    | 779        | Georgia | 20  | 
    | 849        | Willow  | 14  | 
    +------------+---------+-----+
    **Explanation:** 
    Student with id 217 havs empty value in the name column, so it will be removed.

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
