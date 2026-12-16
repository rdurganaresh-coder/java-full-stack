<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1795 — Rearrange Products Table

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1795** | 🟢 Easy | Database | [`Solution1795_RearrangeProductsTable.sql`](./Solution1795_RearrangeProductsTable.sql) | [Open Problem](https://leetcode.com/problems/rearrange-products-table/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Products`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | product_id  | int     |
    | store1      | int     |
    | store2      | int     |
    | store3      | int     |
    +-------------+---------+
    product_id is the primary key (column with unique values) for this table.
    Each row in this table indicates the product's price in 3 different stores: store1, store2, and store3.
    If the product is not available in a store, the price will be null in that store's column.
    

Write a solution to rearrange the `Products` table so that each row has `(product_id, store, price)`. If a product is not available in a store, do **not** include a row with that `product_id` and `store` combination in the result table.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Products table:
    +------------+--------+--------+--------+
    | product_id | store1 | store2 | store3 |
    +------------+--------+--------+--------+
    | 0          | 95     | 100    | 105    |
    | 1          | 70     | null   | 80     |
    +------------+--------+--------+--------+
    **Output:** 
    +------------+--------+-------+
    | product_id | store  | price |
    +------------+--------+-------+
    | 0          | store1 | 95    |
    | 0          | store2 | 100   |
    | 0          | store3 | 105   |
    | 1          | store1 | 70    |
    | 1          | store3 | 80    |
    +------------+--------+-------+
    **Explanation:** 
    Product 0 is available in all three stores with prices 95, 100, and 105 respectively.
    Product 1 is available in store1 with price 70 and store3 with price 80. The product is not available in store2.

---

## 🗄️ SQL Queries

### 💡 Approach 1: ✅Very simple sol with 💯Logic explaination — [`Solution1795_RearrangeProductsTable.sql`](./Solution1795_RearrangeProductsTable.sql)

#### 📝 Explanation

**Intuition**

- We need to transform the table from wide format (multiple store columns)
 to long format (store as a column with corresponding prices)
- This is an unpivoting operation in SQL

**Approach**

- Use UNION ALL to combine results from each store column
- For each store column, create a separate SELECT statement
- Filter out NULL prices using WHERE clause
- Add store name as a literal string in each SELECT

**Logic**

 - First SELECT: Extract store1 prices with 'store1' as store name
 - Second SELECT: Extract store2 prices with 'store2' as store name
 - Third SELECT: Extract store3 prices with 'store3' as store name
 - WHERE conditions exclude products not available in that store
 - UNION ALL combines all results (faster than UNION as no duplicate check needed)

**Complexity**

 Time: O(n) - where n is number of products (3 table scans for UNION ALL)
 Space: O(m) - where m is total non-null price entries across all stores

_Explanation source: [original post](https://leetcode.com/problems/rearrange-products-table/solutions/7354783/)_

```sql
# Write your MySQL query statement below

SELECT 
    product_id
    ,'store1' AS store
    ,store1 AS price
FROM products
WHERE store1 IS NOT NULL

UNION ALL

SELECT 
    product_id
    ,'store2' AS store
    ,store2 AS price
FROM products
WHERE store2 IS NOT NULL

UNION ALL

SELECT 
    product_id
    ,'store3' AS store
    ,store3 AS price
FROM products
WHERE store3 IS NOT NULL;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1795_RearrangeProductsTableTest.sql`](../../../../../../test/sql/sql/lc_1795_rearrange_products_table/Solution1795_RearrangeProductsTableTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
