<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #586 — Customer Placing the Largest Number of Orders

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#586** | 🟢 Easy | Database | [`Solution0586_CustomerPlacingTheLargestNumberOfOrders.sql`](./Solution0586_CustomerPlacingTheLargestNumberOfOrders.sql) | [Open Problem](https://leetcode.com/problems/customer-placing-the-largest-number-of-orders/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Orders`
    
    
    +-----------------+----------+
    | Column Name     | Type     |
    +-----------------+----------+
    | order_number    | int      |
    | customer_number | int      |
    +-----------------+----------+
    order_number is the primary key (column with unique values) for this table.
    This table contains information about the order ID and the customer ID.
    

Write a solution to find the `customer_number` for the customer who has placed **the largest number of orders**.

The test cases are generated so that **exactly one customer** will have placed more orders than any other customer.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Orders table:
    +--------------+-----------------+
    | order_number | customer_number |
    +--------------+-----------------+
    | 1            | 1               |
    | 2            | 2               |
    | 3            | 3               |
    | 4            | 3               |
    +--------------+-----------------+
    **Output:** 
    +-----------------+
    | customer_number |
    +-----------------+
    | 3               |
    +-----------------+
    **Explanation:** 
    The customer with number 3 has two orders, which is greater than either customer 1 or 2 because each of them only has one order. 
    So the result is customer_number 3.
    

**Follow up:** What if more than one customer has the largest number of orders, can you find all the `customer_number` in this case?

---

## 🗄️ SQL Queries

### 💡 Approach 1: 586. Customer Placing the Largest Number of Orders || Easy to Understand — [`Solution0586_CustomerPlacingTheLargestNumberOfOrders.sql`](./Solution0586_CustomerPlacingTheLargestNumberOfOrders.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

```
select customer_number from Orders group by customer_number order by count(customer_number) desc limit 1;

Explanation:
// First we need to select customer_number from Orders
// Then we need to group by the same column i.e customer_number
// After that count the occurences of values in customer_number and then with the help of desc (descending) keyword I have converted it into descending order
// In the end I have used limit 1 so that only the max occurring element is shown in the output table

_Explanation source: [original post](https://leetcode.com/problems/customer-placing-the-largest-number-of-orders/solutions/1916054/)_

```sql
# Write your MySQL query statement below

select customer_number
from orders
group by customer_number
order by count(*) DESC limit 1;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution0586_CustomerPlacingTheLargestNumberOfOrdersTest.sql`](../../../../../../test/sql/sql/lc_0586_customer_placing_the_largest_number_of_orders/Solution0586_CustomerPlacingTheLargestNumberOfOrdersTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
