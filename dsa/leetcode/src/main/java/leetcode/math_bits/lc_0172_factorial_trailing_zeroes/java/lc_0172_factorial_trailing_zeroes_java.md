<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #172 — Factorial Trailing Zeroes

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#172** | 🟡 Medium | Math | [`Solution0172_FactorialTrailingZeroes_Approach1.java`](./Solution0172_FactorialTrailingZeroes_Approach1.java) · [`Solution0172_FactorialTrailingZeroes_Approach2.java`](./Solution0172_FactorialTrailingZeroes_Approach2.java) | [Open Problem](https://leetcode.com/problems/factorial-trailing-zeroes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _the number of trailing zeroes in_`n!`.

Note that `n! = n * (n - 1) * (n - 2) * ... * 3 * 2 * 1`.

**Example 1:**
    
    
    **Input:** n = 3
    **Output:** 0
    **Explanation:** 3! = 6, no trailing zero.
    

**Example 2:**
    
    
    **Input:** n = 5
    **Output:** 1
    **Explanation:** 5! = 120, one trailing zero.
    

**Example 3:**
    
    
    **Input:** n = 0
    **Output:** 0
    

**Constraints:**

  * `0 <= n <= 10^4`



**Follow up:** Could you write a solution that works in logarithmic time complexity?

---

## ☕ Java Solutions

### 💡 Approach 1: ⌛3-LINES🍨| ✅SUPER SIMPLE SOLUTION🗝️| BEATS 💯 (C++/Java/Python/Javascript) — [`Solution0172_FactorialTrailingZeroes_Approach1.java`](./Solution0172_FactorialTrailingZeroes_Approach1.java)

#### 📝 Explanation

**Intuition**

Trailing zeroes in a number are created by factors of 10, which are the product of factors 2 and 5.
Since there are always more factors of 2 than 5 in \( n! \), the number of trailing zeroes is determined by the number of factors of 5.
To count the factors of 5, we divide \( n \) by powers of 5 and sum the results.

**Approach**

1. Initialize `res` to 0. This will store the count of trailing zeroes.
2. While \( n > 0 \):
   - Divide \( n \) by 5.
   - Add the result of the division to `res`.
3. Once \( n = 0 \), return the value of `res`.

**Complexity**

- **Time Complexity**: $$O(\log_5 n)$$, as \( n \) is divided by 5 in each step.
- **Space Complexity**: $$O(1)$$, as only a few variables (`res` and `n`) are used.

_Explanation source: [original post](https://leetcode.com/problems/factorial-trailing-zeroes/solutions/6272730/)_

```java
import java.util.*;

public class Solution0172_FactorialTrailingZeroes_Approach1 {
    public int trailingZeroes(int n) {
    int res = 0;
    while (n > 0) {
        n /= 5;
        res += n;
    }
    return res;
}}
```

### 💡 Approach 2: ✅ 🔥 BEATS 100% PROOF🔥|| 💡 CONCISE CODE ✅ || 🌟 JAVA || 🧑‍💻 BEGINNER FREINDLY — [`Solution0172_FactorialTrailingZeroes_Approach2.java`](./Solution0172_FactorialTrailingZeroes_Approach2.java)

#### 📝 Explanation

**📝 Proof**

---

---

**💡 Intuition**

---
<!-- Describe your first thoughts on how to solve this problem. -->
**Trailing zeroes in a factorial result from multiplying factors of `10`, which are produced by pairing `2s` and `5s` in its prime factorization. Since there are always more `2s` than `5s` in a factorial, the number of trailing zeroes is determined by the number of `5s` in the factorization.**

**🧠 Approach**

---
<!-- Describe your approach to solving the problem. -->
**1. Count Factors of `5`**

- Divide `n` by `5`, `5^2`, `5^3`, and so on, adding the result to a counter.
- Each division counts how many multiples of `5`, `25`, `125`, etc. contribute additional factors of `5`.
**2. Stop Condition**

- Stop when `n` becomes `0` during successive divisions by `5`.

---

**🌟 Complexity**

---
**1. Time complexity**

<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- $$O(log5 n)$$, since `n` is divided by `5` repeatedly.

---
**2. Space complexity**

<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- $$O(1)$$, as only a counter is used.

---

**🏷️ Concept of Tags Used**

---
**1. Mathematics**

- Efficient computation by analyzing the prime factorization of factorials.
**2. Loops**

- Iteratively divide `n` by `5` to count factors of `5`.

---

**📒 Code**

---

---

---

_Explanation source: [original post](https://leetcode.com/problems/factorial-trailing-zeroes/solutions/6169113/)_

```java
import java.util.*;

public class Solution0172_FactorialTrailingZeroes_Approach2 {
    public int trailingZeroes(int n) {
        int cnt = 0;

        while (n > 0) {
            n /= 5;
            cnt += n;
        }

        return cnt;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0172_FactorialTrailingZeroes_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0172_factorial_trailing_zeroes/java/Solution0172_FactorialTrailingZeroes_Approach1Test.java)
- [`Solution0172_FactorialTrailingZeroes_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0172_factorial_trailing_zeroes/java/Solution0172_FactorialTrailingZeroes_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
