<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #610 — Triangle Judgement

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#610** | 🟢 Easy | Database | [`Solution0610_TriangleJudgement_Approach1.sql`](./Solution0610_TriangleJudgement_Approach1.sql) · [`Solution0610_TriangleJudgement_Approach2.sql`](./Solution0610_TriangleJudgement_Approach2.sql) | [Open Problem](https://leetcode.com/problems/triangle-judgement/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Triangle`
    
    
    +-------------+------+
    | Column Name | Type |
    +-------------+------+
    | x           | int  |
    | y           | int  |
    | z           | int  |
    +-------------+------+
    In SQL, (x, y, z) is the primary key column for this table.
    Each row of this table contains the lengths of three line segments.
    

Report for every three line segments whether they can form a triangle.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Triangle table:
    +----+----+----+
    | x  | y  | z  |
    +----+----+----+
    | 13 | 15 | 30 |
    | 10 | 20 | 15 |
    +----+----+----+
    **Output:** 
    +----+----+----+----------+
    | x  | y  | z  | triangle |
    +----+----+----+----------+
    | 13 | 15 | 30 | No       |
    | 10 | 20 | 15 | Yes      |
    +----+----+----+----------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: Easiest Solution for Triangle judgement  — [`Solution0610_TriangleJudgement_Approach1.sql`](./Solution0610_TriangleJudgement_Approach1.sql)

#### 📝 Explanation

**Intuition**

When we talk about triangles, we know that they are formed by connecting three sides. The intuition behind the Triangle Judgement query is to determine whether a given set of three sides can actually form a valid triangle or not. To do this, we need to check if the sum of any two sides is greater than the third side. If this condition holds true for all three combinations of sides, then we can say that a triangle can be formed. Otherwise, it means the sides cannot form a triangle.

**Approach**

<!-- Describe your approach to solving the problem. -->
To solve the Triangle Judgement problem, we will create an IF statement to check the validity condition for each row in the "Triangle" table. The IF statement will compare the sum of two sides with the third side, for all possible combinations of sides. If all three comparisons are true, we will assign the value "Yes" to a new column called "triangle". If any of the comparisons are false, we will assign the value "No" to the "triangle" column. This approach allows us to easily evaluate the triangle formation condition for each set of sides.

_Explanation source: [original post](https://leetcode.com/problems/triangle-judgement/solutions/7196963/)_

```sql
# Write your MySQL query statement below
select *, if(x+y>z and y+z>x and x+z>y, "Yes","No") as triangle from triangle;
```

### 💡 Approach 2: ✅100% EASY SOL || BY 2️⃣ WAYS — [`Solution0610_TriangleJudgement_Approach2.sql`](./Solution0610_TriangleJudgement_Approach2.sql)

```sql
# Write your MySQL query statement below
select x, y, z, 
if(x+y>z and x+z>y and y+z>x, 'Yes', 'No' ) as triangle
from Triangle;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution0610_TriangleJudgement_Approach1Test.sql`](../../../../../../test/sql/sql/lc_0610_triangle_judgement/Solution0610_TriangleJudgement_Approach1Test.sql)
- [`Solution0610_TriangleJudgement_Approach2Test.sql`](../../../../../../test/sql/sql/lc_0610_triangle_judgement/Solution0610_TriangleJudgement_Approach2Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
