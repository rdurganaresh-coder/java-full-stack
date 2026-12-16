<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1280 — Students and Examinations

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1280** | 🟢 Easy | Database | [`Solution1280_StudentsAndExaminations.sql`](./Solution1280_StudentsAndExaminations.sql) | [Open Problem](https://leetcode.com/problems/students-and-examinations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Students`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | student_id    | int     |
    | student_name  | varchar |
    +---------------+---------+
    student_id is the primary key (column with unique values) for this table.
    Each row of this table contains the ID and the name of one student in the school.
    

Table: `Subjects`
    
    
    +--------------+---------+
    | Column Name  | Type    |
    +--------------+---------+
    | subject_name | varchar |
    +--------------+---------+
    subject_name is the primary key (column with unique values) for this table.
    Each row of this table contains the name of one subject in the school.
    

Table: `Examinations`
    
    
    +--------------+---------+
    | Column Name  | Type    |
    +--------------+---------+
    | student_id   | int     |
    | subject_name | varchar |
    +--------------+---------+
    There is no primary key (column with unique values) for this table. It may contain duplicates.
    Each student from the Students table takes every course from the Subjects table.
    Each row of this table indicates that a student with ID student_id attended the exam of subject_name.
    

Write a solution to find the number of times each student attended each exam.

Return the result table ordered by `student_id` and `subject_name`.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Students table:
    +------------+--------------+
    | student_id | student_name |
    +------------+--------------+
    | 1          | Alice        |
    | 2          | Bob          |
    | 13         | John         |
    | 6          | Alex         |
    +------------+--------------+
    Subjects table:
    +--------------+
    | subject_name |
    +--------------+
    | Math         |
    | Physics      |
    | Programming  |
    +--------------+
    Examinations table:
    +------------+--------------+
    | student_id | subject_name |
    +------------+--------------+
    | 1          | Math         |
    | 1          | Physics      |
    | 1          | Programming  |
    | 2          | Programming  |
    | 1          | Physics      |
    | 1          | Math         |
    | 13         | Math         |
    | 13         | Programming  |
    | 13         | Physics      |
    | 2          | Math         |
    | 1          | Math         |
    +------------+--------------+
    **Output:** 
    +------------+--------------+--------------+----------------+
    | student_id | student_name | subject_name | attended_exams |
    +------------+--------------+--------------+----------------+
    | 1          | Alice        | Math         | 3              |
    | 1          | Alice        | Physics      | 2              |
    | 1          | Alice        | Programming  | 1              |
    | 2          | Bob          | Math         | 1              |
    | 2          | Bob          | Physics      | 0              |
    | 2          | Bob          | Programming  | 1              |
    | 6          | Alex         | Math         | 0              |
    | 6          | Alex         | Physics      | 0              |
    | 6          | Alex         | Programming  | 0              |
    | 13         | John         | Math         | 1              |
    | 13         | John         | Physics      | 1              |
    | 13         | John         | Programming  | 1              |
    +------------+--------------+--------------+----------------+
    **Explanation:** 
    The result table should contain all students and all subjects.
    Alice attended the Math exam 3 times, the Physics exam 2 times, and the Programming exam 1 time.
    Bob attended the Math exam 1 time, the Programming exam 1 time, and did not attend the Physics exam.
    Alex did not attend any exams.
    John attended the Math exam 1 time, the Physics exam 1 time, and the Programming exam 1 time.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution1280_StudentsAndExaminations.sql`](./Solution1280_StudentsAndExaminations.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Step by Step**

First, let's group subjects by student.

Our goal is to list the subjects for each student.

Like this:

We're going to use a **CROSS JOIN** (Cartesian product)

which is like making every possible pair of rows from two tables.

Output:

Now we need to add the exam results.

Time to **LEFT JOIN** so we can show a '0' for subjects students didn't take, it will be clear later.

connect this table to the others

And ordered the results

Output:

Each attempt at Alice's exam is displayed one after another.

And we want to count them.

Like this:

We will use **Count()**

What exactly are we counting? We could count either e.subject_id or e.student_id, but the way we **GROUP** the data will be crucial.

We want to count the attempts of a given person, so now we need to assign the result to people and then to their subjects

We want to find out how many times Alice has taken an exam in a SPECIFIC subject

and we need to **GROUP** the results

final code:

Output:

**BONUS: Comma in SELECT**

why do I write commas at the beginning of a line?

If a query doesn't work just because of a missing comma, I save hours of searching. Helps with longer queries, good practice, coworker friendly.

I put a lot of work into it, so pretty please with sugar on top...

_Explanation source: [original post](https://leetcode.com/problems/students-and-examinations/solutions/5874925/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
