<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1070 — Product Sales Analysis III

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1070** | 🟡 Medium | Database | [`Solution1070_ProductSalesAnalysisIii.sql`](./Solution1070_ProductSalesAnalysisIii.sql) | [Open Problem](https://leetcode.com/problems/product-sales-analysis-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Sales`
    
    
    +-------------+-------+
    | Column Name | Type  |
    +-------------+-------+
    | sale_id     | int   |
    | product_id  | int   |
    | year        | int   |
    | quantity    | int   |
    | price       | int   |
    +-------------+-------+
    (sale_id, year) is the primary key (combination of columns with unique values) of this table.
    Each row records a sale of a product in a given year.
    A product may have multiple sales entries in the same year.
    Note that the per-unit price.
    
    

Write a solution to find all sales that occurred in the **first year** each product was sold.

  * For each `product_id`, identify the earliest `year` it appears in the `Sales` table.

  * Return **all** sales entries for that product in that year.




Return a table with the following columns: **product_id** ,**first_year** , **quantity,** and**price**.  
Return the result in any order.

**Example 1:**
    
    
    **Input:** 
    Sales table:
    +---------+------------+------+----------+-------+
    | sale_id | product_id | year | quantity | price |
    +---------+------------+------+----------+-------+ 
    | 1       | 100        | 2008 | 10       | 5000  |
    | 2       | 100        | 2009 | 12       | 5000  |
    | 7       | 200        | 2011 | 15       | 9000  |
    +---------+------------+------+----------+-------+
    
    **Output:** 
    +------------+------------+----------+-------+
    | product_id | first_year | quantity | price |
    +------------+------------+----------+-------+ 
    | 100        | 2008       | 10       | 5000  |
    | 200        | 2011       | 15       | 9000  |
    +------------+------------+----------+-------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution1070_ProductSalesAnalysisIii.sql`](./Solution1070_ProductSalesAnalysisIii.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Clearing concepts**

You might be thinking just partition/group by `product_id` and find the `min()` out of it.

So, accordingly below code should work right?

**But surprisingly its wrong.**

**Reason-**

> SQL rules state that any column not in the `GROUP BY` clause and not aggregated (like `quantity` and `price`) will return **indeterminate results** from one of the rows in the group.

Just for an example, output **could** be this table (which is not the desired output)

| sale_id | product_id | year | quantity | price |
|---|---|---|---|---|
| 1       | 100        | 2008 | 12       | 5000  |
| 7       | 200        | 2011 | 15       | 9000  |

(notice, how `quantity` of `product_id` 100 is 12 instead of 10, this value 12 has come from its group's neigbour, i.e from the row with `sale_id`= 2)

So now we know this behavior depends on the database implementation.

**Solution-**

1. Group by `product_id`, but extract only the `(product_id, min(year))` (to avoid arbitrary values problem as we discussed above)
2. and then filter out table's row based on those extracted `(product_id, min(year))` values

**Correct Code**

NOTE: in the inner query-`product_id`, `min(year)` are part of the `group by` and `aggregation function` respectively, so no arbitrary value can be assigned to them, hence our code is correct

_Explanation source: [original post](https://leetcode.com/problems/product-sales-analysis-iii/solutions/6269294/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
