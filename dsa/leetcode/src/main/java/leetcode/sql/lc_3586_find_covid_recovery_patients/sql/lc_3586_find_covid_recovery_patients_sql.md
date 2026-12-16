<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #3586 — Find COVID Recovery Patients

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3586** | 🟡 Medium | Database | [`Solution3586_FindCovidRecoveryPatients_Approach1.sql`](./Solution3586_FindCovidRecoveryPatients_Approach1.sql) · [`Solution3586_FindCovidRecoveryPatients_Approach2.sql`](./Solution3586_FindCovidRecoveryPatients_Approach2.sql) · [`Solution3586_FindCovidRecoveryPatients_Approach3.sql`](./Solution3586_FindCovidRecoveryPatients_Approach3.sql) | [Open Problem](https://leetcode.com/problems/find-covid-recovery-patients/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `patients`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | patient_id  | int     |
    | patient_name| varchar |
    | age         | int     |
    +-------------+---------+
    patient_id is the unique identifier for this table.
    Each row contains information about a patient.
    

Table: `covid_tests`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | test_id     | int     |
    | patient_id  | int     |
    | test_date   | date    |
    | result      | varchar |
    +-------------+---------+
    test_id is the unique identifier for this table.
    Each row represents a COVID test result. The result can be Positive, Negative, or Inconclusive.
    

Write a solution to find patients who have **recovered from COVID** \- patients who tested positive but later tested negative.

  * A patient is considered recovered if they have **at least one** **Positive** test followed by at least one **Negative** test on a **later date**
  * Calculate the **recovery time** in days as the **difference** between the **first positive test** and the **first negative test** after that **positive test**
  * **Only include** patients who have both positive and negative test results



Return _the result table ordered by_`recovery_time` _in**ascending** order, then by _`patient_name` _in**ascending** order_.

The result format is in the following example.

**Example:**

**Input:**

patients table:
    
    
    +------------+--------------+-----+
    | patient_id | patient_name | age |
    +------------+--------------+-----+
    | 1          | Alice Smith  | 28  |
    | 2          | Bob Johnson  | 35  |
    | 3          | Carol Davis  | 42  |
    | 4          | David Wilson | 31  |
    | 5          | Emma Brown   | 29  |
    +------------+--------------+-----+
    

covid_tests table:
    
    
    +---------+------------+------------+--------------+
    | test_id | patient_id | test_date  | result       |
    +---------+------------+------------+--------------+
    | 1       | 1          | 2023-01-15 | Positive     |
    | 2       | 1          | 2023-01-25 | Negative     |
    | 3       | 2          | 2023-02-01 | Positive     |
    | 4       | 2          | 2023-02-05 | Inconclusive |
    | 5       | 2          | 2023-02-12 | Negative     |
    | 6       | 3          | 2023-01-20 | Negative     |
    | 7       | 3          | 2023-02-10 | Positive     |
    | 8       | 3          | 2023-02-20 | Negative     |
    | 9       | 4          | 2023-01-10 | Positive     |
    | 10      | 4          | 2023-01-18 | Positive     |
    | 11      | 5          | 2023-02-15 | Negative     |
    | 12      | 5          | 2023-02-20 | Negative     |
    +---------+------------+------------+--------------+
    

**Output:**
    
    
    +------------+--------------+-----+---------------+
    | patient_id | patient_name | age | recovery_time |
    +------------+--------------+-----+---------------+
    | 1          | Alice Smith  | 28  | 10            |
    | 3          | Carol Davis  | 42  | 10            |
    | 2          | Bob Johnson  | 35  | 11            |
    +------------+--------------+-----+---------------+
    

**Explanation:**

  * **Alice Smith (patient_id = 1):**
    * First positive test: 2023-01-15
    * First negative test after positive: 2023-01-25
    * Recovery time: 25 - 15 = 10 days
  * **Bob Johnson (patient_id = 2):**
    * First positive test: 2023-02-01
    * Inconclusive test on 2023-02-05 (ignored for recovery calculation)
    * First negative test after positive: 2023-02-12
    * Recovery time: 12 - 1 = 11 days
  * **Carol Davis (patient_id = 3):**
    * Had negative test on 2023-01-20 (before positive test)
    * First positive test: 2023-02-10
    * First negative test after positive: 2023-02-20
    * Recovery time: 20 - 10 = 10 days
  * **Patients not included:**
    * David Wilson (patient_id = 4): Only has positive tests, no negative test after positive
    * Emma Brown (patient_id = 5): Only has negative tests, never tested positive



Output table is ordered by recovery_time in ascending order, and then by patient_name in ascending order.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Simple solution ( Beats 100% - EZ to understand ): only 5 lines with JOIN 🤡🤡🤡 — [`Solution3586_FindCovidRecoveryPatients_Approach1.sql`](./Solution3586_FindCovidRecoveryPatients_Approach1.sql)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**We just need to self-join two tables, filtering so the left table's condition is 'positive' and the right table's is 'negative', with the additional condition that the 'positive' date must occur before the 'negative' date. After that, we simply take the MIN of test_date from both the left and right sides, and the problem is solved! :))) (The reason we only need to take the MIN on both the left and right sides is because the MIN test_date on the left will definitely be the first 'positive' occurrence, and similarly, the MIN on the right will be the first 'negative' occurrence.)**

