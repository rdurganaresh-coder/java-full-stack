<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1433 — Check If a String Can Break Another String

### *Strings · String, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1433** | 🟡 Medium | String, Greedy, Sorting | [`Solution1433_CheckIfAStringCanBreakAnotherString.java`](./Solution1433_CheckIfAStringCanBreakAnotherString.java) | [Open Problem](https://leetcode.com/problems/check-if-a-string-can-break-another-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings: `s1` and `s2` with the same size, check if some permutation of string `s1` can break some permutation of string `s2` or vice-versa. In other words `s2` can break `s1` or vice-versa.

A string `x` can break string `y` (both of size `n`) if `x[i] >= y[i]` (in alphabetical order) for all `i` between `0` and `n-1`.

**Example 1:**
    
    
    **Input:** s1 = "abc", s2 = "xya"
    **Output:** true
    **Explanation:** "ayx" is a permutation of s2="xya" which can break to string "abc" which is a permutation of s1="abc".
    

**Example 2:**
    
    
    **Input:** s1 = "abe", s2 = "acd"
    **Output:** false 
    **Explanation:** All permutations for s1="abe" are: "abe", "aeb", "bae", "bea", "eab" and "eba" and all permutation for s2="acd" are: "acd", "adc", "cad", "cda", "dac" and "dca". However, there is not any permutation from s1 which can break some permutation from s2 and vice-versa.
    

**Example 3:**
    
    
    **Input:** s1 = "leetcodee", s2 = "interview"
    **Output:** true
    

**Constraints:**

  * `s1.length == n`
  * `s2.length == n`
  * `1 <= n <= 10^5`
  * All strings consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1433_CheckIfAStringCanBreakAnotherString.java`](./Solution1433_CheckIfAStringCanBreakAnotherString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

There is no need to calculate the permutations because by sorting the two string you can start comparing the string one char at a time.

_Explanation source: [original post](https://leetcode.com/problems/check-if-a-string-can-break-another-string/solutions/623007/)_

```java
import java.util.*;

public class Solution1433_CheckIfAStringCanBreakAnotherString {
    public boolean checkIfCanBreak(String s1, String s2) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1433_CheckIfAStringCanBreakAnotherStringTest.java`](../../../../../../test/java/leetcode/strings/lc_1433_check_if_a_string_can_break_another_string/java/Solution1433_CheckIfAStringCanBreakAnotherStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
