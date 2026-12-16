<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #607 — Sales Person

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#607** | 🟢 Easy | Database | [`Solution0607_SalesPerson.sql`](./Solution0607_SalesPerson.sql) | [Open Problem](https://leetcode.com/problems/sales-person/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `SalesPerson`
    
    
    +-----------------+---------+
    | Column Name     | Type    |
    +-----------------+---------+
    | sales_id        | int     |
    | name            | varchar |
    | salary          | int     |
    | commission_rate | int     |
    | hire_date       | date    |
    +-----------------+---------+
    sales_id is the primary key (column with unique values) for this table.
    Each row of this table indicates the name and the ID of a salesperson alongside their salary, commission rate, and hire date.
    

Table: `Company`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | com_id      | int     |
    | name        | varchar |
    | city        | varchar |
    +-------------+---------+
    com_id is the primary key (column with unique values) for this table.
    Each row of this table indicates the name and the ID of a company and the city in which the company is located.
    

Table: `Orders`
    
    
    +-------------+------+
    | Column Name | Type |
    +-------------+------+
    | order_id    | int  |
    | order_date  | date |
    | com_id      | int  |
    | sales_id    | int  |
    | amount      | int  |
    +-------------+------+
    order_id is the primary key (column with unique values) for this table.
    com_id is a foreign key (reference column) to com_id from the Company table.
    sales_id is a foreign key (reference column) to sales_id from the SalesPerson table.
    Each row of this table contains information about one order. This includes the ID of the company, the ID of the salesperson, the date of the order, and the amount paid.
    

Write a solution to find the names of all the salespersons who did not have any orders related to the company with the name **"RED"**.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    SalesPerson table:
    +----------+------+--------+-----------------+------------+
    | sales_id | name | salary | commission_rate | hire_date  |
    +----------+------+--------+-----------------+------------+
    | 1        | John | 100000 | 6               | 4/1/2006   |
    | 2        | Amy  | 12000  | 5               | 5/1/2010   |
    | 3        | Mark | 65000  | 12              | 12/25/2008 |
    | 4        | Pam  | 25000  | 25              | 1/1/2005   |
    | 5        | Alex | 5000   | 10              | 2/3/2007   |
    +----------+------+--------+-----------------+------------+
    Company table:
    +--------+--------+----------+
    | com_id | name   | city     |
    +--------+--------+----------+
    | 1      | RED    | Boston   |
    | 2      | ORANGE | New York |
    | 3      | YELLOW | Boston   |
    | 4      | GREEN  | Austin   |
    +--------+--------+----------+
    Orders table:
    +----------+------------+--------+----------+--------+
    | order_id | order_date | com_id | sales_id | amount |
    +----------+------------+--------+----------+--------+
    | 1        | 1/1/2014   | 3      | 4        | 10000  |
    | 2        | 2/1/2014   | 4      | 5        | 5000   |
    | 3        | 3/1/2014   | 1      | 1        | 50000  |
    | 4        | 4/1/2014   | 1      | 4        | 25000  |
    +----------+------------+--------+----------+--------+
    **Output:** 
    +------+
    | name |
    +------+
    | Amy  |
    | Mark |
    | Alex |
    +------+
    **Explanation:** 
    According to orders 3 and 4 in the Orders table, it is easy to tell that only salesperson John and Pam have sales to company RED, so we report all the other names in the table salesperson.

---

## 🗄️ SQL Queries

### 💡 Approach 1: 💯Simple solution with ✅Logic explaination — [`Solution0607_SalesPerson.sql`](./Solution0607_SalesPerson.sql)

#### 📝 Explanation

**Intuition**

- We need to find salespersons who never made any sales to the company named "RED".
- The approach is to first identify all salespersons who DID sell to RED, then exclude them from the complete list of salespersons. This leaves us with salespersons who never sold to RED.

**Approach**

- 1. First subquery: Find all sales_id values of salespersons who sold to company "RED"
    - Join Company and Orders tables to link orders with company names
    - Filter for company name = 'RED'
 2. Main query: Select salespersons whose sales_id is NOT IN the result from subquery
 3. This gives us salespersons who never had any orders related to company "RED"

**Logic Explanation**

 - Subquery finds salespersons who sold to RED:
   - JOIN Company and Orders on com_id to get company information for each order
   - WHERE c.name = 'RED' filters only orders from RED company
   - SELECT sales_id gets the IDs of salespersons who made these sales
 - Main query filters salespersons:
   - NOT IN excludes salespersons found in the subquery
   - This leaves only salespersons who never sold to RED

**Example Walkthrough**

 **Subquery finds:** sales_id 1 (John) and sales_id 4 (Pam) sold to RED
 **Main query:** All salespersons EXCEPT John and Pam
 **Result:** Amy, Mark, Alex (who never sold to RED)

**Complexity**

 - Time complexity: O(n + m + k) where n=companies, m=orders, k=salespersons
 - Space complexity: O(p) where p=number of salespersons who sold to RED

_Explanation source: [original post](https://leetcode.com/problems/sales-person/solutions/7334601/)_

```sql
# Write your MySQL query statement below

SELECT name #salespeople whose sales_id is not in that list
FROM salesperson s
where s.sales_id
NOT IN(
    SELECT sales_id    #this part finds all salesperson who sell to comapany Red
    FROM company c
    INNER JOIN orders o
    ON o.com_id=c.com_id
        WHERE c.name='Red'
);
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution0607_SalesPersonTest.sql`](../../../../../../test/sql/sql/lc_0607_sales_person/Solution0607_SalesPersonTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
