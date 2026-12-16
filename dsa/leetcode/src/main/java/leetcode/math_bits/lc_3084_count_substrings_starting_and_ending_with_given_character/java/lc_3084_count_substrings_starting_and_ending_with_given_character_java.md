<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3084 — Count Substrings Starting and Ending with Given Character

### *Bit Manipulation & Math · Math, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3084** | 🟡 Medium | Math, String, Counting | [`Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter.java`](./Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter.java) | [Open Problem](https://leetcode.com/problems/count-substrings-starting-and-ending-with-given-character/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and a character `c`. Return _the total number of substrings of _`s` _that start and end with_`c` _._

**Example 1:**

**Input:** s = "abada", c = "a"

**Output:** 6

**Explanation:** Substrings starting and ending with `"a"` are: `"**_a_** bada"`, `"_**aba**_ da"`, `"_**abada**_ "`, `"ab _**a**_ da"`, `"ab _**ada**_ "`, `"abad _**a**_ "`.

**Example 2:**

**Input:** s = "zzz", c = "z"

**Output:** 6

**Explanation:** There are a total of `6` substrings in `s` and all start and end with `"z"`.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` and `c` consist only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter.java`](./Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-starting-and-ending-with-given-character/solutions/4886189/)_

```java
import java.util.*;

public class Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter {
    public long countSubstrings(String s, char c) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3084_CountSubstringsStartingAndEndingWithGivenCharacterTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3084_count_substrings_starting_and_ending_with_given_character/java/Solution3084_CountSubstringsStartingAndEndingWithGivenCharacterTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
