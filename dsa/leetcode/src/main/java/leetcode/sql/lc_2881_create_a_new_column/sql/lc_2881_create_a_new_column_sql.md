<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #2881 — Create a New Column

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2881** | 🟢 Easy | Database | _None_ | [Open Problem](https://leetcode.com/problems/create-a-new-column/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

DataFrame employees
    +-------------+--------+
    | Column Name | Type.  |
    +-------------+--------+
    | name        | object |
    | salary      | int.   |
    +-------------+--------+
    

A company plans to provide its employees with a bonus.

Write a solution to create a new column name `bonus` that contains the **doubled values** of the `salary` column.

The result format is in the following example.

**Example 1:**
    
    
    **Input:**
    DataFrame employees
    +---------+--------+
    | name    | salary |
    +---------+--------+
    | Piper   | 4548   |
    | Grace   | 28150  |
    | Georgia | 1103   |
    | Willow  | 6593   |
    | Finn    | 74576  |
    | Thomas  | 24433  |
    +---------+--------+
    **Output:**
    +---------+--------+--------+
    | name    | salary | bonus  |
    +---------+--------+--------+
    | Piper   | 4548   | 9096   |
    | Grace   | 28150  | 56300  |
    | Georgia | 1103   | 2206   |
    | Willow  | 6593   | 13186  |
    | Finn    | 74576  | 149152 |
    | Thomas  | 24433  | 48866  |
    +---------+--------+--------+
    **Explanation:** 
    A new column bonus is created by doubling the value in the column salary.

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
