<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #3451 — Find Invalid IP Addresses

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3451** | 🔴 Hard | Database | [`Solution3451_FindInvalidIpAddresses.sql`](./Solution3451_FindInvalidIpAddresses.sql) | [Open Problem](https://leetcode.com/problems/find-invalid-ip-addresses/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: ` logs`
    
    
    +-------------+---------+
    | Column Name | Type    |
    +-------------+---------+
    | log_id      | int     |
    | ip          | varchar |
    | status_code | int     |
    +-------------+---------+
    log_id is the unique key for this table.
    Each row contains server access log information including IP address and HTTP status code.
    

Write a solution to find **invalid IP addresses**. Each octet in an IP address contains between `1` and `3` digits. An IPv4 address is invalid if it meets any of these conditions:

  * Contains a number **greater than** `255` in any octet.
  * Has **leading zeros** in any octet (for example, `01.02.03.04`).
  * Has **fewer or more** than `4` octets.



Return _the result table_ _ordered by_ `invalid_count`, `ip`  _in**descending** order respectively_. 

The result format is in the following example.

**Example:**

**Input:**

logs table:
    
    
    +--------+---------------+-------------+
    | log_id | ip            | status_code | 
    +--------+---------------+-------------+
    | 1      | 192.168.1.1   | 200         | 
    | 2      | 256.1.2.3     | 404         | 
    | 3      | 192.168.001.1 | 200         | 
    | 4      | 192.168.1.1   | 200         | 
    | 5      | 192.168.1     | 500         | 
    | 6      | 256.1.2.3     | 404         | 
    | 7      | 192.168.001.1 | 200         | 
    +--------+---------------+-------------+
    

**Output:**
    
    
    +---------------+--------------+
    | ip            | invalid_count|
    +---------------+--------------+
    | 256.1.2.3     | 2            |
    | 192.168.001.1 | 2            |
    | 192.168.1     | 1            |
    +---------------+--------------+
    

**Explanation:**

  * 256.1.2.3 is invalid because 256 > 255
  * 192.168.001.1 is invalid because of leading zeros
  * 192.168.1 is invalid because it has only 3 octets



The output table is ordered by invalid_count, ip in descending order respectively.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Simple solution ( Reverse Thinking - must read ): window function step by step — [`Solution3451_FindInvalidIpAddresses.sql`](./Solution3451_FindInvalidIpAddresses.sql)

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

_Explanation source: [original post](https://leetcode.com/problems/find-invalid-ip-addresses/solutions/6425304/)_

```sql
-- Write your PostgreSQL query statement below

WITH CTE AS (
	SELECT ip, log_id,
	-- count number of digit groups on ip
	COUNT(1) OVER(PARTITION BY log_id) total_octet,
	-- count data with leading '0'
	SUM(CASE WHEN element_octet LIKE '0%' AND LENGTH(element_octet) > 1  THEN 1 ELSE 0 END) OVER(PARTITION BY log_id) total_zero_first,
	-- find the biggest number of digit groups on ip
	MAX(element_octet :: INT) OVER(PARTITION BY log_id) max_octet
	FROM(
			-- Separate each number in the IP address into separate lines for easy processing.
			SELECT log_id, ip, status_code,unnest ( string_to_array (ip, '.')) element_octet
			FROM logs
	)sub
)
SELECT  ip, COUNT(DISTINCT log_id) invalid_count 
FROM CTE
WHERE ip NOT IN (
	-- 3 correct conditions of the ip address
 	SELECT ip 
	FROM CTE
	WHERE total_zero_first = 0
	AND max_octet < 256
	AND total_octet = 4
)
GROUP BY ip
ORDER BY invalid_count DESC , ip DESC;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution3451_FindInvalidIpAddressesTest.sql`](../../../../../../test/sql/sql/lc_3451_find_invalid_ip_addresses/Solution3451_FindInvalidIpAddressesTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
