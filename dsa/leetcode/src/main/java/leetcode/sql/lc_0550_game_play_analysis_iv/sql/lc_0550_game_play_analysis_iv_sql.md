<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #550 — Game Play Analysis IV

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#550** | 🟡 Medium | Database | [`Solution0550_GamePlayAnalysisIv.sql`](./Solution0550_GamePlayAnalysisIv.sql) | [Open Problem](https://leetcode.com/problems/game-play-analysis-iv/) |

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
    

Write a solution to report the **fraction** of players that logged in again on the day after the day they first logged in, **rounded to 2 decimal places**. In other words, you need to determine the number of players who logged in on the day immediately following their initial login, and divide it by the number of total players.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Activity table:
    +-----------+-----------+------------+--------------+
    | player_id | device_id | event_date | games_played |
    +-----------+-----------+------------+--------------+
    | 1         | 2         | 2016-03-01 | 5            |
    | 1         | 2         | 2016-03-02 | 6            |
    | 2         | 3         | 2017-06-25 | 1            |
    | 3         | 1         | 2016-03-02 | 0            |
    | 3         | 4         | 2018-07-03 | 5            |
    +-----------+-----------+------------+--------------+
    **Output:** 
    +-----------+
    | fraction  |
    +-----------+
    | 0.33      |
    +-----------+
    **Explanation:** 
    Only the player with id 1 logged back in after the first day he had logged in so the answer is 1/3 = 0.33

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0550_GamePlayAnalysisIv.sql`](./Solution0550_GamePlayAnalysisIv.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please Upvote my solution, if you find it helpful ;)**

**Intuition**

To calculate the fraction of players who logged in again on the day after their first login, you need to count the number of players who have their first login date followed by a consecutive login on the next day. Then, you divide this count by the total number of distinct players.

**Approach**

1. We want to calculate the fraction of players who logged in again on the day after their first login. To do this, we need to count two things: the number of players who logged in on consecutive days and the total number of players.

1. To count the number of players who logged in on consecutive days, we need to find the first login date for each player and check if there is a login on the day after their first login.

1. We use a subquery to calculate the total number of distinct players in the Activity table. This gives us the denominator for calculating the fraction.

1. In the main query, we filter the rows where the player\'s ID and the date of the event (after subtracting 1 day) match the player\'s first login date. This ensures that we only consider players who logged in on consecutive days.

1. We then count the distinct player IDs in the filtered rows to get the numerator for calculating the fraction.

1. Finally, we divide the numerator by the denominator and round the result to 2 decimal places using the ROUND function.

**Complexity**

- Time complexity:
The subquery (SELECT player_id, MIN(event_date) as first_login FROM Activity GROUP BY player_id) has a time complexity of $$O(n)$$, where n is the number of records in the Activity table.
The main query involves a nested subquery with a comparison (player_id, DATE_SUB(event_date, INTERVAL 1 DAY)) IN (...). This comparison has a time complexity of $$O(n)$$, resulting in an overall time complexity of $$O(n^2)$$.

- Space complexity:
The subquery (SELECT player_id, MIN(event_date) as first_login FROM Activity GROUP BY player_id) creates a temporary table that stores player_id and their respective minimum event_date for each player. The space complexity is $$O(n)$$ as it depends on the number of distinct players in the Activity table.

_Explanation source: [original post](https://leetcode.com/problems/game-play-analysis-iv/solutions/3673167/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
