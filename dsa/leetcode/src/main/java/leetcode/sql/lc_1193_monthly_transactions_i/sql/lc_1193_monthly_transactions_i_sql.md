<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1193 — Monthly Transactions I

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1193** | 🟡 Medium | Database | [`Solution1193_MonthlyTransactionsI.sql`](./Solution1193_MonthlyTransactionsI.sql) | [Open Problem](https://leetcode.com/problems/monthly-transactions-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Transactions`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | id            | int     |
    | country       | varchar |
    | state         | enum    |
    | amount        | int     |
    | trans_date    | date    |
    +---------------+---------+
    id is the primary key of this table.
    The table has information about incoming transactions.
    The state column is an enum of type ["approved", "declined"].
    

Write an SQL query to find for each month and country, the number of transactions and their total amount, the number of approved transactions and their total amount.

Return the result table in **any order**.

The query result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Transactions table:
    +------+---------+----------+--------+------------+
    | id   | country | state    | amount | trans_date |
    +------+---------+----------+--------+------------+
    | 121  | US      | approved | 1000   | 2018-12-18 |
    | 122  | US      | declined | 2000   | 2018-12-19 |
    | 123  | US      | approved | 2000   | 2019-01-01 |
    | 124  | DE      | approved | 2000   | 2019-01-07 |
    +------+---------+----------+--------+------------+
    **Output:** 
    +----------+---------+-------------+----------------+--------------------+-----------------------+
    | month    | country | trans_count | approved_count | trans_total_amount | approved_total_amount |
    +----------+---------+-------------+----------------+--------------------+-----------------------+
    | 2018-12  | US      | 2           | 1              | 3000               | 1000                  |
    | 2019-01  | US      | 1           | 1              | 2000               | 2000                  |
    | 2019-01  | DE      | 1           | 1              | 2000               | 2000                  |
    +----------+---------+-------------+----------------+--------------------+-----------------------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution1193_MonthlyTransactionsI.sql`](./Solution1193_MonthlyTransactionsI.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The goal is to aggregate transaction data by month and country. We need to count the total number of transactions and approved transactions, and sum the transaction amounts both overall and for approved transactions only.

**Approach**

1. ***Extract Month and Year:***
    Use the `LEFT` function to get the `YYYY-MM` part from the `trans_date`. The LEFT() function extracts a number of characters from a string (starting from left).

2. ***Group By Month and Country:***
    Group the transactions by the extracted month and country.

3. ***Count Transactions:***
    Use `COUNT(id)` to count all transactions per group.

4. ***Count Approved Transactions:***
    Use `SUM(state = \'approved\')` to count approved transactions, leveraging the fact that boolean expressions return 1 for true and 0 for false.

5. ***Sum Total Amounts:***
    Use `SUM(amount)` to sum the transaction amounts for all transactions per group.

6. ***Sum Approved Amounts:***
    Use `SUM((state = \'approved\') * amount)` to sum the transaction amounts for approved transactions, ensuring only approved amounts are summed.

_Explanation source: [original post](https://leetcode.com/problems/monthly-transactions-i/solutions/5549341/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
