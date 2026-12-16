<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2083 — Substrings That Begin and End With the Same Letter

### *Bit Manipulation & Math · Hash Table, Math, String, Counting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2083** | 🟡 Medium | Hash Table, Math, String, Counting, Prefix Sum | [`Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach1.java`](./Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach1.java) · [`Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach2.java`](./Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach2.java) | [Open Problem](https://leetcode.com/problems/substrings-that-begin-and-end-with-the-same-letter/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/substrings-that-begin-and-end-with-the-same-letter/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach1.java`](./Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach1.java)

```java
import java.util.*;

public class Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach1 {

    public long numberOfSubstrings(String s) {
        int n = s.length();
        // Number of substrings can exceed the integer range
        long answer = 0;
        long[] prefixCount = new long[26];

        for (int i = 0; i < s.length(); i++) {
            // Increment the number of times we encountered the current letter
            // so far.
            prefixCount[s.charAt(i) - 'a']++;

            // Current letter can be paired with all the occurrences of it that
            // comes before, including itself, to form a valid substring.
            answer += prefixCount[s.charAt(i) - 'a'];
        }

        return answer;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach2.java`](./Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach2.java)

```java
import java.util.*;

public class Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach2 {

    public long numberOfSubstrings(String s) {
        long answer = 0;
        long[] frequencyCount = new long[26];

        // Count the frequency of each character in the string.
        for (char ch : s.toCharArray()) {
            frequencyCount[ch - 'a']++;
        }

        // Calculate the total number of valid substrings.
        for (long currentCount : frequencyCount) {
            // Using (currentCount + 1) choose 2 to calculate valid substrings
            // for the current letter.
            answer += ((currentCount + 1) * currentCount) / 2;
        }

        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2083_substrings_that_begin_and_end_with_the_same_letter/java/Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach1Test.java)
- [`Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2083_substrings_that_begin_and_end_with_the_same_letter/java/Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
