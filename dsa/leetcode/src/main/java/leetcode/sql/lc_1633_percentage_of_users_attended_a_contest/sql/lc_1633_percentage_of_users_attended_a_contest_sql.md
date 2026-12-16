<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1633 — Percentage of Users Attended a Contest

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1633** | 🟢 Easy | Database | [`Solution1633_PercentageOfUsersAttendedAContest_Approach1.sql`](./Solution1633_PercentageOfUsersAttendedAContest_Approach1.sql) · [`Solution1633_PercentageOfUsersAttendedAContest_Approach2.sql`](./Solution1633_PercentageOfUsersAttendedAContest_Approach2.sql) | [Open Problem](https://leetcode.com/problems/percentage-of-users-attended-a-contest/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Users`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | user_id     | int     |
    | user_name   | varchar |
    +-------------+---------+
    user_id is the primary key (column with unique values) for this table.
    Each row of this table contains the name and the id of a user.
    

Table: `Register`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | contest_id  | int     |
    | user_id     | int     |
    +-------------+---------+
    (contest_id, user_id) is the primary key (combination of columns with unique values) for this table.
    Each row of this table contains the id of a user and the contest they registered into.
    

Write a solution to find the percentage of the users registered in each contest rounded to **two decimals**.

Return the result table ordered by `percentage` in **descending order**. In case of a tie, order it by `contest_id` in **ascending order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Users table:
    +---------+-----------+
    | user_id | user_name |
    +---------+-----------+
    | 6       | Alice     |
    | 2       | Bob       |
    | 7       | Alex      |
    +---------+-----------+
    Register table:
    +------------+---------+
    | contest_id | user_id |
    +------------+---------+
    | 215        | 6       |
    | 209        | 2       |
    | 208        | 2       |
    | 210        | 6       |
    | 208        | 6       |
    | 209        | 7       |
    | 209        | 6       |
    | 215        | 7       |
    | 208        | 7       |
    | 210        | 2       |
    | 207        | 2       |
    | 210        | 7       |
    +------------+---------+
    **Output:** 
    +------------+------------+
    | contest_id | percentage |
    +------------+------------+
    | 208        | 100.0      |
    | 209        | 100.0      |
    | 210        | 100.0      |
    | 215        | 66.67      |
    | 207        | 33.33      |
    +------------+------------+
    **Explanation:** 
    All the users registered in contests 208, 209, and 210. The percentage is 100% and we sort them in the answer table by contest_id in ascending order.
    Alice and Alex registered in contest 215 and the percentage is ((2/3) * 100) = 66.67%
    Bob registered in contest 207 and the percentage is ((1/3) * 100) = 33.33%

---

## 🗄️ SQL Queries

### 💡 Approach 1: Official Editorial #1 — [`Solution1633_PercentageOfUsersAttendedAContest_Approach1.sql`](./Solution1633_PercentageOfUsersAttendedAContest_Approach1.sql)

```sql
SELECT 
  contest_id, -- The ID of the contest
  ROUND(
    COUNT(DISTINCT user_id) * 100 / ( -- Calculate the percentage of users
      SELECT 
        COUNT(user_id) -- Total number of unique users
      FROM 
        Users
    ), 
    2
  ) AS percentage -- The percentage of users registered for each contest, rounded to 2 decimal places
FROM 
  Register -- The table containing registration information
GROUP BY 
  contest_id -- Group the data by contest ID
ORDER BY 
  percentage DESC, -- Order the results by percentage in descending order
  contest_id; -- Then order by contest ID for ties;
```

### 💡 Approach 2: ✅Simple sol with 💯Logic explaination — [`Solution1633_PercentageOfUsersAttendedAContest_Approach2.sql`](./Solution1633_PercentageOfUsersAttendedAContest_Approach2.sql)

#### 📝 Explanation

**Intuition**

- We need to calculate the percentage of total users who registered for each contest
- Percentage = (Number of users in contest / Total number of users) × 100

**Approach**

- 1. Join Register with Users to get all registrations
 2. Count distinct users per contest using GROUP BY
 3. Calculate percentage by dividing by total users count
 4. Round to 2 decimal places and order by percentage DESC, contest_id ASC

**Logic**

 - COUNT(DISTINCT u.user_id) counts unique users in each contest
 - (SELECT COUNT(*) FROM users) gets total number of users
 - Multiply by 100 to convert to percentage
 - ROUND(..., 2) ensures 2 decimal places
 - ORDER BY handles the required sorting

**Complexity**

 Time: O(n + m) - where n is users, m is registrations (join + grouping)
 Space: O(k) - where k is number of contests

_Explanation source: [original post](https://leetcode.com/problems/percentage-of-users-attended-a-contest/solutions/7349856/)_

```sql
# Write your MySQL query statement below

SELECT 
    contest_id
    ,ROUND(COUNT(DISTINCT u.user_id)*100 / (SELECT COUNT(*) FROM users),2) AS percentage
FROM users u
JOIN register r
    ON u.user_id=r.user_id
GROUP BY r.contest_id
ORDER BY percentage DESC, r.contest_id ASC;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1633_PercentageOfUsersAttendedAContest_Approach1Test.sql`](../../../../../../test/sql/sql/lc_1633_percentage_of_users_attended_a_contest/Solution1633_PercentageOfUsersAttendedAContest_Approach1Test.sql)
- [`Solution1633_PercentageOfUsersAttendedAContest_Approach2Test.sql`](../../../../../../test/sql/sql/lc_1633_percentage_of_users_attended_a_contest/Solution1633_PercentageOfUsersAttendedAContest_Approach2Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
