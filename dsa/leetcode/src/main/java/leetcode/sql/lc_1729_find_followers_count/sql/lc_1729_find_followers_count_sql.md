<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1729 — Find Followers Count

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1729** | 🟢 Easy | Database | [`Solution1729_FindFollowersCount_Approach1.sql`](./Solution1729_FindFollowersCount_Approach1.sql) · [`Solution1729_FindFollowersCount_Approach2.sql`](./Solution1729_FindFollowersCount_Approach2.sql) · [`Solution1729_FindFollowersCount_Approach3.sql`](./Solution1729_FindFollowersCount_Approach3.sql) | [Open Problem](https://leetcode.com/problems/find-followers-count/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Followers`
    
    
    +-------------+------+
    | Column Name | Type |
    +-------------+------+
    | user_id     | int  |
    | follower_id | int  |
    +-------------+------+
    (user_id, follower_id) is the primary key (combination of columns with unique values) for this table.
    This table contains the IDs of a user and a follower in a social media app where the follower follows the user.

Write a solution that will, for each user, return the number of followers.

Return the result table ordered by `user_id` in ascending order.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Followers table:
    +---------+-------------+
    | user_id | follower_id |
    +---------+-------------+
    | 0       | 1           |
    | 1       | 0           |
    | 2       | 0           |
    | 2       | 1           |
    +---------+-------------+
    **Output:** 
    +---------+----------------+
    | user_id | followers_count|
    +---------+----------------+
    | 0       | 1              |
    | 1       | 1              |
    | 2       | 2              |
    +---------+----------------+
    **Explanation:** 
    The followers of 0 are {1}
    The followers of 1 are {0}
    The followers of 2 are {0,1}

---

## 🗄️ SQL Queries

### 💡 Approach 1: Easy and Simple Solution | Beginner-friendly🚀 — [`Solution1729_FindFollowersCount_Approach1.sql`](./Solution1729_FindFollowersCount_Approach1.sql)

#### 📝 Explanation

**Intuition**

We need to count the number of followers for each `user_id` in the `Followers` table. The table contains records where `follower_id` represents a user following another `user_id`. Our goal is to return each `user_id` along with their follower count, sorted by `user_id`.

**Approach**

1. **Group by `user_id`**
   - This ensures we count followers separately for each `user_id`.

2. **Count the number of followers per user**
   - Use `COUNT(follower_id)` to determine how many followers each `user_id` has.

3. **Sort by `user_id`**
   - Use `ORDER BY user_id` to arrange the results in ascending order.

**Complexity Analysis**

- **Grouping (`GROUP BY user_id`)**
  - This operation sorts and groups the records, leading to **O(N log U)** complexity, where `U` is the number of unique users.

- **Counting (`COUNT(follower_id)`)**
  - Runs in **O(N)** since we count the occurrences in each group.

- **Sorting (`ORDER BY user_id`)**
  - Runs in **O(U log U)** for `U` unique users.

**Overall Complexity**

- The dominant factor is **grouping and sorting**, leading to an approximate **O(N log U) ≈ O(N log N)** complexity in the worst case.

_Explanation source: [original post](https://leetcode.com/problems/find-followers-count/solutions/6404044/)_

```sql
# Write your MySQL query statement below
select user_id, count(follower_id) as followers_count
from Followers
group by user_id
order by user_id;
```

### 💡 Approach 2: Clean ✅ | Simple ✨ | Easy to Understand 💡 | Efficient ⚡ — [`Solution1729_FindFollowersCount_Approach2.sql`](./Solution1729_FindFollowersCount_Approach2.sql)

#### 📝 Explanation

**Intuition**

Looking at this problem, I need to count how many followers each user has. Since each row in the Followers table represents one follower relationship, I just need to group by user and count the rows. Then sort by user_id to make the output organized.

**Approach**

I'm using simple aggregation with grouping and sorting:
1. GROUP BY user_id to separate the data for each user
2. Use COUNT(user_id) to count how many follower records each user has
3. Alias the count as 'followers_count' for clarity
4. ORDER BY user_id ASC to sort the results in ascending order by user ID
5. Return user_id along with their follower count

The grouping automatically handles counting all followers for each user, and sorting makes the results easy to read.

**Complexity**

- Time complexity: $$O(n \log n)$$
  where n is the number of follower relationships. Grouping and counting takes O(n), but sorting dominates with O(n log n).

- Space complexity: $$O(u)$$
  where u is the number of unique users. The result set contains one row per user.

_Explanation source: [original post](https://leetcode.com/problems/find-followers-count/solutions/7384595/)_

```sql
# Write your MySQL query statement below
SELECT user_id, COUNT(user_id) AS followers_count
FROM Followers
GROUP BY user_id
ORDER BY user_id ASC;
```

### 💡 Approach 3: Easy SQL Solution 🚀Full Explanation✅ — [`Solution1729_FindFollowersCount_Approach3.sql`](./Solution1729_FindFollowersCount_Approach3.sql)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-followers-count/solutions/7072554/)_

```sql
# Write your MySQL query statement below
SELECT user_id, COUNT(follower_id) AS followers_count FROM Followers
GROUP BY user_id ORDER BY user_id;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1729_FindFollowersCount_Approach1Test.sql`](../../../../../../test/sql/sql/lc_1729_find_followers_count/Solution1729_FindFollowersCount_Approach1Test.sql)
- [`Solution1729_FindFollowersCount_Approach2Test.sql`](../../../../../../test/sql/sql/lc_1729_find_followers_count/Solution1729_FindFollowersCount_Approach2Test.sql)
- [`Solution1729_FindFollowersCount_Approach3Test.sql`](../../../../../../test/sql/sql/lc_1729_find_followers_count/Solution1729_FindFollowersCount_Approach3Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
