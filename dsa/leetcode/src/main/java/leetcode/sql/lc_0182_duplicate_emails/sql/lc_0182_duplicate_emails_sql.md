<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #182 — Duplicate Emails

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#182** | 🟢 Easy | Database | [`Solution0182_DuplicateEmails.sql`](./Solution0182_DuplicateEmails.sql) | [Open Problem](https://leetcode.com/problems/duplicate-emails/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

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
    

Write a solution to report all the duplicate emails. Note that it's guaranteed that the email field is not NULL.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Person table:
    +----+---------+
    | id | email   |
    +----+---------+
    | 1  | a@b.com |
    | 2  | c@d.com |
    | 3  | a@b.com |
    +----+---------+
    **Output:** 
    +---------+
    | Email   |
    +---------+
    | a@b.com |
    +---------+
    **Explanation:** a@b.com is repeated two times.

---

## 🗄️ SQL Queries

### 💡 Approach 1: MYSQL ||🫅Database ||👍100% beats ||😊easy to understand — [`Solution0182_DuplicateEmails.sql`](./Solution0182_DuplicateEmails.sql)

#### 📝 Explanation

**Intuition**

The problem is about finding duplicate emails in a table of people. If an email appears more than once, we should return it as a duplicate. This is a classic case of aggregation and filtering.

---
**Approach**

1. Use `GROUP BY email` to group all rows by the `email` column.
2. Apply the aggregation function `COUNT(email)` to count how many times each email appears.
3. Use the `HAVING` clause (not `WHERE`, since `WHERE` applies before grouping) to filter only those groups where the count is greater than 1.
4. Select only the `email` column since that is what the problem requires.

---
**Complexity**

- Time complexity:
  - Grouping and counting each row takes **O(n)**, where `n` is the number of rows in the `Person` table.
  - Internally, depending on indexing, it can be optimized to **O(n log n)** with sorting or **O(n)** with hashing.

- Space complexity:
  - At most, the grouped hash table or sorting structures store `O(m)` entries, where `m` is the number of unique emails.
  - Overall: **O(m)**.

---

_Explanation source: [original post](https://leetcode.com/problems/duplicate-emails/solutions/7214698/)_

```sql
# Write your MySQL query statement below
SELECT email
FROM Person
GROUP BY email
HAVING COUNT(email) > 1;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution0182_DuplicateEmailsTest.sql`](../../../../../../test/sql/sql/lc_0182_duplicate_emails/Solution0182_DuplicateEmailsTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
