<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1416 — Restore The Array

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1416** | 🔴 Hard | String, Dynamic Programming | [`Solution1416_RestoreTheArray.java`](./Solution1416_RestoreTheArray.java) | [Open Problem](https://leetcode.com/problems/restore-the-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A program was supposed to print an array of integers. The program forgot to print whitespaces and the array is printed as a string of digits `s` and all we know is that all integers in the array were in the range `[1, k]` and there are no leading zeros in the array.

Given the string `s` and the integer `k`, return _the number of the possible arrays that can be printed as_`s` _using the mentioned program_. Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** s = "1000", k = 10000
    **Output:** 1
    **Explanation:** The only possible array is [1000]
    

**Example 2:**
    
    
    **Input:** s = "1000", k = 10
    **Output:** 0
    **Explanation:** There cannot be an array that was printed this way and has all integer >= 1 and <= 10.
    

**Example 3:**
    
    
    **Input:** s = "1317", k = 2000
    **Output:** 8
    **Explanation:** Possible arrays are [1317],[131,7],[13,17],[1,317],[13,1,7],[1,31,7],[1,3,17],[1,3,1,7]
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of only digits and does not contain leading zeros.
  * `1 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1416_RestoreTheArray.java`](./Solution1416_RestoreTheArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Video Solution (`Aryan Mittal`) - Link in LeetCode Profile**

`Restore The Array` by `Aryan Mittal`

**Approach & Intution**

_Explanation source: [original post](https://leetcode.com/problems/restore-the-array/solutions/3445455/)_

```java
import java.util.*;

public class Solution1416_RestoreTheArray {
    public int numberOfArrays(String s, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1416_RestoreTheArrayTest.java`](../../../../../../test/java/leetcode/dp/lc_1416_restore_the_array/java/Solution1416_RestoreTheArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
