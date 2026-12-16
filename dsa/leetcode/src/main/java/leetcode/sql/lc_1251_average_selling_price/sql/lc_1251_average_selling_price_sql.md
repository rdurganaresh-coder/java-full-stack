<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1251 — Average Selling Price

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1251** | 🟢 Easy | Database | [`Solution1251_AverageSellingPrice.sql`](./Solution1251_AverageSellingPrice.sql) | [Open Problem](https://leetcode.com/problems/average-selling-price/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Prices`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | product_id    | int     |
    | start_date    | date    |
    | end_date      | date    |
    | price         | int     |
    +---------------+---------+
    (product_id, start_date, end_date) is the primary key (combination of columns with unique values) for this table.
    Each row of this table indicates the price of the product_id in the period from start_date to end_date.
    For each product_id there will be no two overlapping periods. That means there will be no two intersecting periods for the same product_id.
    

Table: `UnitsSold`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | product_id    | int     |
    | purchase_date | date    |
    | units         | int     |
    +---------------+---------+
    This table may contain duplicate rows.
    Each row of this table indicates the date, units, and product_id of each product sold. 
    

Write a solution to find the average selling price for each product. `average_price` should be **rounded to 2 decimal places**. If a product does not have any sold units, its average selling price is assumed to be 0.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Prices table:
    +------------+------------+------------+--------+
    | product_id | start_date | end_date   | price  |
    +------------+------------+------------+--------+
    | 1          | 2019-02-17 | 2019-02-28 | 5      |
    | 1          | 2019-03-01 | 2019-03-22 | 20     |
    | 2          | 2019-02-01 | 2019-02-20 | 15     |
    | 2          | 2019-02-21 | 2019-03-31 | 30     |
    +------------+------------+------------+--------+
    UnitsSold table:
    +------------+---------------+-------+
    | product_id | purchase_date | units |
    +------------+---------------+-------+
    | 1          | 2019-02-25    | 100   |
    | 1          | 2019-03-01    | 15    |
    | 2          | 2019-02-10    | 200   |
    | 2          | 2019-03-22    | 30    |
    +------------+---------------+-------+
    **Output:** 
    +------------+---------------+
    | product_id | average_price |
    +------------+---------------+
    | 1          | 6.96          |
    | 2          | 16.96         |
    +------------+---------------+
    **Explanation:** 
    Average selling price = Total Price of Product / Number of products sold.
    Average selling price for product 1 = ((100 * 5) + (15 * 20)) / 115 = 6.96
    Average selling price for product 2 = ((200 * 15) + (30 * 30)) / 230 = 16.96

---

## 🗄️ SQL Queries

### 💡 Approach 1: Easy and Simple Solution | Beginner-friendly🚀 — [`Solution1251_AverageSellingPrice.sql`](./Solution1251_AverageSellingPrice.sql)

#### 📝 Explanation

**Explanation**

**Step 1: Joining Prices with UnitsSold (`JOIN`)**

- We join the **Prices** table with the **UnitsSold** table using `product_id` where the `purchase_date` falls within the `start_date` and `end_date`.
- This ensures each unit sold is matched with the correct price.

**Step 2: Calculating the Total Price and Units Sold**

- We compute the **total selling price** as `SUM(units * price)`.
- We compute the **total number of units sold** as `SUM(units)`.

**Step 3: Computing the Average Selling Price**

- We divide the **total selling price** by **total units sold** using `AVG(price)`.
- If a product has **no sales**, we return **0** using `IFNULL`.

**Step 4: Rounding**

- The result is rounded to **two decimal places** using `ROUND()`.

---

_Explanation source: [original post](https://leetcode.com/problems/average-selling-price/solutions/6355059/)_

```sql
# Write your MySQL query statement below
SELECT p.product_id,IFNULL(ROUND(SUM(u.units * p.price) / SUM(u.units), 2), 0) AS average_price
FROM Prices p
LEFT JOIN UnitsSold u
ON p.product_id = u.product_id 
AND u.purchase_date BETWEEN p.start_date AND p.end_date
GROUP BY p.product_id;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1251_AverageSellingPriceTest.sql`](../../../../../../test/sql/sql/lc_1251_average_selling_price/Solution1251_AverageSellingPriceTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
