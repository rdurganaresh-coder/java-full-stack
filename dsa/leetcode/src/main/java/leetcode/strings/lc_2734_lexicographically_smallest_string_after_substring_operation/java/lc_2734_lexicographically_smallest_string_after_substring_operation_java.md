<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2734 — Lexicographically Smallest String After Substring Operation

### *Strings · String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2734** | 🟡 Medium | String, Greedy | [`Solution2734_LexicographicallySmallestStringAfterSubstringOperation.java`](./Solution2734_LexicographicallySmallestStringAfterSubstringOperation.java) | [Open Problem](https://leetcode.com/problems/lexicographically-smallest-string-after-substring-operation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` consisting of lowercase English letters. Perform the following operation:

  * Select any non-empty substring then replace every letter of the substring with the preceding letter of the English alphabet. For example, 'b' is converted to 'a', and 'a' is converted to 'z'.



Return the **lexicographically smallest** string **after performing the operation**.

**Example 1:**

**Input:** s = "cbabc"

**Output:** "baabc"

**Explanation:**

Perform the operation on the substring starting at index 0, and ending at index 1 inclusive.

**Example 2:**

**Input:** s = "aa"

**Output:** "az"

**Explanation:**

Perform the operation on the last letter.

**Example 3:**

**Input:** s = "acbbc"

**Output:** "abaab"

**Explanation:**

Perform the operation on the substring starting at index 1, and ending at index 4 inclusive.

**Example 4:**

**Input:** s = "leetcode"

**Output:** "kddsbncd"

**Explanation:**

Perform the operation on the entire string.

**Constraints:**

  * `1 <= s.length <= 3 * 10^5`
  * `s` consists of lowercase English letters

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2734_LexicographicallySmallestStringAfterSubstringOperation.java`](./Solution2734_LexicographicallySmallestStringAfterSubstringOperation.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

1. `a` in prefix is good, skip all `a` in the beginning.
2. If all characters are `a`, change the last char to `z`.
3. From the first char not `a`, decrese them, until next `a`.

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-string-after-substring-operation/solutions/3623911/)_

```java
import java.util.*;

public class Solution2734_LexicographicallySmallestStringAfterSubstringOperation {
    public String smallestString(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2734_LexicographicallySmallestStringAfterSubstringOperationTest.java`](../../../../../../test/java/leetcode/strings/lc_2734_lexicographically_smallest_string_after_substring_operation/java/Solution2734_LexicographicallySmallestStringAfterSubstringOperationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
