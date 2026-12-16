<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1667 — Fix Names in a Table

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1667** | 🟢 Easy | Database | [`Solution1667_FixNamesInATable_Approach1.sql`](./Solution1667_FixNamesInATable_Approach1.sql) · [`Solution1667_FixNamesInATable_Approach2.sql`](./Solution1667_FixNamesInATable_Approach2.sql) | [Open Problem](https://leetcode.com/problems/fix-names-in-a-table/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Users`
    
    
    +----------------+---------+
    | Column Name    | Type    |
    +----------------+---------+
    | user_id        | int     |
    | name           | varchar |
    +----------------+---------+
    user_id is the primary key (column with unique values) for this table.
    This table contains the ID and the name of the user. The name consists of only lowercase and uppercase characters.
    

Write a solution to fix the names so that only the first character is uppercase and the rest are lowercase.

Return the result table ordered by `user_id`.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Users table:
    +---------+-------+
    | user_id | name  |
    +---------+-------+
    | 1       | aLice |
    | 2       | bOB   |
    +---------+-------+
    **Output:** 
    +---------+-------+
    | user_id | name  |
    +---------+-------+
    | 1       | Alice |
    | 2       | Bob   |
    +---------+-------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: ✅Very easy with 💯Logic explaination — [`Solution1667_FixNamesInATable_Approach1.sql`](./Solution1667_FixNamesInATable_Approach1.sql)

#### 📝 Explanation

**Intuition**

- We need to format names with proper case: first letter uppercase, rest lowercase
- This is a classic string formatting problem in SQL

**Approach**

 Use string functions to manipulate the name:
 1. SUBSTRING(name,1,1) gets the first character
 2. UPPER() converts first character to uppercase
 3. SUBSTRING(name,2) gets all characters from position 2 to end
 4. LOWER() converts the rest to lowercase
 5. CONCAT() combines the uppercase first letter with lowercase rest

**Logic**

 - First character: UPPER(SUBSTRING(name, 1, 1))
 - Remaining characters: LOWER(SUBSTRING(name, 2))
 - CONCAT combines them into properly formatted name
 - ORDER BY user_id for final sorting

**Complexity**

 Time: O(n log n) - where n is number of users (due to sorting)
 Space: O(n) - for the result set

_Explanation source: [original post](https://leetcode.com/problems/fix-names-in-a-table/solutions/7349878/)_

```sql
# Write your MySQL query statement below

SELECT 
    user_id
    ,CONCAT(UPPER(SUBSTRING(name,1,1)),LOWER(SUBSTRING(name,2))) AS name
FROM users
ORDER BY user_id;
```

### 💡 Approach 2: MYSQL ||🫅Database ||👍100% beats || easy to understand — [`Solution1667_FixNamesInATable_Approach2.sql`](./Solution1667_FixNamesInATable_Approach2.sql)

#### 📝 Explanation

**Intuition**

We want to format each user's name such that the first character is uppercase and the rest are lowercase, essentially converting names to "Title Case" format. This helps maintain consistency in how names are displayed.

---
**Approach**

We use SQL string functions:
- `substr(name, 1, 1)` extracts the first character.
- `upper(...)` makes it uppercase.
- `substr(name, 2)` gets the rest of the name.
- `lower(...)` makes the rest lowercase.
- `concat(...)` combines both parts.
We order the result by `user_id` for organized output.

---
**Complexity**

- **Time complexity:** $$O(n)$$ — We scan each name once for transformation.
- **Space complexity:** $$O(1)$$ — No extra space used beyond the output.

---

_Explanation source: [original post](https://leetcode.com/problems/fix-names-in-a-table/solutions/6737455/)_

```sql
# Write your MySQL query statement below
SELECT user_id, 
       CONCAT(UPPER(SUBSTR(name, 1, 1)), LOWER(SUBSTR(name, 2))) AS name 
FROM Users 
ORDER BY user_id;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1667_FixNamesInATable_Approach1Test.sql`](../../../../../../test/sql/sql/lc_1667_fix_names_in_a_table/Solution1667_FixNamesInATable_Approach1Test.sql)
- [`Solution1667_FixNamesInATable_Approach2Test.sql`](../../../../../../test/sql/sql/lc_1667_fix_names_in_a_table/Solution1667_FixNamesInATable_Approach2Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
