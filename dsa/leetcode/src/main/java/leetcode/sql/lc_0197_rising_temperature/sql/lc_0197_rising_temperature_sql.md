<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #197 — Rising Temperature

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#197** | 🟢 Easy | Database | [`Solution0197_RisingTemperature.sql`](./Solution0197_RisingTemperature.sql) | [Open Problem](https://leetcode.com/problems/rising-temperature/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Weather`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | id            | int     |
    | recordDate    | date    |
    | temperature   | int     |
    +---------------+---------+
    id is the column with unique values for this table.
    There are no different rows with the same recordDate.
    This table contains information about the temperature on a certain day.
    

Write a solution to find all dates' `id` with higher temperatures compared to its previous calendar dates (yesterday).

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Weather table:
    +----+------------+-------------+
    | id | recordDate | temperature |
    +----+------------+-------------+
    | 1  | 2015-01-01 | 10          |
    | 2  | 2015-01-02 | 25          |
    | 3  | 2015-01-03 | 20          |
    | 4  | 2015-01-04 | 30          |
    +----+------------+-------------+
    **Output:** 
    +----+
    | id |
    +----+
    | 2  |
    | 4  |
    +----+
    **Explanation:** 
    In 2015-01-02, the temperature was higher than the previous day (10 -> 25).
    In 2015-01-04, the temperature was higher than the previous day (20 -> 30).

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0197_RisingTemperature.sql`](./Solution0197_RisingTemperature.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please upvote if you find this helpful. \u270C**

**Intuition**

The problem requires us to find all the dates with higher temperatures compared to their previous dates (yesterday). To solve this, we need to compare each date\'s temperature with the temperature of the previous date.

**Approach**

To solve the problem, we can use the following approach:

1. Join the Weather table with itself, denoting the first occurrence as `w1` and the second occurrence as `w2`.
2. Compare the dates of `w1` and `w2` using the `DATEDIFF()` function to check if they are consecutive days (with a difference of 1 day).
3. Add a condition in the WHERE clause to select the rows where the temperature of `w1` is greater than the temperature of `w2`.
4. Select the `id` of `w1` as the result.

The SQL query for the above approach is as follows:

```sql
SELECT w1.id
FROM Weather w1, Weather w2
WHERE DATEDIFF(w1.recordDate, w2.recordDate) = 1 AND w1.temperature > w2.temperature;

_Explanation source: [original post](https://leetcode.com/problems/rising-temperature/solutions/3716884/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
