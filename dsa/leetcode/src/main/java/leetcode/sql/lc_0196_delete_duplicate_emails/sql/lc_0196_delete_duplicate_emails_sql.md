<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #196 — Delete Duplicate Emails

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#196** | 🟢 Easy | Database | [`Solution0196_DeleteDuplicateEmails.sql`](./Solution0196_DeleteDuplicateEmails.sql) | [Open Problem](https://leetcode.com/problems/delete-duplicate-emails/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Person`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | id          | int     |
    | email       | varchar |
    +-------------+---------+
    id is the primary key (column with unique values) for this table.
    Each row of this table contains an email. The emails will not contain uppercase letters.
    

Write a solution to**delete** all duplicate emails, keeping only one unique email with the smallest `id`.

For SQL users, please note that you are supposed to write a `DELETE` statement and not a `SELECT` one.

For Pandas users, please note that you are supposed to modify `Person` in place.

After running your script, the answer shown is the `Person` table. The driver will first compile and run your piece of code and then show the `Person` table. The final order of the `Person` table **does not matter**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Person table:
    +----+------------------+
    | id | email            |
    +----+------------------+
    | 1  | john@example.com |
    | 2  | bob@example.com  |
    | 3  | john@example.com |
    +----+------------------+
    **Output:** 
    +----+------------------+
    | id | email            |
    +----+------------------+
    | 1  | john@example.com |
    | 2  | bob@example.com  |
    +----+------------------+
    **Explanation:** john@example.com is repeated two times. We keep the row with the smallest Id = 1.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0196_DeleteDuplicateEmails.sql`](./Solution0196_DeleteDuplicateEmails.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

***Using Cartesian Product***

***Explanation:***

_Explanation source: [original post](https://leetcode.com/problems/delete-duplicate-emails/solutions/2627589/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
