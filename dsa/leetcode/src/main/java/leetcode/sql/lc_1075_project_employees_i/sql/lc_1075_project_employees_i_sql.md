<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1075 — Project Employees I

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1075** | 🟢 Easy | Database | [`Solution1075_ProjectEmployeesI_Approach1.sql`](./Solution1075_ProjectEmployeesI_Approach1.sql) · [`Solution1075_ProjectEmployeesI_Approach2.sql`](./Solution1075_ProjectEmployeesI_Approach2.sql) | [Open Problem](https://leetcode.com/problems/project-employees-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Project`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | project_id  | int     |
    | employee_id | int     |
    +-------------+---------+
    (project_id, employee_id) is the primary key of this table.
    employee_id is a foreign key to Employee table.
    Each row of this table indicates that the employee with employee_id is working on the project with project_id.
    

Table: `Employee`
    
    
    +------------------+---------+
    | Column Name      | Type    |
    +------------------+---------+
    | employee_id      | int     |
    | name             | varchar |
    | experience_years | int     |
    +------------------+---------+
    employee_id is the primary key of this table. It's guaranteed that experience_years is not NULL.
    Each row of this table contains information about one employee.
    

Write an SQL query that reports the **average** experience years of all the employees for each project, **rounded to 2 digits**.

Return the result table in **any order**.

The query result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Project table:
    +-------------+-------------+
    | project_id  | employee_id |
    +-------------+-------------+
    | 1           | 1           |
    | 1           | 2           |
    | 1           | 3           |
    | 2           | 1           |
    | 2           | 4           |
    +-------------+-------------+
    Employee table:
    +-------------+--------+------------------+
    | employee_id | name   | experience_years |
    +-------------+--------+------------------+
    | 1           | Khaled | 3                |
    | 2           | Ali    | 2                |
    | 3           | John   | 1                |
    | 4           | Doe    | 2                |
    +-------------+--------+------------------+
    **Output:** 
    +-------------+---------------+
    | project_id  | average_years |
    +-------------+---------------+
    | 1           | 2.00          |
    | 2           | 2.50          |
    +-------------+---------------+
    **Explanation:** The average experience years for the first project is (3 + 2 + 1) / 3 = 2.00 and for the second project is (3 + 2) / 2 = 2.50

---

## 🗄️ SQL Queries

### 💡 Approach 1: Easy and Simple Solution | Beginner-friendly | Beats100%🚀 — [`Solution1075_ProjectEmployeesI_Approach1.sql`](./Solution1075_ProjectEmployeesI_Approach1.sql)

#### 📝 Explanation

**Intuition**

The query aims to compute the average experience (in years) of employees assigned to each project.
- It joins the `Project` table (`p`) and `Employee` table (`e`) using `employee_id`.
- It then groups by `project_id` to calculate the average experience per project.

**Approach**

1. **LEFT JOIN**:
   - The `Project` table (`p`) is joined with the `Employee` table (`e`) using `employee_id`.
   - A `LEFT JOIN` ensures all projects are included, even if no employees are assigned.

2. **Aggregation**:
   - `SUM(experience_years) / COUNT(project_id)` computes the **average experience** per project.
   - `ROUND(..., 2)` ensures the result is rounded to **2 decimal places**.

3. **GROUP BY**:
   - The query groups results by `project_id` to compute values per project.

**Edge Cases Handled**

- **Projects with no employees**: Since it is a `LEFT JOIN`, these projects appear in the result with `NULL` values for experience.
- **Projects with only one employee**: The average is simply their experience.
- **Multiple employees per project**: The calculation correctly computes the mean.

**Complexity Analysis**

- **Time Complexity:** \(O(N)\), where \(N\) is the number of rows in the `Project` table.
  - The `JOIN` operation and `GROUP BY` both iterate over the dataset once.
- **Space Complexity:** \(O(1)\), as the query processes data without requiring additional storage.

_Explanation source: [original post](https://leetcode.com/problems/project-employees-i/solutions/6378198/)_

```sql
# Write your MySQL query statement below
select project_id, round(sum(experience_years)/count(project_id),2) as average_years
from Project p
left join Employee e
on p.employee_id=e.employee_id
group by project_id;
```

### 💡 Approach 2: Clean ✅ | Simple ✨ | Easy to Understand 💡 | Efficient ⚡ — [`Solution1075_ProjectEmployeesI_Approach2.sql`](./Solution1075_ProjectEmployeesI_Approach2.sql)

#### 📝 Explanation

**Intuition**

Looking at this problem, I need to calculate the average years of experience for employees working on each project. I'll join the Project and Employee tables to get experience data, then group by project to calculate averages. A LEFT JOIN ensures I keep all projects even if employee data is somehow missing.

**Approach**

I'm using a subquery with JOIN and aggregation:
1. Inner query (subquery "new"):
   - Join Project table with Employee table on employee_id
   - Use LEFT JOIN to preserve all project records
   - Select project_id, employee_id, and experience_years
2. Outer query:
   - GROUP BY project_id to aggregate per project
   - Calculate average: SUM(experience_years) / COUNT(project_id)
   - Use ROUND(..., 2) to format to 2 decimal places
   - Alias result as average_years
3. Return project_id with their average experience

The subquery simplifies getting employee experience data before aggregation.

**Complexity**

- Time complexity: $$O(n + m)$$
  where n is the number of projects and m is the number of employees. The JOIN operation and subsequent grouping scale with the combined table sizes.

- Space complexity: $$O(n + m)$$
  The subquery result stores the joined data before aggregation, and the final result contains one row per project.

_Explanation source: [original post](https://leetcode.com/problems/project-employees-i/solutions/7454653/)_

```sql
# Write your MySQL query statement below

SELECT project_id, ROUND(SUM(experience_years)/COUNT(project_id),2) AS average_years
FROM
(SELECT p.project_id, p.employee_id, e.experience_years
FROM Project p
LEFT JOIN Employee e
ON p.employee_id = e.employee_id) AS new
GROUP BY project_id;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1075_ProjectEmployeesI_Approach1Test.sql`](../../../../../../test/sql/sql/lc_1075_project_employees_i/Solution1075_ProjectEmployeesI_Approach1Test.sql)
- [`Solution1075_ProjectEmployeesI_Approach2Test.sql`](../../../../../../test/sql/sql/lc_1075_project_employees_i/Solution1075_ProjectEmployeesI_Approach2Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
