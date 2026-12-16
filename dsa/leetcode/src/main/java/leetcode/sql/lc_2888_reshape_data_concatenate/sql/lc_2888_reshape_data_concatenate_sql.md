<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #2888 — Reshape Data: Concatenate

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2888** | 🟢 Easy | Database | _None_ | [Open Problem](https://leetcode.com/problems/reshape-data-concatenate/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

DataFrame df1
    +-------------+--------+
    | Column Name | Type   |
    +-------------+--------+
    | student_id  | int    |
    | name        | object |
    | age         | int    |
    +-------------+--------+
    
    DataFrame df2
    +-------------+--------+
    | Column Name | Type   |
    +-------------+--------+
    | student_id  | int    |
    | name        | object |
    | age         | int    |
    +-------------+--------+
    
    

Write a solution to concatenate these two DataFrames **vertically** into one DataFrame.

The result format is in the following example.

**Example 1:**
    
    
    **Input:
    df1**
    +------------+---------+-----+
    | student_id | name    | age |
    +------------+---------+-----+
    | 1          | Mason   | 8   |
    | 2          | Ava     | 6   |
    | 3          | Taylor  | 15  |
    | 4          | Georgia | 17  |
    +------------+---------+-----+
    **df2** +------------+------+-----+
    | student_id | name | age |
    +------------+------+-----+
    | 5          | Leo  | 7   |
    | 6          | Alex | 7   |
    +------------+------+-----+
    **Output:**
    +------------+---------+-----+
    | student_id | name    | age |
    +------------+---------+-----+
    | 1          | Mason   | 8   |
    | 2          | Ava     | 6   |
    | 3          | Taylor  | 15  |
    | 4          | Georgia | 17  |
    | 5          | Leo     | 7   |
    | 6          | Alex    | 7   |
    +------------+---------+-----+
    **Explanation:** The two DataFramess are stacked vertically, and their rows are combined.

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
