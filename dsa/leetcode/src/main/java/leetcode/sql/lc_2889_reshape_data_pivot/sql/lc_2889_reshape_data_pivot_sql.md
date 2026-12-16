<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #2889 — Reshape Data: Pivot

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2889** | 🟢 Easy | Database | _None_ | [Open Problem](https://leetcode.com/problems/reshape-data-pivot/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

DataFrame weather
    +-------------+--------+
    | Column Name | Type   |
    +-------------+--------+
    | city        | object |
    | month       | object |
    | temperature | int    |
    +-------------+--------+
    

Write a solution to **pivot** the data so that each row represents temperatures for a specific month, and each city is a separate column.

The result format is in the following example.
    
    
    **Example 1:**
    **Input:**
    +--------------+----------+-------------+
    | city         | month    | temperature |
    +--------------+----------+-------------+
    | Jacksonville | January  | 13          |
    | Jacksonville | February | 23          |
    | Jacksonville | March    | 38          |
    | Jacksonville | April    | 5           |
    | Jacksonville | May      | 34          |
    | ElPaso       | January  | 20          |
    | ElPaso       | February | 6           |
    | ElPaso       | March    | 26          |
    | ElPaso       | April    | 2           |
    | ElPaso       | May      | 43          |
    +--------------+----------+-------------+
    **Output:**
    +----------+--------+--------------+
    | month    | ElPaso | Jacksonville |
    +----------+--------+--------------+
    | April    | 2      | 5            |
    | February | 6      | 23           |
    | January  | 20     | 13           |
    | March    | 26     | 38           |
    | May      | 43     | 34           |
    +----------+--------+--------------+
    **Explanation:** The table is pivoted, each column represents a city, and each row represents a specific month.

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
