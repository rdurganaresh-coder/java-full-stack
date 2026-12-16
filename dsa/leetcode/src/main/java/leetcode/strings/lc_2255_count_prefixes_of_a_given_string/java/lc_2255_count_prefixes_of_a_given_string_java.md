<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2255 — Count Prefixes of a Given String

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2255** | 🟢 Easy | Array, String | [`Solution2255_CountPrefixesOfAGivenString.java`](./Solution2255_CountPrefixesOfAGivenString.java) | [Open Problem](https://leetcode.com/problems/count-prefixes-of-a-given-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string array `words` and a string `s`, where `words[i]` and `s` comprise only of **lowercase English letters**.

Return _the**number of strings** in_ `words` _that are a**prefix** of_ `s`.

A **prefix** of a string is a substring that occurs at the beginning of the string. A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** words = ["a","b","c","ab","bc","abc"], s = "abc"
    **Output:** 3
    **Explanation:**
    The strings in words which are a prefix of s = "abc" are:
    "a", "ab", and "abc".
    Thus the number of strings in words which are a prefix of s is 3.

**Example 2:**
    
    
    **Input:** words = ["a","a"], s = "aa"
    **Output:** 2
    **Explanation:** Both of the strings are a prefix of s. 
    Note that the same string can occur multiple times in words, and it should be counted each time.

**Constraints:**

  * `1 <= words.length <= 1000`
  * `1 <= words[i].length, s.length <= 10`
  * `words[i]` and `s` consist of lowercase English letters **only**.

---

## ☕ Java Solutions

### 💡 Approach 1: Manual Prefix Check and Built-In: 2 Approaches — [`Solution2255_CountPrefixesOfAGivenString.java`](./Solution2255_CountPrefixesOfAGivenString.java)

#### 📝 Explanation

**Manual Prefix Check**

- Time complexity: $O(n)$
- Space complexity: $O(1)$

**Built-In**

- Time complexity: $O(n)$
- Space complexity: $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/count-prefixes-of-a-given-string/solutions/8564398/)_

```java
import java.util.*;

public class Solution2255_CountPrefixesOfAGivenString {
    public int countPrefixes(String[] words, String s) {
        int r = 0;
        for(String w : words) {
            if(w.length() > s.length()) continue;
            int i = 0;
            while(i < w.length() && s.charAt(i) == w.charAt(i)) i++;
            if(i == w.length()) r++;
        }
        return r;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2255_CountPrefixesOfAGivenStringTest.java`](../../../../../../test/java/leetcode/strings/lc_2255_count_prefixes_of_a_given_string/java/Solution2255_CountPrefixesOfAGivenStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
