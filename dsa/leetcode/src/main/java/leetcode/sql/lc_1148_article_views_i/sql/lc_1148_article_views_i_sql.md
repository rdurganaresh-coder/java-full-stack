<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1148 — Article Views I

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1148** | 🟢 Easy | Database | [`Solution1148_ArticleViewsI.sql`](./Solution1148_ArticleViewsI.sql) | [Open Problem](https://leetcode.com/problems/article-views-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Views`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | article_id    | int     |
    | author_id     | int     |
    | viewer_id     | int     |
    | view_date     | date    |
    +---------------+---------+
    There is no primary key (column with unique values) for this table, the table may have duplicate rows.
    Each row of this table indicates that some viewer viewed an article (written by some author) on some date. 
    Note that equal author_id and viewer_id indicate the same person.
    

Write a solution to find all the authors that viewed at least one of their own articles.

Return the result table sorted by `id` in ascending order.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Views table:
    +------------+-----------+-----------+------------+
    | article_id | author_id | viewer_id | view_date  |
    +------------+-----------+-----------+------------+
    | 1          | 3         | 5         | 2019-08-01 |
    | 1          | 3         | 6         | 2019-08-02 |
    | 2          | 7         | 7         | 2019-08-01 |
    | 2          | 7         | 6         | 2019-08-02 |
    | 4          | 7         | 1         | 2019-07-22 |
    | 3          | 4         | 4         | 2019-07-21 |
    | 3          | 4         | 4         | 2019-07-21 |
    +------------+-----------+-----------+------------+
    **Output:** 
    +------+
    | id   |
    +------+
    | 4    |
    | 7    |
    +------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution1148_ArticleViewsI.sql`](./Solution1148_ArticleViewsI.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Pandas Approach**

<!-- Describe your approach to solving the problem. -->
- Create a new DataFrame named authors_viewed_own_articles by filtering the rows where the author_id and viewer_id are the same. This will give us the rows where authors viewed their own articles.

- Extract the unique author_id values from the DataFrame authors_viewed_own_articles. We want to find the unique authors who viewed at least one of their own articles.

- Sort the unique author_id values in ascending order to get the list of authors who viewed at least one of their own articles.

- Create a new DataFrame named result_df with a single column named id containing the sorted unique author_id values.

- Return the result_df, which will contain the list of authors who viewed at least one of their own articles, sorted by their IDs in ascending order.

**Pandas Code**

**SQL Code**

**Explanation**

- We use the SELECT DISTINCT clause to get only the unique author_id values. We want to find the unique authors who viewed at least one of their own articles.

- The WHERE clause filters the rows where author_id and viewer_id are the same. This ensures that we only get the rows where authors viewed their own articles.

- We use the ORDER BY clause to sort the results in ascending order based on the author_id (renamed as id in the result).

The SQL query will return the list of authors who viewed at least one of their own articles, sorted by their IDs in ascending order.

**Please upvote if it is helpful**

_Explanation source: [original post](https://leetcode.com/problems/article-views-i/solutions/3852944/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
