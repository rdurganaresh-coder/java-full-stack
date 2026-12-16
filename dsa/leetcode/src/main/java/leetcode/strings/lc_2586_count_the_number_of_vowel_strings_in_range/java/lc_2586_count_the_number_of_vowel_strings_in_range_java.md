<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2586 — Count the Number of Vowel Strings in Range

### *Strings · Array, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2586** | 🟢 Easy | Array, String, Counting | [`Solution2586_CountTheNumberOfVowelStringsInRange.java`](./Solution2586_CountTheNumberOfVowelStringsInRange.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-vowel-strings-in-range/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of string `words` and two integers `left` and `right`.

A string is called a **vowel string** if it starts with a vowel character and ends with a vowel character where vowel characters are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`.

Return _the number of vowel strings_`words[i]`_where_`i` _belongs to the inclusive range_`[left, right]`.

**Example 1:**
    
    
    **Input:** words = ["are","amy","u"], left = 0, right = 2
    **Output:** 2
    **Explanation:** 
    - "are" is a vowel string because it starts with 'a' and ends with 'e'.
    - "amy" is not a vowel string because it does not end with a vowel.
    - "u" is a vowel string because it starts with 'u' and ends with 'u'.
    The number of vowel strings in the mentioned range is 2.
    

**Example 2:**
    
    
    **Input:** words = ["hey","aeo","mu","ooo","artro"], left = 1, right = 4
    **Output:** 3
    **Explanation:** 
    - "aeo" is a vowel string because it starts with 'a' and ends with 'o'.
    - "mu" is not a vowel string because it does not start with a vowel.
    - "ooo" is a vowel string because it starts with 'o' and ends with 'o'.
    - "artro" is a vowel string because it starts with 'a' and ends with 'o'.
    The number of vowel strings in the mentioned range is 3.
    

**Constraints:**

  * `1 <= words.length <= 1000`
  * `1 <= words[i].length <= 10`
  * `words[i]` consists of only lowercase English letters.
  * `0 <= left <= right < words.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2586_CountTheNumberOfVowelStringsInRange.java`](./Solution2586_CountTheNumberOfVowelStringsInRange.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity: $$O(n)$$ where left <= n <= right

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-vowel-strings-in-range/solutions/3286245/)_

```java
import java.util.*;

public class Solution2586_CountTheNumberOfVowelStringsInRange {
    public int vowelStrings(String[] words, int left, int right) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2586_CountTheNumberOfVowelStringsInRangeTest.java`](../../../../../../test/java/leetcode/strings/lc_2586_count_the_number_of_vowel_strings_in_range/java/Solution2586_CountTheNumberOfVowelStringsInRangeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
