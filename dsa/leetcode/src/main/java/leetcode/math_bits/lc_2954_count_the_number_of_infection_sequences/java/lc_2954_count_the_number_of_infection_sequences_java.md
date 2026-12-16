<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2954 — Count the Number of Infection Sequences

### *Bit Manipulation & Math · Array, Math, Combinatorics, Fermat's Little Theorem*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2954** | 🔴 Hard | Array, Math, Combinatorics, Fermat's Little Theorem | [`Solution2954_CountTheNumberOfInfectionSequences.java`](./Solution2954_CountTheNumberOfInfectionSequences.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-infection-sequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` and an array `sick` sorted in increasing order, representing positions of infected people in a line of `n` people.

At each step, **one** uninfected person **adjacent** to an infected person gets infected. This process continues until everyone is infected.

An **infection sequence** is the order in which uninfected people become infected, excluding those initially infected.

Return the number of different infection sequences possible, modulo `10^9+7`.

**Example 1:**

**Input:** n = 5, sick = [0,4]

**Output:** 4

**Explanation:**

There is a total of 6 different sequences overall.

  * Valid infection sequences are `[1,2,3]`, `[1,3,2]`, `[3,2,1]` and `[3,1,2]`.
  * `[2,3,1]` and `[2,1,3]` are not valid infection sequences because the person at index 2 cannot be infected at the first step.



**Example 2:**

**Input:** n = 4, sick = [1]

**Output:** 3

**Explanation:**

There is a total of 6 different sequences overall.

  * Valid infection sequences are `[0,2,3]`, `[2,0,3]` and `[2,3,0]`.
  * `[3,2,0]`, `[3,0,2]`, and `[0,3,2]` are not valid infection sequences because the infection starts at the person at index 1, then the order of infection is 2, then 3, and hence 3 cannot be infected earlier than 2.



**Constraints:**

  * `2 <= n <= 10^5`
  * `1 <= sick.length <= n - 1`
  * `0 <= sick[i] <= n - 1`
  * `sick` is sorted in increasing order.

---

## ☕ Java Solutions

### 💡 Approach 1: Optimizing Sequence Counting with Combinatorics and Modular Math in Java — [`Solution2954_CountTheNumberOfInfectionSequences.java`](./Solution2954_CountTheNumberOfInfectionSequences.java)

#### 📝 Explanation

**Intuition**

The key idea is to treat the problem as a combinatorics and arrangement task.
Instead of simulating all possibilities, we count valid sequences mathematically by:

Identifying fixed positions (restricted elements)

Counting free positions (gaps)

Using factorials and powers of 2 to compute arrangements efficiently under modulo

This avoids exponential time and makes the solution scalable.

**Approach**

Count the number of free positions after fixing the restricted ones.

Divide the free positions into gaps formed between restricted indices.

Compute:

Total permutations using factorials

Divide by permutations inside each gap using modular inverse

For middle gaps, multiply by 2^(gap−1) to account for internal distributions.

Use precomputed factorials and inverse factorials to ensure efficiency.

Perform all calculations under modulo 10^9 + 7.

**Complexity**

- Time complexity:
O(n)
(factorial precomputation + single pass over the gaps)

- Space complexity:
O(n)
(arrays for factorials and inverse factorials)

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-infection-sequences/solutions/7456175/)_

```java
import java.util.*;

public class Solution2954_CountTheNumberOfInfectionSequences {
    static final long MOD = 1_000_000_007;

    long[] fact, invFact;

    // fast power
    long modPow(long a, long b) {
        long res = 1;
        while (b > 0) {
            if ((b & 1) == 1) res = res * a % MOD;
            a = a * a % MOD;
            b >>= 1;
        }
        return res;
    }

    void precompute(int n) {
        fact = new long[n + 1];
        invFact = new long[n + 1];

        fact[0] = 1;
        for (int i = 1; i <= n; i++)
            fact[i] = fact[i - 1] * i % MOD;

        invFact[n] = modPow(fact[n], MOD - 2);
        for (int i = n - 1; i >= 0; i--)
            invFact[i] = invFact[i + 1] * (i + 1) % MOD;
    }

    public int numberOfSequence(int n, int[] sick) {
        int m = sick.length;
        precompute(n);

        long res = fact[n - m];
        long power = 0;

        // first gap
        int gap = sick[0];
        res = res * invFact[gap] % MOD;

        // middle gaps
        for (int i = 1; i < m; i++) {
            gap = sick[i] - sick[i - 1] - 1;
            res = res * invFact[gap] % MOD;
            if (gap > 0) power += gap - 1;
        }

        // last gap
        gap = n - sick[m - 1] - 1;
        res = res * invFact[gap] % MOD;

        res = res * modPow(2, power) % MOD;
        return (int) res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2954_CountTheNumberOfInfectionSequencesTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2954_count_the_number_of_infection_sequences/java/Solution2954_CountTheNumberOfInfectionSequencesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
