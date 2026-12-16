<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1211 — Queries Quality and Percentage

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1211** | 🟢 Easy | Database | [`Solution1211_QueriesQualityAndPercentage_Approach1.sql`](./Solution1211_QueriesQualityAndPercentage_Approach1.sql) · [`Solution1211_QueriesQualityAndPercentage_Approach2.sql`](./Solution1211_QueriesQualityAndPercentage_Approach2.sql) | [Open Problem](https://leetcode.com/problems/queries-quality-and-percentage/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Queries`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | query_name  | varchar |
    | result      | varchar |
    | position    | int     |
    | rating      | int     |
    +-------------+---------+
    This table may have duplicate rows.
    This table contains information collected from some queries on a database.
    The position column has a value from **1** to **500**.
    The rating column has a value from **1** to **5**. Query with rating less than 3 is a poor query.
    

We define query `quality` as:

> The average of the ratio between query rating and its position.

We also define `poor query percentage` as:

> The percentage of all queries with rating less than 3.

Write a solution to find each `query_name`, the `quality` and `poor_query_percentage`.

Both `quality` and `poor_query_percentage` should be **rounded to 2 decimal places**.

When rounding to two decimal places, values exactly halfway between two possible results are rounded away from zero. For example, 0.125 is rounded to 0.13.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Queries table:
    +------------+-------------------+----------+--------+
    | query_name | result            | position | rating |
    +------------+-------------------+----------+--------+
    | Dog        | Golden Retriever  | 1        | 5      |
    | Dog        | German Shepherd   | 2        | 5      |
    | Dog        | Mule              | 200      | 1      |
    | Cat        | Shirazi           | 5        | 2      |
    | Cat        | Siamese           | 3        | 3      |
    | Cat        | Sphynx            | 7        | 4      |
    +------------+-------------------+----------+--------+
    **Output:** 
    +------------+---------+-----------------------+
    | query_name | quality | poor_query_percentage |
    +------------+---------+-----------------------+
    | Dog        | 2.50    | 33.33                 |
    | Cat        | 0.66    | 33.33                 |
    +------------+---------+-----------------------+
    **Explanation:** 
    Dog queries quality is ((5 / 1) + (5 / 2) + (1 / 200)) / 3 = 2.50
    Dog queries poor_ query_percentage is (1 / 3) * 100 = 33.33
    
    Cat queries quality equals ((2 / 5) + (3 / 3) + (4 / 7)) / 3 = 0.66
    Cat queries poor_ query_percentage is (1 / 3) * 100 = 33.33

---

## 🗄️ SQL Queries

### 💡 Approach 1: 💯Very easy sol with 🚀Logic explaination — [`Solution1211_QueriesQualityAndPercentage_Approach1.sql`](./Solution1211_QueriesQualityAndPercentage_Approach1.sql)

#### 📝 Explanation

**Intuition**

 We need to calculate two metrics for each query:
 1. Quality: average of (rating / position)
 2. Poor Query Percentage: percentage of queries with rating < 3

**Approach**

 1. Group by query_name to calculate metrics for each query type
 2. Use AVG(rating/position) for quality metric
 3. Use conditional SUM with CASE to count poor queries, then calculate percentage
 4. Round both results to 2 decimal places

**Logic**

 - quality = average of (rating ÷ position) across all queries for that name
 - poor_query_percentage = (count of queries with rating < 3) ÷ (total queries) × 100
 - CASE WHEN rating < 3 THEN 1 ELSE 0 END creates 1 for poor queries, 0 for others
 - SUM of these values gives count of poor queries

**Complexity**

 Time: O(n) - where n is number of queries (single table scan with grouping)
 Space: O(k) - where k is number of distinct query names

_Explanation source: [original post](https://leetcode.com/problems/queries-quality-and-percentage/solutions/7347956/)_

```sql
# Write your MySQL query statement below

SELECT query_name, 
    ROUND(AVG(rating/position),2) AS quality,
    ROUND((SUM(CASE WHEN rating<3 THEN 1 ELSE 0 END) / count(*)) * 100,2) AS poor_query_percentage
FROM queries
GROUP BY query_name;
```

### 💡 Approach 2: Easy SQL Solution 🚀Full Explanation✅ — [`Solution1211_QueriesQualityAndPercentage_Approach2.sql`](./Solution1211_QueriesQualityAndPercentage_Approach2.sql)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/queries-quality-and-percentage/solutions/7107163/)_

```sql
# Write your MySQL query statement below
SELECT 
    query_name,
    ROUND(AVG(rating / position),2) AS quality,
    ROUND(AVG(IF(rating < 3,1,0))*100,2) AS poor_query_percentage 
FROM Queries
GROUP BY query_name;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1211_QueriesQualityAndPercentage_Approach1Test.sql`](../../../../../../test/sql/sql/lc_1211_queries_quality_and_percentage/Solution1211_QueriesQualityAndPercentage_Approach1Test.sql)
- [`Solution1211_QueriesQualityAndPercentage_Approach2Test.sql`](../../../../../../test/sql/sql/lc_1211_queries_quality_and_percentage/Solution1211_QueriesQualityAndPercentage_Approach2Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
