<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #3564 — Seasonal Sales Analysis

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3564** | 🟡 Medium | Database | [`Solution3564_SeasonalSalesAnalysis_Approach1.sql`](./Solution3564_SeasonalSalesAnalysis_Approach1.sql) · [`Solution3564_SeasonalSalesAnalysis_Approach2.sql`](./Solution3564_SeasonalSalesAnalysis_Approach2.sql) · [`Solution3564_SeasonalSalesAnalysis_Approach3.sql`](./Solution3564_SeasonalSalesAnalysis_Approach3.sql) | [Open Problem](https://leetcode.com/problems/seasonal-sales-analysis/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `sales`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | sale_id       | int     |
    | product_id    | int     |
    | sale_date     | date    |
    | quantity      | int     |
    | price         | decimal |
    +---------------+---------+
    sale_id is the unique identifier for this table.
    Each row contains information about a product sale including the product_id, date of sale, quantity sold, and price per unit.
    

Table: `products`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | product_id    | int     |
    | product_name  | varchar |
    | category      | varchar |
    +---------------+---------+
    product_id is the unique identifier for this table.
    Each row contains information about a product including its name and category.
    

Write a solution to find the most popular product category for each season. The seasons are defined as:

  * **Winter** : December, January, February
  * **Spring** : March, April, May
  * **Summer** : June, July, August
  * **Fall** : September, October, November



The **popularity** of a **category** is determined by the **total quantity sold** in that **season**. If there is a **tie** , select the category with the highest **total revenue** (`quantity × price`). If there is still a tie, return the lexicographically smaller category.

Return _the result table ordered by season in**ascending** order_.

The result format is in the following example.

**Example:**

**Input:**

sales table:
    
    
    +---------+------------+------------+----------+-------+
    | sale_id | product_id | sale_date  | quantity | price |
    +---------+------------+------------+----------+-------+
    | 1       | 1          | 2023-01-15 | 5        | 10.00 |
    | 2       | 2          | 2023-01-20 | 4        | 15.00 |
    | 3       | 3          | 2023-03-10 | 3        | 18.00 |
    | 4       | 4          | 2023-04-05 | 1        | 20.00 |
    | 5       | 1          | 2023-05-20 | 2        | 10.00 |
    | 6       | 2          | 2023-06-12 | 4        | 15.00 |
    | 7       | 5          | 2023-06-15 | 5        | 12.00 |
    | 8       | 3          | 2023-07-24 | 2        | 18.00 |
    | 9       | 4          | 2023-08-01 | 5        | 20.00 |
    | 10      | 5          | 2023-09-03 | 3        | 12.00 |
    | 11      | 1          | 2023-09-25 | 6        | 10.00 |
    | 12      | 2          | 2023-11-10 | 4        | 15.00 |
    | 13      | 3          | 2023-12-05 | 6        | 18.00 |
    | 14      | 4          | 2023-12-22 | 3        | 20.00 |
    | 15      | 5          | 2024-02-14 | 2        | 12.00 |
    +---------+------------+------------+----------+-------+
    

products table:
    
    
    +------------+-----------------+----------+
    | product_id | product_name    | category |
    +------------+-----------------+----------+
    | 1          | Warm Jacket     | Apparel  |
    | 2          | Designer Jeans  | Apparel  |
    | 3          | Cutting Board   | Kitchen  |
    | 4          | Smart Speaker   | Tech     |
    | 5          | Yoga Mat        | Fitness  |
    +------------+-----------------+----------+
    

**Output:**
    
    
    +---------+----------+----------------+---------------+
    | season  | category | total_quantity | total_revenue |
    +---------+----------+----------------+---------------+
    | Fall    | Apparel  | 10             | 120.00        |
    | Spring  | Kitchen  | 3              | 54.00         |
    | Summer  | Tech     | 5              | 100.00        |
    | Winter  | Apparel  | 9              | 110.00        |
    +---------+----------+----------------+---------------+
    

**Explanation:**

  * **Fall (Sep, Oct, Nov):**
    * Apparel: 10 items sold (6 Jackets in Sep, 4 Jeans in Nov), revenue $120.00 (6×$10.00 + 4×$15.00)
    * Fitness: 3 Yoga Mats sold in Sep, revenue $36.00
    * Most popular: Apparel with highest total quantity (10)
  * **Spring (Mar, Apr, May):**
    * Kitchen: 3 Cutting Boards sold in Mar, revenue $54.00
    * Tech: 1 Smart Speaker sold in Apr, revenue $20.00
    * Apparel: 2 Warm Jackets sold in May, revenue $20.00
    * Most popular: Kitchen with highest total quantity (3) and highest revenue ($54.00)
  * **Summer (Jun, Jul, Aug):**
    * Apparel: 4 Designer Jeans sold in Jun, revenue $60.00
    * Fitness: 5 Yoga Mats sold in Jun, revenue $60.00
    * Kitchen: 2 Cutting Boards sold in Jul, revenue $36.00
    * Tech: 5 Smart Speakers sold in Aug, revenue $100.00
    * Most popular: Tech and Fitness both have 5 items, but Tech has higher revenue ($100.00 vs $60.00)
  * **Winter (Dec, Jan, Feb):**
    * Apparel: 9 items sold (5 Jackets in Jan, 4 Jeans in Jan), revenue $110.00
    * Kitchen: 6 Cutting Boards sold in Dec, revenue $108.00
    * Tech: 3 Smart Speakers sold in Dec, revenue $60.00
    * Fitness: 2 Yoga Mats sold in Feb, revenue $24.00
    * Most popular: Apparel with highest total quantity (9) and highest revenue ($110.00)



The result table is ordered by season in ascending order.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Simple solution ( Beats 100% - EZ to understand ): with default seasons + Ranking🤘🐵🤘🐵 — [`Solution3564_SeasonalSalesAnalysis_Approach1.sql`](./Solution3564_SeasonalSalesAnalysis_Approach1.sql)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Ez But not too Ez :))))**

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Generate seasons table.
2. Matching data between seasons and sales (season_name, price, quantity)
3. Using dense_rank() with ez order by.
4. Matching seasons and get the result => congratulation you did it :))))
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/seasonal-sales-analysis/solutions/6783434/)_

