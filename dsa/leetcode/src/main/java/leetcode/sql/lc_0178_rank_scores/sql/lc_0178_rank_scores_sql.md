<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #178 — Rank Scores

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#178** | 🟡 Medium | Database | [`Solution0178_RankScores.sql`](./Solution0178_RankScores.sql) | [Open Problem](https://leetcode.com/problems/rank-scores/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Scores`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | id          | int     |
    | score       | decimal |
    +-------------+---------+
    id is the primary key (column with unique values) for this table.
    Each row of this table contains the score of a game. Score is a floating point value with two decimal places.
    

Write a solution to find the rank of the scores. The ranking should be calculated according to the following rules:

  * The scores should be ranked from the highest to the lowest.
  * If there is a tie between two scores, both should have the same ranking.
  * After a tie, the next ranking number should be the next consecutive integer value. In other words, there should be no holes between ranks.



Return the result table ordered by `score` in descending order.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Scores table:
    +----+-------+
    | id | score |
    +----+-------+
    | 1  | 3.50  |
    | 2  | 3.65  |
    | 3  | 4.00  |
    | 4  | 3.85  |
    | 5  | 4.00  |
    | 6  | 3.65  |
    +----+-------+
    **Output:** 
    +-------+------+
    | score | rank |
    +-------+------+
    | 4.00  | 1    |
    | 4.00  | 1    |
    | 3.85  | 2    |
    | 3.65  | 3    |
    | 3.65  | 3    |
    | 3.50  | 4    |
    +-------+------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0178_RankScores.sql`](./Solution0178_RankScores.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

These are four different solutions.

---
**With Variables:** 841 ms

First one uses two variables, one for the current rank and one for the previous score.

    SELECT
      Score,
      @rank := @rank + (@prev <> (@prev := Score)) Rank
    FROM
      Scores,
      (SELECT @rank := 0, @prev := -1) init
    ORDER BY Score desc

---

**Always Count:** 1322 ms

This one counts, for each score, the number of distinct greater or equal scores.

    SELECT
      Score,
      (SELECT count(distinct Score) FROM Scores WHERE Score >= s.Score) Rank
    FROM Scores s
    ORDER BY Score desc

---

**Always Count, Pre-uniqued:** 795 ms

Same as the previous one, but faster because I have a subquery that "uniquifies" the scores first. Not entirely sure *why* it's faster, I'm guessing MySQL makes `tmp` a temporary table and uses it for every outer Score.

    SELECT
      Score,
      (SELECT count(*) FROM (SELECT distinct Score s FROM Scores) tmp WHERE s >= Score) Rank
    FROM Scores
    ORDER BY Score desc

---

**Filter/count Scores^2:** 1414 ms

Inspired by the attempt in wangkan2001's answer. Finally `Id` is good for something :-)

    SELECT s.Score, count(distinct t.score) Rank
    FROM Scores s JOIN Scores t ON s.Score <= t.score
    GROUP BY s.Id
    ORDER BY s.Score desc

_Explanation source: [original post](https://leetcode.com/problems/rank-scores/solutions/53094/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
