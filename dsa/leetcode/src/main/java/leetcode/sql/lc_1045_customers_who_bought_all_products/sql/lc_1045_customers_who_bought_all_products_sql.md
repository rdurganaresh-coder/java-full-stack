<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1045 — Customers Who Bought All Products

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1045** | 🟡 Medium | Database | [`Solution1045_CustomersWhoBoughtAllProducts.sql`](./Solution1045_CustomersWhoBoughtAllProducts.sql) | [Open Problem](https://leetcode.com/problems/customers-who-bought-all-products/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Customer`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | customer_id | int     |
    | product_key | int     |
    +-------------+---------+
    This table may contain duplicates rows. 
    customer_id is not NULL.
    product_key is a foreign key (reference column) to Product table.
    

Table: `Product`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | product_key | int     |
    +-------------+---------+
    product_key is the primary key (column with unique values) for this table.
    

Write a solution to report the customer ids from the `Customer` table that bought all the products in the `Product` table.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Customer table:
    +-------------+-------------+
    | customer_id | product_key |
    +-------------+-------------+
    | 1           | 5           |
    | 2           | 6           |
    | 3           | 5           |
    | 3           | 6           |
    | 1           | 6           |
    +-------------+-------------+
    Product table:
    +-------------+
    | product_key |
    +-------------+
    | 5           |
    | 6           |
    +-------------+
    **Output:** 
    +-------------+
    | customer_id |
    +-------------+
    | 1           |
    | 3           |
    +-------------+
    **Explanation:** 
    The customers who bought all the products (5 and 6) are customers with IDs 1 and 3.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Easy and Simple Solution | Beginner-friendly🚀 — [`Solution1045_CustomersWhoBoughtAllProducts.sql`](./Solution1045_CustomersWhoBoughtAllProducts.sql)

#### 📝 Explanation

**Intuition**

We need to find customers who have purchased **all available products** listed in the `Product` table. This means:
1. Counting the number of **distinct products** each customer has purchased.
2. Comparing it with the **total number of products** in the `Product` table.
3. Returning only those `customer_id`s who have bought every product at least once.

**Approach**

1. **Count the total number of products**
   - Use `SELECT COUNT(product_key) FROM Product` to get the total product count.

2. **Count distinct products purchased by each customer**
   - Use `GROUP BY customer_id` to process each customer separately.
   - Use `HAVING COUNT(DISTINCT product_key) = (total products)` to filter customers who bought every product.

3. **Return only the qualifying `customer_id`s**
   - The `HAVING` clause ensures we include only customers who have purchased all products.

**Complexity Analysis**

- **Counting total products (`SELECT COUNT(product_key) FROM Product`)**
  - Runs in **O(P)**, where `P` is the number of products.

- **Grouping and counting distinct purchases (`GROUP BY customer_id HAVING COUNT(DISTINCT product_key)`)**
  - Sorting and grouping operations run in **O(N log C)**, where `C` is the number of unique customers.
  - Counting distinct products per customer runs in **O(N log K)**, where `K` is the number of unique products per customer.

**Overall Complexity**

- The dominant factor is **grouping and distinct counting**, leading to an approximate **O(N log C + P) ≈ O(N log N)** complexity in the worst case.

_Explanation source: [original post](https://leetcode.com/problems/customers-who-bought-all-products/solutions/6404333/)_

```sql
# Write your MySQL query statement below
select customer_id
from Customer
group by customer_id
having count(distinct product_key) = (select count(product_key) from Product);
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1045_CustomersWhoBoughtAllProductsTest.sql`](../../../../../../test/sql/sql/lc_1045_customers_who_bought_all_products/Solution1045_CustomersWhoBoughtAllProductsTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
