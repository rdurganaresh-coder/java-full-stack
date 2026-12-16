<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #596 — Classes With at Least 5 Students

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#596** | 🟢 Easy | Database | [`Solution0596_ClassesWithAtLeast5Students.sql`](./Solution0596_ClassesWithAtLeast5Students.sql) | [Open Problem](https://leetcode.com/problems/classes-with-at-least-5-students/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Courses`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | student     | varchar |
    | class       | varchar |
    +-------------+---------+
    (student, class) is the primary key (combination of columns with unique values) for this table.
    Each row of this table indicates the name of a student and the class in which they are enrolled.
    

Write a solution to find all the classes that have **at least five students**.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Courses table:
    +---------+----------+
    | student | class    |
    +---------+----------+
    | A       | Math     |
    | B       | English  |
    | C       | Math     |
    | D       | Biology  |
    | E       | Math     |
    | F       | Computer |
    | G       | Math     |
    | H       | Math     |
    | I       | Math     |
    +---------+----------+
    **Output:** 
    +---------+
    | class   |
    +---------+
    | Math    |
    +---------+
    **Explanation:** 
    - Math has 6 students, so we include it.
    - English has 1 student, so we do not include it.
    - Biology has 1 student, so we do not include it.
    - Computer has 1 student, so we do not include it.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Easy and Simple Solution | Beginner-friendly🚀 — [`Solution0596_ClassesWithAtLeast5Students.sql`](./Solution0596_ClassesWithAtLeast5Students.sql)

#### 📝 Explanation

**Intuition**

We need to find the classes that have at least **5 students enrolled**. The `Courses` table contains records of students and their respective classes. Our goal is to count the number of students in each class and return only those classes where the count is **greater than or equal to 5**.

**Approach**

1. **Group by `class`**
   - This ensures we count students separately for each class.

2. **Count students in each class**
   - Use `COUNT(class)` to determine the number of students in each class.

3. **Filter classes with at least 5 students**
   - Use `HAVING COUNT(class) >= 5` to include only those classes that meet the requirement.

**Complexity Analysis**

- **Grouping (`GROUP BY class`)**
  - This operation sorts and groups the records, leading to **O(N log C)** complexity, where `C` is the number of unique classes.

- **Counting (`COUNT(class)`)**
  - Runs in **O(N)** since we count the occurrences in each group.

- **Filtering with `HAVING`**
  - This operation is **O(C)**, where `C` is the number of unique classes.

**Overall Complexity**

- The dominant factor is **grouping and counting**, leading to an approximate **O(N log C) ≈ O(N log N)** complexity in the worst case.

_Explanation source: [original post](https://leetcode.com/problems/classes-with-at-least-5-students/solutions/6403974/)_

```sql
# Write your MySQL query statement below
select class
from Courses
group by class
having count(class)>=5;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution0596_ClassesWithAtLeast5StudentsTest.sql`](../../../../../../test/sql/sql/lc_0596_classes_with_at_least_5_students/Solution0596_ClassesWithAtLeast5StudentsTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
