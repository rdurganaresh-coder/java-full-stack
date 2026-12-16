<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #619 — Biggest Single Number

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#619** | 🟢 Easy | Database | [`Solution0619_BiggestSingleNumber_Approach1.sql`](./Solution0619_BiggestSingleNumber_Approach1.sql) · [`Solution0619_BiggestSingleNumber_Approach2.sql`](./Solution0619_BiggestSingleNumber_Approach2.sql) · [`Solution0619_BiggestSingleNumber_Approach3.sql`](./Solution0619_BiggestSingleNumber_Approach3.sql) | [Open Problem](https://leetcode.com/problems/biggest-single-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `MyNumbers`
    
    
    +-------------+------+
    | Column Name | Type |
    +-------------+------+
    | num         | int  |
    +-------------+------+
    This table may contain duplicates (In other words, there is no primary key for this table in SQL).
    Each row of this table contains an integer.
    

A **single number** is a number that appeared only once in the `MyNumbers` table.

Find the largest **single number**. If there is no **single number** , report `null`.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    MyNumbers table:
    +-----+
    | num |
    +-----+
    | 8   |
    | 8   |
    | 3   |
    | 3   |
    | 1   |
    | 4   |
    | 5   |
    | 6   |
    +-----+
    **Output:** 
    +-----+
    | num |
    +-----+
    | 6   |
    +-----+
    **Explanation:** The single numbers are 1, 4, 5, and 6.
    Since 6 is the largest single number, we return it.
    

**Example 2:**
    
    
    **Input:** 
    MyNumbers table:
    +-----+
    | num |
    +-----+
    | 8   |
    | 8   |
    | 7   |
    | 7   |
    | 3   |
    | 3   |
    | 3   |
    +-----+
    **Output:** 
    +------+
    | num  |
    +------+
    | null |
    +------+
    **Explanation:** There are no single numbers in the input table so we return null.

---

## 🗄️ SQL Queries

### 💡 Approach 1: ✅Very easy solution with 💯Logic explaination — [`Solution0619_BiggestSingleNumber_Approach1.sql`](./Solution0619_BiggestSingleNumber_Approach1.sql)

#### 📝 Explanation

**Intuition**

- We need to find the largest number that appears exactly once in the table. This involves:
 1. First identifying all numbers that appear only once (single numbers)
 2. Then finding the maximum value among those single numbers
 3. Handling the case where no single numbers exist (return NULL)

**Approach**

 1. Use a subquery to find all numbers that appear exactly once
    - GROUP BY num to count occurrences of each number
    - HAVING COUNT(*) = 1 to filter numbers that appear only once
 2. Use MAX() function in the main query to find the largest single number
 3. If no single numbers exist, MAX() will automatically return NULL

**Logic Explanation**

 - Subquery: Finds all single numbers by grouping and counting
   - GROUP BY num creates groups for each unique number
   - COUNT(*) counts how many times each number appears
   - HAVING COUNT(*) = 1 filters only numbers that appear exactly once
 - Main query: SELECT MAX(num) finds the largest number from the single numbers
 - MAX() over an empty set returns NULL, which handles the "no single numbers" case

**Example 1 Walkthrough**

 Input: [8,8,3,3,1,4,5,6]
 Single numbers from subquery: [1,4,5,6]
 MAX() returns: 6

**Complexity**

 - Time complexity: O(n log n) due to GROUP BY operation
 - Space complexity: O(n) for storing grouped results

_Explanation source: [original post](https://leetcode.com/problems/biggest-single-number/solutions/7334691/)_

```sql
# Write your MySQL query statement below

SELECT MAX(num) as num
FROM mynumbers n
where num IN (
    SELECT num
    FROM mynumbers
    GROUP BY num
    HAVING COUNT(*)=1
);
```

### 💡 Approach 2: easy solution — [`Solution0619_BiggestSingleNumber_Approach2.sql`](./Solution0619_BiggestSingleNumber_Approach2.sql)

```sql
# Write your MySQL query statement below
select MAX(num) as num
from MyNumbers
where num in(select num 
            from MyNumbers 
            group by num 
            having count(*)=1);
```

### 💡 Approach 3: Easy and Simple Solution | Beginner-friendly🚀 — [`Solution0619_BiggestSingleNumber_Approach3.sql`](./Solution0619_BiggestSingleNumber_Approach3.sql)

#### 📝 Explanation

**Intuition**

We need to find the **maximum unique number** from the `MyNumbers` table. This means:
1. Identifying numbers that appear **only once** in the table.
2. Finding the **largest** of these unique numbers.

**Approach**

1. **Identify unique numbers**
   - Use `GROUP BY num` to group records by `num`.
   - Use `HAVING COUNT(num) = 1` to filter out numbers that appear more than once.

2. **Find the maximum among unique numbers**
   - Use `MAX(num)` on the filtered unique numbers.

**Complexity Analysis**

- **Grouping (`GROUP BY num`)**
  - This operation sorts and groups the records, leading to **O(N log K)** complexity, where `K` is the number of unique numbers.

- **Filtering with `HAVING COUNT(num) = 1`**
  - Runs in **O(K)** since we filter out non-unique numbers.

- **Finding the maximum (`MAX(num)`)**
  - Runs in **O(K)** since it scans the filtered results.

**Overall Complexity**

- The dominant factor is **grouping and filtering**, leading to an approximate **O(N log K) ≈ O(N log N)** complexity in the worst case.

_Explanation source: [original post](https://leetcode.com/problems/biggest-single-number/solutions/6404184/)_

```sql
# Write your MySQL query statement below
SELECT MAX(num) AS num
FROM MyNumbers
WHERE num IN (
    SELECT num
    FROM MyNumbers
    GROUP BY num
    HAVING COUNT(num) = 1
);
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution0619_BiggestSingleNumber_Approach1Test.sql`](../../../../../../test/sql/sql/lc_0619_biggest_single_number/Solution0619_BiggestSingleNumber_Approach1Test.sql)
- [`Solution0619_BiggestSingleNumber_Approach2Test.sql`](../../../../../../test/sql/sql/lc_0619_biggest_single_number/Solution0619_BiggestSingleNumber_Approach2Test.sql)
- [`Solution0619_BiggestSingleNumber_Approach3Test.sql`](../../../../../../test/sql/sql/lc_0619_biggest_single_number/Solution0619_BiggestSingleNumber_Approach3Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
