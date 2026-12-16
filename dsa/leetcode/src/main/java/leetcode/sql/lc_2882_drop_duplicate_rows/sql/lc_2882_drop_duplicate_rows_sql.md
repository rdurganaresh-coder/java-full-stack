<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #2882 — Drop Duplicate Rows

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2882** | 🟢 Easy | Database | _None_ | [Open Problem](https://leetcode.com/problems/drop-duplicate-rows/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

DataFrame customers
    +-------------+--------+
    | Column Name | Type   |
    +-------------+--------+
    | customer_id | int    |
    | name        | object |
    | email       | object |
    +-------------+--------+
    

There are some duplicate rows in the DataFrame based on the `email` column.

Write a solution to remove these duplicate rows and keep only the **first** occurrence.

The result format is in the following example.
    
    
    **Example 1:**
    **Input:**
    +-------------+---------+---------------------+
    | customer_id | name    | email               |
    +-------------+---------+---------------------+
    | 1           | Ella    | emily@example.com   |
    | 2           | David   | michael@example.com |
    | 3           | Zachary | sarah@example.com   |
    | 4           | Alice   | john@example.com    |
    | 5           | Finn    | john@example.com    |
    | 6           | Violet  | alice@example.com   |
    +-------------+---------+---------------------+
    **Output:** 
    +-------------+---------+---------------------+
    | customer_id | name    | email               |
    +-------------+---------+---------------------+
    | 1           | Ella    | emily@example.com   |
    | 2           | David   | michael@example.com |
    | 3           | Zachary | sarah@example.com   |
    | 4           | Alice   | john@example.com    |
    | 6           | Violet  | alice@example.com   |
    +-------------+---------+---------------------+
    **Explanation:**
    Alic (customer_id = 4) and Finn (customer_id = 5) both use john@example.com, so only the first occurrence of this email is retained.

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
