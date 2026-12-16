<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1309 — Decrypt String from Alphabet to Integer Mapping

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1309** | 🟢 Easy | String | [`Solution1309_DecryptStringFromAlphabetToIntegerMapping.java`](./Solution1309_DecryptStringFromAlphabetToIntegerMapping.java) | [Open Problem](https://leetcode.com/problems/decrypt-string-from-alphabet-to-integer-mapping/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` formed by digits and `'#'`. We want to map `s` to English lowercase characters as follows:

  * Characters (`'a'` to `'i'`) are represented by (`'1'` to `'9'`) respectively.
  * Characters (`'j'` to `'z'`) are represented by (`'10#'` to `'26#'`) respectively.



Return _the string formed after mapping_.

The test cases are generated so that a unique mapping will always exist.

**Example 1:**
    
    
    **Input:** s = "10#11#12"
    **Output:** "jkab"
    **Explanation:** "j" -> "10#" , "k" -> "11#" , "a" -> "1" , "b" -> "2".
    

**Example 2:**
    
    
    **Input:** s = "1326#"
    **Output:** "acz"
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists of digits and the `'#'` letter.
  * `s` will be a valid string such that mapping is always possible.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1309_DecryptStringFromAlphabetToIntegerMapping.java`](./Solution1309_DecryptStringFromAlphabetToIntegerMapping.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The given problem asks us to convert **a string representation of numbers** into their **corresponding alphabetic representation**. We need to handle both single-digit numbers (1-9) and two-digit numbers (10-26) denoted by \'#\'. We can iterate through the input string from **right to left**, processing each character and converting it to its alphabetic representation.

**Approach**

1. Initialize a StringBuilder `sb` to store the result.
2. Iterate through the characters of the input string `s` from right to left.
3. For each character:
    - If it is `\'#\'`, convert the two preceding characters to a two-digit number and decrement the iterator i by 2.
    - If it is a digit (1-9), convert it to its corresponding numeric value.
    - Append the alphabetic representation of the number to `sb` by adding 96 (representing \'a\'-\'z\') to the number.
4. Reverse the contents of `sb` and convert it to a string using the `toString()` method.
5. Return the resulting string.

**Complexity**

- Time complexity:
The time complexity of this solution is **O(N)**, where N is the length of the input string s. We iterate through each character once.

- Space complexity:
The space complexity is **O(N)**, where N is the length of the input string s. This is due to the `StringBuilder` sb used to store the result, which can have a maximum length of N.

_Explanation source: [original post](https://leetcode.com/problems/decrypt-string-from-alphabet-to-integer-mapping/solutions/3663734/)_

```java
import java.util.*;

public class Solution1309_DecryptStringFromAlphabetToIntegerMapping {
    public String freqAlphabets(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1309_DecryptStringFromAlphabetToIntegerMappingTest.java`](../../../../../../test/java/leetcode/strings/lc_1309_decrypt_string_from_alphabet_to_integer_mapping/java/Solution1309_DecryptStringFromAlphabetToIntegerMappingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
