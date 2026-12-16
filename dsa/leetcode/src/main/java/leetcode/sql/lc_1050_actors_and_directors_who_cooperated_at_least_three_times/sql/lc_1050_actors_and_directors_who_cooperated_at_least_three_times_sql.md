<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1050 — Actors and Directors Who Cooperated At Least Three Times

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1050** | 🟢 Easy | Database | [`Solution1050_ActorsAndDirectorsWhoCooperatedAtLeastThreeTimes.sql`](./Solution1050_ActorsAndDirectorsWhoCooperatedAtLeastThreeTimes.sql) | [Open Problem](https://leetcode.com/problems/actors-and-directors-who-cooperated-at-least-three-times/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `ActorDirector`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | actor_id    | int     |
    | director_id | int     |
    | timestamp   | int     |
    +-------------+---------+
    timestamp is the primary key (column with unique values) for this table.
    

Write a solution to find all the pairs `(actor_id, director_id)` where the actor has cooperated with the director at least three times.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    ActorDirector table:
    +-------------+-------------+-------------+
    | actor_id    | director_id | timestamp   |
    +-------------+-------------+-------------+
    | 1           | 1           | 0           |
    | 1           | 1           | 1           |
    | 1           | 1           | 2           |
    | 1           | 2           | 3           |
    | 1           | 2           | 4           |
    | 2           | 1           | 5           |
    | 2           | 1           | 6           |
    +-------------+-------------+-------------+
    **Output:** 
    +-------------+-------------+
    | actor_id    | director_id |
    +-------------+-------------+
    | 1           | 1           |
    +-------------+-------------+
    **Explanation:** The only pair is (1, 1) where they cooperated exactly 3 times.

---

## 🗄️ SQL Queries

### 💡 Approach 1: 1050. Simple and Easy Solution  — [`Solution1050_ActorsAndDirectorsWhoCooperatedAtLeastThreeTimes.sql`](./Solution1050_ActorsAndDirectorsWhoCooperatedAtLeastThreeTimes.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

***GROUP BY:***

***GROUP WITH HAVING CLAUSE:***

**EXPLANATION:**

_Explanation source: [original post](https://leetcode.com/problems/actors-and-directors-who-cooperated-at-least-three-times/solutions/2645533/)_

```sql
# Write your MySQL query statement below
SELECT actor_id,director_id from ActorDirector
GROUP BY actor_id,director_id
HAVING Count(actor_id = director_id) >=3;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1050_ActorsAndDirectorsWhoCooperatedAtLeastThreeTimesTest.sql`](../../../../../../test/sql/sql/lc_1050_actors_and_directors_who_cooperated_at_least_three_times/Solution1050_ActorsAndDirectorsWhoCooperatedAtLeastThreeTimesTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
