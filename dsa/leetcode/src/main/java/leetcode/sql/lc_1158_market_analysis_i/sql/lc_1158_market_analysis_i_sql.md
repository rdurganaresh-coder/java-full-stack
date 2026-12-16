<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1158 — Market Analysis I

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1158** | 🟡 Medium | Database | [`Solution1158_MarketAnalysisI.sql`](./Solution1158_MarketAnalysisI.sql) | [Open Problem](https://leetcode.com/problems/market-analysis-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Users`
    
    
    +----------------+---------+
    | Column Name    | Type    |
    +----------------+---------+
    | user_id        | int     |
    | join_date      | date    |
    | favorite_brand | varchar |
    +----------------+---------+
    user_id is the primary key (column with unique values) of this table.
    This table has the info of the users of an online shopping website where users can sell and buy items.
    

Table: `Orders`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | order_id      | int     |
    | order_date    | date    |
    | item_id       | int     |
    | buyer_id      | int     |
    | seller_id     | int     |
    +---------------+---------+
    order_id is the primary key (column with unique values) of this table.
    item_id is a foreign key (reference column) to the Items table.
    buyer_id and seller_id are foreign keys to the Users table.
    

Table: `Items`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | item_id       | int     |
    | item_brand    | varchar |
    +---------------+---------+
    item_id is the primary key (column with unique values) of this table.
    

Write a solution to find for each user, the join date and the number of orders they made as a buyer in `2019`.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Users table:
    +---------+------------+----------------+
    | user_id | join_date  | favorite_brand |
    +---------+------------+----------------+
    | 1       | 2018-01-01 | Lenovo         |
    | 2       | 2018-02-09 | Samsung        |
    | 3       | 2018-01-19 | LG             |
    | 4       | 2018-05-21 | HP             |
    +---------+------------+----------------+
    Orders table:
    +----------+------------+---------+----------+-----------+
    | order_id | order_date | item_id | buyer_id | seller_id |
    +----------+------------+---------+----------+-----------+
    | 1        | 2019-08-01 | 4       | 1        | 2         |
    | 2        | 2018-08-02 | 2       | 1        | 3         |
    | 3        | 2019-08-03 | 3       | 2        | 3         |
    | 4        | 2018-08-04 | 1       | 4        | 2         |
    | 5        | 2018-08-04 | 1       | 3        | 4         |
    | 6        | 2019-08-05 | 2       | 2        | 4         |
    +----------+------------+---------+----------+-----------+
    Items table:
    +---------+------------+
    | item_id | item_brand |
    +---------+------------+
    | 1       | Samsung    |
    | 2       | Lenovo     |
    | 3       | LG         |
    | 4       | HP         |
    +---------+------------+
    **Output:** 
    +-----------+------------+----------------+
    | buyer_id  | join_date  | orders_in_2019 |
    +-----------+------------+----------------+
    | 1         | 2018-01-01 | 1              |
    | 2         | 2018-02-09 | 2              |
    | 3         | 2018-01-19 | 0              |
    | 4         | 2018-05-21 | 0              |
    +-----------+------------+----------------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution1158_MarketAnalysisI.sql`](./Solution1158_MarketAnalysisI.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

SELECT u.user_id as buyer_id, u.join_date, count(o.order_id) as \'orders_in_2019\'
FROM users u
LEFT JOIN Orders o
ON o.buyer_id=u.user_id AND YEAR(order_date)=\'2019\'
GROUP BY u.user_id

Q) Why is there no need to check for ISNULL here?
Because,
* FROM statement says select all rows of \'User\' table
* LEFT JOIN say s!elect only those rows of \'Orders\' table where buyer_id = user_id AND the Year of Order_Date is 2019,
* Now, when we do a COUNT then it returns non-null values and if all values are null then it returns 0, thus NULL would never be returned.

Q) Why can\'t we use WHERE Year is 2019 here?
Because, SQL query is executed in following order:
1. FROM
2.  WHERE
3.  GROUP BY
4.  HAVING
5.  SELECT
6.  ORDER BY ,
so, it removes the records for which no orders were placed in 2019 way before you can perform a GROUP BY or SELECT(COUNT).

_Explanation source: [original post](https://leetcode.com/problems/market-analysis-i/solutions/2319471/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
