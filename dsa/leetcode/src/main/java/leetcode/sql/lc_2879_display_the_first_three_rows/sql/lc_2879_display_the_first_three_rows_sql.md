<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #2879 — Display the First Three Rows

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2879** | 🟢 Easy | Database | _None_ | [Open Problem](https://leetcode.com/problems/display-the-first-three-rows/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

DataFrame: employees
    +-------------+--------+
    | Column Name | Type   |
    +-------------+--------+
    | employee_id | int    |
    | name        | object |
    | department  | object |
    | salary      | int    |
    +-------------+--------+
    

Write a solution to display the **first`3` **rows**** of this DataFrame.

**Example 1:**
    
    
    **Input:** DataFrame employees
    +-------------+-----------+-----------------------+--------+
    | employee_id | name      | department            | salary |
    +-------------+-----------+-----------------------+--------+
    | 3           | Bob       | Operations            | 48675  |
    | 90          | Alice     | Sales                 | 11096  |
    | 9           | Tatiana   | Engineering           | 33805  |
    | 60          | Annabelle | InformationTechnology | 37678  |
    | 49          | Jonathan  | HumanResources        | 23793  |
    | 43          | Khaled    | Administration        | 40454  |
    +-------------+-----------+-----------------------+--------+
    **Output:**
    +-------------+---------+-------------+--------+
    | employee_id | name    | department  | salary |
    +-------------+---------+-------------+--------+
    | 3           | Bob     | Operations  | 48675  |
    | 90          | Alice   | Sales       | 11096  |
    | 9           | Tatiana | Engineering | 33805  |
    +-------------+---------+-------------+--------+
    **Explanation:** 
    Only the first 3 rows are displayed.

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
