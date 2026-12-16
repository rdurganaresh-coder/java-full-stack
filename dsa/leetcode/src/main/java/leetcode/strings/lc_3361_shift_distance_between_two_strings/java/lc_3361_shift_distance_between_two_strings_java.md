<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3361 — Shift Distance Between Two Strings

### *Strings · Array, String, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3361** | 🟡 Medium | Array, String, Prefix Sum | [`Solution3361_ShiftDistanceBetweenTwoStrings.java`](./Solution3361_ShiftDistanceBetweenTwoStrings.java) | [Open Problem](https://leetcode.com/problems/shift-distance-between-two-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `s` and `t` of the same length, and two integer arrays `nextCost` and `previousCost`.

In one operation, you can pick any index `i` of `s`, and perform **either one** of the following actions:

  * Shift `s[i]` to the next letter in the alphabet. If `s[i] == 'z'`, you should replace it with `'a'`. This operation costs `nextCost[j]` where `j` is the index of `s[i]` in the alphabet.
  * Shift `s[i]` to the previous letter in the alphabet. If `s[i] == 'a'`, you should replace it with `'z'`. This operation costs `previousCost[j]` where `j` is the index of `s[i]` in the alphabet.



The **shift distance** is the **minimum** total cost of operations required to transform `s` into `t`.

Return the **shift distance** from `s` to `t`.

**Example 1:**

**Input:** s = "abab", t = "baba", nextCost = [100,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0], previousCost = [1,100,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]

**Output:** 2

**Explanation:**

  * We choose index `i = 0` and shift `s[0]` 25 times to the previous character for a total cost of 1.
  * We choose index `i = 1` and shift `s[1]` 25 times to the next character for a total cost of 0.
  * We choose index `i = 2` and shift `s[2]` 25 times to the previous character for a total cost of 1.
  * We choose index `i = 3` and shift `s[3]` 25 times to the next character for a total cost of 0.



**Example 2:**

**Input:** s = "leet", t = "code", nextCost = [1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1], previousCost = [1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1]

**Output:** 31

**Explanation:**

  * We choose index `i = 0` and shift `s[0]` 9 times to the previous character for a total cost of 9.
  * We choose index `i = 1` and shift `s[1]` 10 times to the next character for a total cost of 10.
  * We choose index `i = 2` and shift `s[2]` 1 time to the previous character for a total cost of 1.
  * We choose index `i = 3` and shift `s[3]` 11 times to the next character for a total cost of 11.



**Constraints:**

  * `1 <= s.length == t.length <= 10^5`
  * `s` and `t` consist only of lowercase English letters.
  * `nextCost.length == previousCost.length == 26`
  * `0 <= nextCost[i], previousCost[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3361_ShiftDistanceBetweenTwoStrings.java`](./Solution3361_ShiftDistanceBetweenTwoStrings.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<!-- # Intuition -->

**Approach**

1. Calculate the prefix and suffix cost.

2. Now for `0 <= i < n` : if `s[i] != t[i]` we have two cases:

- Case 1: `s[i] < t[i] `
---
    (s[i] = b, t[i] = f)
    Forward shifting = cost from b to e // --->
    Backward shifting = cost from b to a + cost from z to g // <---

- Case 2: `s[i] > t[i] `

---
    (s[i] = f, t[i] = b)
    Forward shifting = cost from f to z + a to a // --->
    Backward shifting = cost from f to c // <----

4. For forward shifting we use next Array and prev for backwards.

*Carefully analyze the direction and identify the pattern. Refer to the code for better understanding.*

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/shift-distance-between-two-strings/solutions/6075735/)_

```java
import java.util.*;

public class Solution3361_ShiftDistanceBetweenTwoStrings {
    public long shiftDistance(String s, String t, int[] nextCost, int[] previousCost) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3361_ShiftDistanceBetweenTwoStringsTest.java`](../../../../../../test/java/leetcode/strings/lc_3361_shift_distance_between_two_strings/java/Solution3361_ShiftDistanceBetweenTwoStringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
