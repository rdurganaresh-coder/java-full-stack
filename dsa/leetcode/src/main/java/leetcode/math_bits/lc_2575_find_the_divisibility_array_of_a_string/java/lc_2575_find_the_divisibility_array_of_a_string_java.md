<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2575 — Find the Divisibility Array of a String

### *Bit Manipulation & Math · Array, Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2575** | 🟡 Medium | Array, Math, String | [`Solution2575_FindTheDivisibilityArrayOfAString.java`](./Solution2575_FindTheDivisibilityArrayOfAString.java) | [Open Problem](https://leetcode.com/problems/find-the-divisibility-array-of-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `word` of length `n` consisting of digits, and a positive integer `m`.

The **divisibility array** `div` of `word` is an integer array of length `n` such that:

  * `div[i] = 1` if the **numeric value** of `word[0,...,i]` is divisible by `m`, or
  * `div[i] = 0` otherwise.



Return _the divisibility array of_ __`word`.

**Example 1:**
    
    
    **Input:** word = "998244353", m = 3
    **Output:** [1,1,0,0,0,1,1,0,0]
    **Explanation:** There are only 4 prefixes that are divisible by 3: "9", "99", "998244", and "9982443".
    

**Example 2:**
    
    
    **Input:** word = "1010", m = 10
    **Output:** [0,1,0,1]
    **Explanation:** There are only 2 prefixes that are divisible by 10: "10", and "1010".
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `word.length == n`
  * `word` consists of digits from `0` to `9`
  * `1 <= m <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2575_FindTheDivisibilityArrayOfAString.java`](./Solution2575_FindTheDivisibilityArrayOfAString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please UPVOTE\uD83D\uDE0A**

**Python3**

**C++**

**Java**

_Explanation source: [original post](https://leetcode.com/problems/find-the-divisibility-array-of-a-string/solutions/3230830/)_

```java
import java.util.*;

public class Solution2575_FindTheDivisibilityArrayOfAString {
    public int[] divisibilityArray(String word, int m) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2575_FindTheDivisibilityArrayOfAStringTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2575_find_the_divisibility_array_of_a_string/java/Solution2575_FindTheDivisibilityArrayOfAStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
