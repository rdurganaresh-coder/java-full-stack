<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #3521 — Find Product Recommendation Pairs

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3521** | 🟡 Medium | Database | [`Solution3521_FindProductRecommendationPairs_Approach1.sql`](./Solution3521_FindProductRecommendationPairs_Approach1.sql) · [`Solution3521_FindProductRecommendationPairs_Approach2.sql`](./Solution3521_FindProductRecommendationPairs_Approach2.sql) | [Open Problem](https://leetcode.com/problems/find-product-recommendation-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `ProductPurchases`
    
    
    +-------------+------+
    | Column Name | Type | 
    +-------------+------+
    | user_id     | int  |
    | product_id  | int  |
    | quantity    | int  |
    +-------------+------+
    (user_id, product_id) is the unique key for this table.
    Each row represents a purchase of a product by a user in a specific quantity.
    

Table: `ProductInfo`
    
    
    +-------------+---------+
    | Column Name | Type    | 
    +-------------+---------+
    | product_id  | int     |
    | category    | varchar |
    | price       | decimal |
    +-------------+---------+
    product_id is the primary key for this table.
    Each row assigns a category and price to a product.
    

Amazon wants to implement the **Customers who bought this also bought...** feature based on **co-purchase patterns**. Write a solution to :

  1. Identify **distinct** product pairs frequently **purchased together by the same customers** (where `product1_id` < `product2_id`)
  2. For **each product pair** , determine how many customers purchased **both** products



**A product pair** is considered for recommendation **if** **at least** `3` **different** customers have purchased **both products**.

Return _the_ _result table ordered by**customer_count** in **descending** order, and in case of a tie, by _`product1_id` _in**ascending** order, and then by _`product2_id` _in**ascending** order_.

The result format is in the following example.

**Example:**

**Input:**

ProductPurchases table:
    
    
    +---------+------------+----------+
    | user_id | product_id | quantity |
    +---------+------------+----------+
    | 1       | 101        | 2        |
    | 1       | 102        | 1        |
    | 1       | 103        | 3        |
    | 2       | 101        | 1        |
    | 2       | 102        | 5        |
    | 2       | 104        | 1        |
    | 3       | 101        | 2        |
    | 3       | 103        | 1        |
    | 3       | 105        | 4        |
    | 4       | 101        | 1        |
    | 4       | 102        | 1        |
    | 4       | 103        | 2        |
    | 4       | 104        | 3        |
    | 5       | 102        | 2        |
    | 5       | 104        | 1        |
    +---------+------------+----------+
    

ProductInfo table:
    
    
    +------------+-------------+-------+
    | product_id | category    | price |
    +------------+-------------+-------+
    | 101        | Electronics | 100   |
    | 102        | Books       | 20    |
    | 103        | Clothing    | 35    |
    | 104        | Kitchen     | 50    |
    | 105        | Sports      | 75    |
    +------------+-------------+-------+
    

**Output:**
    
    
    +-------------+-------------+-------------------+-------------------+----------------+
    | product1_id | product2_id | product1_category | product2_category | customer_count |
    +-------------+-------------+-------------------+-------------------+----------------+
    | 101         | 102         | Electronics       | Books             | 3              |
    | 101         | 103         | Electronics       | Clothing          | 3              |
    | 102         | 104         | Books             | Kitchen           | 3              |
    +-------------+-------------+-------------------+-------------------+----------------+
    

**Explanation:**

  * **Product pair (101, 102):**
    * Purchased by users 1, 2, and 4 (3 customers)
    * Product 101 is in Electronics category
    * Product 102 is in Books category
  * **Product pair (101, 103):**
    * Purchased by users 1, 3, and 4 (3 customers)
    * Product 101 is in Electronics category
    * Product 103 is in Clothing category
  * **Product pair (102, 104):**
    * Purchased by users 2, 4, and 5 (3 customers)
    * Product 102 is in Books category
    * Product 104 is in Kitchen category



The result is ordered by customer_count in descending order. For pairs with the same customer_count, they are ordered by product1_id and then product2_id in ascending order.

---

## 🗄️ SQL Queries

### 💡 Approach 1: 2 Solutions ( You appreciate the difference, so this is for you ): 🦹🏼‍♂️🦹🏼‍♂️🦹🏼‍♂️ — [`Solution3521_FindProductRecommendationPairs_Approach1.sql`](./Solution3521_FindProductRecommendationPairs_Approach1.sql)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Solution 1**: This solution seems too simple, doesn't it? So no further explanation needed! 🤪🤪🤪.**

**Solution 2**: This solution doesn't seem very straightforward, does it? But hey, as long as it's fun! 🤣🤣🤣**

- **filter_first** + **second_process**: Looking for products with at least 3 buyers
- **third_process** : Group a product by its purchasers and use string aggregation to get the following format:
    Example:

- Then, we'll use the technique of finding a string within a string, specifically to identify which user_id exists within the list_user
**Note** why I'm adding the '-' character at the beginning and end of the string we're searching for: it's because the numbers could be confused during the search if we don't differentiate them with '-'.ư
    Example: find 1 in '1-2-3-4' => ez finding
             find 1 in '2-3-4-101-123-221' => fail, but why? => 101 will match if you didn't add '-'.
- Finally, we just need to count the positions of users where the position is greater than 0 (meaning they bought that product), group by the product list, and filter out any products with a count less than 3.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**SOLUTION 1**

**SOLUTION 2**

_Explanation source: [original post](https://leetcode.com/problems/find-product-recommendation-pairs/solutions/6665604/)_

```sql
-- Write your PostgreSQL query statement below
WITH filter_first AS (
	SELECT product_id, count(user_id) total_bought
	FROM ProductPurchases
	GROUP BY product_id
	HAVING count(user_id) > 2
), main_proccess AS (
	SELECT P.product_id AS product1_id, P1.product_id AS product2_id, COUNT( DISTINCT P.user_id ) customer_count 
	FROM ProductPurchases P INNER JOIN ProductPurchases P1 ON P.product_id < P1.product_id AND P.user_id = P1.user_id
	AND EXISTS (
		SELECT 1 FROM filter_first C WHERE P.product_id = C.product_id 
	)
	AND EXISTS (
		SELECT 1 FROM filter_first C WHERE P1.product_id = C.product_id
	)
	GROUP BY P.product_id, P1.product_id
	HAVING(COUNT(DISTINCT P.user_id)) > 2
)
SELECT product1_id, product2_id,
(SELECT category FROM ProductInfo P WHERE P.product_id = M.product1_id) AS product1_category,
(SELECT category FROM ProductInfo P WHERE P.product_id = M.product2_id) AS product2_category,
customer_count
FROM main_proccess M
ORDER BY customer_count DESC, product1_id, product2_id;
```

### 💡 Approach 2: 3521. | Solution Using Join | — [`Solution3521_FindProductRecommendationPairs_Approach2.sql`](./Solution3521_FindProductRecommendationPairs_Approach2.sql)

```sql
# Write your MySQL query statement below
SELECT 
    p1.product_id AS product1_id,
    p2.product_id AS product2_id,
    i1.category   AS product1_category,
    i2.category   AS product2_category,
    COUNT(DISTINCT p1.user_id) AS customer_count
FROM ProductPurchases p1
JOIN ProductPurchases p2
    ON p1.user_id = p2.user_id
   AND p1.product_id < p2.product_id
JOIN ProductInfo i1 
    ON p1.product_id = i1.product_id
JOIN ProductInfo i2 
    ON p2.product_id = i2.product_id
GROUP BY p1.product_id, p2.product_id, i1.category, i2.category
HAVING COUNT(DISTINCT p1.user_id) >= 3
ORDER BY customer_count DESC, product1_id ASC, product2_id ASC;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution3521_FindProductRecommendationPairs_Approach1Test.sql`](../../../../../../test/sql/sql/lc_3521_find_product_recommendation_pairs/Solution3521_FindProductRecommendationPairs_Approach1Test.sql)
- [`Solution3521_FindProductRecommendationPairs_Approach2Test.sql`](../../../../../../test/sql/sql/lc_3521_find_product_recommendation_pairs/Solution3521_FindProductRecommendationPairs_Approach2Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
