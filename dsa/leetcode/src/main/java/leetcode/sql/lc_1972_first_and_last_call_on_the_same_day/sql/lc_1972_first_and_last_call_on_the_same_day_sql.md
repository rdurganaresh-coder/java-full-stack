<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1972 — First and Last Call On the Same Day

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1972** | 🔴 Hard | Database | [`Solution1972_FirstAndLastCallOnTheSameDay.sql`](./Solution1972_FirstAndLastCallOnTheSameDay.sql) | [Open Problem](https://leetcode.com/problems/first-and-last-call-on-the-same-day/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/first-and-last-call-on-the-same-day/)._

---

## 🗄️ SQL Queries

### 💡 Approach 1: Official Editorial #1 — [`Solution1972_FirstAndLastCallOnTheSameDay.sql`](./Solution1972_FirstAndLastCallOnTheSameDay.sql)

```sql
-- CTE to create a unified view of all calls, treating each user as a 'participant'
WITH UnifiedCalls AS (
  -- Include calls where the user is the caller
  SELECT 
    caller_id AS user_id, 
    call_time, 
    recipient_id AS other_participant_id 
  FROM 
    Calls 
  UNION 
    -- Include calls where the user is the recipient
  SELECT 
    recipient_id AS user_id, 
    call_time, 
    caller_id AS other_participant_id 
  FROM 
    Calls
), 
-- CTE to rank the calls for each user on each day
RankedCalls AS (
  SELECT 
    user_id, 
    other_participant_id, 
    DATE(call_time) AS call_date, 
    -- Extracting just the date part of call_time
    DENSE_RANK() OVER (
      PARTITION BY user_id, 
      DATE(call_time) 
      ORDER BY 
        call_time ASC
    ) AS rank_earliest_call, 
    DENSE_RANK() OVER (
      PARTITION BY user_id, 
      DATE(call_time) 
      ORDER BY 
        call_time DESC
    ) AS rank_latest_call 
  FROM 
    UnifiedCalls
) -- Selecting users whose first and last calls of the day were with the same person
SELECT 
  DISTINCT user_id 
FROM 
  RankedCalls 
WHERE 
  rank_earliest_call = 1 
  OR rank_latest_call = 1 -- Filtering for first and last calls
GROUP BY 
  user_id, 
  call_date 
HAVING 
  COUNT(DISTINCT other_participant_id) = 1;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
