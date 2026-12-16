<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #626 — Exchange Seats

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#626** | 🟡 Medium | Database | [`Solution0626_ExchangeSeats.sql`](./Solution0626_ExchangeSeats.sql) | [Open Problem](https://leetcode.com/problems/exchange-seats/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Seat`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | id          | int     |
    | student     | varchar |
    +-------------+---------+
    id is the primary key (unique value) column for this table.
    Each row of this table indicates the name and the ID of a student.
    The ID sequence always starts from 1 and increments continuously.
    

Write a solution to swap the seat id of every two consecutive students. If the number of students is odd, the id of the last student is not swapped.

Return the result table ordered by `id` **in ascending order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Seat table:
    +----+---------+
    | id | student |
    +----+---------+
    | 1  | Abbot   |
    | 2  | Doris   |
    | 3  | Emerson |
    | 4  | Green   |
    | 5  | Jeames  |
    +----+---------+
    **Output:** 
    +----+---------+
    | id | student |
    +----+---------+
    | 1  | Doris   |
    | 2  | Abbot   |
    | 3  | Green   |
    | 4  | Emerson |
    | 5  | Jeames  |
    +----+---------+
    **Explanation:** 
    Note that if the number of students is odd, there is no need to change the last one's seat.

---

## 🗄️ SQL Queries

### 💡 Approach 1: MYSQL ||🫅Database ||👍100% beats || easy to understand — [`Solution0626_ExchangeSeats.sql`](./Solution0626_ExchangeSeats.sql)

#### 📝 Explanation

**Intuition**

The goal is to swap every two adjacent students in a table where each row represents a seat. If the number of students is odd, the last student remains in their original position. This is essentially a reordering problem based on row IDs.

---
**Approach**

We use a `CASE` statement in SQL:
- If the current `id` is **odd** and `id + 1` exists in the table, we display the row as if it had `id + 1`.
- If the current `id` is **even**, we display the row as if it had `id - 1`.
- If it's the **last row with no partner** (typically odd `id` with no `id + 1`), we keep it unchanged.

Finally, we order the results by `id` to match the expected output.

---
**Complexity**

- **Time complexity:** $$O(n)$$ — We scan all rows and perform constant-time operations for each.
- **Space complexity:** $$O(1)$$ — No extra data structures beyond temporary query constructs.

---

---

_Explanation source: [original post](https://leetcode.com/problems/exchange-seats/solutions/6737411/)_

```sql
# Write your MySQL query statement below
select case when id % 2 =1 and id+1 in (select id from Seat) then id+1
            when id % 2 =0 then id-1
            else id
        end as id, student
        from Seat
        order by id;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution0626_ExchangeSeatsTest.sql`](../../../../../../test/sql/sql/lc_0626_exchange_seats/Solution0626_ExchangeSeatsTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
