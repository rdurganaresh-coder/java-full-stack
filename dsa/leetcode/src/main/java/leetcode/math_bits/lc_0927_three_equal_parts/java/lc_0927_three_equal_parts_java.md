<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #927 — Three Equal Parts

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#927** | 🔴 Hard | Array, Math | [`Solution0927_ThreeEqualParts.java`](./Solution0927_ThreeEqualParts.java) | [Open Problem](https://leetcode.com/problems/three-equal-parts/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `arr` which consists of only zeros and ones, divide the array into **three non-empty parts** such that all of these parts represent the same binary value.

If it is possible, return any `[i, j]` with `i + 1 < j`, such that:

  * `arr[0], arr[1], ..., arr[i]` is the first part,
  * `arr[i + 1], arr[i + 2], ..., arr[j - 1]` is the second part, and
  * `arr[j], arr[j + 1], ..., arr[arr.length - 1]` is the third part.
  * All three parts have equal binary values.



If it is not possible, return `[-1, -1]`.

Note that the entire part is used when considering what binary value it represents. For example, `[1,1,0]` represents `6` in decimal, not `3`. Also, leading zeros **are allowed** , so `[0,1,1]` and `[1,1]` represent the same value.

**Example 1:**
    
    
    **Input:** arr = [1,0,1,0,1]
    **Output:** [0,3]
    

**Example 2:**
    
    
    **Input:** arr = [1,1,0,1,1]
    **Output:** [-1,-1]
    

**Example 3:**
    
    
    **Input:** arr = [1,1,0,0,1]
    **Output:** [0,2]
    

**Constraints:**

  * `3 <= arr.length <= 3 * 10^4`
  * `arr[i]` is `0` or `1`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0927_ThreeEqualParts.java`](./Solution0927_ThreeEqualParts.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Key obseration is that three parts must have same number and pattern of 1s except the leading part.  My idea is to:

1. count how many ones  (if num%3!=0 return [-1,-1])
2. search from right side to left, until we found num/3 1s.  This index is not final answer, but it defines patten of 1s
3. from feft, ignore leading 0s, and then match the pattern found in step 2, to get the first EndIndex
4. do another matching to found second EndIndex

_Explanation source: [original post](https://leetcode.com/problems/three-equal-parts/solutions/223886/)_

```java
import java.util.*;

public class Solution0927_ThreeEqualParts {
    public int[] threeEqualParts(int[] arr) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0927_ThreeEqualPartsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0927_three_equal_parts/java/Solution0927_ThreeEqualPartsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
