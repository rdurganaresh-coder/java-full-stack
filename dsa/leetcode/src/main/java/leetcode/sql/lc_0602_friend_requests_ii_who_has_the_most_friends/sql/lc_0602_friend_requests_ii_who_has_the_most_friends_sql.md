<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #602 — Friend Requests II: Who Has the Most Friends

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#602** | 🟡 Medium | Database | [`Solution0602_FriendRequestsIiWhoHasTheMostFriends.sql`](./Solution0602_FriendRequestsIiWhoHasTheMostFriends.sql) | [Open Problem](https://leetcode.com/problems/friend-requests-ii-who-has-the-most-friends/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `RequestAccepted`
    
    
    +----------------+---------+
    | Column Name    | Type    |
    +----------------+---------+
    | requester_id   | int     |
    | accepter_id    | int     |
    | accept_date    | date    |
    +----------------+---------+
    (requester_id, accepter_id) is the primary key (combination of columns with unique values) for this table.
    This table contains the ID of the user who sent the request, the ID of the user who received the request, and the date when the request was accepted.
    

Write a solution to find the people who have the most friends and the most friends number.

The test cases are generated so that only one person has the most friends.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    RequestAccepted table:
    +--------------+-------------+-------------+
    | requester_id | accepter_id | accept_date |
    +--------------+-------------+-------------+
    | 1            | 2           | 2016/06/03  |
    | 1            | 3           | 2016/06/08  |
    | 2            | 3           | 2016/06/08  |
    | 3            | 4           | 2016/06/09  |
    +--------------+-------------+-------------+
    **Output:** 
    +----+-----+
    | id | num |
    +----+-----+
    | 3  | 3   |
    +----+-----+
    **Explanation:** 
    The person with id 3 is a friend of people 1, 2, and 4, so he has three friends in total, which is the most number than any others.
    

**Follow up:** In the real world, multiple people could have the same most number of friends. Could you find all these people in this case?

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0602_FriendRequestsIiWhoHasTheMostFriends.sql`](./Solution0602_FriendRequestsIiWhoHasTheMostFriends.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/friend-requests-ii-who-has-the-most-friends/solutions/3803211/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
