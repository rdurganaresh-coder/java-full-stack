<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #175 — Combine Two Tables

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#175** | 🟢 Easy | Database | [`Solution0175_CombineTwoTables_Approach1.sql`](./Solution0175_CombineTwoTables_Approach1.sql) · [`Solution0175_CombineTwoTables_Approach2.sql`](./Solution0175_CombineTwoTables_Approach2.sql) | [Open Problem](https://leetcode.com/problems/combine-two-tables/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Person`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | personId    | int     |
    | lastName    | varchar |
    | firstName   | varchar |
    +-------------+---------+
    personId is the primary key (column with unique values) for this table.
    This table contains information about the ID of some persons and their first and last names.
    

Table: `Address`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | addressId   | int     |
    | personId    | int     |
    | city        | varchar |
    | state       | varchar |
    +-------------+---------+
    addressId is the primary key (column with unique values) for this table.
    Each row of this table contains information about the city and state of one person with ID = PersonId.
    

Write a solution to report the first name, last name, city, and state of each person in the `Person` table. If the address of a `personId` is not present in the `Address` table, report `null` instead.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Person table:
    +----------+----------+-----------+
    | personId | lastName | firstName |
    +----------+----------+-----------+
    | 1        | Wang     | Allen     |
    | 2        | Alice    | Bob       |
    +----------+----------+-----------+
    Address table:
    +-----------+----------+---------------+------------+
    | addressId | personId | city          | state      |
    +-----------+----------+---------------+------------+
    | 1         | 2        | New York City | New York   |
    | 2         | 3        | Leetcode      | California |
    +-----------+----------+---------------+------------+
    **Output:** 
    +-----------+----------+---------------+----------+
    | firstName | lastName | city          | state    |
    +-----------+----------+---------------+----------+
    | Allen     | Wang     | Null          | Null     |
    | Bob       | Alice    | New York City | New York |
    +-----------+----------+---------------+----------+
    **Explanation:** 
    There is no address in the address table for the personId = 1 so we return null in their city and state.
    addressId = 1 contains information about the address of personId = 2.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Solution that Beats 82% — [`Solution0175_CombineTwoTables_Approach1.sql`](./Solution0175_CombineTwoTables_Approach1.sql)

#### 📝 Explanation

**Complexity**

- Time complexity:361 ms
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/combine-two-tables/solutions/7345021/)_

```sql
# Write your MySQL query statement below
select Person.firstName, Person.lastName, Address.city ,Address.state 
FROM Person
LEFT JOIN Address
ON Person.personId = Address.personId;
```

### 💡 Approach 2: Easy and Simple Solution  — [`Solution0175_CombineTwoTables_Approach2.sql`](./Solution0175_CombineTwoTables_Approach2.sql)

#### 📝 Explanation

**Intuition**

1. **Understand the Data Relationship**:
   - The `Person` table holds information about individuals (`personId`, `firstName`, `lastName`).
   - The `Address` table contains address details for some individuals, linked via the `personId` column.
   - Not all persons in the `Person` table will have an entry in the `Address` table.

2. **Goal**:
   - Retrieve all persons from the `Person` table and include their address details (`city` and `state`) if available.
   - If no matching entry exists in the `Address` table for a person, the `city` and `state` should be `NULL`.

3. **Use a `LEFT JOIN`**:
   - A `LEFT JOIN` is used to include all rows from the `Person` table, even if there are no matching rows in the `Address` table.

**Approach**

1. Start with the `Person` table as the base.
2. Perform a `LEFT JOIN` on the `Address` table using the `personId` column as the key.
3. Select the required columns:
   - `firstName` and `lastName` from the `Person` table.
   - `city` and `state` from the `Address` table.
4. Handle cases where no match exists in the `Address` table by allowing `NULL` values for `city` and `state`.

**Complexity Analysis**

**Time Complexity**

- The complexity of the `LEFT JOIN` operation depends on the number of rows in both tables:
  - Let `n` be the number of rows in the `Person` table.
  - Let `m` be the number of rows in the `Address` table.
- In the worst case, the `LEFT JOIN` operation has a time complexity of **O(n * m)**.
- However, the actual performance depends on database query optimizations and whether an index exists on the `personId` column.

**Space Complexity**

- The space complexity is proportional to the size of the result set:
  - This includes all rows from the `Person` table and any matching rows from the `Address` table.
- Additional space may be used for intermediate results during the join operation, which varies based on the database system.

_Explanation source: [original post](https://leetcode.com/problems/combine-two-tables/solutions/6341490/)_

```sql
# Write your MySQL query statement below
SELECT Person.firstName, Person.lastName, Address.city, Address.state
FROM Person
LEFT JOIN Address ON Person.personId=Address.personId;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution0175_CombineTwoTables_Approach1Test.sql`](../../../../../../test/sql/sql/lc_0175_combine_two_tables/Solution0175_CombineTwoTables_Approach1Test.sql)
- [`Solution0175_CombineTwoTables_Approach2Test.sql`](../../../../../../test/sql/sql/lc_0175_combine_two_tables/Solution0175_CombineTwoTables_Approach2Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
