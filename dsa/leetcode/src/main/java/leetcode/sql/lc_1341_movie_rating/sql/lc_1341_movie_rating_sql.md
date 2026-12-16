<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1341 — Movie Rating

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1341** | 🟡 Medium | Database | [`Solution1341_MovieRating.sql`](./Solution1341_MovieRating.sql) | [Open Problem](https://leetcode.com/problems/movie-rating/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Movies`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | movie_id      | int     |
    | title         | varchar |
    +---------------+---------+
    movie_id is the primary key (column with unique values) for this table.
    title is the name of the movie.
    Each movie has a unique title.

Table: `Users`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | user_id       | int     |
    | name          | varchar |
    +---------------+---------+
    user_id is the primary key (column with unique values) for this table.
    The column 'name' has unique values.
    

Table: `MovieRating`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | movie_id      | int     |
    | user_id       | int     |
    | rating        | int     |
    | created_at    | date    |
    +---------------+---------+
    (movie_id, user_id) is the primary key (column with unique values) for this table.
    This table contains the rating of a movie by a user in their review.
    created_at is the user's review date. 
    

Write a solution to:

  * Find the name of the user who has rated the greatest number of movies. In case of a tie, return the lexicographically smaller user name.
  * Find the movie name with the **highest average** rating in `February 2020`. In case of a tie, return the lexicographically smaller movie name.



The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Movies table:
    +-------------+--------------+
    | movie_id    |  title       |
    +-------------+--------------+
    | 1           | Avengers     |
    | 2           | Frozen 2     |
    | 3           | Joker        |
    +-------------+--------------+
    Users table:
    +-------------+--------------+
    | user_id     |  name        |
    +-------------+--------------+
    | 1           | Daniel       |
    | 2           | Monica       |
    | 3           | Maria        |
    | 4           | James        |
    +-------------+--------------+
    MovieRating table:
    +-------------+--------------+--------------+-------------+
    | movie_id    | user_id      | rating       | created_at  |
    +-------------+--------------+--------------+-------------+
    | 1           | 1            | 3            | 2020-01-12  |
    | 1           | 2            | 4            | 2020-02-11  |
    | 1           | 3            | 2            | 2020-02-12  |
    | 1           | 4            | 1            | 2020-01-01  |
    | 2           | 1            | 5            | 2020-02-17  | 
    | 2           | 2            | 2            | 2020-02-01  | 
    | 2           | 3            | 2            | 2020-03-01  |
    | 3           | 1            | 3            | 2020-02-22  | 
    | 3           | 2            | 4            | 2020-02-25  | 
    +-------------+--------------+--------------+-------------+
    **Output:** 
    +--------------+
    | results      |
    +--------------+
    | Daniel       |
    | Frozen 2     |
    +--------------+
    **Explanation:** 
    Daniel and Monica have rated 3 movies ("Avengers", "Frozen 2" and "Joker") but Daniel is smaller lexicographically.
    Frozen 2 and Joker have a rating average of 3.5 in February but Frozen 2 is smaller lexicographically.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution1341_MovieRating.sql`](./Solution1341_MovieRating.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

My initial thoughts are to find the most frequent user in terms of movie ratings and the highest-rated movie in February 2020. This involves joining relevant tables and grouping data to identify the desired results.

**Approach**

The approach involves two separate queries combined using UNION ALL. The first query focuses on users, utilizing the MovieRating and Users tables. It calculates the count of ratings for each user, orders the results by the count in descending order, and selects the top result. The second query revolves around movies, using the MovieRating and Movies tables. It filters ratings created in February 2020, calculates the average rating for each movie, orders the results by the average rating in descending order, and selects the top result.

1. First Query (for Users):

: Selects the user\'s name and aliases it as "results."
: Joins the MovieRating and Users tables using the user_id.
: Groups the results by the user\'s name.
: Orders the results by the count of ratings in descending order and, in case of ties, by the user\'s name.
: Limits the output to the top row (most frequent user) from the sorted list.

2. Second Query (for Movies in February 2020):

: Selects the movie title and aliases it as "results."
: Joins the MovieRating and Movies tables using the movie_id.
: Filters ratings created in February 2020.
: Groups the results by the movie title.
: Orders the results by the average rating in descending order and, in case of ties, by the movie title.
: Limits the output to the top row (highest-rated movie in February 2020) from the sorted list.

3. UNION ALL:

Combines the results of both queries. "" is used to preserve all rows, even if they are duplicates.

**Complexity**

- Time complexity:
The time complexity of the first query is influenced by the JOIN, GROUP BY, and ORDER BY operations, typically O(m + n log n), where m is the number of rows in the MovieRating table, and n is the number of distinct users. The time complexity of the second query is similarly influenced by JOIN, GROUP BY, and ORDER BY operations, typically O(p + q log q), where p is the number of rows in the MovieRating table for February 2020, and q is the number of distinct movies.

- Space complexity:
The space complexity is primarily influenced by the result sets of the two queries. For the first query, it is O(n), where n is the number of distinct users. For the second query, it is O(q), where q is the number of distinct movies.

_Explanation source: [original post](https://leetcode.com/problems/movie-rating/solutions/4401066/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
