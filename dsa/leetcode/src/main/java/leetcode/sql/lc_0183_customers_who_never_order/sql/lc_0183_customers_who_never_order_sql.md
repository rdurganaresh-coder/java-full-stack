<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #183 — Customers Who Never Order

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#183** | 🟢 Easy | Database | [`Solution0183_CustomersWhoNeverOrder.sql`](./Solution0183_CustomersWhoNeverOrder.sql) | [Open Problem](https://leetcode.com/problems/customers-who-never-order/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Customers`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | id          | int     |
    | name        | varchar |
    +-------------+---------+
    id is the primary key (column with unique values) for this table.
    Each row of this table indicates the ID and name of a customer.
    

Table: `Orders`
    
    
    +-------------+------+
    | Column Name | Type |
    +-------------+------+
    | id          | int  |
    | customerId  | int  |
    +-------------+------+
    id is the primary key (column with unique values) for this table.
    customerId is a foreign key (reference columns) of the ID from the Customers table.
    Each row of this table indicates the ID of an order and the ID of the customer who ordered it.
    

Write a solution to find all customers who never order anything.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Customers table:
    +----+-------+
    | id | name  |
    +----+-------+
    | 1  | Joe   |
    | 2  | Henry |
    | 3  | Sam   |
    | 4  | Max   |
    +----+-------+
    Orders table:
    +----+------------+
    | id | customerId |
    +----+------------+
    | 1  | 3          |
    | 2  | 1          |
    +----+------------+
    **Output:** 
    +-----------+
    | Customers |
    +-----------+
    | Henry     |
    | Max       |
    +-----------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0183_CustomersWhoNeverOrder.sql`](./Solution0183_CustomersWhoNeverOrder.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

To find customers who **never placed any orders**, you need to identify missing relationships between two tables.

---

**Approach**

We use a `LEFT JOIN` to include all customers, even those without matches in the `Orders` table. Then we filter only those where `Orders.customerId` is `NULL`, which means **no corresponding order exists**.

---

**Complexity**

**Time Complexity:**
- \( O(n) \) — Scans all customer rows, joining them with the orders.

**Space Complexity:**
- \( O(n) \) — Depends on the output size (resulting unmatched customers).

---

_Explanation source: [original post](https://leetcode.com/problems/customers-who-never-order/solutions/6626996/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
