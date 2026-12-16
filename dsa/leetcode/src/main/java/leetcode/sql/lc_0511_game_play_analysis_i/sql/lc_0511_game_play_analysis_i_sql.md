<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #511 — Game Play Analysis I

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#511** | 🟢 Easy | Database | [`Solution0511_GamePlayAnalysisI.sql`](./Solution0511_GamePlayAnalysisI.sql) | [Open Problem](https://leetcode.com/problems/game-play-analysis-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Activity`
    
    
    +--------------+---------+
    | Column Name  | Type    |
    +--------------+---------+
    | player_id    | int     |
    | device_id    | int     |
    | event_date   | date    |
    | games_played | int     |
    +--------------+---------+
    (player_id, event_date) is the primary key (combination of columns with unique values) of this table.
    This table shows the activity of players of some games.
    Each row is a record of a player who logged in and played a number of games (possibly 0) before logging out on someday using some device.
    

Write a solution to find the **first login date** for each player.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Activity table:
    +-----------+-----------+------------+--------------+
    | player_id | device_id | event_date | games_played |
    +-----------+-----------+------------+--------------+
    | 1         | 2         | 2016-03-01 | 5            |
    | 1         | 2         | 2016-05-02 | 6            |
    | 2         | 3         | 2017-06-25 | 1            |
    | 3         | 1         | 2016-03-02 | 0            |
    | 3         | 4         | 2018-07-03 | 5            |
    +-----------+-----------+------------+--------------+
    **Output:** 
    +-----------+-------------+
    | player_id | first_login |
    +-----------+-------------+
    | 1         | 2016-03-01  |
    | 2         | 2017-06-25  |
    | 3         | 2016-03-02  |
    +-----------+-------------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0511_GamePlayAnalysisI.sql`](./Solution0511_GamePlayAnalysisI.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

We need to find the **first login date** for each player. Sounds like a job for `MIN()` — because the earliest date is the smallest one.

**Approach**

1. Use `GROUP BY player_id` to collect rows per user.
2. Use `MIN(event_date)` to get their first login.
3. Rename the result as `first_login` for clarity.

This is a classic SQL aggregation pattern — simple and very useful.

**Complexity**

- Time Complexity: ( O(n) ) — one scan of the table.
- Space Complexity: ( O(1) ) — just returning grouped results.

_Explanation source: [original post](https://leetcode.com/problems/game-play-analysis-i/solutions/6667894/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
