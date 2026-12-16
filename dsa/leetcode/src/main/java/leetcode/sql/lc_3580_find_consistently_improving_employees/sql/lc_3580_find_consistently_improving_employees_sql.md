<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #3580 — Find Consistently Improving Employees

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3580** | 🟡 Medium | Database | [`Solution3580_FindConsistentlyImprovingEmployees.sql`](./Solution3580_FindConsistentlyImprovingEmployees.sql) | [Open Problem](https://leetcode.com/problems/find-consistently-improving-employees/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `employees`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | employee_id | int     |
    | name        | varchar |
    +-------------+---------+
    employee_id is the unique identifier for this table.
    Each row contains information about an employee.
    

Table: `performance_reviews`
    
    
    +-------------+------+
    | Column Name | Type |
    +-------------+------+
    | review_id   | int  |
    | employee_id | int  |
    | review_date | date |
    | rating      | int  |
    +-------------+------+
    review_id is the unique identifier for this table.
    Each row represents a performance review for an employee. The rating is on a scale of 1-5 where 5 is excellent and 1 is poor.
    

Write a solution to find employees who have consistently improved their performance over **their last three reviews**.

  * An employee must have **at least**`3`**review** to be considered
  * The employee's **last**`3`**reviews** must show **strictly increasing ratings** (each review better than the previous)
  * Use the most recent `3` reviews based on `review_date` for each employee
  * Calculate the **improvement score** as the difference between the latest rating and the earliest rating among the last `3` reviews



Return _the result table ordered by**improvement score** in **descending** order, then by **name** in **ascending** order_.

The result format is in the following example.

**Example:**

**Input:**

employees table:
    
    
    +-------------+----------------+
    | employee_id | name           |
    +-------------+----------------+
    | 1           | Alice Johnson  |
    | 2           | Bob Smith      |
    | 3           | Carol Davis    |
    | 4           | David Wilson   |
    | 5           | Emma Brown     |
    +-------------+----------------+
    

performance_reviews table:
    
    
    +-----------+-------------+-------------+--------+
    | review_id | employee_id | review_date | rating |
    +-----------+-------------+-------------+--------+
    | 1         | 1           | 2023-01-15  | 2      |
    | 2         | 1           | 2023-04-15  | 3      |
    | 3         | 1           | 2023-07-15  | 4      |
    | 4         | 1           | 2023-10-15  | 5      |
    | 5         | 2           | 2023-02-01  | 3      |
    | 6         | 2           | 2023-05-01  | 2      |
    | 7         | 2           | 2023-08-01  | 4      |
    | 8         | 2           | 2023-11-01  | 5      |
    | 9         | 3           | 2023-03-10  | 1      |
    | 10        | 3           | 2023-06-10  | 2      |
    | 11        | 3           | 2023-09-10  | 3      |
    | 12        | 3           | 2023-12-10  | 4      |
    | 13        | 4           | 2023-01-20  | 4      |
    | 14        | 4           | 2023-04-20  | 4      |
    | 15        | 4           | 2023-07-20  | 4      |
    | 16        | 5           | 2023-02-15  | 3      |
    | 17        | 5           | 2023-05-15  | 2      |
    +-----------+-------------+-------------+--------+
    

**Output:**
    
    
    +-------------+----------------+-------------------+
    | employee_id | name           | improvement_score |
    +-------------+----------------+-------------------+
    | 2           | Bob Smith      | 3                 |
    | 1           | Alice Johnson  | 2                 |
    | 3           | Carol Davis    | 2                 |
    +-------------+----------------+-------------------+
    

**Explanation:**

  * **Alice Johnson (employee_id = 1):**
    * Has 4 reviews with ratings: 2, 3, 4, 5
    * Last 3 reviews (by date): 2023-04-15 (3), 2023-07-15 (4), 2023-10-15 (5)
    * Ratings are strictly increasing: 3 → 4 → 5
    * Improvement score: 5 - 3 = 2
  * **Carol Davis (employee_id = 3):**
    * Has 4 reviews with ratings: 1, 2, 3, 4
    * Last 3 reviews (by date): 2023-06-10 (2), 2023-09-10 (3), 2023-12-10 (4)
    * Ratings are strictly increasing: 2 → 3 → 4
    * Improvement score: 4 - 2 = 2
  * **Bob Smith (employee_id = 2):**
    * Has 4 reviews with ratings: 3, 2, 4, 5
    * Last 3 reviews (by date): 2023-05-01 (2), 2023-08-01 (4), 2023-11-01 (5)
    * Ratings are strictly increasing: 2 → 4 → 5
    * Improvement score: 5 - 2 = 3
  * **Employees not included:**
    * David Wilson (employee_id = 4): Last 3 reviews are all 4 (no improvement)
    * Emma Brown (employee_id = 5): Only has 2 reviews (needs at least 3)



The output table is ordered by improvement_score in descending order, then by name in ascending order.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Simple solution ( beats 100% - EZ to understand ): without any window function 🤘🤘🤘 — [`Solution3580_FindConsistentlyImprovingEmployees.sql`](./Solution3580_FindConsistentlyImprovingEmployees.sql)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**I've always seen SQL as something truly entertaining, which is why I constantly change my perspective on problems. It's not necessarily about finding the most concise programming solutions; sometimes, it's about discovering methods that make you realize, 'Oh, we can solve it that way too, hahaha!**
**Approach**

<!-- Describe your approach to solving the problem. -->
**1.Retrieve the 3 Most Recent Days:**
We simply need to sort the review_date column in descending order and then LIMIT the result to 3 rows. This will give us the data for the three latest days.

**2.Identify Rows with Increasing Ratings (Most Recent):**
After filtering the data from the previous step, we'll look for rows where the rating is continuously increasing. We can do this by comparing two datasets and identifying rows where the rating on the "right" (more recent) is greater than the rating on the "left" (older), indicating an upward trend. From these, we'll LIMIT to just 1 row—the most recent one that satisfies this increasing condition.

**3.Handle Duplicate Data and Ensure Consistent Increase:**
At the previous step, you might encounter duplicate data due to inconsistent rating fluctuations (e.g., ratings going up and down). To address this, we'll use COUNT DISTINCT. This helps ensure that there's a consistent upward trend. Since the problem statement requires at least 3 consecutive increases, we'll check if COUNT DISTINCT > 1. (You can debug each process_n to get a clearer understanding of how this works). This is why I've broken down my solutions into smaller processes—it makes problem-solving easier and debugging much simpler.

**4.Final Data Extraction:**
This step is straightforward. Once we have the refined data, we just need to extract the MIN, MAX, and NAME as requested in the problem description.

**Bonus: I hope this solution approach inspires you for future problems!**
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-consistently-improving-employees/solutions/6833127/)_

