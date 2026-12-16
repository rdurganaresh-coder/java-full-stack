<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1068 — Product Sales Analysis I

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1068** | 🟢 Easy | Database | [`Solution1068_ProductSalesAnalysisI_Approach1.sql`](./Solution1068_ProductSalesAnalysisI_Approach1.sql) · [`Solution1068_ProductSalesAnalysisI_Approach2.sql`](./Solution1068_ProductSalesAnalysisI_Approach2.sql) | [Open Problem](https://leetcode.com/problems/product-sales-analysis-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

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
    product_id is a foreign key (reference column) to Product table.
    Each row of this table shows a sale on the product product_id in a certain year.
    Note that the price is per unit.
    

Table: `Product`
    
    
    +--------------+---------+
    | Column Name  | Type    |
    +--------------+---------+
    | product_id   | int     |
    | product_name | varchar |
    +--------------+---------+
    product_id is the primary key (column with unique values) of this table.
    Each row of this table indicates the product name of each product.
    

Write a solution to report the `product_name`, `year`, and `price` for each `sale_id` in the `Sales` table.

Return the resulting table in **any order**.

The result format is in the following example.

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
    Product table:
    +------------+--------------+
    | product_id | product_name |
    +------------+--------------+
    | 100        | Nokia        |
    | 200        | Apple        |
    | 300        | Samsung      |
    +------------+--------------+
    **Output:** 
    +--------------+-------+-------+
    | product_name | year  | price |
    +--------------+-------+-------+
    | Nokia        | 2008  | 5000  |
    | Nokia        | 2009  | 5000  |
    | Apple        | 2011  | 9000  |
    +--------------+-------+-------+
    **Explanation:** 
    From sale_id = 1, we can conclude that Nokia was sold for 5000 in the year 2008.
    From sale_id = 2, we can conclude that Nokia was sold for 5000 in the year 2009.
    From sale_id = 7, we can conclude that Apple was sold for 9000 in the year 2011.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Clean ✅ | Simple ✨ | Easy to Understand 💡 | Efficient ⚡ — [`Solution1068_ProductSalesAnalysisI_Approach1.sql`](./Solution1068_ProductSalesAnalysisI_Approach1.sql)

#### 📝 Explanation

**Intuition**

When I first analyzed this problem, I understood we need to combine sales information with product details. Since we want to display product names alongside sale data, we need to join the Sales and Product tables. A LEFT JOIN ensures we keep all sales records even if there's somehow no matching product (though that shouldn't happen with proper foreign keys).

**Approach**

The solution joins the two tables to create a complete sales report:
1. Select three columns: `product_name`, `year`, and `price`
2. Start with the Sales table as the base table
3. Perform a LEFT JOIN with the Product table
4. Join on the `product_id` column which is common to both tables
5. The LEFT JOIN retrieves the product_name from the Product table for each sale
6. Return the combined result showing each sale with its corresponding product name, year, and price

**Complexity**

- Time complexity: $$O(n + m)$$
  where n is the number of rows in Sales and m is the number of rows in Product. The database performs a join operation that scales with the combined size of both tables, typically using hash join or index lookup.

- Space complexity: $$O(n)$$
  where n is the number of sales records. The result set contains one row for each sale in the Sales table.

_Explanation source: [original post](https://leetcode.com/problems/product-sales-analysis-i/solutions/7330540/)_

```sql
# Write your MySQL query statement below
SELECT product_name, year,  price
FROM Sales
LEFT JOIN Product
ON Sales.product_id = Product.product_id;
```

### 💡 Approach 2: Easy SQL Solution 🚀| Beginner level | In Depth Explanation🎉 — [`Solution1068_ProductSalesAnalysisI_Approach2.sql`](./Solution1068_ProductSalesAnalysisI_Approach2.sql)

#### 📝 Explanation

**Intuition**

This problem requires us to combine data from two related tables: **Sales** and **Product**. The Sales table likely contains transaction data (year, price) while the Product table contains product information (product_name). Since both tables share a common `product_id` column, we can **join** them to get a complete view of each sale with its product details.

The key insight is recognizing this as a classic **relational database join** scenario where we need to merge related data from multiple tables using a foreign key relationship.

**Approach**

We'll use an **INNER JOIN** with the `USING` clause to combine the tables:

**Why JOIN is Perfect Here**

1. **Related data**: Sales records are meaningless without knowing which product was sold
2. **Common key**: Both tables have `product_id` as the linking column
3. **Data enrichment**: We're adding product_name to our sales data

**USING vs ON Clause**

- **`USING(product_id)`**: Cleaner syntax when column names are identical
- **Equivalent to**: `ON Sales.product_id = Product.product_id`
- **Result**: Single `product_id` column (not duplicated)

**Step-by-Step Process**

1. **Start with Sales table**: Contains year, price, and product_id
2. **Join with Product table**: Adds product_name based on matching product_id
3. **Select desired columns**: product_name, year, price
4. **Return combined data**: Each row shows a sale with its product name

**Example Data Flow**

**Complexity**

- Time complexity:
  - $$O(n \times m)$$ in worst case for nested loop join, where n = rows in Sales, m = rows in Product
  - $$O(n + m)$$ with proper indexing on product_id (hash join or index-nested loop)
  - **Best case**: $$O(n \log m)$$ with sorted data and merge join
  - **Typical case**: $$O(n)$$ when Product table is small and indexed

- Space complexity:
  - $$O(k)$$ where k is the number of matching records (result set size)
  - **Join processing**: $$O(1)$$ for index-based joins, $$O(m)$$ for hash joins
  - **No temporary tables**: Simple join doesn't require significant extra memory
  - **Output space**: Proportional to the number of sales records

**Real-World Applications**

- **Sales reporting**: Showing product names instead of cryptic IDs
- **Inventory analysis**: Combining sales data with product details
- **Revenue tracking**: Product performance over time
- **Data presentation**: User-friendly reports for business users

**Key SQL Concepts Demonstrated**

- **Relational database design**: Foreign key relationships
- **JOIN operations**: Combining related tables
- **Data normalization**: Why separate Product and Sales tables
- **Query optimization**: Choosing the right join method

---

_Explanation source: [original post](https://leetcode.com/problems/product-sales-analysis-i/solutions/7049518/)_

```sql
# Write your MySQL query statement below
SELECT product_name, year, price
FROM Sales
JOIN Product USING(product_id);
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1068_ProductSalesAnalysisI_Approach1Test.sql`](../../../../../../test/sql/sql/lc_1068_product_sales_analysis_i/Solution1068_ProductSalesAnalysisI_Approach1Test.sql)
- [`Solution1068_ProductSalesAnalysisI_Approach2Test.sql`](../../../../../../test/sql/sql/lc_1068_product_sales_analysis_i/Solution1068_ProductSalesAnalysisI_Approach2Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
