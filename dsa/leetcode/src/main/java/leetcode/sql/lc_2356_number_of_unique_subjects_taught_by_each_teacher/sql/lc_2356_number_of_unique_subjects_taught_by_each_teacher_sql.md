<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #2356 — Number of Unique Subjects Taught by Each Teacher

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2356** | 🟢 Easy | Database | [`Solution2356_NumberOfUniqueSubjectsTaughtByEachTeacher.sql`](./Solution2356_NumberOfUniqueSubjectsTaughtByEachTeacher.sql) | [Open Problem](https://leetcode.com/problems/number-of-unique-subjects-taught-by-each-teacher/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Teacher`
    
    
    +-------------+------+
    | Column Name | Type |
    +-------------+------+
    | teacher_id  | int  |
    | subject_id  | int  |
    | dept_id     | int  |
    +-------------+------+
    (subject_id, dept_id) is the primary key (combinations of columns with unique values) of this table.
    Each row in this table indicates that the teacher with teacher_id teaches the subject subject_id in the department dept_id.
    

Write a solution to calculate the number of unique subjects each teacher teaches in the university.

Return the result table in **any order**.

The result format is shown in the following example.

**Example 1:**
    
    
    **Input:** 
    Teacher table:
    +------------+------------+---------+
    | teacher_id | subject_id | dept_id |
    +------------+------------+---------+
    | 1          | 2          | 3       |
    | 1          | 2          | 4       |
    | 1          | 3          | 3       |
    | 2          | 1          | 1       |
    | 2          | 2          | 1       |
    | 2          | 3          | 1       |
    | 2          | 4          | 1       |
    +------------+------------+---------+
    **Output:**  
    +------------+-----+
    | teacher_id | cnt |
    +------------+-----+
    | 1          | 2   |
    | 2          | 4   |
    +------------+-----+
    **Explanation:** 
    Teacher 1:
      - They teach subject 2 in departments 3 and 4.
      - They teach subject 3 in department 3.
    Teacher 2:
      - They teach subject 1 in department 1.
      - They teach subject 2 in department 1.
      - They teach subject 3 in department 1.
      - They teach subject 4 in department 1.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Easy and Simple Solution | Beginner-friendly🚀 — [`Solution2356_NumberOfUniqueSubjectsTaughtByEachTeacher.sql`](./Solution2356_NumberOfUniqueSubjectsTaughtByEachTeacher.sql)

#### 📝 Explanation

**Intuition**

We need to count the number of **unique subjects** each teacher teaches. Given a `Teacher` table, where each row represents a teacher along with a subject they teach, we must count the **distinct** `subject_id` values for each `teacher_id`.

**Approach**

1. **Group by `teacher_id`**
   - This ensures we process each teacher's records separately.

2. **Count distinct `subject_id` values**
   - Use `COUNT(DISTINCT subject_id)` to ensure we count only unique subjects per teacher.

3. **Select required columns**
   - Retrieve `teacher_id` and the calculated count (`cnt`).

**Complexity Analysis**

- **Grouping (`GROUP BY teacher_id`)**
  - Since we're grouping by `teacher_id`, this operation runs in **O(N log M)**, where `M` is the number of unique teachers.

- **Counting distinct subjects (`COUNT(DISTINCT subject_id)`)**
  - This operation requires scanning the `subject_id` column for each teacher, which is approximately **O(N log K)**, where `K` is the number of unique subjects per teacher.

**Overall Complexity**

- The dominant factor is **grouping and distinct counting**, leading to an approximate **O(N log M + N log K) ≈ O(N log N)** complexity in the worst case.

_Explanation source: [original post](https://leetcode.com/problems/number-of-unique-subjects-taught-by-each-teacher/solutions/6381746/)_

```sql
# Write your MySQL query statement below
select teacher_id, count(distinct(subject_id)) as cnt
from Teacher
group by teacher_id;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution2356_NumberOfUniqueSubjectsTaughtByEachTeacherTest.sql`](../../../../../../test/sql/sql/lc_2356_number_of_unique_subjects_taught_by_each_teacher/Solution2356_NumberOfUniqueSubjectsTaughtByEachTeacherTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
