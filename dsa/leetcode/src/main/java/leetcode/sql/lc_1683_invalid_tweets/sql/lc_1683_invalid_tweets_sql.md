<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1683 — Invalid Tweets

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1683** | 🟢 Easy | Database | [`Solution1683_InvalidTweets.sql`](./Solution1683_InvalidTweets.sql) | [Open Problem](https://leetcode.com/problems/invalid-tweets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Tweets`
    
    
    +----------------+---------+
    | Column Name    | Type    |
    +----------------+---------+
    | tweet_id       | int     |
    | content        | varchar |
    +----------------+---------+
    tweet_id is the primary key (column with unique values) for this table.
    content consists of alphanumeric characters, '!', or ' ' and no other special characters.
    This table contains all the tweets in a social media app.
    

Write a solution to find the IDs of the invalid tweets. The tweet is invalid if the number of characters used in the content of the tweet is **strictly greater** than `15`.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Tweets table:
    +----------+-----------------------------------+
    | tweet_id | content                           |
    +----------+-----------------------------------+
    | 1        | Let us Code                       |
    | 2        | More than fifteen chars are here! |
    +----------+-----------------------------------+
    **Output:** 
    +----------+
    | tweet_id |
    +----------+
    | 2        |
    +----------+
    **Explanation:** 
    Tweet 1 has length = 11. It is a valid tweet.
    Tweet 2 has length = 33. It is an invalid tweet.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Easy and Simple Solution | 100% Faster Approach — [`Solution1683_InvalidTweets.sql`](./Solution1683_InvalidTweets.sql)

#### 📝 Explanation

**🔥 Approach & Intuition**

**Filtering Based on Content Length**

- We check if the `content` has more than 15 characters using `CHAR_LENGTH(content)`.
- `CHAR_LENGTH()` is preferred over `LENGTH()` because it counts characters, whereas `LENGTH()` counts bytes (important in multi-byte encodings).

**Query Execution**

- The database scans the `Tweets` table, applies the condition, and returns the `tweet_id` of invalid tweets.
- Since `tweet_id` is the **primary key**, retrieval is optimized.

---

**⏳ Time & Space Complexity Analysis**

**Time Complexity: **O(N)**

- The query applies `CHAR_LENGTH(content) > 15` as a filter.
- Since there is no index on the `content` column, the database performs a full table scan.
- For `N` rows in the `Tweets` table:
  - **Best Case (O(1))**: If the table is empty.
  - **Worst Case (O(N))**: When all rows must be scanned and checked.
  - **Average Case (O(N))**: The query runs in **linear time**, scanning each row once.

**Space Complexity: **O(1)**

- The query does not use any extra space apart from the result storage.
- The database engine processes data **in-place** without requiring additional memory.

_Explanation source: [original post](https://leetcode.com/problems/invalid-tweets/solutions/6345624/)_

```sql
# Write your MySQL query statement below
SELECT tweet_id
FROM Tweets
WHERE CHAR_LENGTH(content)>15;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1683_InvalidTweetsTest.sql`](../../../../../../test/sql/sql/lc_1683_invalid_tweets/Solution1683_InvalidTweetsTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
