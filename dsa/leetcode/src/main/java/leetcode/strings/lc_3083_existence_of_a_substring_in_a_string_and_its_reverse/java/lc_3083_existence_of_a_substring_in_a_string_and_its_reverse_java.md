<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3083 — Existence of a Substring in a String and Its Reverse

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3083** | 🟢 Easy | Hash Table, String | [`Solution3083_ExistenceOfASubstringInAStringAndItsReverse.java`](./Solution3083_ExistenceOfASubstringInAStringAndItsReverse.java) | [Open Problem](https://leetcode.com/problems/existence-of-a-substring-in-a-string-and-its-reverse/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a**** string `s`, find any substring of length `2` which is also present in the reverse of `s`.

Return `true` _if such a substring exists, and_`false` _otherwise._

**Example 1:**

**Input:** s = "leetcode"

**Output:** true

**Explanation:** Substring `"ee"` is of length `2` which is also present in `reverse(s) == "edocteel"`.

**Example 2:**

**Input:** s = "abcba"

**Output:** true

**Explanation:** All of the substrings of length `2` `"ab"`, `"bc"`, `"cb"`, `"ba"` are also present in `reverse(s) == "abcba"`.

**Example 3:**

**Input:** s = "abcd"

**Output:** false

**Explanation:** There is no substring of length `2` in `s`, which is also present in the reverse of `s`.

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3083_ExistenceOfASubstringInAStringAndItsReverse.java`](./Solution3083_ExistenceOfASubstringInAStringAndItsReverse.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity: $$O(n^2)$$

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/existence-of-a-substring-in-a-string-and-its-reverse/solutions/4886173/)_

```java
import java.util.*;

public class Solution3083_ExistenceOfASubstringInAStringAndItsReverse {
    public boolean isSubstringPresent(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3083_ExistenceOfASubstringInAStringAndItsReverseTest.java`](../../../../../../test/java/leetcode/strings/lc_3083_existence_of_a_substring_in_a_string_and_its_reverse/java/Solution3083_ExistenceOfASubstringInAStringAndItsReverseTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
