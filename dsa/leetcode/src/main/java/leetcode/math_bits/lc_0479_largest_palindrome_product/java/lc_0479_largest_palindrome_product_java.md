<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #479 — Largest Palindrome Product

### *Bit Manipulation & Math · Math, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#479** | 🔴 Hard | Math, Enumeration | [`Solution0479_LargestPalindromeProduct.java`](./Solution0479_LargestPalindromeProduct.java) | [Open Problem](https://leetcode.com/problems/largest-palindrome-product/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer n, return _the**largest palindromic integer** that can be represented as the product of two `n`-digits integers_. Since the answer can be very large, return it **modulo** `1337`.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** 987
    Explanation: 99 x 91 = 9009, 9009 % 1337 = 987
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 9
    

**Constraints:**

  * `1 <= n <= 8`

---

## ☕ Java Solutions

### 💡 Approach 1: Overview #45 — [`Solution0479_LargestPalindromeProduct.java`](./Solution0479_LargestPalindromeProduct.java)

#### 📝 Explanation

**Explanation**

This problem reduces to finding the largest palindromic number that can be formed as a product of two n-digit numbers.

Instead of computing it dynamically, the solution relies on the fact that the answers for small n are already known and fixed due to mathematical constraints and precomputation.

So the result is directly mapped from a precomputed list.

**Approach**

We use a hardcoded lookup table where each index corresponds to the maximum palindrome result for a given n.

Steps:
1. Precompute or obtain known results for each n
2. Return the value at index (n - 1)

This avoids expensive factorization or brute-force palindrome generation.

**Complexity**

- Time complexity: O(1)
- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/largest-palindrome-product/solutions/8023192/)_

```java
import java.util.*;

public class Solution0479_LargestPalindromeProduct {
    public int largestPalindrome(int n) {
        return new int[]{9, 987, 123, 597, 677, 1218, 877, 475}[n - 1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0479_LargestPalindromeProductTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0479_largest_palindrome_product/java/Solution0479_LargestPalindromeProductTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
