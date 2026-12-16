<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #585 — Investments in 2016

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#585** | 🟡 Medium | Database | [`Solution0585_InvestmentsIn2016.sql`](./Solution0585_InvestmentsIn2016.sql) | [Open Problem](https://leetcode.com/problems/investments-in-2016/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Insurance`
    
    
    +-------------+-------+
    | Column Name | Type  |
    +-------------+-------+
    | pid         | int   |
    | tiv_2015    | float |
    | tiv_2016    | float |
    | lat         | float |
    | lon         | float |
    +-------------+-------+
    pid is the primary key (column with unique values) for this table.
    Each row of this table contains information about one policy where:
    pid is the policyholder's policy ID.
    tiv_2015 is the total investment value in 2015 and tiv_2016 is the total investment value in 2016.
    lat is the latitude of the policy holder's city. It's guaranteed that lat is not NULL.
    lon is the longitude of the policy holder's city. It's guaranteed that lon is not NULL.
    

Write a solution to report the sum of all total investment values in 2016 `tiv_2016`, for all policyholders who:

  * have the same `tiv_2015` value as one or more other policyholders, and
  * are not located in the same city as any other policyholder (i.e., the (`lat, lon`) attribute pairs must be unique).



Round `tiv_2016` to **two decimal places**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Insurance table:
    +-----+----------+----------+-----+-----+
    | pid | tiv_2015 | tiv_2016 | lat | lon |
    +-----+----------+----------+-----+-----+
    | 1   | 10       | 5        | 10  | 10  |
    | 2   | 20       | 20       | 20  | 20  |
    | 3   | 10       | 30       | 20  | 20  |
    | 4   | 10       | 40       | 40  | 40  |
    +-----+----------+----------+-----+-----+
    **Output:** 
    +----------+
    | tiv_2016 |
    +----------+
    | 45.00    |
    +----------+
    **Explanation:** 
    The first record in the table, like the last record, meets both of the two criteria.
    The tiv_2015 value 10 is the same as the third and fourth records, and its location is unique.
    
    The second record does not meet any of the two criteria. Its tiv_2015 is not like any other policyholders and its location is the same as the third record, which makes the third record fail, too.
    So, the result is the sum of tiv_2016 of the first and last record, which is 45.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0585_InvestmentsIn2016.sql`](./Solution0585_InvestmentsIn2016.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please Upvote my solution, if you find it helpful ;)**

**Intuition**

The solution aims to calculate the total insured value in 2016 for the insurance policies that meet specific conditions.

**Approach**

1. We want to calculate the total insured value in the year 2016 for specific insurance policies.
1. We start by looking at the "Insurance" table.
1. First, we find all the policies where the insured value in 2015 appears more than once. This helps us identify policies that have been renewed or updated.
1. Next, we find all the unique combinations of latitude and longitude where only one policy exists. This helps us identify policies with unique locations.
1. We then apply these two conditions together using the AND operator to filter the policies that meet both criteria.
1. Finally, we calculate the sum of the insured values in 2016 for the filtered policies, rounding the result to two decimal places.
**Complexity**

- Time complexity:
The time complexity of the query depends on the size of the "Insurance" table. The subqueries used to filter the data have a time complexity of $$O(n^2)$$, where n is the number of rows in the table. Overall, the time complexity can be considered linear or $$O(n)$$ in terms of the number of rows in the table.

- Space complexity:
The space complexity of the query is determined by the size of the "Insurance" table and the number of distinct tiv_2015, lat, and lon values. The query itself does not consume significant additional space beyond the input table. Thus, the space complexity can be considered $$O(n)$$, where n is the number of rows in the table.

_Explanation source: [original post](https://leetcode.com/problems/investments-in-2016/solutions/3670790/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
