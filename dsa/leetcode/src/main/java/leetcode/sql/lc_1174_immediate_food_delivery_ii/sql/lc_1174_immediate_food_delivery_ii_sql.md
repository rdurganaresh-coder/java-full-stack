<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1174 — Immediate Food Delivery II

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1174** | 🟡 Medium | Database | [`Solution1174_ImmediateFoodDeliveryIi.sql`](./Solution1174_ImmediateFoodDeliveryIi.sql) | [Open Problem](https://leetcode.com/problems/immediate-food-delivery-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Delivery`
    
    
    +-----------------------------+---------+
    | Column Name                 | Type    |
    +-----------------------------+---------+
    | delivery_id                 | int     |
    | customer_id                 | int     |
    | order_date                  | date    |
    | customer_pref_delivery_date | date    |
    +-----------------------------+---------+
    delivery_id is the column of unique values of this table.
    The table holds information about food delivery to customers that make orders at some date and specify a preferred delivery date (on the same order date or after it).
    

If the customer's preferred delivery date is the same as the order date, then the order is called **immediate;** otherwise, it is called **scheduled**.

The **first order** of a customer is the order with the earliest order date that the customer made. It is guaranteed that a customer has precisely one first order.

Write a solution to find the percentage of immediate orders in the first orders of all customers, **rounded to 2 decimal places**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Delivery table:
    +-------------+-------------+------------+-----------------------------+
    | delivery_id | customer_id | order_date | customer_pref_delivery_date |
    +-------------+-------------+------------+-----------------------------+
    | 1           | 1           | 2019-08-01 | 2019-08-02                  |
    | 2           | 2           | 2019-08-02 | 2019-08-02                  |
    | 3           | 1           | 2019-08-11 | 2019-08-12                  |
    | 4           | 3           | 2019-08-24 | 2019-08-24                  |
    | 5           | 3           | 2019-08-21 | 2019-08-22                  |
    | 6           | 2           | 2019-08-11 | 2019-08-13                  |
    | 7           | 4           | 2019-08-09 | 2019-08-09                  |
    +-------------+-------------+------------+-----------------------------+
    **Output:** 
    +----------------------+
    | immediate_percentage |
    +----------------------+
    | 50.00                |
    +----------------------+
    **Explanation:** 
    The customer id 1 has a first order with delivery id 1 and it is scheduled.
    The customer id 2 has a first order with delivery id 2 and it is immediate.
    The customer id 3 has a first order with delivery id 5 and it is scheduled.
    The customer id 4 has a first order with delivery id 7 and it is immediate.
    Hence, half the customers have immediate first orders.

---

## 🗄️ SQL Queries

### 💡 Approach 1:  ✅easy solution | SQL, MYSQL, MSSQL, PostgreSQL | 💯 100% test case pass — [`Solution1174_ImmediateFoodDeliveryIi.sql`](./Solution1174_ImmediateFoodDeliveryIi.sql)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

The problem asks us to calculate what percentage of customers placed their first order as an "immediate delivery" — where the order date equals the customer's preferred delivery date.

Since we're only interested in the **first order per customer**, the key idea is to:
1. Identify the first (earliest) order per customer.
2. Check if that first order was immediate.
3. Calculate the percentage of such immediate orders over all first orders.

---

**Approach**

<!-- Describe your approach to solving the problem. -->

1. **Subquery:**
   Use `GROUP BY customer_id` with `MIN(order_date)` to get the first order date for each customer.

2. **Filtering:**
   In the outer query, use `WHERE (customer_id, order_date) IN (...)` to keep only those rows that match each customer’s first order.

3. **Classification:**
   Use a `CASE` statement to assign `1` for immediate orders (`order_date = customer_pref_delivery_date`), and `0` otherwise.

4. **Aggregation and Formatting:**
   - Use `SUM()` to count immediate orders.
   - Use `COUNT(*)` to count total first orders.
   - Multiply by `100.0` and use `ROUND(..., 2)` to return a percentage rounded to 2 decimal places.

---

**Complexity**

- Time complexity:
  $$O(n)$$
  - We scan the table to group by customer and get the minimum order date.
  - Another scan filters rows based on customer_id and order_date pairs.

- Space complexity:
  $$O(k)$$
  - Where **k** is the number of distinct customers.
  - We need space to hold the grouped results in the subquery.

_Explanation source: [original post](https://leetcode.com/problems/immediate-food-delivery-ii/solutions/6846135/)_

```sql
# Write your MySQL query statement below
SELECT 
    ROUND(
        100.0 * SUM(CASE WHEN order_date = customer_pref_delivery_date THEN 1 ELSE 0 END) / COUNT(*), 
        2
    ) AS immediate_percentage
FROM Delivery
WHERE (customer_id, order_date) IN (
    SELECT customer_id, MIN(order_date)
    FROM Delivery
    GROUP BY customer_id
);
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1174_ImmediateFoodDeliveryIiTest.sql`](../../../../../../test/sql/sql/lc_1174_immediate_food_delivery_ii/Solution1174_ImmediateFoodDeliveryIiTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
