<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #584 — Find Customer Referee

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#584** | 🟢 Easy | Database | [`Solution0584_FindCustomerReferee.sql`](./Solution0584_FindCustomerReferee.sql) | [Open Problem](https://leetcode.com/problems/find-customer-referee/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Customer`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | id          | int     |
    | name        | varchar |
    | referee_id  | int     |
    +-------------+---------+
    In SQL, id is the primary key column for this table.
    Each row of this table indicates the id of a customer, their name, and the id of the customer who referred them.
    

Find the names of the customer that are either:

  1. **referred by** any customer with `id != 2`.
  2. **not referred by** any customer.



Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Customer table:
    +----+------+------------+
    | id | name | referee_id |
    +----+------+------------+
    | 1  | Will | null       |
    | 2  | Jane | null       |
    | 3  | Alex | 2          |
    | 4  | Bill | null       |
    | 5  | Zack | 1          |
    | 6  | Mark | 2          |
    +----+------+------------+
    **Output:** 
    +------+
    | name |
    +------+
    | Will |
    | Jane |
    | Bill |
    | Zack |
    +------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0584_FindCustomerReferee.sql`](./Solution0584_FindCustomerReferee.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

SELECT name
FROM Customer
WHERE COALESCE(referee_id,0) <> 2;

here COALESCE  is used to replace NULL values with zero before checking whether it is equal to 2 or not.

_Explanation source: [original post](https://leetcode.com/problems/find-customer-referee/solutions/2398637/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
