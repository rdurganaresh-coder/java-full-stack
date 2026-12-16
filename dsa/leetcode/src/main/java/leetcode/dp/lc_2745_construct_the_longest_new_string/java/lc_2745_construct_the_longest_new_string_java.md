<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2745 — Construct the Longest New String

### *Dynamic Programming · Math, Dynamic Programming, Greedy, Brainteaser*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2745** | 🟡 Medium | Math, Dynamic Programming, Greedy, Brainteaser | [`Solution2745_ConstructTheLongestNewString.java`](./Solution2745_ConstructTheLongestNewString.java) | [Open Problem](https://leetcode.com/problems/construct-the-longest-new-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given three integers `x`, `y`, and `z`.

You have `x` strings equal to `"AA"`, `y` strings equal to `"BB"`, and `z` strings equal to `"AB"`. You want to choose some (possibly all or none) of these strings and concatenate them in some order to form a new string. This new string must not contain `"AAA"` or `"BBB"` as a substring.

Return _the maximum possible length of the new string_.

A **substring** is a contiguous **non-empty** sequence of characters within a string.

**Example 1:**
    
    
    **Input:** x = 2, y = 5, z = 1
    **Output:** 12
    **Explanation:** We can concatenate the strings "BB", "AA", "BB", "AA", "BB", and "AB" in that order. Then, our new string is "BBAABBAABBAB". 
    That string has length 12, and we can show that it is impossible to construct a string of longer length.
    

**Example 2:**
    
    
    **Input:** x = 3, y = 2, z = 2
    **Output:** 14
    **Explanation:** We can concatenate the strings "AB", "AB", "AA", "BB", "AA", "BB", and "AA" in that order. Then, our new string is "ABABAABBAABBAA". 
    That string has length 14, and we can show that it is impossible to construct a string of longer length.
    

**Constraints:**

  * `1 <= x, y, z <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2745_ConstructTheLongestNewString.java`](./Solution2745_ConstructTheLongestNewString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intution**

1. There is no requirement to match strings of the "AB" type with any specific string. These strings can be placed anywhere within the overall string as "ABABABAB.." .Hence we take all z type of strings
2. Combine "AA" and "BB" strings as "AABB" pairs.Thus,for the total length,  we choose the minimum number of occurrences between the two patterns and multiply it by 4, as the resulting composite string will have the pattern "AABB".
3. If there are remaining "AA" or "BB" strings, append a single occurrence at the end of the string. For example, with x=2, y=1, and z=0, the resulting string would be "AABBA".

**C++**

**Java code**

**Python Code**

_Explanation source: [original post](https://leetcode.com/problems/construct-the-longest-new-string/solutions/3677601/)_

```java
import java.util.*;

public class Solution2745_ConstructTheLongestNewString {
    public int longestString(int x, int y, int z) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2745_ConstructTheLongestNewStringTest.java`](../../../../../../test/java/leetcode/dp/lc_2745_construct_the_longest_new_string/java/Solution2745_ConstructTheLongestNewStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
