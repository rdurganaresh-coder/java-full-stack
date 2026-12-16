<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #620 — Not Boring Movies

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#620** | 🟢 Easy | Database | [`Solution0620_NotBoringMovies.sql`](./Solution0620_NotBoringMovies.sql) | [Open Problem](https://leetcode.com/problems/not-boring-movies/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Cinema`
    
    
    +----------------+----------+
    | Column Name    | Type     |
    +----------------+----------+
    | id             | int      |
    | movie          | varchar  |
    | description    | varchar  |
    | rating         | float    |
    +----------------+----------+
    id is the primary key (column with unique values) for this table.
    Each row contains information about the name of a movie, its genre, and its rating.
    rating is a 2 decimal places float in the range [0, 10]
    

Write a solution to report the movies with an odd-numbered ID and a description that is not `"boring"`.

Return the result table ordered by `rating` **in descending order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Cinema table:
    +----+------------+-------------+--------+
    | id | movie      | description | rating |
    +----+------------+-------------+--------+
    | 1  | War        | great 3D    | 8.9    |
    | 2  | Science    | fiction     | 8.5    |
    | 3  | irish      | boring      | 6.2    |
    | 4  | Ice song   | Fantacy     | 8.6    |
    | 5  | House card | Interesting | 9.1    |
    +----+------------+-------------+--------+
    **Output:** 
    +----+------------+-------------+--------+
    | id | movie      | description | rating |
    +----+------------+-------------+--------+
    | 5  | House card | Interesting | 9.1    |
    | 1  | War        | great 3D    | 8.9    |
    +----+------------+-------------+--------+
    **Explanation:** 
    We have three movies with odd-numbered IDs: 1, 3, and 5. The movie with ID = 3 is boring so we do not include it in the answer.

---

## 🗄️ SQL Queries

### 💡 Approach 1: ✅Very simple sol with 💯Logic explaination — [`Solution0620_NotBoringMovies.sql`](./Solution0620_NotBoringMovies.sql)

#### 📝 Explanation

**Intuition**

 We need to filter movies that have odd-numbered IDs and are not boring,
 then sort them by rating in descending order to show the best movies first.

**Approach**

 1. Use WHERE clause to filter rows where:
    - ID is odd (using modulo operator % 2 = 1)
    - Description is not 'boring'
 2. Use ORDER BY to sort the results by rating in descending order

**Logic**

 The modulo operation (id % 2 = 1) identifies odd-numbered IDs
 The != operator excludes movies with 'boring' description
 ORDER BY rating DESC ensures highest rated movies appear first

**Complexity**

 Time: O(n log n) - due to sorting by rating
 Space: O(1) - no additional space required beyond result set

_Explanation source: [original post](https://leetcode.com/problems/not-boring-movies/solutions/7347785/)_

```sql
# Write your MySQL query statement below

SELECT *
FROM cinema c
WHERE c.id % 2 =1 
    AND 
    c.description != 'boring'
ORDER BY c.rating DESC;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution0620_NotBoringMoviesTest.sql`](../../../../../../test/sql/sql/lc_0620_not_boring_movies/Solution0620_NotBoringMoviesTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
