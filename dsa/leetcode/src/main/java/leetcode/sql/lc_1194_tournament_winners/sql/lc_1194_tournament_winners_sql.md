<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1194 — Tournament Winners

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1194** | 🔴 Hard | Database | [`Solution1194_TournamentWinners.sql`](./Solution1194_TournamentWinners.sql) | [Open Problem](https://leetcode.com/problems/tournament-winners/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/tournament-winners/)._

---

## 🗄️ SQL Queries

### 💡 Approach 1: Official Editorial #1 — [`Solution1194_TournamentWinners.sql`](./Solution1194_TournamentWinners.sql)

```sql
-- Common Table Expression for Consolidating Scores
WITH PlayerScores AS (
  -- Combine scores where player is the first player
  SELECT 
    first_player AS player_id, 
    first_score AS score 
  FROM 
    matches 
  UNION ALL 
    -- Combine scores where player is the second player
  SELECT 
    second_player AS player_id, 
    second_score AS score 
  FROM 
    matches
), 
TotalScores AS (
  -- Aggregate Total Scores for Each Player
  SELECT 
    player_id, 
    SUM(score) AS total_score 
  FROM 
    PlayerScores 
  GROUP BY 
    player_id
) -- Select the Winner in Each Group
SELECT 
  DISTINCT group_id, 
  -- Use window function to determine the player with the highest score in each group
  -- In case of a tie, the player with the lowest player_id is chosen
  FIRST_VALUE(TotalScores.player_id) OVER (
    PARTITION BY group_id 
    ORDER BY 
      total_score DESC, 
      TotalScores.player_id
  ) AS player_id -- Winner player_id
FROM 
  TotalScores -- Join with Players table to get group information
  LEFT JOIN players ON TotalScores.player_id = players.player_id;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
