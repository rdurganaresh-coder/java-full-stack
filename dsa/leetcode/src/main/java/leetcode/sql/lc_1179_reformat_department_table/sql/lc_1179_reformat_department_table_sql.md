<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1179 — Reformat Department Table

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1179** | 🟢 Easy | Database | [`Solution1179_ReformatDepartmentTable.sql`](./Solution1179_ReformatDepartmentTable.sql) | [Open Problem](https://leetcode.com/problems/reformat-department-table/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Department`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | id          | int     |
    | revenue     | int     |
    | month       | varchar |
    +-------------+---------+
    In SQL,(id, month) is the primary key of this table.
    The table has information about the revenue of each department per month.
    The month has values in ["Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"].
    

Reformat the table such that there is a department id column and a revenue column **for each month**.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Department table:
    +------+---------+-------+
    | id   | revenue | month |
    +------+---------+-------+
    | 1    | 8000    | Jan   |
    | 2    | 9000    | Jan   |
    | 3    | 10000   | Feb   |
    | 1    | 7000    | Feb   |
    | 1    | 6000    | Mar   |
    +------+---------+-------+
    **Output:** 
    +------+-------------+-------------+-------------+-----+-------------+
    | id   | Jan_Revenue | Feb_Revenue | Mar_Revenue | ... | Dec_Revenue |
    +------+-------------+-------------+-------------+-----+-------------+
    | 1    | 8000        | 7000        | 6000        | ... | null        |
    | 2    | 9000        | null        | null        | ... | null        |
    | 3    | null        | 10000       | null        | ... | null        |
    +------+-------------+-------------+-------------+-----+-------------+
    **Explanation:** The revenue from Apr to Dec is null.
    Note that the result table has 13 columns (1 for the department id + 12 for the months).

---

## 🗄️ SQL Queries

### 💡 Approach 1: 💯Very simple with 🚀Logic explaination  — [`Solution1179_ReformatDepartmentTable.sql`](./Solution1179_ReformatDepartmentTable.sql)

#### 📝 Explanation

**Intuition**

- We need to transform the table from long format (multiple rows per department) to wide format (one row per department with columns for each month)
- This is a classic pivoting problem in SQL

**Approach**

 Use conditional aggregation with CASE statements and GROUP BY
 For each month, create a column that shows revenue only for that month
 Use MAX() or SUM() to aggregate since each department has one revenue per month

**Logic**

 - GROUP BY id creates one row per department
 - CASE statements filter revenue for specific months
 - MAX() aggregates the single revenue value for each department-month combination
 - Each CASE creates a column for one month's revenue

**Complexity**

 Time: O(n) - where n is number of records (single table scan with grouping)
 Space: O(m) - where m is number of departments in the result

_Explanation source: [original post](https://leetcode.com/problems/reformat-department-table/solutions/7347946/)_

```sql
# Write your MySQL query statement below

SELECT id,
    MAX(CASE WHEN month ='Jan' THEN revenue END) AS Jan_Revenue,
    MAX(CASE WHEN month ='Feb' THEN revenue END) AS Feb_Revenue,
    MAX(CASE WHEN month ='Mar' THEN revenue END) AS Mar_Revenue,
    MAX(CASE WHEN month ='Apr' THEN revenue END) AS Apr_Revenue,
    MAX(CASE WHEN month ='May' THEN revenue END) AS May_Revenue,
    MAX(CASE WHEN month ='Jun' THEN revenue END) AS Jun_Revenue,
    MAX(CASE WHEN month ='Jul' THEN revenue END) AS Jul_Revenue,
    MAX(CASE WHEN month ='Aug' THEN revenue END) AS Aug_Revenue,
    MAX(CASE WHEN month ='Sep' THEN revenue END) AS Sep_Revenue,
    MAX(CASE WHEN month ='Oct' THEN revenue END) AS Oct_Revenue,
    MAX(CASE WHEN month ='Nov' THEN revenue END) AS Nov_Revenue,
    MAX(CASE WHEN month ='Dec' THEN revenue END) AS Dec_Revenue
FROM DEPARTMENT
GROUP BY id;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1179_ReformatDepartmentTableTest.sql`](../../../../../../test/sql/sql/lc_1179_reformat_department_table/Solution1179_ReformatDepartmentTableTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
