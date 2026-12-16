<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #2878 — Get the Size of a DataFrame

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2878** | 🟢 Easy | Database | _None_ | [Open Problem](https://leetcode.com/problems/get-the-size-of-a-dataframe/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

DataFrame players:
    +-------------+--------+
    | Column Name | Type   |
    +-------------+--------+
    | player_id   | int    |
    | name        | object |
    | age         | int    |
    | position    | object |
    | ...         | ...    |
    +-------------+--------+
    

Write a solution to calculate and display the **number of rows and columns** of `players`.

Return the result as an array:

`[number of rows, number of columns]`

The result format is in the following example.

**Example 1:**
    
    
    **Input:** +-----------+----------+-----+-------------+--------------------+
    | player_id | name     | age | position    | team               |
    +-----------+----------+-----+-------------+--------------------+
    | 846       | Mason    | 21  | Forward     | RealMadrid         |
    | 749       | Riley    | 30  | Winger      | Barcelona          |
    | 155       | Bob      | 28  | Striker     | ManchesterUnited   |
    | 583       | Isabella | 32  | Goalkeeper  | Liverpool          |
    | 388       | Zachary  | 24  | Midfielder  | BayernMunich       |
    | 883       | Ava      | 23  | Defender    | Chelsea            |
    | 355       | Violet   | 18  | Striker     | Juventus           |
    | 247       | Thomas   | 27  | Striker     | ParisSaint-Germain |
    | 761       | Jack     | 33  | Midfielder  | ManchesterCity     |
    | 642       | Charlie  | 36  | Center-back | Arsenal            |
    +-----------+----------+-----+-------------+--------------------+**Output:**[10, 5]
    **Explanation:**
    This DataFrame contains 10 rows and 5 columns.

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
