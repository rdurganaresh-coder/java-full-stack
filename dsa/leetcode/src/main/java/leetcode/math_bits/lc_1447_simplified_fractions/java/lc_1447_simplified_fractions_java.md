<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1447 — Simplified Fractions

### *Bit Manipulation & Math · Math, String, Number Theory, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1447** | 🟡 Medium | Math, String, Number Theory, Euclidean Algorithm, Greatest Common Divisor | [`Solution1447_SimplifiedFractions.java`](./Solution1447_SimplifiedFractions.java) | [Open Problem](https://leetcode.com/problems/simplified-fractions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _a list of all**simplified** fractions between _`0` _and_`1` _(exclusive) such that the denominator is less-than-or-equal-to_`n`. You can return the answer in **any order**.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** ["1/2"]
    **Explanation:** "1/2" is the only unique fraction with a denominator less-than-or-equal-to 2.
    

**Example 2:**
    
    
    **Input:** n = 3
    **Output:** ["1/2","1/3","2/3"]
    

**Example 3:**
    
    
    **Input:** n = 4
    **Output:** ["1/2","1/3","1/4","2/3","3/4"]
    **Explanation:** "2/4" is not a simplified fraction because it can be simplified to "1/2".
    

**Constraints:**

  * `1 <= n <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1447_SimplifiedFractions.java`](./Solution1447_SimplifiedFractions.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. Calculate for every pair of (i, j) where 1 <= j <= n &&  1 <= i < j
2. check if the double quotient is in set
3. add if not present

_Explanation source: [original post](https://leetcode.com/problems/simplified-fractions/solutions/635889/)_

```java
import java.util.*;

public class Solution1447_SimplifiedFractions {
    public List<String> simplifiedFractions(int n) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1447_SimplifiedFractionsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1447_simplified_fractions/java/Solution1447_SimplifiedFractionsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