```sql
-- Write your PostgreSQL query statement below
WITH seasons AS (
	SELECT season_id, season_name
	FROM (VALUES(1,'Winter'),(2,'Winter'),(12,'Winter'),
		 (3,'Spring'),(4,'Spring'),(5,'Spring'),
		 (6,'Summer'),(7,'Summer'),(8,'Summer'),
		 (9,'Fall'),(10,'Fall'),(11,'Fall')
	)AS tbl(season_id, season_name) 
	ORDER BY season_name
),
process_season_matching AS (
	SELECT category, (SELECT season_name FROM seasons WHERE EXTRACT( MONTH FROM sale_date) = season_id) AS season, SUM(quantity) total_quantity, SUM(quantity * price) AS total_revenue 
	FROM sales S
	LEFT JOIN products P ON S.product_id = P.product_id
	GROUP BY category, (SELECT season_name FROM seasons WHERE EXTRACT( MONTH FROM sale_date) = season_id)
),
process_ranking AS (
	SELECT * FROM (
		SELECT category, season, total_quantity, total_revenue, DENSE_RANK() OVER(PARTITION BY season ORDER BY total_quantity DESC, total_revenue DESC) ranking
		FROM process_season_matching
	)sub WHERE ranking = 1
)
SELECT DISTINCT season_name AS season, R.category, R.total_quantity, R.total_revenue
FROM seasons S
LEFT JOIN process_ranking R ON S.season_name = R.season;
```

### 💡 Approach 2: Easy explanation with simple logic and solution — [`Solution3564_SeasonalSalesAnalysis_Approach2.sql`](./Solution3564_SeasonalSalesAnalysis_Approach2.sql)

#### 📝 Explanation

**Intuition**

Here we need to divide the problem because there are multiple operations we need to perform and MySQL server doesn't allow it in single query. So, we use 'WITH' clause which basically creates a temporary table and it only present at the query execution.

**Approach**

1. So, first we perform join operation and assign Season with basis of months using 'CASE', 'WHEN' and 'THEN' clauses.
2. After that we simply perform the aggregation operation that we required with 'GROUP BY' clause with group of 'season' and 'category'.
3. After that we simply use 'RANK()' ranking function for ranking purpose and uses 'OVER()' clause for window function in which we partition by 'season' and sort descending by 'total_quantity' and then 'total_revenue'.
4. Then we simply display the records which have rank 1 respect to each season.

