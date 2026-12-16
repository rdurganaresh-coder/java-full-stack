<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #601 — Human Traffic of Stadium

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#601** | 🔴 Hard | Database | [`Solution0601_HumanTrafficOfStadium.sql`](./Solution0601_HumanTrafficOfStadium.sql) | [Open Problem](https://leetcode.com/problems/human-traffic-of-stadium/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Stadium`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | id            | int     |
    | visit_date    | date    |
    | people        | int     |
    +---------------+---------+
    visit_date is the column with unique values for this table.
    Each row of this table contains the visit date and visit id to the stadium with the number of people during the visit.
    As the id increases, the date increases as well.
    

Write a solution to display the records with three or more rows with **consecutive** `id`'s, and the number of people is greater than or equal to 100 for each.

Return the result table ordered by `visit_date` in **ascending order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Stadium table:
    +------+------------+-----------+
    | id   | visit_date | people    |
    +------+------------+-----------+
    | 1    | 2017-01-01 | 10        |
    | 2    | 2017-01-02 | 109       |
    | 3    | 2017-01-03 | 150       |
    | 4    | 2017-01-04 | 99        |
    | 5    | 2017-01-05 | 145       |
    | 6    | 2017-01-06 | 1455      |
    | 7    | 2017-01-07 | 199       |
    | 8    | 2017-01-09 | 188       |
    +------+------------+-----------+
    **Output:** 
    +------+------------+-----------+
    | id   | visit_date | people    |
    +------+------------+-----------+
    | 5    | 2017-01-05 | 145       |
    | 6    | 2017-01-06 | 1455      |
    | 7    | 2017-01-07 | 199       |
    | 8    | 2017-01-09 | 188       |
    +------+------------+-----------+
    **Explanation:** 
    The four rows with ids 5, 6, 7, and 8 have consecutive ids and each of them has >= 100 people attended. Note that row 8 was included even though the visit_date was not the next day after row 7.
    The rows with ids 2 and 3 are not included because we need at least three consecutive ids.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0601_HumanTrafficOfStadium.sql`](./Solution0601_HumanTrafficOfStadium.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83D\uDE4B\uD83C\uDFFB\u200D\u2640\uFE0F Hello, here are my solutions to the problem.**

**Please upvote to motivate me post future solutions. HAPPY CODING \u2764\uFE0F**

**Any suggestions and improvements are always welcome.**

**Solution 1: Preceding, following, very long \uD83E\uDD26\uD83C\uDFFB\u200D\u2640\uFE0F**

**\u2705 Runtime: 608 ms, faster than 26.31% of MySQL.**

**Solution 2: Windows function, long, not good, but easy to understand \uD83E\uDD37\uD83C\uDFFB\u200D\u2640\uFE0F**

**\u2705 Runtime: 347 ms, faster than 70.12% of MySQL.**

**Solution 3: Windows function, shorter and faster \uD83C\uDFAF**

**\u2705 Runtime: 290 ms, faster than 91.39% of MySQL.**

**If you like the solutions, please upvote \uD83D\uDD3C**

**For any questions, or discussions, comment below. \uD83D\uDC47\uFE0F**

_Explanation source: [original post](https://leetcode.com/problems/human-traffic-of-stadium/solutions/2483315/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
