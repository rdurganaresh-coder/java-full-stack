<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1204 — Last Person to Fit in the Bus

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1204** | 🟡 Medium | Database | [`Solution1204_LastPersonToFitInTheBus.sql`](./Solution1204_LastPersonToFitInTheBus.sql) | [Open Problem](https://leetcode.com/problems/last-person-to-fit-in-the-bus/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Queue`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | person_id   | int     |
    | person_name | varchar |
    | weight      | int     |
    | turn        | int     |
    +-------------+---------+
    person_id column contains unique values.
    This table has the information about all people waiting for a bus.
    The person_id and turn columns will contain all numbers from 1 to n, where n is the number of rows in the table.
    turn determines the order of which the people will board the bus, where turn=1 denotes the first person to board and turn=n denotes the last person to board.
    weight is the weight of the person in kilograms.
    

There is a queue of people waiting to board a bus. However, the bus has a weight limit of `1000`**kilograms** , so there may be some people who cannot board.

Write a solution to find the `person_name` of the **last person** that can fit on the bus without exceeding the weight limit. The test cases are generated such that the first person does not exceed the weight limit.

**Note** that _only one_ person can board the bus at any given turn.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Queue table:
    +-----------+-------------+--------+------+
    | person_id | person_name | weight | turn |
    +-----------+-------------+--------+------+
    | 5         | Alice       | 250    | 1    |
    | 4         | Bob         | 175    | 5    |
    | 3         | Alex        | 350    | 2    |
    | 6         | John Cena   | 400    | 3    |
    | 1         | Winston     | 500    | 6    |
    | 2         | Marie       | 200    | 4    |
    +-----------+-------------+--------+------+
    **Output:** 
    +-------------+
    | person_name |
    +-------------+
    | John Cena   |
    +-------------+
    **Explanation:** The folowing table is ordered by the turn for simplicity.
    +------+----+-----------+--------+--------------+
    | Turn | ID | Name      | Weight | Total Weight |
    +------+----+-----------+--------+--------------+
    | 1    | 5  | Alice     | 250    | 250          |
    | 2    | 3  | Alex      | 350    | 600          |
    | 3    | 6  | John Cena | 400    | 1000         | (last person to board)
    | 4    | 2  | Marie     | 200    | 1200         | (cannot board)
    | 5    | 4  | Bob       | 175    | ___          |
    | 6    | 1  | Winston   | 500    | ___          |
    +------+----+-----------+--------+--------------+

---

## 🗄️ SQL Queries

### 💡 Approach 1: ✅ Beats 93.93 ✅ - Catch me if you can 🏎️💨   — [`Solution1204_LastPersonToFitInTheBus.sql`](./Solution1204_LastPersonToFitInTheBus.sql)

#### 📝 Explanation

**Intuition 🤔**

Imagine a queue of people 🧍‍♂️🧍‍♀️ carrying different weights 🏋️. You want the heaviest person you can carry without breaking a 1000-unit limit ⚖️. Think of it as “Tetris, but with people and a weight limit 🎮.” We sum weights one by one until we reach the max capacity, then pick the last safe one ✅.

**Approach**

1. Use a window function to calculate cumulative weight as we go down the queue ➡️. This is like keeping a running total in your head 🧠 while people line up.
2. Filter out anyone who would make the total exceed 1000 ❌. Only the safe folks remain ✅.
3. Pick the last one in the safe zone using ORDER BY cumulative_weight DESC LIMIT 1 🏆. This ensures we’re grabbing the heaviest person that doesn’t break the scale ⚖️.

**Complexity**

- Time complexity: O(n) ⏱️ — we walk the queue once to calculate the running total. No magic ✨, just a linear stroll.

- Space complexity: O(n) 💾 — storing cumulative weights in new_table, because SQL likes to keep things neat 🗂️.

_Explanation source: [original post](https://leetcode.com/problems/last-person-to-fit-in-the-bus/solutions/7185802/)_

```sql
# Write your MySQL query statement below
WITH new_table AS (
    SELECT 
        person_name,
        SUM(weight) OVER (ORDER BY turn) AS cumulative_weight
    FROM Queue
)
SELECT 
    person_name
FROM new_table
WHERE cumulative_weight <= 1000
ORDER BY cumulative_weight DESC
LIMIT 1;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1204_LastPersonToFitInTheBusTest.sql`](../../../../../../test/sql/sql/lc_1204_last_person_to_fit_in_the_bus/Solution1204_LastPersonToFitInTheBusTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
