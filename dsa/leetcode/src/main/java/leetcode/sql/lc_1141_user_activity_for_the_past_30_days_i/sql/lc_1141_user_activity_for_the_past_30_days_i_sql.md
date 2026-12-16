<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1141 — User Activity for the Past 30 Days I

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1141** | 🟢 Easy | Database | [`Solution1141_UserActivityForThePast30DaysI.sql`](./Solution1141_UserActivityForThePast30DaysI.sql) | [Open Problem](https://leetcode.com/problems/user-activity-for-the-past-30-days-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Activity`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | user_id       | int     |
    | session_id    | int     |
    | activity_date | date    |
    | activity_type | enum    |
    +---------------+---------+
    This table may have duplicate rows.
    The activity_type column is an ENUM (category) of type ('open_session', 'end_session', 'scroll_down', 'send_message').
    The table shows the user activities for a social media website. 
    Note that each session belongs to exactly one user.
    

Write a solution to find the daily active user count for a period of `30` days ending `2019-07-27` inclusively. A user was active on someday if they made at least one activity on that day.

Return the result table in **any order**.

The result format is in the following example.

Note: **Any** activity from (`'open_session'`, `'end_session'`, `'scroll_down'`, `'send_message'`) will be considered valid activity for a user to be considered active on a day.

**Example 1:**
    
    
    **Input:** 
    Activity table:
    +---------+------------+---------------+---------------+
    | user_id | session_id | activity_date | activity_type |
    +---------+------------+---------------+---------------+
    | 1       | 1          | 2019-07-20    | open_session  |
    | 1       | 1          | 2019-07-20    | scroll_down   |
    | 1       | 1          | 2019-07-20    | end_session   |
    | 2       | 4          | 2019-07-20    | open_session  |
    | 2       | 4          | 2019-07-21    | send_message  |
    | 2       | 4          | 2019-07-21    | end_session   |
    | 3       | 2          | 2019-07-21    | open_session  |
    | 3       | 2          | 2019-07-21    | send_message  |
    | 3       | 2          | 2019-07-21    | end_session   |
    | 4       | 3          | 2019-06-25    | open_session  |
    | 4       | 3          | 2019-06-25    | end_session   |
    +---------+------------+---------------+---------------+
    **Output:** 
    +------------+--------------+ 
    | day        | active_users |
    +------------+--------------+ 
    | 2019-07-20 | 2            |
    | 2019-07-21 | 2            |
    +------------+--------------+ 
    **Explanation:** Note that we do not care about days with zero active users.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution1141_UserActivityForThePast30DaysI.sql`](./Solution1141_UserActivityForThePast30DaysI.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

We have to count the users datewise. Ensure to count users distinctly as a user can log in multiple times during a particular day. Also, we want to count between a specific period of date.

Step-by-step solution

1. SELECT the columns to display

2. Define the condition of the dates by using the WHERE clause.

3. Lastly, group the results by date

_Explanation source: [original post](https://leetcode.com/problems/user-activity-for-the-past-30-days-i/solutions/1961049/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
