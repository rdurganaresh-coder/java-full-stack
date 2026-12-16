<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #65 — Valid Number

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#65** | 🔴 Hard | String | [`Solution0065_ValidNumber.java`](./Solution0065_ValidNumber.java) | [Open Problem](https://leetcode.com/problems/valid-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return whether `s` is a **valid number**.  
  
For example, all the following are valid numbers: `"2", "0089", "-0.1", "+3.14", "4.", "-.9", "2e10", "-90E3", "3e+7", "+6e-1", "53.5e93", "-123.456e789"`, while the following are not valid numbers: `"abc", "1a", "1e", "e3", "99e2.5", "--6", "-+3", "95a54e53"`.

Formally, a **valid number** is defined using one of the following definitions:

  1. An **integer number** followed by an **optional exponent**.
  2. A **decimal number** followed by an **optional exponent**.



An **integer number** is defined with an **optional sign** `'-'` or `'+'` followed by **digits**.

A **decimal number** is defined with an **optional sign** `'-'` or `'+'` followed by one of the following definitions:

  1. **Digits** followed by a **dot** `'.'`.
  2. **Digits** followed by a **dot** `'.'` followed by **digits**.
  3. A **dot** `'.'` followed by **digits**.



An **exponent** is defined with an **exponent notation** `'e'` or `'E'` followed by an **integer number**.

The **digits** are defined as one or more digits.

**Example 1:**

**Input:** s = "0"

**Output:** true

**Example 2:**

**Input:** s = "e"

**Output:** false

**Example 3:**

**Input:** s = "."

**Output:** false

**Constraints:**

  * `1 <= s.length <= 20`
  * `s` consists of only English letters (both uppercase and lowercase), digits (`0-9`), plus `'+'`, minus `'-'`, or dot `'.'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Best Solution for Arrays, String 🚀 in C++, Python and Java || 100% working — [`Solution0065_ValidNumber.java`](./Solution0065_ValidNumber.java)

#### 📝 Explanation

**Intuition 🤔**

We need to check if a given **string** represents a **valid number**! 🔢
It can have digits, `+`, `-`, `.`, and `e/E` for scientific notation. 🧪

**Approach 🚀**

- Track if we've seen a **dot (`.`)** ✅
- Track if we've seen an **'e' or 'E'** ✅
- Ensure correct placements of **signs (+/-)** ✅
- Ensure there are **valid digits** before and after `e/E` ✅

**Complexity ⏳**

- **Time Complexity:** $$O(n)$$ ✅
- **Space Complexity:** $$O(1)$$ ✅

**Connect with me on LinkedIn for more insights! 🌟 Link in bio**

_Explanation source: [original post](https://leetcode.com/problems/valid-number/solutions/6356788/)_

```java
import java.util.*;

public class Solution0065_ValidNumber {
    public boolean isNumber(String s) {
        boolean isdot = false, ise = false, nums = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) nums = true;
            else if (c == '+' || c == '-') {
                if (i > 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') return false;
            } 
            else if (c == 'e' || c == 'E') {
                if (ise || !nums) return false;
                ise = true;
                nums = false;
            } 
            else if (c == '.') {
                if (isdot || ise) return false;
                isdot = true;
            } 
            else return false;
        }
        return nums;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0065_ValidNumberTest.java`](../../../../../../test/java/leetcode/strings/lc_0065_valid_number/java/Solution0065_ValidNumberTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
