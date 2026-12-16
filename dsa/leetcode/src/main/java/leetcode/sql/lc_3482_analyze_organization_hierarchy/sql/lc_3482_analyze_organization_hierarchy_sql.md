<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #3482 — Analyze Organization Hierarchy

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3482** | 🔴 Hard | Database | [`Solution3482_AnalyzeOrganizationHierarchy_Approach1.sql`](./Solution3482_AnalyzeOrganizationHierarchy_Approach1.sql) · [`Solution3482_AnalyzeOrganizationHierarchy_Approach2.sql`](./Solution3482_AnalyzeOrganizationHierarchy_Approach2.sql) · [`Solution3482_AnalyzeOrganizationHierarchy_Approach3.sql`](./Solution3482_AnalyzeOrganizationHierarchy_Approach3.sql) | [Open Problem](https://leetcode.com/problems/analyze-organization-hierarchy/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Employees`
    
    
    +----------------+---------+
    | Column Name    | Type    | 
    +----------------+---------+
    | employee_id    | int     |
    | employee_name  | varchar |
    | manager_id     | int     |
    | salary         | int     |
    | department     | varchar |
    +----------------+----------+
    employee_id is the unique key for this table.
    Each row contains information about an employee, including their ID, name, their manager's ID, salary, and department.
    manager_id is null for the top-level manager (CEO).
    

Write a solution to analyze the organizational hierarchy and answer the following:

  1. **Hierarchy Levels:** For each employee, determine their level in the organization (CEO is level `1`, employees reporting directly to the CEO are level `2`, and so on).
  2. **Team Size:** For each employee who is a manager, count the total number of employees under them (direct and indirect reports).
  3. **Salary Budget:** For each manager, calculate the total salary budget they control (sum of salaries of all employees under them, including indirect reports, plus their own salary).



Return _the result table ordered by _the result ordered by**level** in **ascending** order, then by **budget** in **descending** order, and finally by **employee_name** in **ascending** order_._

_The result format is in the following example._

**Example:**

**Input:**

Employees table:
    
    
    +-------------+---------------+------------+--------+-------------+
    | employee_id | employee_name | manager_id | salary | department  |
    +-------------+---------------+------------+--------+-------------+
    | 1           | Alice         | null       | 12000  | Executive   |
    | 2           | Bob           | 1          | 10000  | Sales       |
    | 3           | Charlie       | 1          | 10000  | Engineering |
    | 4           | David         | 2          | 7500   | Sales       |
    | 5           | Eva           | 2          | 7500   | Sales       |
    | 6           | Frank         | 3          | 9000   | Engineering |
    | 7           | Grace         | 3          | 8500   | Engineering |
    | 8           | Hank          | 4          | 6000   | Sales       |
    | 9           | Ivy           | 6          | 7000   | Engineering |
    | 10          | Judy          | 6          | 7000   | Engineering |
    +-------------+---------------+------------+--------+-------------+
    

**Output:**
    
    
    +-------------+---------------+-------+-----------+--------+
    | employee_id | employee_name | level | team_size | budget |
    +-------------+---------------+-------+-----------+--------+
    | 1           | Alice         | 1     | 9         | 84500  |
    | 3           | Charlie       | 2     | 4         | 41500  |
    | 2           | Bob           | 2     | 3         | 31000  |
    | 6           | Frank         | 3     | 2         | 23000  |
    | 4           | David         | 3     | 1         | 13500  |
    | 7           | Grace         | 3     | 0         | 8500   |
    | 5           | Eva           | 3     | 0         | 7500   |
    | 9           | Ivy           | 4     | 0         | 7000   |
    | 10          | Judy          | 4     | 0         | 7000   |
    | 8           | Hank          | 4     | 0         | 6000   |
    +-------------+---------------+-------+-----------+--------+
    

**Explanation:**

  * **Organization Structure:**
    * Alice (ID: 1) is the CEO (level 1) with no manager
    * Bob (ID: 2) and Charlie (ID: 3) report directly to Alice (level 2)
    * David (ID: 4), Eva (ID: 5) report to Bob, while Frank (ID: 6) and Grace (ID: 7) report to Charlie (level 3)
    * Hank (ID: 8) reports to David, and Ivy (ID: 9) and Judy (ID: 10) report to Frank (level 4)
  * **Level Calculation:**
    * The CEO (Alice) is at level 1
    * Each subsequent level of management adds 1 to the level
  * **Team Size Calculation:**
    * Alice has 9 employees under her (the entire company except herself)
    * Bob has 3 employees (David, Eva, and Hank)
    * Charlie has 4 employees (Frank, Grace, Ivy, and Judy)
    * David has 1 employee (Hank)
    * Frank has 2 employees (Ivy and Judy)
    * Eva, Grace, Hank, Ivy, and Judy have no direct reports (team_size = 0)
  * **Budget Calculation:**
    * Alice's budget: Her salary (12000) + all employees' salaries (72500) = 84500
    * Charlie's budget: His salary (10000) + Frank's budget (23000) + Grace's salary (8500) = 41500
    * Bob's budget: His salary (10000) + David's budget (13500) + Eva's salary (7500) = 31000
    * Frank's budget: His salary (9000) + Ivy's salary (7000) + Judy's salary (7000) = 23000
    * David's budget: His salary (7500) + Hank's salary (6000) = 13500
    * Employees with no direct reports have budgets equal to their own salary



**Note:**

  * The result is ordered first by level in ascending order
  * Within the same level, employees are ordered by budget in descending order then by name in ascending order

---

## 🗄️ SQL Queries

### 💡 Approach 1: Simple solution ( Beats 100% - easy to understand - must read ): recursive + window function  — [`Solution3482_AnalyzeOrganizationHierarchy_Approach1.sql`](./Solution3482_AnalyzeOrganizationHierarchy_Approach1.sql)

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

_Explanation source: [original post](https://leetcode.com/problems/analyze-organization-hierarchy/solutions/6530070/)_

```sql
-- Write your PostgreSQL query statement below

-- Search for simple levels
WITH RECURSIVE CTE AS(
	SELECT employee_id, manager_id , employee_name , salary, 1 AS level
	FROM Employees
	WHERE manager_id IS NULL
	UNION ALL
	SELECT E.employee_id, E.manager_id, E.employee_name, E.salary, level + 1 AS level
	FROM Employees E, CTE C
	WHERE E.manager_id = C.employee_id
), 
-- Search for levels within each other, by passing each employee code into the search loop.
CTE2 AS(
	SELECT  DISTINCT C.employee_id, C.employee_name, C.level,  
    -- total number of levels
    COUNT(E.employee_id) OVER(PARTITION BY C.employee_id) team_size, 
    -- Salary Budget
    COALESCE( SUM(E.salary) OVER(PARTITION BY C.employee_id), 0) + C.salary AS budget
	FROM CTE C
	LEFT JOIN LATERAL (
        -- Loop through each employee to find all interdependent management levels.
		WITH RECURSIVE CTE1  AS (
			SELECT employee_id, manager_id, salary
			FROM Employees E
			WHERE E.manager_id = C.employee_id -- first employee_id
			UNION ALL
			SELECT EE.employee_id, EE.manager_id, EE.salary
			FROM CTE1 CC, Employees EE
			WHERE EE.manager_id = CC.employee_id -- loop until there are no more dependent employees.
		)
		SELECT * FROM CTE1  
	) E ON 1 = 1
)
SELECT * FROM CTE2
ORDER BY level, budget DESC, employee_name;
```

### 💡 Approach 2: SQL Solution :) — [`Solution3482_AnalyzeOrganizationHierarchy_Approach2.sql`](./Solution3482_AnalyzeOrganizationHierarchy_Approach2.sql)

```sql
# Write your MySQL query statement below
with recursive Hierarchy as (
    select employee_id,employee_name,manager_id,salary,1 as level 
    from employees where manager_id is null
    union all
    select e.employee_id,e.employee_name,e.manager_id,e.salary,h.level+1
    from employees e join Hierarchy h on e.manager_id = h.employee_id
),
Subordinates as (
    select manager_id,employee_id as subordinate_id from employees 
    where manager_id is not null
    union all 
    select s.manager_id,e.employee_id from subordinates s
    join employees e on e.manager_id = s.subordinate_id
),
ManagerStats as (
    select s.manager_id,COUNT(*) as team_size, SUM(e.salary) as team_salary
    from subordinates s join employees e on s.subordinate_id = e.employee_id
    group by s.manager_id
),
FinalResult as (
    select h.employee_id,h.employee_name,h.level,COALESCE(ms.team_size,0)as team_size,
    h.salary + COALESCE(ms.team_salary,0) as budget from Hierarchy h left join
    ManagerStats ms on h.employee_id = ms.manager_id
)
select * from finalResult order by level ASC,budget desc,employee_name ASC;
```

### 💡 Approach 3: Recursion cte — [`Solution3482_AnalyzeOrganizationHierarchy_Approach3.sql`](./Solution3482_AnalyzeOrganizationHierarchy_Approach3.sql)

```sql
# Write your MySQL query statement below
WITH RECURSIVE level_cte AS (
  SELECT employee_id, manager_id, 1 AS level, salary FROM Employees
  UNION ALL
  SELECT a.employee_id, b.manager_id, level + 1, a.salary
    FROM level_cte a
    JOIN Employees b on b.employee_id = a.manager_id),

employee_with_level AS (
SELECT a.employee_id, a.employee_name, a.salary, b.level FROM Employees a, 
(SELECT employee_id, level FROM level_cte  WHERE manager_id IS NULL) b 
WHERE a.employee_id = b.employee_id
)

SELECT a.employee_id, a.employee_name, a.level, COALESCE(b.team_size, 0) AS team_size,
a.salary + COALESCE(b.budget, 0) AS budget
 FROM employee_with_level a
LEFT JOIN 
(SELECT manager_id AS employee_id, COUNT(*) AS team_size, SUM(salary) AS budget FROM level_cte WHERE manager_id IS NOT NULL GROUP BY manager_id) b
ON a.employee_id = b.employee_id
ORDER BY level, budget DESC, employee_name;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution3482_AnalyzeOrganizationHierarchy_Approach1Test.sql`](../../../../../../test/sql/sql/lc_3482_analyze_organization_hierarchy/Solution3482_AnalyzeOrganizationHierarchy_Approach1Test.sql)
- [`Solution3482_AnalyzeOrganizationHierarchy_Approach2Test.sql`](../../../../../../test/sql/sql/lc_3482_analyze_organization_hierarchy/Solution3482_AnalyzeOrganizationHierarchy_Approach2Test.sql)
- [`Solution3482_AnalyzeOrganizationHierarchy_Approach3Test.sql`](../../../../../../test/sql/sql/lc_3482_analyze_organization_hierarchy/Solution3482_AnalyzeOrganizationHierarchy_Approach3Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
