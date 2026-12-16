<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2507 — Smallest Value After Replacing With Sum of Prime Factors

### *Bit Manipulation & Math · Math, Simulation, Number Theory, Prime Factorization, Primality Test, Sieve Theory, Prime Number Sieve*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2507** | 🟡 Medium | Math, Simulation, Number Theory, Prime Factorization, Primality Test, Sieve Theory, Prime Number Sieve | [`Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors.java`](./Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors.java) | [Open Problem](https://leetcode.com/problems/smallest-value-after-replacing-with-sum-of-prime-factors/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `n`.

Continuously replace `n` with the sum of its **prime factors**.

  * Note that if a prime factor divides `n` multiple times, it should be included in the sum as many times as it divides `n`.



Return _the smallest value_`n` _will take on._

**Example 1:**
    
    
    **Input:** n = 15
    **Output:** 5
    **Explanation:** Initially, n = 15.
    15 = 3 * 5, so replace n with 3 + 5 = 8.
    8 = 2 * 2 * 2, so replace n with 2 + 2 + 2 = 6.
    6 = 2 * 3, so replace n with 2 + 3 = 5.
    5 is the smallest value n will take on.
    

**Example 2:**
    
    
    **Input:** n = 3
    **Output:** 3
    **Explanation:** Initially, n = 3.
    3 is the smallest value n will take on.
    

**Constraints:**

  * `2 <= n <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Smallest Value After Prime Factor Sum (2507Q) — [`Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors.java`](./Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors.java)

#### 📝 Explanation

**Intuition**

- The key insight is that repeatedly replacing a number with the sum of its prime factors eventually stabilizes at a prime number.

- If a number is composite, its factor sum is usually smaller.

- If it is prime, it stays unchanged. Thus, the process always converges to the smallest prime reachable.

---

**Approach**

1. **Prime factorization**:

   * For each number `n`, divide it by possible primes up to `sqrt(n)` and accumulate factors.
   * If any prime divides multiple times, include it multiple times in the sum.
2. **Replacement loop**:

   * If the sum of prime factors equals the original number, it’s already minimal → return it.
   * Otherwise, set `n` to the sum and repeat.
3. **Stopping condition**:

   * The process stops once `n` is prime, because the sum of its prime factors will equal itself.

We use a simple loop with trial division for factorization.

---

**Complexity**

* **Time Complexity:**
  `O(√n * log n)` worst case, since each replacement involves factorization and `n` decreases.
* **Space Complexity:**
  `O(1)`, only constant extra storage.

---

**Programming Languages**

---

**Result**

The algorithm efficiently finds the smallest value obtained by repeatedly replacing `n` with the sum of its prime factors until stabilization.

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-value-after-replacing-with-sum-of-prime-factors/solutions/7118021/)_

```java
import java.util.*;

public class Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors {
    public int smallestValue(int n) {
        while (true) {
            int original = n, sum = 0, temp = n;
            for (int i = 2; i * i <= temp; i++) {
                while (temp % i == 0) {
                    sum += i;
                    temp /= i;
                }
            }
            if (temp > 1) sum += temp;
            if (sum == original) return sum;
            n = sum;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactorsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2507_smallest_value_after_replacing_with_sum_of_prime_factors/java/Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactorsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
