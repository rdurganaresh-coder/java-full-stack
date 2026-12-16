<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2844 — Minimum Operations to Make a Special Number

### *Bit Manipulation & Math · Math, String, Greedy, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2844** | 🟡 Medium | Math, String, Greedy, Enumeration | [`Solution2844_MinimumOperationsToMakeASpecialNumber.java`](./Solution2844_MinimumOperationsToMakeASpecialNumber.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-a-special-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `num` representing a non-negative integer.

In one operation, you can pick any digit of `num` and delete it. Note that if you delete all the digits of `num`, `num` becomes `0`.

Return _the**minimum number of operations** required to make_ `num` _special_.

An integer `x` is considered **special** if it is divisible by `25`.

**Example 1:**
    
    
    **Input:** num = "2245047"
    **Output:** 2
    **Explanation:** Delete digits num[5] and num[6]. The resulting number is "22450" which is special since it is divisible by 25.
    It can be shown that 2 is the minimum number of operations required to get a special number.

**Example 2:**
    
    
    **Input:** num = "2908305"
    **Output:** 3
    **Explanation:** Delete digits num[3], num[4], and num[6]. The resulting number is "2900" which is special since it is divisible by 25.
    It can be shown that 3 is the minimum number of operations required to get a special number.

**Example 3:**
    
    
    **Input:** num = "10"
    **Output:** 1
    **Explanation:** Delete digit num[0]. The resulting number is "0" which is special since it is divisible by 25.
    It can be shown that 1 is the minimum number of operations required to get a special number.
    
    

**Constraints:**

  * `1 <= num.length <= 100`
  * `num` only consists of digits `'0'` through `'9'`.
  * `num` does not contain any leading zeros.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2844_MinimumOperationsToMakeASpecialNumber.java`](./Solution2844_MinimumOperationsToMakeASpecialNumber.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach 1 with O(N*N) complexity**

- Last two digit should be divisible by 25
- So we should check for combination of each two index to get a multiple of 25
- Once found we simply evaluate how many digits to be removed to get that combination at the end of the num.

**C++**

**Java**

**Approach 2 with O(N) complexity**

- We need to only iterate two times, one with end char as \'0\' and once with end char as \'5\' and thats it. Take the min of each case.

**C++**

**Java**

If you find above solution difficult to understand, then check [this solution](https://leetcode.com/problems/minimum-operations-to-make-a-special-number/solutions/3994993/try-to-turn-last-two-digits-into-00-25-50-75/) with simple code but doing the same thing what I have done here.

---

<b> Here is an article of my last interview experience - A Journey to FAANG Company, I recomand you to go through this to know which all resources I have used & how I cracked interview at Amazon:
https://leetcode.com/discuss/interview-experience/3171859/Journey-to-a-FAANG-Company-Amazon-or-SDE2-(L5)-or-Bangalore-or-Oct-2022-Accepted

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-a-special-number/solutions/3994916/)_

```java
import java.util.*;

public class Solution2844_MinimumOperationsToMakeASpecialNumber {
    public int minimumOperations(String num) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2844_MinimumOperationsToMakeASpecialNumberTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2844_minimum_operations_to_make_a_special_number/java/Solution2844_MinimumOperationsToMakeASpecialNumberTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
