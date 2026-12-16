<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3233 — Find the Count of Numbers Which Are Not Special

### *Bit Manipulation & Math · Array, Math, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3233** | 🟡 Medium | Array, Math, Number Theory | [`Solution3233_FindTheCountOfNumbersWhichAreNotSpecial.java`](./Solution3233_FindTheCountOfNumbersWhichAreNotSpecial.java) | [Open Problem](https://leetcode.com/problems/find-the-count-of-numbers-which-are-not-special/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given 2 **positive** integers `l` and `r`. For any number `x`, all positive divisors of `x` _except_ `x` are called the **proper divisors** of `x`.

A number is called **special** if it has exactly 2 **proper divisors**. For example:

  * The number 4 is _special_ because it has proper divisors 1 and 2.
  * The number 6 is _not special_ because it has proper divisors 1, 2, and 3.



Return the count of numbers in the range `[l, r]` that are **not** **special**.

**Example 1:**

**Input:** l = 5, r = 7

**Output:** 3

**Explanation:**

There are no special numbers in the range `[5, 7]`.

**Example 2:**

**Input:** l = 4, r = 16

**Output:** 11

**Explanation:**

The special numbers in the range `[4, 16]` are 4 and 9.

**Constraints:**

  * `1 <= l <= r <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3233_FindTheCountOfNumbersWhichAreNotSpecial.java`](./Solution3233_FindTheCountOfNumbersWhichAreNotSpecial.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

- To determine which numbers in the range [l,r] are not special, we need to identify which numbers are special. A number is special if it has exactly two proper divisors. For a number to have exactly two proper divisors, it must be the square of a prime number. This is because the divisors of such a number p^2 (where p is a prime) are 1, p and p^2 with 1 and p being the proper divisors.
-  For example, 9 = 3^2 is special because it has proper divisors 1 and 3.

**Approach**

1. **Find Upper Limit for Primes:** We only need to find primes up to sqrt(r) because we are interested in their squares, which should fall within the range [l, r].
2. **Generate Primes Using Sieve of Eratosthenes:** Create an array to mark non-prime numbers up to sqrt(r). The Sieve of Eratosthenes is used for this purpose.
3. **Identify Special Numbers:** Iterate through the primes generated. For each prime p, check if p^2 falls within the range [l, r]. If it does, it\'s a special number.
4. **Count Non-Special Numbers:** Calculate the total numbers in the range [l, r] and finally Subtract the count of special numbers from the total to get the count of non-special numbers.

**Complexity**

- Let **n = sqrt(r)**
- Time complexity: $$O(nloglogn)$$

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Note**

- Can also be solved in O(1) space by iterating till sqrt(r) and checking if the number is prime and it\'s square lies in the range [l, r].
- Time complexity of which would be O(sqrt(r)*sqrt(r)) = O(r)
*However, this is an upper bound, and the actual complexity will be somewhat less.*

_Explanation source: [original post](https://leetcode.com/problems/find-the-count-of-numbers-which-are-not-special/solutions/5546339/)_

```java
import java.util.*;

public class Solution3233_FindTheCountOfNumbersWhichAreNotSpecial {
    public int nonSpecialCount(int l, int r) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3233_FindTheCountOfNumbersWhichAreNotSpecialTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3233_find_the_count_of_numbers_which_are_not_special/java/Solution3233_FindTheCountOfNumbersWhichAreNotSpecialTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
