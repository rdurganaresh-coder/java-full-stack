<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #3436 — Find Valid Emails

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3436** | 🟢 Easy | Database | [`Solution3436_FindValidEmails_Approach1.sql`](./Solution3436_FindValidEmails_Approach1.sql) · [`Solution3436_FindValidEmails_Approach2.sql`](./Solution3436_FindValidEmails_Approach2.sql) | [Open Problem](https://leetcode.com/problems/find-valid-emails/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Users`
    
    
    +-----------------+---------+
    | Column Name     | Type    |
    +-----------------+---------+
    | user_id         | int     |
    | email           | varchar |
    +-----------------+---------+
    (user_id) is the unique key for this table.
    Each row contains a user's unique ID and email address.
    

Write a solution to find all the **valid email addresses**. A valid email address meets the following criteria:

  * It contains exactly one `@` symbol.
  * It ends with `.com`.
  * The part before the `@` symbol contains only **alphanumeric** characters and **underscores**.
  * The part after the `@` symbol and before `.com` contains a domain name **that contains only letters**.



Return _the result table ordered by_ `user_id` _in_ **ascending** _order_.

**Example:**

**Input:**

Users table:
    
    
    +---------+---------------------+
    | user_id | email               |
    +---------+---------------------+
    | 1       | alice@example.com   |
    | 2       | bob_at_example.com  |
    | 3       | charlie@example.net |
    | 4       | david@domain.com    |
    | 5       | eve@invalid         |
    +---------+---------------------+
    

**Output:**
    
    
    +---------+-------------------+
    | user_id | email             |
    +---------+-------------------+
    | 1       | alice@example.com |
    | 4       | david@domain.com  |
    +---------+-------------------+
    

**Explanation:**

  * **alice@example.com** is valid because it contains one `@`, alice is alphanumeric, and example.com starts with a letter and ends with .com.
  * **bob_at_example.com** is invalid because it contains an underscore instead of an `@`.
  * **charlie@example.net** is invalid because the domain does not end with `.com`.
  * **david@domain.com** is valid because it meets all criteria.
  * **eve@invalid** is invalid because the domain does not end with `.com`.



Result table is ordered by user_id in ascending order.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Easy and Simple Solution — [`Solution3436_FindValidEmails_Approach1.sql`](./Solution3436_FindValidEmails_Approach1.sql)

#### 📝 Explanation

**Intuition**

We need to validate email addresses that follow a specific format: lowercase letters/digits/underscore before @, domain without @ or digits, and ending with .com.

**Approach**

Use REGEXP to validate the email format. The pattern ensures: starts with one or more lowercase letters/digits/underscores, followed by @, then one or more characters that aren't @ or digits, ending with .com. Order results by user_id.

_Explanation source: [original post](https://leetcode.com/problems/find-valid-emails/solutions/7515434/)_

```sql
# Write your MySQL query statement below
SELECT user_id, email
FROM Users
WHERE email REGEXP '^[a-z0-9_]+@[^@0-9]+\\.com$' order by user_id;
```

### 💡 Approach 2: MySql - using REGEXP — [`Solution3436_FindValidEmails_Approach2.sql`](./Solution3436_FindValidEmails_Approach2.sql)

```sql
# Write your MySQL query statement below
SELECT user_id, email
FROM Users
WHERE email REGEXP '^[a-zA-Z0-9_]+@[a-zA-Z]+\\.com;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution3436_FindValidEmails_Approach1Test.sql`](../../../../../../test/sql/sql/lc_3436_find_valid_emails/Solution3436_FindValidEmails_Approach1Test.sql)
- [`Solution3436_FindValidEmails_Approach2Test.sql`](../../../../../../test/sql/sql/lc_3436_find_valid_emails/Solution3436_FindValidEmails_Approach2Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
