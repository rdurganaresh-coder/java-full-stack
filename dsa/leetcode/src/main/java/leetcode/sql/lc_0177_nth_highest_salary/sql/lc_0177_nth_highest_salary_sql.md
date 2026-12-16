<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #177 — Nth Highest Salary

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#177** | 🟡 Medium | Database | [`Solution0177_NthHighestSalary.sql`](./Solution0177_NthHighestSalary.sql) | [Open Problem](https://leetcode.com/problems/nth-highest-salary/) |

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
    

Write a solution to find the `n^th` highest **distinct** salary from the `Employee` table. If there are less than `n` distinct salaries, return `null`.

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
    n = 2
    **Output:** 
    +------------------------+
    | getNthHighestSalary(2) |
    +------------------------+
    | 200                    |
    +------------------------+
    

**Example 2:**
    
    
    **Input:** 
    Employee table:
    +----+--------+
    | id | salary |
    +----+--------+
    | 1  | 100    |
    +----+--------+
    n = 2
    **Output:** 
    +------------------------+
    | getNthHighestSalary(2) |
    +------------------------+
    | null                   |
    +------------------------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0177_NthHighestSalary.sql`](./Solution0177_NthHighestSalary.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

To retrieve the Nth highest salary, we need to sort the distinct salaries in descending order. Then we use SQL's `LIMIT` with `OFFSET` to skip the first (N-1) values and fetch the Nth one.

**Approach**

- Subtract 1 from `N` since SQL OFFSET is zero-based.
- Use `SELECT DISTINCT salary` to remove duplicates.
- Order salaries in descending order.
- Apply `LIMIT 1 OFFSET N-1` to fetch the Nth unique highest salary.

**Complexity**

**Time Complexity:**
- \(O(n \log n)\) — due to sorting salaries.

**Space Complexity:**
- \(O(n)\) — for storing distinct salary values internally.

_Explanation source: [original post](https://leetcode.com/problems/nth-highest-salary/solutions/6624765/)_

```sql
CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
  RETURN (
      # Write your MySQL query statement below.

  );
END;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
