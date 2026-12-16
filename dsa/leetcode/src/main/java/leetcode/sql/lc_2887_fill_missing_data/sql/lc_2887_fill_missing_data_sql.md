<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #2887 — Fill Missing Data

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2887** | 🟢 Easy | Database | _None_ | [Open Problem](https://leetcode.com/problems/fill-missing-data/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

DataFrame products
    +-------------+--------+
    | Column Name | Type   |
    +-------------+--------+
    | name        | object |
    | quantity    | int    |
    | price       | int    |
    +-------------+--------+
    

Write a solution to fill in the missing value as `**0**` in the `quantity` column.

The result format is in the following example.
    
    
    **Example 1:**
    **Input:** +-----------------+----------+-------+
    | name            | quantity | price |
    +-----------------+----------+-------+
    | Wristwatch      | None     | 135   |
    | WirelessEarbuds | None     | 821   |
    | GolfClubs       | 779      | 9319  |
    | Printer         | 849      | 3051  |
    +-----------------+----------+-------+
    **Output:** +-----------------+----------+-------+
    | name            | quantity | price |
    +-----------------+----------+-------+
    | Wristwatch      | 0        | 135   |
    | WirelessEarbuds | 0        | 821   |
    | GolfClubs       | 779      | 9319  |
    | Printer         | 849      | 3051  |
    +-----------------+----------+-------+
    **Explanation:** 
    The quantity for Wristwatch and WirelessEarbuds are filled by 0.

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
