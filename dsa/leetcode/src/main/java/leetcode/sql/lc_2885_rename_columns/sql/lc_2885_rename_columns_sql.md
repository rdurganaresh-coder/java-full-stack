<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #2885 — Rename Columns

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2885** | 🟢 Easy | Database | _None_ | [Open Problem](https://leetcode.com/problems/rename-columns/) |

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
    | id          | int    |
    | first       | object |
    | last        | object |
    | age         | int    |
    +-------------+--------+
    

Write a solution to rename the columns as follows:

  * `id` to `student_id`
  * `first` to `first_name`
  * `last` to `last_name`
  * `age` to `age_in_years`



The result format is in the following example.
    
    
    **Example 1:**
    **Input:** +----+---------+----------+-----+
    | id | first   | last     | age |
    +----+---------+----------+-----+
    | 1  | Mason   | King     | 6   |
    | 2  | Ava     | Wright   | 7   |
    | 3  | Taylor  | Hall     | 16  |
    | 4  | Georgia | Thompson | 18  |
    | 5  | Thomas  | Moore    | 10  |
    +----+---------+----------+-----+
    **Output:**
    +------------+------------+-----------+--------------+
    | student_id | first_name | last_name | age_in_years |
    +------------+------------+-----------+--------------+
    | 1          | Mason      | King      | 6            |
    | 2          | Ava        | Wright    | 7            |
    | 3          | Taylor     | Hall      | 16           |
    | 4          | Georgia    | Thompson  | 18           |
    | 5          | Thomas     | Moore     | 10           |
    +------------+------------+-----------+--------------+
    **Explanation:** 
    The column names are changed accordingly.

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
