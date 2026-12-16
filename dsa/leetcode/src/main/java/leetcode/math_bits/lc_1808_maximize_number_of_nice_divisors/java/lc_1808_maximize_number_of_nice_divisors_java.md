<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1808 — Maximize Number of Nice Divisors

### *Bit Manipulation & Math · Math, Recursion, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1808** | 🔴 Hard | Math, Recursion, Number Theory | [`Solution1808_MaximizeNumberOfNiceDivisors.java`](./Solution1808_MaximizeNumberOfNiceDivisors.java) | [Open Problem](https://leetcode.com/problems/maximize-number-of-nice-divisors/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `primeFactors`. You are asked to construct a positive integer `n` that satisfies the following conditions:

  * The number of prime factors of `n` (not necessarily distinct) is **at most** `primeFactors`.
  * The number of nice divisors of `n` is maximized. Note that a divisor of `n` is **nice** if it is divisible by every prime factor of `n`. For example, if `n = 12`, then its prime factors are `[2,2,3]`, then `6` and `12` are nice divisors, while `3` and `4` are not.



Return _the number of nice divisors of_ `n`. Since that number can be too large, return it **modulo** `10^9 + 7`.

Note that a prime number is a natural number greater than `1` that is not a product of two smaller natural numbers. The prime factors of a number `n` is a list of prime numbers such that their product equals `n`.

**Example 1:**
    
    
    **Input:** primeFactors = 5
    **Output:** 6
    **Explanation:** 200 is a valid value of n.
    It has 5 prime factors: [2,2,2,5,5], and it has 6 nice divisors: [10,20,40,50,100,200].
    There is not other value of n that has at most 5 prime factors and more nice divisors.
    

**Example 2:**
    
    
    **Input:** primeFactors = 8
    **Output:** 18
    

**Constraints:**

  * `1 <= primeFactors <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution | Beats 100% | Easy Solution — [`Solution1808_MaximizeNumberOfNiceDivisors.java`](./Solution1808_MaximizeNumberOfNiceDivisors.java)

#### 📝 Explanation

**Intuition**

The problem requires finding the maximum number of "nice divisors" for a given integer n. A nice divisor is defined as a product of integers (≥2) that sum up to n. The key observation here is that the product is maximized when the sum is broken into as many 3's as possible, with adjustments for remainders when n is not divisible by 3.

**Approach**

Mathematical Insight: The maximum product for a given sum n is obtained by breaking n into numbers of 3's:
1. If n % 3 == 1, it's better to break it into two 2's (since 3+13+1 is worse than 2+22+2 in terms of product).
2. If n % 3 == 2, include a single 2.

Modular Arithmetic: Since the result can be very large, we compute it modulo 109+7109+7.

Steps:
Base Cases:

If n == 1, return 1 (only possible product is 1 itself).

If n == 2, return 2 (2 = 2).

If n == 3, return 3 (3 = 3).

If n == 4, return 4 (4 = 2 + 2, product is 4).

**Complexity**

- Time complexity:
O(log n)
- Space complexity:
O(log n)

_Explanation source: [original post](https://leetcode.com/problems/maximize-number-of-nice-divisors/solutions/7064545/)_

```java
import java.util.*;

public class Solution1808_MaximizeNumberOfNiceDivisors {
    long mod = 1000000007;
    long power(int b, int x){
        if (x == 0) return 1;

        long ans = power(b, x / 2) % mod;

        if (x % 2 == 0) return (ans * ans) % mod;

        else return (ans * ans % mod * b % mod) % mod;
    }
    public int maxNiceDivisors(int n) {
        long ans = 0;
        if(n ==1) return 1;

        if(n % 3 == 0) ans = power(3, n/3);
        if(n % 3 == 1) ans = 4 * power(3,n/3-1)% mod;
        if(n % 3 == 2) ans = 2 * power(3, n/3)% mod;
        return (int)ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1808_MaximizeNumberOfNiceDivisorsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1808_maximize_number_of_nice_divisors/java/Solution1808_MaximizeNumberOfNiceDivisorsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
