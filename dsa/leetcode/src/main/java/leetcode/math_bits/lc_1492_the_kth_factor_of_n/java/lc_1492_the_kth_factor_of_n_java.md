<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1492 — The kth Factor of n

### *Bit Manipulation & Math · Math, Number Theory, Prime Factorization*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1492** | 🟡 Medium | Math, Number Theory, Prime Factorization | [`Solution1492_TheKthFactorOfN.java`](./Solution1492_TheKthFactorOfN.java) | [Open Problem](https://leetcode.com/problems/the-kth-factor-of-n/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two positive integers `n` and `k`. A factor of an integer `n` is defined as an integer `i` where `n % i == 0`.

Consider a list of all factors of `n` sorted in **ascending order** , return _the_`k^th` _factor_ in this list or return `-1` if `n` has less than `k` factors.

**Example 1:**
    
    
    **Input:** n = 12, k = 3
    **Output:** 3
    **Explanation:** Factors list is [1, 2, 3, 4, 6, 12], the 3^rd factor is 3.
    

**Example 2:**
    
    
    **Input:** n = 7, k = 2
    **Output:** 7
    **Explanation:** Factors list is [1, 7], the 2^nd factor is 7.
    

**Example 3:**
    
    
    **Input:** n = 4, k = 4
    **Output:** -1
    **Explanation:** Factors list is [1, 2, 4], there is only 3 factors. We should return -1.
    

**Constraints:**

  * `1 <= k <= n <= 1000`



**Follow up:**

Could you solve this problem in less than O(n) complexity?

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1492_TheKthFactorOfN.java`](./Solution1492_TheKthFactorOfN.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Just loop until square root of n, by caching the other facters to a list.
i will track factors from 1, List will cache factors from n, then converge to sqrt(n);
just try count the kth, based on above logic.

_Explanation source: [original post](https://leetcode.com/problems/the-kth-factor-of-n/solutions/708548/)_

```java
import java.util.*;

public class Solution1492_TheKthFactorOfN {
    public int kthFactor(int n, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1492_TheKthFactorOfNTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1492_the_kth_factor_of_n/java/Solution1492_TheKthFactorOfNTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
