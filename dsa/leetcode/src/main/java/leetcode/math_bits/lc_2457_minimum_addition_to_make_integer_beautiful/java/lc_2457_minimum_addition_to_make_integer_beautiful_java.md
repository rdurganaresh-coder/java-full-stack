<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2457 — Minimum Addition to Make Integer Beautiful

### *Bit Manipulation & Math · Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2457** | 🟡 Medium | Math, Greedy | [`Solution2457_MinimumAdditionToMakeIntegerBeautiful.java`](./Solution2457_MinimumAdditionToMakeIntegerBeautiful.java) | [Open Problem](https://leetcode.com/problems/minimum-addition-to-make-integer-beautiful/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two positive integers `n` and `target`.

An integer is considered **beautiful** if the sum of its digits is less than or equal to `target`.

Return the _minimum**non-negative** integer _`x` _such that_`n + x` _is beautiful_. The input will be generated such that it is always possible to make `n` beautiful.

**Example 1:**
    
    
    **Input:** n = 16, target = 6
    **Output:** 4
    **Explanation:** Initially n is 16 and its digit sum is 1 + 6 = 7. After adding 4, n becomes 20 and digit sum becomes 2 + 0 = 2. It can be shown that we can not make n beautiful with adding non-negative integer less than 4.
    

**Example 2:**
    
    
    **Input:** n = 467, target = 6
    **Output:** 33
    **Explanation:** Initially n is 467 and its digit sum is 4 + 6 + 7 = 17. After adding 33, n becomes 500 and digit sum becomes 5 + 0 + 0 = 5. It can be shown that we can not make n beautiful with adding non-negative integer less than 33.
    

**Example 3:**
    
    
    **Input:** n = 1, target = 1
    **Output:** 0
    **Explanation:** Initially n is 1 and its digit sum is 1, which is already smaller than or equal to target.
    

**Constraints:**

  * `1 <= n <= 10^12`
  * `1 <= target <= 150`
  * The input will be generated such that it is always possible to make `n` beautiful.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2457_MinimumAdditionToMakeIntegerBeautiful.java`](./Solution2457_MinimumAdditionToMakeIntegerBeautiful.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

While the current sum of digits is bigger than `target`,
we do `n = n // 10 + 1`
Take example of `n = 123456`, the process is
**123456** -> **12346**0 -> **1235**00 -> **124**000 -> **13**0000 -> **2**000000

We find the valid `n` with digits sum no bigger than `target`,
then we return the final value of `n` minus its original value `n0`.
<br>

**Complexity**

Time `O(lognlogn)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimum-addition-to-make-integer-beautiful/solutions/2758216/)_

```java
import java.util.*;

public class Solution2457_MinimumAdditionToMakeIntegerBeautiful {
    public long makeIntegerBeautiful(long n, int target) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2457_MinimumAdditionToMakeIntegerBeautifulTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2457_minimum_addition_to_make_integer_beautiful/java/Solution2457_MinimumAdditionToMakeIntegerBeautifulTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
