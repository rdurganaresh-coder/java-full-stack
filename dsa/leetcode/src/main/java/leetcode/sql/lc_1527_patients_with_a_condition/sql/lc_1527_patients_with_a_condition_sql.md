<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1527 — Patients With a Condition

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1527** | 🟢 Easy | Database | [`Solution1527_PatientsWithACondition.sql`](./Solution1527_PatientsWithACondition.sql) | [Open Problem](https://leetcode.com/problems/patients-with-a-condition/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Patients`
    
    
    +--------------+---------+
    | Column Name  | Type    |
    +--------------+---------+
    | patient_id   | int     |
    | patient_name | varchar |
    | conditions   | varchar |
    +--------------+---------+
    patient_id is the primary key (column with unique values) for this table.
    'conditions' contains 0 or more code separated by spaces. 
    This table contains information of the patients in the hospital.
    

Write a solution to find the patient_id, patient_name, and conditions of the patients who have Type I Diabetes. Type I Diabetes always starts with `DIAB1` prefix.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Patients table:
    +------------+--------------+--------------+
    | patient_id | patient_name | conditions   |
    +------------+--------------+--------------+
    | 1          | Daniel       | YFEV COUGH   |
    | 2          | Alice        |              |
    | 3          | Bob          | DIAB100 MYOP |
    | 4          | George       | ACNE DIAB100 |
    | 5          | Alain        | DIAB201      |
    +------------+--------------+--------------+
    **Output:** 
    +------------+--------------+--------------+
    | patient_id | patient_name | conditions   |
    +------------+--------------+--------------+
    | 3          | Bob          | DIAB100 MYOP |
    | 4          | George       | ACNE DIAB100 | 
    +------------+--------------+--------------+
    **Explanation:** Bob and George both have a condition that starts with DIAB1.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution1527_PatientsWithACondition.sql`](./Solution1527_PatientsWithACondition.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Going through different solutions, I didn\'t see anyone use a regular expression with a boundary. So, I decided to post one.

The expression `conditions REGEXP \'\\\\bDIAB1\'` is actually the same as `conditions LIKE \'% DIAB1%\' OR
conditions LIKE \'DIAB1%\';`, but it is obviously shorter. \uD83D\uDE09

The reason they are the same is that `\\b` matches either a non-word character (in our case, a space) or the position before the first character in the string. Also, you need to escape a backslash with another backslash, like so: `\\\\b`. Otherwise, the regular expression won\'t evaluate.

P.S. `\\b` also matches the position after the last character, but it doesn\'t matter in the context of this problem.

_Explanation source: [original post](https://leetcode.com/problems/patients-with-a-condition/solutions/2059131/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