```sql
-- Write your PostgreSQL query statement below
WITH process_1 AS (
SELECT DISTINCT p.employee_id, sub.review_date, sub.rating, sub.rank_number
FROM performance_reviews p 
JOIN LATERAL (
	SELECT p1.review_date, p1.rating, dense_rank() over(partition by p1.employee_id order by p1.review_date DESC) rank_number FROM performance_reviews p1
	WHERE p.employee_id = p1.employee_id
	ORDER BY review_date DESC LIMIT 3
)sub ON 1 = 1)
,process_2 AS (
SELECT p.employee_id, p.rating, sub.rating rating_1, sub.review_date
FROM process_1 p
LEFT JOIN LATERAL (
	SELECT p1.rating, p1.review_date FROM process_1 p1
	WHERE p.employee_id = p1.employee_id AND p1.rating > p.rating AND p1.rank_number < p.rank_number
	LIMIT 1
)sub ON 1 = 1
WHERE p.rating < sub.rating
)
SELECT p.employee_id, 
(SELECT DISTINCT name FROM employees e WHERE e.employee_id = p.employee_id),
MAX(rating_1) - MIN(rating) improvement_score
FROM process_2 p
GROUP BY p.employee_id, name
HAVING COUNT(DISTINCT review_date) > 1
ORDER BY improvement_score DESC, name;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution3580_FindConsistentlyImprovingEmployeesTest.sql`](../../../../../../test/sql/sql/lc_3580_find_consistently_improving_employees/Solution3580_FindConsistentlyImprovingEmployeesTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
