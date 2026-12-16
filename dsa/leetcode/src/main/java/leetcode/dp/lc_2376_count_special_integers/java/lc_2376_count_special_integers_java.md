<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2376 — Count Special Integers

### *Dynamic Programming · Math, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2376** | 🔴 Hard | Math, Dynamic Programming | [`Solution2376_CountSpecialIntegers.java`](./Solution2376_CountSpecialIntegers.java) | [Open Problem](https://leetcode.com/problems/count-special-integers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We call a positive integer **special** if all of its digits are **distinct**.

Given a **positive** integer `n`, return _the number of special integers that belong to the interval_`[1, n]`.

**Example 1:**
    
    
    **Input:** n = 20
    **Output:** 19
    **Explanation:** All the integers from 1 to 20, except 11, are special. Thus, there are 19 special integers.
    

**Example 2:**
    
    
    **Input:** n = 5
    **Output:** 5
    **Explanation:** All the integers from 1 to 5 are special.
    

**Example 3:**
    
    
    **Input:** n = 135
    **Output:** 110
    **Explanation:** There are 110 integers from 1 to 135 that are special.
    Some of the integers that are not special are: 22, 114, and 131.

**Constraints:**

  * `1 <= n <= 2 * 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2376_CountSpecialIntegers.java`](./Solution2376_CountSpecialIntegers.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Copied solution from [1012. Numbers With Repeated Digits](https://leetcode.com/problems/numbers-with-repeated-digits/discuss/256725/JavaPython-Count-the-Number-Without-Repeated-Digit)
<br>

**Explanation**

1. Transform `N + 1` to arrayList
2. Count the number with digits < n
3. Count the number with same prefix

For example,
if `N = 8765`, `L = [8,7,6,6]`,
the number without repeated digit can the the following format:
`XXX`
`XX`
`X`
`1XXX ~ 7XXX`
`80XX ~ 86XX`
`870X ~ 875X`
`8760 ~ 8765`

**Complexity**

The permutations `A(m,n)` can improved to `O(1)`.
We count digit by digit, so
Time is `O(logN * 10)`
Space is `O(logN)`
<br>

**Java:**

**Python3**

_Explanation source: [original post](https://leetcode.com/problems/count-special-integers/solutions/2425271/)_

```java
import java.util.*;

public class Solution2376_CountSpecialIntegers {
    public int countSpecialNumbers(int n) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2376_CountSpecialIntegersTest.java`](../../../../../../test/java/leetcode/dp/lc_2376_count_special_integers/java/Solution2376_CountSpecialIntegersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