-----------------------------------------------------------------
**Please note for those using MySQL: kindly refer to the MySQL tab. Some users are mistakenly running PostgreSQL code, which causes errors.**
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**MySQL**

**PostgreSQL**

_Explanation source: [original post](https://leetcode.com/problems/find-covid-recovery-patients/solutions/6851138/)_

```sql
-- Write your PostgreSQL query statement below

SELECT c.patient_id, p.patient_name, p.age, MIN(c1.test_date) - MIN(c.test_date) recovery_time
FROM covid_tests c INNER JOIN covid_tests c1 ON c.patient_id = c1.patient_id AND c.test_date < c1.test_date AND c.result = 'Positive' AND c1.result = 'Negative'
INNER JOIN patients p ON c.patient_id = p.patient_id
GROUP BY c.patient_id, p.patient_name, p.age
ORDER BY recovery_time, p.patient_name;
```

### 💡 Approach 2: The hardest solution (step by step): instead of using MIN or MAX 🧩🧩🧩 — [`Solution3586_FindCovidRecoveryPatients_Approach2.sql`](./Solution3586_FindCovidRecoveryPatients_Approach2.sql)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This piece was inspired by a previous solution from a LeetCode member. I find the way he perceives issues and uses syntax particularly interesting.
**link solution:**
https://leetcode.com/problems/find-consistently-improving-employees/solutions/6833127/simple-solution-beats-100-ez-to-understand-without-any-window-function/
**Approach**

<!-- Describe your approach to solving the problem. -->
Find the first positive test result (Positive) of each patient using CROSS JOIN LATERAL and LIMIT 1, sorted in ascending order.
The next step is simply to retrieve the first negative test result (Negative) that occurs after the positive test, from the previously generated Process table.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Code 1 Cross join lateral**

**Code 2 min max**

_Explanation source: [original post](https://leetcode.com/problems/find-covid-recovery-patients/solutions/6852362/)_

```sql
-- Write your PostgreSQL query statement below
;WITH Process AS (
	SELECT 
		C.patient_id,C.test_date test_date1 , SUB_ONE.test_date
	FROM 
		covid_tests C
		CROSS JOIN LATERAL
		(
			SELECT *  FROM covid_tests WHERE result = 'Negative' AND patient_id = C.patient_id AND test_date > C.test_date LIMIT 1
		) SUB_ONE
	WHERE C.result = 'Positive'
)
SELECT 
	DISTINCT SUB_TWO.patient_id,patient_name,age,SUB_TWO.test_date  - SUB_TWO.test_date1 recovery_time
FROM 
	Process pro
	CROSS JOIN LATERAL
	(
		SELECT * FROM Process WHERE patient_id = pro.patient_id ORDER BY test_date1 ASC  LIMIT 1
	)SUB_TWO
	INNER JOIN
	patients P ON pro.patient_id = P.patient_id
ORDER BY recovery_time ASC,patient_name ASC;
```

### 💡 Approach 3: EASY MYSQL SOLUTION WITH JUST SLEF JOIN — [`Solution3586_FindCovidRecoveryPatients_Approach3.sql`](./Solution3586_FindCovidRecoveryPatients_Approach3.sql)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Just use salf join for every condition

**Approach**

<!-- Describe your approach to solving the problem. -->
1. group by patient id
2. to find those condition , do self join of test table ,cond:
3.  a.test_date< b.test_date and a.result = postive and b.result = negative
4. the above step solve all our problem
5. join patient table too
6.  now just order by

_Explanation source: [original post](https://leetcode.com/problems/find-covid-recovery-patients/solutions/7590695/)_

```sql
# Write your MySQL query statement below
Select c.patient_id ,p.patient_name, p.age,
 DATEDIFF(Min(c1.test_date),MIN(c.test_date)) as recovery_time 
from 
covid_tests c inner join covid_tests c1
 on c.patient_id = c1.patient_id
 and c.test_date < c1.test_date
 and c.result = 'Positive' 
 and c1.result = 'Negative' 
 join patients p on  p.patient_id = c.patient_id 
 group by p.patient_id 
 order by recovery_time ,patient_name ;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution3586_FindCovidRecoveryPatients_Approach1Test.sql`](../../../../../../test/sql/sql/lc_3586_find_covid_recovery_patients/Solution3586_FindCovidRecoveryPatients_Approach1Test.sql)
- [`Solution3586_FindCovidRecoveryPatients_Approach2Test.sql`](../../../../../../test/sql/sql/lc_3586_find_covid_recovery_patients/Solution3586_FindCovidRecoveryPatients_Approach2Test.sql)
- [`Solution3586_FindCovidRecoveryPatients_Approach3Test.sql`](../../../../../../test/sql/sql/lc_3586_find_covid_recovery_patients/Solution3586_FindCovidRecoveryPatients_Approach3Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
