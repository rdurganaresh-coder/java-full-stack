<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1934 — Confirmation Rate

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1934** | 🟡 Medium | Database | [`Solution1934_ConfirmationRate.sql`](./Solution1934_ConfirmationRate.sql) | [Open Problem](https://leetcode.com/problems/confirmation-rate/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Signups`
    
    
    +----------------+----------+
    | Column Name    | Type     |
    +----------------+----------+
    | user_id        | int      |
    | time_stamp     | datetime |
    +----------------+----------+
    user_id is the column of unique values for this table.
    Each row contains information about the signup time for the user with ID user_id.
    

Table: `Confirmations`
    
    
    +----------------+----------+
    | Column Name    | Type     |
    +----------------+----------+
    | user_id        | int      |
    | time_stamp     | datetime |
    | action         | ENUM     |
    +----------------+----------+
    (user_id, time_stamp) is the primary key (combination of columns with unique values) for this table.
    user_id is a foreign key (reference column) to the Signups table.
    action is an ENUM (category) of the type ('confirmed', 'timeout')
    Each row of this table indicates that the user with ID user_id requested a confirmation message at time_stamp and that confirmation message was either confirmed ('confirmed') or expired without confirming ('timeout').
    

The **confirmation rate** of a user is the number of `'confirmed'` messages divided by the total number of requested confirmation messages. The confirmation rate of a user that did not request any confirmation messages is `0`. Round the confirmation rate to **two decimal** places.

Write a solution to find the **confirmation rate** of each user.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Signups table:
    +---------+---------------------+
    | user_id | time_stamp          |
    +---------+---------------------+
    | 3       | 2020-03-21 10:16:13 |
    | 7       | 2020-01-04 13:57:59 |
    | 2       | 2020-07-29 23:09:44 |
    | 6       | 2020-12-09 10:39:37 |
    +---------+---------------------+
    Confirmations table:
    +---------+---------------------+-----------+
    | user_id | time_stamp          | action    |
    +---------+---------------------+-----------+
    | 3       | 2021-01-06 03:30:46 | timeout   |
    | 3       | 2021-07-14 14:00:00 | timeout   |
    | 7       | 2021-06-12 11:57:29 | confirmed |
    | 7       | 2021-06-13 12:58:28 | confirmed |
    | 7       | 2021-06-14 13:59:27 | confirmed |
    | 2       | 2021-01-22 00:00:00 | confirmed |
    | 2       | 2021-02-28 23:59:59 | timeout   |
    +---------+---------------------+-----------+
    **Output:** 
    +---------+-------------------+
    | user_id | confirmation_rate |
    +---------+-------------------+
    | 6       | 0.00              |
    | 3       | 0.00              |
    | 7       | 1.00              |
    | 2       | 0.50              |
    +---------+-------------------+
    **Explanation:** 
    User 6 did not request any confirmation messages. The confirmation rate is 0.
    User 3 made 2 requests and both timed out. The confirmation rate is 0.
    User 7 made 3 requests and all were confirmed. The confirmation rate is 1.
    User 2 made 2 requests where one was confirmed and the other timed out. The confirmation rate is 1 / 2 = 0.5.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Easy and Simple Solution — [`Solution1934_ConfirmationRate.sql`](./Solution1934_ConfirmationRate.sql)

#### 📝 Explanation

**Please Like ❤️**

**Intuition**

We need to calculate the confirmation rate for each user, which is the ratio of **'confirmed' actions** to **total actions** for each user.

**Approach**

1. **Join `Signups` with `Confirmations`:**
   - Use a **LEFT JOIN** to include users who might not have any confirmations.
2. **Calculate Confirmation Rate:**
   - Use `AVG(action = 'confirmed')` to count the percentage of confirmed actions per user.
   - If no confirmations exist, `IFNULL` ensures a `0` value.
   - Round the result to **two decimal places**.
3. **Group by `user_id`** to compute the confirmation rate per user.

**Complexity**

- **Time Complexity:**
  $$O(n)$$ where `n` is the number of confirmations, as we scan and group by `user_id`.
- **Space Complexity:**
  $$O(1)$$ as no additional data structures are used beyond the query execution.

_Explanation source: [original post](https://leetcode.com/problems/confirmation-rate/solutions/6365844/)_

```sql
# Write your MySQL query statement below
select A.user_id , round(ifnull(avg(action='confirmed'),0),2) AS confirmation_rate
from Signups as A
left join Confirmations As B
on A.user_id=B.user_id
group by A.user_id;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1934_ConfirmationRateTest.sql`](../../../../../../test/sql/sql/lc_1934_confirmation_rate/Solution1934_ConfirmationRateTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
