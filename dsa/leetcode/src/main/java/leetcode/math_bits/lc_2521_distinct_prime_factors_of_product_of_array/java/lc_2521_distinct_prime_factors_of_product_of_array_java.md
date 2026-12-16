<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2521 — Distinct Prime Factors of Product of Array

### *Bit Manipulation & Math · Array, Hash Table, Math, Number Theory, Prime Factorization, Euclidean Algorithm, Primality Test, Greatest Common Divisor, Sieve Theory, Prime Number Sieve*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2521** | 🟡 Medium | Array, Hash Table, Math, Number Theory, Prime Factorization, Euclidean Algorithm, Primality Test, Greatest Common Divisor, Sieve Theory, Prime Number Sieve | [`Solution2521_DistinctPrimeFactorsOfProductOfArray.java`](./Solution2521_DistinctPrimeFactorsOfProductOfArray.java) | [Open Problem](https://leetcode.com/problems/distinct-prime-factors-of-product-of-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of positive integers `nums`, return _the number of**distinct prime factors** in the product of the elements of_ `nums`.

**Note** that:

  * A number greater than `1` is called **prime** if it is divisible by only `1` and itself.
  * An integer `val1` is a factor of another integer `val2` if `val2 / val1` is an integer.



**Example 1:**
    
    
    **Input:** nums = [2,4,3,7,10,6]
    **Output:** 4
    **Explanation:**
    The product of all the elements in nums is: 2 * 4 * 3 * 7 * 10 * 6 = 10080 = 2^5 * 3^2 * 5 * 7.
    There are 4 distinct prime factors so we return 4.
    

**Example 2:**
    
    
    **Input:** nums = [2,4,8,16]
    **Output:** 1
    **Explanation:**
    The product of all the elements in nums is: 2 * 4 * 8 * 16 = 1024 = 2^10.
    There is 1 distinct prime factor so we return 1.
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `2 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2521_DistinctPrimeFactorsOfProductOfArray.java`](./Solution2521_DistinctPrimeFactorsOfProductOfArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- Find all primes within range (2 to max in array)
- to calculate product of all numbers will overflow, so we have to check all prime factors each number one by one
- Optimization, to get all prime factors for each number only once

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: (m+n)*sqrt(m)
    - get all primes: m*sqrt(m), where m is max of array (int this case, 1000)
    - Get all Prime Factors: n*sqrt(m), n is the length of array
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/distinct-prime-factors-of-product-of-array/solutions/2994472/)_

```java
import java.util.*;

public class Solution2521_DistinctPrimeFactorsOfProductOfArray {
    public int distinctPrimeFactors(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2521_DistinctPrimeFactorsOfProductOfArrayTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2521_distinct_prime_factors_of_product_of_array/java/Solution2521_DistinctPrimeFactorsOfProductOfArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
