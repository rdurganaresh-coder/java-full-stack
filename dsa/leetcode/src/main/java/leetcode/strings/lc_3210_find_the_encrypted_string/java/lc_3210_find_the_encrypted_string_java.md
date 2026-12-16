<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3210 — Find the Encrypted String

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3210** | 🟢 Easy | String | [`Solution3210_FindTheEncryptedString.java`](./Solution3210_FindTheEncryptedString.java) | [Open Problem](https://leetcode.com/problems/find-the-encrypted-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and an integer `k`. Encrypt the string using the following algorithm:

  * For each character `c` in `s`, replace `c` with the `k^th` character after `c` in the string (in a cyclic manner).



Return the _encrypted string_.

**Example 1:**

**Input:** s = "dart", k = 3

**Output:** "tdar"

**Explanation:**

  * For `i = 0`, the 3^rd character after `'d'` is `'t'`.
  * For `i = 1`, the 3^rd character after `'a'` is `'d'`.
  * For `i = 2`, the 3^rd character after `'r'` is `'a'`.
  * For `i = 3`, the 3^rd character after `'t'` is `'r'`.



**Example 2:**

**Input:** s = "aaa", k = 1

**Output:** "aaa"

**Explanation:**

As all the characters are the same, the encrypted string will also be the same.

**Constraints:**

  * `1 <= s.length <= 100`
  * `1 <= k <= 10^4`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3210_FindTheEncryptedString.java`](./Solution3210_FindTheEncryptedString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

If you want explanation, please comment

**4 Lines (more readable)**

**1 Line**

_Explanation source: [original post](https://leetcode.com/problems/find-the-encrypted-string/solutions/5432068/)_

```java
import java.util.*;

public class Solution3210_FindTheEncryptedString {
    public String getEncryptedString(String s, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3210_FindTheEncryptedStringTest.java`](../../../../../../test/java/leetcode/strings/lc_3210_find_the_encrypted_string/java/Solution3210_FindTheEncryptedStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
