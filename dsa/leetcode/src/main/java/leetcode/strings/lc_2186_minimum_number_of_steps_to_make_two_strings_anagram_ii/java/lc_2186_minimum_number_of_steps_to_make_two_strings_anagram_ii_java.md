<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2186 — Minimum Number of Steps to Make Two Strings Anagram II

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2186** | 🟡 Medium | Hash Table, String, Counting | [`Solution2186_MinimumNumberOfStepsToMakeTwoStringsAnagramIi.java`](./Solution2186_MinimumNumberOfStepsToMakeTwoStringsAnagramIi.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-steps-to-make-two-strings-anagram-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `s` and `t`. In one step, you can append **any character** to either `s` or `t`.

Return _the minimum number of steps to make_`s` _and_`t` _**anagrams** of each other._

An **anagram** of a string is a string that contains the same characters with a different (or the same) ordering.

**Example 1:**
    
    
    **Input:** s = "**_lee_** tco _**de**_ ", t = "co _**a**_ t _**s**_ "
    **Output:** 7
    **Explanation:** 
    - In 2 steps, we can append the letters in "as" onto s = "leetcode", forming s = "leetcode** _as_** ".
    - In 5 steps, we can append the letters in "leede" onto t = "coats", forming t = "coats _**leede**_ ".
    "leetcodeas" and "coatsleede" are now anagrams of each other.
    We used a total of 2 + 5 = 7 steps.
    It can be shown that there is no way to make them anagrams of each other with less than 7 steps.
    

**Example 2:**
    
    
    **Input:** s = "night", t = "thing"
    **Output:** 0
    **Explanation:** The given strings are already anagrams of each other. Thus, we do not need any further steps.
    

**Constraints:**

  * `1 <= s.length, t.length <= 2 * 10^5`
  * `s` and `t` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2186_MinimumNumberOfStepsToMakeTwoStringsAnagramIi.java`](./Solution2186_MinimumNumberOfStepsToMakeTwoStringsAnagramIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

* Count the number of characters in each string
* Compare the counts for each character
* If the counts of the characters don\'t match, add the difference of the counts to answer

Time complexity: `O(len(s) + (len(t))`

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-steps-to-make-two-strings-anagram-ii/solutions/1802438/)_

```java
import java.util.*;

public class Solution2186_MinimumNumberOfStepsToMakeTwoStringsAnagramIi {
    public int minSteps(String s, String t) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2186_MinimumNumberOfStepsToMakeTwoStringsAnagramIiTest.java`](../../../../../../test/java/leetcode/strings/lc_2186_minimum_number_of_steps_to_make_two_strings_anagram_ii/java/Solution2186_MinimumNumberOfStepsToMakeTwoStringsAnagramIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
