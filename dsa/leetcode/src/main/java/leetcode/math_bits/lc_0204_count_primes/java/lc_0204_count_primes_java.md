<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #204 — Count Primes

### *Bit Manipulation & Math · Array, Math, Enumeration, Number Theory, Primality Test, Sieve Theory, Prime Number Sieve*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#204** | 🟡 Medium | Array, Math, Enumeration, Number Theory, Primality Test, Sieve Theory, Prime Number Sieve | [`Solution0204_CountPrimes.java`](./Solution0204_CountPrimes.java) | [Open Problem](https://leetcode.com/problems/count-primes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _the number of prime numbers that are strictly less than_ `n`.

**Example 1:**
    
    
    **Input:** n = 10
    **Output:** 4
    **Explanation:** There are 4 prime numbers less than 10, they are 2, 3, 5, 7.
    

**Example 2:**
    
    
    **Input:** n = 0
    **Output:** 0
    

**Example 3:**
    
    
    **Input:** n = 1
    **Output:** 0
    

**Constraints:**

  * `0 <= n <= 5 * 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: CPP / JAVA ||🫅Sieve of Eratosthenes ||👍100% beats || easy to understand  — [`Solution0204_CountPrimes.java`](./Solution0204_CountPrimes.java)

#### 📝 Explanation

**Count Primes – Sieve of Eratosthenes**

**🔍 Intuition**

To count the number of prime numbers less than `n`, we can use the **Sieve of Eratosthenes**, a well-known algorithm that efficiently identifies all prime numbers up to a given number. The key idea is to iteratively mark the multiples of each prime number starting from 2 as non-prime.

---

**🛠️ Approach**

1. Create a boolean array `isPrime` of size `n` and initialize all entries as `true`, except for index 0 and 1 which are not prime.
2. Iterate from `2` to `sqrt(n)`. For every number `i`:
   - If `isPrime[i]` is true, mark all multiples of `i` starting from `i*i` as false.
3. Finally, count the number of `true` entries in `isPrime` array from index `2` to `n-1`.

---

**📊 Complexity**

- **Time Complexity:**
  $$O(n \log \log n)$$
  This is due to the optimized nature of the Sieve of Eratosthenes.

- **Space Complexity:**
  $$O(n)$$
  For storing the boolean array to mark prime numbers.

---

---
**✅ Java Code**

_Explanation source: [original post](https://leetcode.com/problems/count-primes/solutions/6749495/)_

```java
import java.util.*;

public class Solution0204_CountPrimes {
    public int countPrimes(int n) {
        if (n < 2) return 0;
        boolean[] isPrime = new boolean[n];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;

        for (int i = 2; i * i < n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j < n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        int count = 0;
        for (boolean prime : isPrime) {
            if (prime) count++;
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0204_CountPrimesTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0204_count_primes/java/Solution0204_CountPrimesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
