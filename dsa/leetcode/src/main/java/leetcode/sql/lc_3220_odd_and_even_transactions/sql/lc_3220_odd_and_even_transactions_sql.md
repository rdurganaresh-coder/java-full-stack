<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #3220 — Odd and Even Transactions

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3220** | 🟡 Medium | Database | [`Solution3220_OddAndEvenTransactions.sql`](./Solution3220_OddAndEvenTransactions.sql) | [Open Problem](https://leetcode.com/problems/odd-and-even-transactions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `transactions`
    
    
    +------------------+------+
    | Column Name      | Type | 
    +------------------+------+
    | transaction_id   | int  |
    | amount           | int  |
    | transaction_date | date |
    +------------------+------+
    The transactions_id column uniquely identifies each row in this table.
    Each row of this table contains the transaction id, amount and transaction date.
    

Write a solution to find the **sum of amounts** for **odd** and **even** transactions for each day. If there are no odd or even transactions for a specific date, display as `0`.

Return _the result table ordered by_ `transaction_date` _in**ascending** order_.

The result format is in the following example.

**Example:**

**Input:**

`transactions` table:
    
    
    +----------------+--------+------------------+
    | transaction_id | amount | transaction_date |
    +----------------+--------+------------------+
    | 1              | 150    | 2024-07-01       |
    | 2              | 200    | 2024-07-01       |
    | 3              | 75     | 2024-07-01       |
    | 4              | 300    | 2024-07-02       |
    | 5              | 50     | 2024-07-02       |
    | 6              | 120    | 2024-07-03       |
    +----------------+--------+------------------+
      

**Output:**
    
    
    +------------------+---------+----------+
    | transaction_date | odd_sum | even_sum |
    +------------------+---------+----------+
    | 2024-07-01       | 75      | 350      |
    | 2024-07-02       | 0       | 350      |
    | 2024-07-03       | 0       | 120      |
    +------------------+---------+----------+
      

**Explanation:**

  * For transaction dates: 
    * 2024-07-01: 
      * Sum of amounts for odd transactions: 75
      * Sum of amounts for even transactions: 150 + 200 = 350
    * 2024-07-02: 
      * Sum of amounts for odd transactions: 0
      * Sum of amounts for even transactions: 300 + 50 = 350
    * 2024-07-03: 
      * Sum of amounts for odd transactions: 0
      * Sum of amounts for even transactions: 120



**Note:** The output table is ordered by `transaction_date` in ascending order.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution3220_OddAndEvenTransactions.sql`](./Solution3220_OddAndEvenTransactions.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**🚀 The Conditional Aggregation Pattern Every SQL Learner Should Know**

---
**💡 Key Insight**

Use **conditional aggregation** to calculate multiple metrics in a single query.

- `amount % 2 = 1` → Odd sum
- `amount % 2 = 0` → Even sum

`COALESCE()` converts `NULL` values to `0`, ensuring clean output.

---

**⏱️ Complexity**

- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(1)`
---

_Explanation source: [original post](https://leetcode.com/problems/odd-and-even-transactions/solutions/8328582/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
