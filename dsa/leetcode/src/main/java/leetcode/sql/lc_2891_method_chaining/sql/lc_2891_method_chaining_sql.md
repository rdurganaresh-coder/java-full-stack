<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #2891 — Method Chaining

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2891** | 🟢 Easy | Database | _None_ | [Open Problem](https://leetcode.com/problems/method-chaining/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

DataFrame animals
    +-------------+--------+
    | Column Name | Type   |
    +-------------+--------+
    | name        | object |
    | species     | object |
    | age         | int    |
    | weight      | int    |
    +-------------+--------+
    

Write a solution to list the names of animals that weigh **strictly more than** `100` kilograms.

Return the animals sorted by weight in **descending order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    DataFrame animals:
    +----------+---------+-----+--------+
    | name     | species | age | weight |
    +----------+---------+-----+--------+
    | Tatiana  | Snake   | 98  | 464    |
    | Khaled   | Giraffe | 50  | 41     |
    | Alex     | Leopard | 6   | 328    |
    | Jonathan | Monkey  | 45  | 463    |
    | Stefan   | Bear    | 100 | 50     |
    | Tommy    | Panda   | 26  | 349    |
    +----------+---------+-----+--------+
    **Output:** 
    +----------+
    | name     |
    +----------+
    | Tatiana  |
    | Jonathan |
    | Tommy    |
    | Alex     |
    +----------+
    **Explanation:** 
    All animals weighing more than 100 should be included in the results table.
    Tatiana's weight is 464, Jonathan's weight is 463, Tommy's weight is 349, and Alex's weight is 328.
    The results should be sorted in descending order of weight.

In Pandas, **method chaining** enables us to perform operations on a DataFrame without breaking up each operation into a separate line or creating multiple temporary variables. 

Can you complete this task in just **one line** of code using method chaining?

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
