<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #176 — Second Highest Salary

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#176** | 🟡 Medium | Database | [`Solution0176_SecondHighestSalary.sql`](./Solution0176_SecondHighestSalary.sql) | [Open Problem](https://leetcode.com/problems/second-highest-salary/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Employee`
    
    
    +-------------+------+
    | Column Name | Type |
    +-------------+------+
    | id          | int  |
    | salary      | int  |
    +-------------+------+
    id is the primary key (column with unique values) for this table.
    Each row of this table contains information about the salary of an employee.
    

Write a solution to find the second highest **distinct** salary from the `Employee` table. If there is no second highest salary, return `null (return None in Pandas)`.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Employee table:
    +----+--------+
    | id | salary |
    +----+--------+
    | 1  | 100    |
    | 2  | 200    |
    | 3  | 300    |
    +----+--------+
    **Output:** 
    +---------------------+
    | SecondHighestSalary |
    +---------------------+
    | 200                 |
    +---------------------+
    

**Example 2:**
    
    
    **Input:** 
    Employee table:
    +----+--------+
    | id | salary |
    +----+--------+
    | 1  | 100    |
    +----+--------+
    **Output:** 
    +---------------------+
    | SecondHighestSalary |
    +---------------------+
    | null                |
    +---------------------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0176_SecondHighestSalary.sql`](./Solution0176_SecondHighestSalary.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

This is a classic SQL problem. The main challenge isn't just finding the 2nd highest salary, but handling the case where there **is no** 2nd highest salary (e.g., the table is empty or has only one distinct salary). In that case, we must return `NULL`.

---

**1️⃣ Method 1: `LIMIT` and `OFFSET` (Your Solution)**

**Intuition:**
The most straightforward, "human-readable" logic.
1.  Get all *unique* (`DISTINCT`) salaries.
2.  Sort them from highest to lowest (`DESC`).
3.  Skip the first one (`OFFSET 1`).
4.  Take the next one (`LIMIT 1`).

**Approach:**
We wrap the query in an outer `SELECT (...) AS SecondHighestSalary`. This is a crucial trick. If the inner query finds no rows (because no 2nd salary exists), it returns an empty set. The outer `SELECT` catches this and correctly outputs a single row with `NULL`, as required.

**Complexity (MySQL/PostgreSQL):**
* **Time:** $O(N \log N)$ to sort the distinct salaries.
* **Space:** $O(N)$ to store the distinct salaries for sorting.

**Code:**

---

**2️⃣ Method 2: `MAX()` with Subquery (Most Portable)**

**Intuition:**
This approach uses pure logic:
1.  First, find the absolute `MAX(salary)` in the table.
2.  Then, find the `MAX(salary)` *again*, but this time *only* for salaries that are *less than* the absolute max.

**Approach:**
The `MAX()` aggregate function is perfect here. If the `WHERE` clause finds no rows (e.g., only one salary exists, so no salary is `< MAX`), `MAX()` automatically returns `NULL`. This elegantly handles the edge case without extra tricks.

**Complexity:**
* **Time:** $O(N)$ + $O(N)$ = $O(N)$. The DB scans the table (or index) twice.
* **Space:** $O(1)$.

**Code:**

---

**3️⃣ Method 3: `DENSE_RANK()` Window Function (Modern & Flexible)**

**Intuition:**
This is the modern SQL approach, best for "Nth" problems (3rd, 4th, 5th highest...).
1.  Use `DENSE_RANK()` to assign a rank to each salary.
2.  `DENSE_RANK()` is crucial because it handles duplicates correctly (e.g., 100k, 100k, 90k are ranked 1, 1, 2). `RANK()` would rank them 1, 1, 3 (wrong).
3.  Filter for `rnk = 2`.

**Approach:**
This method *also* needs the outer `SELECT (...)` trick from Method 1. A simple `...WHERE rnk = 2` query will return an empty set if no 2nd rank exists, but LeetCode wants `NULL`.

**Complexity:**
* **Time:** $O(N \log N)$ due to the `ORDER BY` in the window function's partition.
* **Space:** $O(N)$ to store intermediate ranked data.

**Code:**

_Explanation source: [original post](https://leetcode.com/problems/second-highest-salary/solutions/7351361/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
