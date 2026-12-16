<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #180 — Consecutive Numbers

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#180** | 🟡 Medium | Database | [`Solution0180_ConsecutiveNumbers.sql`](./Solution0180_ConsecutiveNumbers.sql) | [Open Problem](https://leetcode.com/problems/consecutive-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Logs`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | id          | int     |
    | num         | varchar |
    +-------------+---------+
    In SQL, id is the primary key for this table.
    id is an autoincrement column starting from 1.
    

Find all numbers that appear at least three times consecutively.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Logs table:
    +----+-----+
    | id | num |
    +----+-----+
    | 1  | 1   |
    | 2  | 1   |
    | 3  | 1   |
    | 4  | 2   |
    | 5  | 1   |
    | 6  | 2   |
    | 7  | 2   |
    +----+-----+
    **Output:** 
    +-----------------+
    | ConsecutiveNums |
    +-----------------+
    | 1               |
    +-----------------+
    **Explanation:** 1 is the only number that appears consecutively for at least three times.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0180_ConsecutiveNumbers.sql`](./Solution0180_ConsecutiveNumbers.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

To find three consecutive log entries with the same value, we observe their `id` values must also be consecutive. We can check this by self-joining the `Logs` table three times.

**Approach**

- Join the `Logs` table to itself twice.
- Ensure the same `num` appears three times.
- Enforce consecutive `id`s using the `id = id - 1` pattern.
- Use `DISTINCT` to avoid duplicates in output.

**Complexity**

**Time Complexity:**
- \(O(n)\) — since we perform constant-time comparisons over `n` records.

**Space Complexity:**
- \(O(n)\) — required for intermediate join buffers.

_Explanation source: [original post](https://leetcode.com/problems/consecutive-numbers/solutions/6624771/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
