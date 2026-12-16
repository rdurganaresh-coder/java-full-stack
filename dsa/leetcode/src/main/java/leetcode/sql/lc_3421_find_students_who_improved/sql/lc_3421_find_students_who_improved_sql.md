<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #3421 — Find Students Who Improved

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3421** | 🟡 Medium | Database | [`Solution3421_FindStudentsWhoImproved_Approach1.sql`](./Solution3421_FindStudentsWhoImproved_Approach1.sql) · [`Solution3421_FindStudentsWhoImproved_Approach2.sql`](./Solution3421_FindStudentsWhoImproved_Approach2.sql) · [`Solution3421_FindStudentsWhoImproved_Approach3.sql`](./Solution3421_FindStudentsWhoImproved_Approach3.sql) | [Open Problem](https://leetcode.com/problems/find-students-who-improved/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Scores`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | student_id  | int     |
    | subject     | varchar |
    | score       | int     |
    | exam_date   | varchar |
    +-------------+---------+
    (student_id, subject, exam_date) is the primary key for this table.
    Each row contains information about a student's score in a specific subject on a particular exam date. score is between 0 and 100 (inclusive).
    

Write a solution to find the **students who have shown improvement**. A student is considered to have shown improvement if they meet **both** of these conditions:

  * Have taken exams in the **same subject** on at least two different dates
  * Their **latest score** in that subject is **higher** than their **first score**



Return _the result table_  _ordered by_ `student_id,` `subject` _in**ascending** order_.

The result format is in the following example.

**Example:**

**Input:**

Scores table:
    
    
    +------------+----------+-------+------------+
    | student_id | subject  | score | exam_date  |
    +------------+----------+-------+------------+
    | 101        | Math     | 70    | 2023-01-15 |
    | 101        | Math     | 85    | 2023-02-15 |
    | 101        | Physics  | 65    | 2023-01-15 |
    | 101        | Physics  | 60    | 2023-02-15 |
    | 102        | Math     | 80    | 2023-01-15 |
    | 102        | Math     | 85    | 2023-02-15 |
    | 103        | Math     | 90    | 2023-01-15 |
    | 104        | Physics  | 75    | 2023-01-15 |
    | 104        | Physics  | 85    | 2023-02-15 |
    +------------+----------+-------+------------+
    

**Output:**
    
    
    +------------+----------+-------------+--------------+
    | student_id | subject  | first_score | latest_score |
    +------------+----------+-------------+--------------+
    | 101        | Math     | 70          | 85           |
    | 102        | Math     | 80          | 85           |
    | 104        | Physics  | 75          | 85           |
    +------------+----------+-------------+--------------+
    

**Explanation:**

  * Student 101 in Math: Improved from 70 to 85
  * Student 101 in Physics: No improvement (dropped from 65 to 60)
  * Student 102 in Math: Improved from 80 to 85
  * Student 103 in Math: Only one exam, not eligible
  * Student 104 in Physics: Improved from 75 to 85



Result table is ordered by student_id, subject.

---

## 🗄️ SQL Queries

### 💡 Approach 1: 2 simple solutions ( beats 100% - must read ): with or without window function ♛♛♛ — [`Solution3421_FindStudentsWhoImproved_Approach1.sql`](./Solution3421_FindStudentsWhoImproved_Approach1.sql)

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

**Window function**

**Without window function**

_Explanation source: [original post](https://leetcode.com/problems/find-students-who-improved/solutions/6279787/)_

```sql
-- Write your PostgreSQL query statement below
WITH temp AS(
    SELECT DISTINCT student_id, subject, 
    FIRST_VALUE(score) OVER(PARTITION BY student_id, subject ORDER BY exam_date) first_score,
    LAST_VALUE(score) OVER(PARTITION BY student_id, subject ORDER BY exam_date ROWS BETWEEN UNBOUNDED PRECEDING AND UNBOUNDED FOLLOWING) latest_score,
    COUNT(student_id) OVER(PARTITION BY student_id, subject) diff_dates
    FROM Scores
)
SELECT 
    student_id, subject ,first_score, latest_score
FROM temp
WHERE first_score < latest_score AND  diff_dates > 1
ORDER BY student_id, subject;
```

### 💡 Approach 2: Simple Approach || Easy to Understand — [`Solution3421_FindStudentsWhoImproved_Approach2.sql`](./Solution3421_FindStudentsWhoImproved_Approach2.sql)

#### 📝 Explanation

**Intuition**

The goal is to identify students who have improved their scores over time for each subject. The query uses the FIRST_VALUE() window function to retrieve the first and latest score for each student in each subject, then filters to find students whose latest score is greater than their first score.

**Approach**

1. CTE:
* For each student and subject, retrieve the first score (based on exam_date) and the latest score (based on exam_date DESC).
2. Main Query:
* Select only the rows where the latest score is greater than the first score.

**PLEASE UPVOTE FOR MORE SUCH SOLUTIONS...**

_Explanation source: [original post](https://leetcode.com/problems/find-students-who-improved/solutions/6396713/)_

```sql
# Write your MySQL query statement below
WITH CTE AS(
    SELECT student_id, subject,
    FIRST_VALUE(score) OVER(PARTITION BY student_id, subject ORDER BY exam_date) AS first_score,
    FIRST_VALUE(score) OVER(PARTITION BY student_id, subject ORDER BY exam_date DESC) AS latest_score
    FROM Scores
)

SELECT DISTINCT *
FROM CTE
WHERE latest_score > first_score;
```

### 💡 Approach 3: SQL: Simple solution with explanation — [`Solution3421_FindStudentsWhoImproved_Approach3.sql`](./Solution3421_FindStudentsWhoImproved_Approach3.sql)

#### 📝 Explanation

📖 Explanation:
CTE ranked_scores:
- We assign a row number for each student's subject exams:
    - rn_first = 1 for their earliest exam
    - rn_last = 1 for their latest exam

Final selection:
- Join first and last exam rows for each student and subject.
- Filter where latest_score > first_score
- Return the desired columns ordered by student_id, subject

| student\_id | subject | first\_score | latest\_score |
| ----------- | ------- | ------------ | ------------- |
| 101         | Math    | 70           | 85            |
| 102         | Math    | 80           | 85            |
| 104         | Physics | 75           | 85            |

_Explanation source: [original post](https://leetcode.com/problems/find-students-who-improved/solutions/6924488/)_

```sql
# Write your MySQL query statement below
WITH ranked_scores AS (
  SELECT 
    student_id,
    subject,
    score,
    exam_date,
    ROW_NUMBER() OVER (PARTITION BY student_id, subject ORDER BY exam_date ASC) AS rn_first,
    ROW_NUMBER() OVER (PARTITION BY student_id, subject ORDER BY exam_date DESC) AS rn_last
  FROM Scores
)

SELECT 
  s1.student_id,
  s1.subject,
  s1.score AS first_score,
  s2.score AS latest_score
FROM ranked_scores s1
JOIN ranked_scores s2 
  ON s1.student_id = s2.student_id 
  AND s1.subject = s2.subject
WHERE s1.rn_first = 1
  AND s2.rn_last = 1
  AND s2.score > s1.score
ORDER BY s1.student_id, s1.subject;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution3421_FindStudentsWhoImproved_Approach1Test.sql`](../../../../../../test/sql/sql/lc_3421_find_students_who_improved/Solution3421_FindStudentsWhoImproved_Approach1Test.sql)
- [`Solution3421_FindStudentsWhoImproved_Approach2Test.sql`](../../../../../../test/sql/sql/lc_3421_find_students_who_improved/Solution3421_FindStudentsWhoImproved_Approach2Test.sql)
- [`Solution3421_FindStudentsWhoImproved_Approach3Test.sql`](../../../../../../test/sql/sql/lc_3421_find_students_who_improved/Solution3421_FindStudentsWhoImproved_Approach3Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
