<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2183 — Count Array Pairs Divisible by K

### *Bit Manipulation & Math · Array, Hash Table, Math, Counting, Number Theory, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2183** | 🔴 Hard | Array, Hash Table, Math, Counting, Number Theory, Euclidean Algorithm, Greatest Common Divisor | [`Solution2183_CountArrayPairsDivisibleByK.java`](./Solution2183_CountArrayPairsDivisibleByK.java) | [Open Problem](https://leetcode.com/problems/count-array-pairs-divisible-by-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** integer array `nums` of length `n` and an integer `k`, return _the**number of pairs**_ `(i, j)` _such that:_

  * `0 <= i < j <= n - 1` _and_
  * `nums[i] * nums[j]` _is divisible by_ `k`.



**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5], k = 2
    **Output:** 7
    **Explanation:** 
    The 7 pairs of indices whose corresponding products are divisible by 2 are
    (0, 1), (0, 3), (1, 2), (1, 3), (1, 4), (2, 3), and (3, 4).
    Their products are 2, 4, 6, 8, 10, 12, and 20 respectively.
    Other pairs such as (0, 2) and (2, 4) have products 3 and 15 respectively, which are not divisible by 2.    
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4], k = 5
    **Output:** 0
    **Explanation:** There does not exist any pair of indices whose corresponding product is divisible by 5.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i], k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2183_CountArrayPairsDivisibleByK.java`](./Solution2183_CountArrayPairsDivisibleByK.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

Count all elements greatest common divisor with `k`.
For each pair `(a, b)` of divisors, check if `a * b % k == 0`
<br>

**Complexity**

Time `O(nlog100000 + k * k)`
Space `O(k)`
where `k` is the number of divisors of `k`.

**Value of K**

provided by @megurine
83160 and 98280 have the biggest number of diviors, which is 128.
83160 = 11*7*5*3*3*3*2*2*2
98280 = 13*7*5*3*3*3*2*2*2

provided by @endlesscheng
Maximal number of divisors of any n-digit number
https://oeis.org/A066150
<br>

**Java**
by @blackspinner

**C++**
by @alexunxus

**Python**

_Explanation source: [original post](https://leetcode.com/problems/count-array-pairs-divisible-by-k/solutions/1785027/)_

```java
import java.util.*;

public class Solution2183_CountArrayPairsDivisibleByK {
    public long countPairs(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2183_CountArrayPairsDivisibleByKTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2183_count_array_pairs_divisible_by_k/java/Solution2183_CountArrayPairsDivisibleByKTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
