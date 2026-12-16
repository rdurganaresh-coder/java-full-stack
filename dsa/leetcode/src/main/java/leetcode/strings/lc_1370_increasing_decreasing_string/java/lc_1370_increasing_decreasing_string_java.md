<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1370 — Increasing Decreasing String

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1370** | 🟢 Easy | Hash Table, String, Counting | [`Solution1370_IncreasingDecreasingString.java`](./Solution1370_IncreasingDecreasingString.java) | [Open Problem](https://leetcode.com/problems/increasing-decreasing-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`. Reorder the string using the following algorithm:

  1. Remove the **smallest** character from `s` and **append** it to the result.
  2. Remove the **smallest** character from `s` that is greater than the last appended character, and **append** it to the result.
  3. Repeat step 2 until no more characters can be removed.
  4. Remove the **largest** character from `s` and **append** it to the result.
  5. Remove the **largest** character from `s` that is smaller than the last appended character, and **append** it to the result.
  6. Repeat step 5 until no more characters can be removed.
  7. Repeat steps 1 through 6 until all characters from `s` have been removed.



If the smallest or largest character appears more than once, you may choose any occurrence to append to the result.

Return the resulting string after reordering `s` using this algorithm.

**Example 1:**
    
    
    **Input:** s = "aaaabbbbcccc"
    **Output:** "abccbaabccba"
    **Explanation:** After steps 1, 2 and 3 of the first iteration, result = "abc"
    After steps 4, 5 and 6 of the first iteration, result = "abccba"
    First iteration is done. Now s = "aabbcc" and we go back to step 1
    After steps 1, 2 and 3 of the second iteration, result = "abccbaabc"
    After steps 4, 5 and 6 of the second iteration, result = "abccbaabccba"
    

**Example 2:**
    
    
    **Input:** s = "rat"
    **Output:** "art"
    **Explanation:** The word "rat" becomes "art" after re-ordering it with the mentioned algorithm.
    

**Constraints:**

  * `1 <= s.length <= 500`
  * `s` consists of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1370_IncreasingDecreasingString.java`](./Solution1370_IncreasingDecreasingString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

[Java] Finding solutions in an easy, understandable and fast way

**Approach**

The goal is to find a solution to the example using only while and for operators

**Complexity**

- Time complexity:
Runtime: 5 ms       Beats :47.73%
Memory:  42.1 MB    Beats :91.92%

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/increasing-decreasing-string/solutions/3182061/)_

```java
import java.util.*;

public class Solution1370_IncreasingDecreasingString {
    public String sortString(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1370_IncreasingDecreasingStringTest.java`](../../../../../../test/java/leetcode/strings/lc_1370_increasing_decreasing_string/java/Solution1370_IncreasingDecreasingStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
