<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1164 — Product Price at a Given Date

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1164** | 🟡 Medium | Database | [`Solution1164_ProductPriceAtAGivenDate.sql`](./Solution1164_ProductPriceAtAGivenDate.sql) | [Open Problem](https://leetcode.com/problems/product-price-at-a-given-date/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Products`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | product_id    | int     |
    | new_price     | int     |
    | change_date   | date    |
    +---------------+---------+
    (product_id, change_date) is the primary key (combination of columns with unique values) of this table.
    Each row of this table indicates that the price of some product was changed to a new price at some date.

Initially, all products have price 10.

Write a solution to find the prices of all products on the date `2019-08-16`.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Products table:
    +------------+-----------+-------------+
    | product_id | new_price | change_date |
    +------------+-----------+-------------+
    | 1          | 20        | 2019-08-14  |
    | 2          | 50        | 2019-08-14  |
    | 1          | 30        | 2019-08-15  |
    | 1          | 35        | 2019-08-16  |
    | 2          | 65        | 2019-08-17  |
    | 3          | 20        | 2019-08-18  |
    +------------+-----------+-------------+
    **Output:** 
    +------------+-------+
    | product_id | price |
    +------------+-------+
    | 2          | 50    |
    | 1          | 35    |
    | 3          | 10    |
    +------------+-------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: Easy SQL Query💻🤓 || Beginner Friendly🙌 — [`Solution1164_ProductPriceAtAGivenDate.sql`](./Solution1164_ProductPriceAtAGivenDate.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

We can find the last price before 2019-08-16 for products whose price has been changed on or before this date simply by using:

But, problem arises for the other product_id which do not have price change on or before this date. So we find those product_id and set their price as 10 using:

The final answer is union of these queries.

_Explanation source: [original post](https://leetcode.com/problems/product-price-at-a-given-date/solutions/3695543/)_

```sql
# Write your MySQL query statement below
select 
    distinct product_id,
    10 as price
from 
    products
group by
    product_id
having
    min(change_date) > "2019-08-16"

union

select 
    product_id, 
    new_price
from 
    Products 
where 
    (product_id, change_date) in(
                                select 
                                    product_id, 
                                    max(change_date) as recent_date
                                from 
                                    Products
                                where 
                                    change_date <= "2019-08-16"
                                group by 
                                    product_id
                                );
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1164_ProductPriceAtAGivenDateTest.sql`](../../../../../../test/sql/sql/lc_1164_product_price_at_a_given_date/Solution1164_ProductPriceAtAGivenDateTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
