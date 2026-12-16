<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1084 — Sales Analysis III

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1084** | 🟢 Easy | Database | [`Solution1084_SalesAnalysisIii.sql`](./Solution1084_SalesAnalysisIii.sql) | [Open Problem](https://leetcode.com/problems/sales-analysis-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Product`
    
    
    +--------------+---------+
    | Column Name  | Type    |
    +--------------+---------+
    | product_id   | int     |
    | product_name | varchar |
    | unit_price   | int     |
    +--------------+---------+
    product_id is the primary key (column with unique values) of this table.
    Each row of this table indicates the name and the price of each product.
    

Table: `Sales`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | seller_id   | int     |
    | product_id  | int     |
    | buyer_id    | int     |
    | sale_date   | date    |
    | quantity    | int     |
    | price       | int     |
    +-------------+---------+
    This table can have duplicate rows.
    product_id is a foreign key (reference column) to the Product table.
    Each row of this table contains some information about one sale.
    

Write a solution to report the **products** that were **only** sold in the first quarter of `2019`. That is, between `2019-01-01` and `2019-03-31` inclusive.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Product table:
    +------------+--------------+------------+
    | product_id | product_name | unit_price |
    +------------+--------------+------------+
    | 1          | S8           | 1000       |
    | 2          | G4           | 800        |
    | 3          | iPhone       | 1400       |
    +------------+--------------+------------+
    Sales table:
    +-----------+------------+----------+------------+----------+-------+
    | seller_id | product_id | buyer_id | sale_date  | quantity | price |
    +-----------+------------+----------+------------+----------+-------+
    | 1         | 1          | 1        | 2019-01-21 | 2        | 2000  |
    | 1         | 2          | 2        | 2019-02-17 | 1        | 800   |
    | 2         | 2          | 3        | 2019-06-02 | 1        | 800   |
    | 3         | 3          | 4        | 2019-05-13 | 2        | 2800  |
    +-----------+------------+----------+------------+----------+-------+
    **Output:** 
    +-------------+--------------+
    | product_id  | product_name |
    +-------------+--------------+
    | 1           | S8           |
    +-------------+--------------+
    **Explanation:** 
    The product with id 1 was only sold in the spring of 2019.
    The product with id 2 was sold in the spring of 2019 but was also sold after the spring of 2019.
    The product with id 3 was sold after spring 2019.
    We return only product 1 as it is the product that was only sold in the spring of 2019.

---

## 🗄️ SQL Queries

### 💡 Approach 1: 💯Very Simple sol with 🚀Logic explaination — [`Solution1084_SalesAnalysisIii.sql`](./Solution1084_SalesAnalysisIii.sql)

#### 📝 Explanation

**Intuition**

- We need to find products that were sold ONLY during Q1 2019 (Jan-Mar 2019)
- This means the earliest sale date should be >= 2019-01-01
 and the latest sale date should be <= 2019-03-31

**Approach**

 1. Join Product and Sales tables to get sales data for each product
 2. Group by product to analyze sales date range
 3. Use HAVING clause with MIN and MAX to ensure all sales fall within Q1 2019

**Logic**

 - MIN(s.sale_date) >= '2019-01-01' ensures no sales before Q1 2019
 - MAX(s.sale_date) <= '2019-03-31' ensures no sales after Q1 2019
 - Together, these conditions guarantee sales occurred ONLY in Q1 2019

**Complexity**

 Time: O(n + m) - where n is products, m is sales records (join + grouping)
 Space: O(k) - where k is number of products for grouping

_Explanation source: [original post](https://leetcode.com/problems/sales-analysis-iii/solutions/7347886/)_

```sql
# Write your MySQL query statement below

SELECT p.product_id ,p.product_name
FROM product p
JOIN sales s
    ON p.product_id=s.product_id
GROUP BY p.product_id,p.product_name
HAVING MIN(s.sale_date)>= '2019-01-01'
    AND MAX(s.sale_date)<= '2019-03-31';
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1084_SalesAnalysisIiiTest.sql`](../../../../../../test/sql/sql/lc_1084_sales_analysis_iii/Solution1084_SalesAnalysisIiiTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