_Explanation source: [original post](https://leetcode.com/problems/seasonal-sales-analysis/solutions/6823116/)_

```sql
# Write your MySQL query statement below
WITH join1 AS (
	SELECT CASE 
			WHEN MONTH(s.sale_date) IN (12,01,02) THEN 'Winter'
			WHEN MONTH(s.sale_date) IN (03,04,05) THEN 'Spring'
			WHEN MONTH(s.sale_date) IN (6,7,8) THEN 'Summer'
			WHEN MONTH(s.sale_date) IN (9,10,11) THEN 'Fall'
       END AS Season,
       p.category,
       s.quantity, 
       s.price
       FROM Sales AS s JOIN Products AS p
       ON s.product_id = p.product_id
), aggregate2 AS(
	SELECT Season, category, 
    SUM(quantity) AS total_quantity,
    SUM(price*quantity) AS total_revenue
    FROM join1
    GROUP BY Season, category
), filter3 AS(
	SELECT *,
    RANK() OVER(PARTITION BY season ORDER BY total_quantity desc, total_revenue desc) AS ranking
    FROM aggregate2
)
SELECT season, category, total_quantity, total_revenue FROM filter3
WHERE ranking=1;
```

### 💡 Approach 3: MySQL Solution Using CTE | Row_Number() Ranking — [`Solution3564_SeasonalSalesAnalysis_Approach3.sql`](./Solution3564_SeasonalSalesAnalysis_Approach3.sql)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The objective is to identify the top-performing product category for every season.

**Approach**

<!-- Describe your approach to solving the problem. -->

**First CTE (SeasonalAggregates):**

We apply a CASE expression to evaluate the month of each sale_date and cleanly map it to its respective season (Winter, Spring, Summer, or Fall).

We perform an INNER JOIN between the sales and products tables using the common product_id column to bring in the category details.

Finally, we aggregate the metrics by utilizing a GROUP BY clause on both the derived season column and the product category. Inside this group, we compute SUM(quantity) and SUM(quantity * price).

**Second CTE (RankedSeasons):**

We reference our previous CTE and introduce the ROW_NUMBER() window function.

By configuring PARTITION BY season, the ranking resets with each unique season.

We strictly configure the inner ORDER BY to enforce the problem's strict tie-breaker priority:

Highest total quantity (total_quantity DESC)

Highest total revenue (total_revenue DESC)

Lexicographically smaller category name (category ASC)

**Final Filter:**

In the outer query, we pull records where the assigned rank equals 1 (WHERE rnk = 1) to isolate the single most popular category for each season.

We sort the final output table by season in ascending order.

_Explanation source: [original post](https://leetcode.com/problems/seasonal-sales-analysis/solutions/8335593/)_

```sql
# Write your MySQL query statement below
WITH SeasonalAggregates AS (
    SELECT 
        CASE 
            WHEN MONTH(s.sale_date) IN (12, 1, 2) THEN 'Winter'
            WHEN MONTH(s.sale_date) IN (3, 4, 5) THEN 'Spring'
            WHEN MONTH(s.sale_date) IN (6, 7, 8) THEN 'Summer'
            ELSE 'Fall'
        END AS season,
        p.category,
        SUM(s.quantity) AS total_quantity,
        SUM(s.quantity * s.price) AS total_revenue
    FROM sales s
    JOIN products p ON s.product_id = p.product_id
    GROUP BY season, p.category
),
RankedSeasons AS (
    SELECT 
        season,
        category,
        total_quantity,
        total_revenue,
        ROW_NUMBER() OVER (
            PARTITION BY season 
            ORDER BY total_quantity DESC, total_revenue DESC, category ASC
        ) AS rnk
    FROM SeasonalAggregates
)
SELECT 
    season,
    category,
    total_quantity,
    total_revenue
FROM RankedSeasons
WHERE rnk = 1
ORDER BY season ASC;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution3564_SeasonalSalesAnalysis_Approach1Test.sql`](../../../../../../test/sql/sql/lc_3564_seasonal_sales_analysis/Solution3564_SeasonalSalesAnalysis_Approach1Test.sql)
- [`Solution3564_SeasonalSalesAnalysis_Approach2Test.sql`](../../../../../../test/sql/sql/lc_3564_seasonal_sales_analysis/Solution3564_SeasonalSalesAnalysis_Approach2Test.sql)
- [`Solution3564_SeasonalSalesAnalysis_Approach3Test.sql`](../../../../../../test/sql/sql/lc_3564_seasonal_sales_analysis/Solution3564_SeasonalSalesAnalysis_Approach3Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
