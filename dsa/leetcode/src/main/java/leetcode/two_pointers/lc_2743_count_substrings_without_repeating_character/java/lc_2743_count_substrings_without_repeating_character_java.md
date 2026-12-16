<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2743 — Count Substrings Without Repeating Character

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2743** | 🟡 Medium | Hash Table, String, Sliding Window | [`Solution2743_CountSubstringsWithoutRepeatingCharacter.java`](./Solution2743_CountSubstringsWithoutRepeatingCharacter.java) | [Open Problem](https://leetcode.com/problems/count-substrings-without-repeating-character/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/count-substrings-without-repeating-character/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2743_CountSubstringsWithoutRepeatingCharacter.java`](./Solution2743_CountSubstringsWithoutRepeatingCharacter.java)

```java
import java.util.*;

public class Solution2743_CountSubstringsWithoutRepeatingCharacter {

    public int numberOfSpecialSubstrings(String s) {
        int substringCount = 0;

        int start = 0;
        int[] freq = new int[26];
        for (int end = 0; end < s.length(); end++) {
            freq[s.charAt(end) - 'a']++;

            while (freq[s.charAt(end) - 'a'] > 1) {
                freq[s.charAt(start) - 'a']--;
                start++;
            }

            substringCount += (end - start + 1);
        }

        return substringCount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2743_CountSubstringsWithoutRepeatingCharacterTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2743_count_substrings_without_repeating_character/java/Solution2743_CountSubstringsWithoutRepeatingCharacterTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
