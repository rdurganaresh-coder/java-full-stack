<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #3465 — Find Products with Valid Serial Numbers

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3465** | 🟢 Easy | Database | [`Solution3465_FindProductsWithValidSerialNumbers_Approach1.sql`](./Solution3465_FindProductsWithValidSerialNumbers_Approach1.sql) · [`Solution3465_FindProductsWithValidSerialNumbers_Approach2.sql`](./Solution3465_FindProductsWithValidSerialNumbers_Approach2.sql) · [`Solution3465_FindProductsWithValidSerialNumbers_Approach3.sql`](./Solution3465_FindProductsWithValidSerialNumbers_Approach3.sql) | [Open Problem](https://leetcode.com/problems/find-products-with-valid-serial-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `products`
    
    
    +--------------+------------+
    | Column Name  | Type       |
    +--------------+------------+
    | product_id   | int        |
    | product_name | varchar    |
    | description  | varchar    |
    +--------------+------------+
    (product_id) is the unique key for this table.
    Each row in the table represents a product with its unique ID, name, and description.
    

Write a solution to find all products whose description **contains a valid serial number** pattern. A valid serial number follows these rules:

  * It starts with the letters **SN** (case-sensitive).
  * Followed by exactly `4` digits.
  * It must have a hyphen (-) **followed by exactly** `4` digits.
  * The serial number must be within the description (it may not necessarily start at the beginning).



Return _the result table ordered by_ `product_id` _in**ascending** order_.

The result format is in the following example.

**Example:**

**Input:**

products table:
    
    
    +------------+--------------+------------------------------------------------------+
    | product_id | product_name | description                                          |
    +------------+--------------+------------------------------------------------------+
    | 1          | Widget A     | This is a sample product with SN1234-5678            |
    | 2          | Widget B     | A product with serial SN9876-1234 in the description |
    | 3          | Widget C     | Product SN1234-56789 is available now                |
    | 4          | Widget D     | No serial number here                                |
    | 5          | Widget E     | Check out SN4321-8765 in this description            |
    +------------+--------------+------------------------------------------------------+
        

**Output:**
    
    
    +------------+--------------+------------------------------------------------------+
    | product_id | product_name | description                                          |
    +------------+--------------+------------------------------------------------------+
    | 1          | Widget A     | This is a sample product with SN1234-5678            |
    | 2          | Widget B     | A product with serial SN9876-1234 in the description |
    | 5          | Widget E     | Check out SN4321-8765 in this description            |
    +------------+--------------+------------------------------------------------------+
        

**Explanation:**

  * **Product 1:** Valid serial number SN1234-5678
  * **Product 2:** Valid serial number SN9876-1234
  * **Product 3:** Invalid serial number SN1234-56789 (contains 5 digits after the hyphen)
  * **Product 4:** No serial number in the description
  * **Product 5:** Valid serial number SN4321-8765



The result table is ordered by product_id in ascending order.

---

## 🗄️ SQL Queries

### 💡 Approach 1: 😮😮 Simplest Solution Without using regex 😎😎 — [`Solution3465_FindProductsWithValidSerialNumbers_Approach1.sql`](./Solution3465_FindProductsWithValidSerialNumbers_Approach1.sql)

#### 📝 Explanation

**Intuition 🧠**

<!-- Describe your first thoughts on how to solve this problem. -->
- The goal is to identify descriptions containing a serial number in the format "`SNxxxx-xxxx`", where "`SN`" is followed by exactly four characters, a hyphen, and another four characters. The `LIKE` operator is used to match this pattern, ensuring the serial number appears anywhere in the description. Two conditions handle cases where the serial number is either at the end or followed by a space, ensuring flexibility in pattern detection.
---
**Approach 🚀**

<!-- Describe your approach to solving the problem. -->
1. **Pattern Matching Using `LIKE`:**
- The goal is to find descriptions that contain a serial number in the format "`SNxxxx-xxxx`".
- The LIKE operator is used with wildcards (`%` and `_`) to match the pattern.
2. **First Condition (`LIKE '%SN____-____'`):**
- `%SN____-____` ensures that:
- "`SN`" appears anywhere in the description.
- It is followed by exactly 4 characters (`____`).
- A hyphen (`-`) follows the 4 characters.
- Another set of exactly 4 characters (`____`) appears after the hyphen.
- The serial number is at the end of the description.
3. **Second Condition (`LIKE '%SN____-____ %'`):**
- `%SN____-____ %` ensures that:
- "`SNxxxx-xxxx`" follows the same format as before.
- There is a space (`%`) after the serial number, meaning it is not at the end but still within the text.
4. **Combining Conditions with OR:**
- The query includes both patterns using `OR` to capture both cases:
- Serial number appearing at the end.
- Serial number appearing within the description followed by a space.
5. **Result Ordering:**
- The query does not explicitly order results, so it relies on the default ordering (usually by `product_id`).
---
**Code 💻**

---

_Explanation source: [original post](https://leetcode.com/problems/find-products-with-valid-serial-numbers/solutions/6467054/)_

```sql
-- Write your PostgreSQL query statement below
SELECT * 
FROM products
WHERE description LIKE '%SN____-____' 
   OR description LIKE '%SN____-____ %';
```

### 💡 Approach 2: Handling the new TestCase sN1234-4567 — [`Solution3465_FindProductsWithValidSerialNumbers_Approach2.sql`](./Solution3465_FindProductsWithValidSerialNumbers_Approach2.sql)

```sql
# Write your MySQL query statement below
SELECT *
FROM products
WHERE REGEXP_LIKE(
    description,
    '\\bSN[0-9]{4}-[0-9]{4}\\b',
    'c'
)
ORDER BY product_id;
```

### 💡 Approach 3: ✅Very simple sol with 💯Logic explaination — [`Solution3465_FindProductsWithValidSerialNumbers_Approach3.sql`](./Solution3465_FindProductsWithValidSerialNumbers_Approach3.sql)

#### 📝 Explanation

**Intuition**

- We need to find products with descriptions containing valid serial numbers
- The serial number pattern is: SN + 4 digits + hyphen + 4 digits
- The pattern must be case-sensitive and can appear anywhere in the description

**Approach**

- Use REGEXP with case-sensitive pattern matching
- The regex pattern ensures:
  - SN (case-sensitive) at the start of serial number
  - Exactly 4 digits [0-9]{4}
  - Hyphen -
  - Exactly 4 digits [0-9]{4}
  - The serial number is properly bounded (not part of a larger string)

**Logic**

 - (^|[^A-Za-z0-9]) : Start of string OR non-alphanumeric character before SN
 - SN : Literal 'SN' (case-sensitive)
 - [0-9]{4} : Exactly 4 digits
 - ([^0-9]|$) : Non-digit character OR end of string after serial number

**Complexity**

 Time: O(n) - where n is number of products (regex check for each row)
 Space: O(k) - where k is products with valid serial numbers

_Explanation source: [original post](https://leetcode.com/problems/find-products-with-valid-serial-numbers/solutions/7359699/)_

```sql
# Write your MySQL query statement below
SELECT 
    product_id
    ,product_name
    ,description
FROM products
WHERE REGEXP_LIKE(description,'(^|[^A-Za-z0-9])SN[0-9]{4}-[0-9]{4}([^0-9]|$)', 'c') 
ORDER BY product_id
# ^ inside [] means "not"
# | → OR
# $ → end of string
# ^ →start of string
# Use REGEXP BINARY so MySQL treats the pattern as case-sensitive:
#REGEXP_LIKE(column, pattern, 'c')
#'c' → makes regex case-sensitive;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution3465_FindProductsWithValidSerialNumbers_Approach1Test.sql`](../../../../../../test/sql/sql/lc_3465_find_products_with_valid_serial_numbers/Solution3465_FindProductsWithValidSerialNumbers_Approach1Test.sql)
- [`Solution3465_FindProductsWithValidSerialNumbers_Approach2Test.sql`](../../../../../../test/sql/sql/lc_3465_find_products_with_valid_serial_numbers/Solution3465_FindProductsWithValidSerialNumbers_Approach2Test.sql)
- [`Solution3465_FindProductsWithValidSerialNumbers_Approach3Test.sql`](../../../../../../test/sql/sql/lc_3465_find_products_with_valid_serial_numbers/Solution3465_FindProductsWithValidSerialNumbers_Approach3Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
