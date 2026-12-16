<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1763 — Longest Nice Substring

### *Sliding Window & Two Pointers · Hash Table, String, Divide and Conquer, Bit Manipulation, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1763** | 🟢 Easy | Hash Table, String, Divide and Conquer, Bit Manipulation, Sliding Window | [`Solution1763_LongestNiceSubstring.java`](./Solution1763_LongestNiceSubstring.java) | [Open Problem](https://leetcode.com/problems/longest-nice-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A string `s` is **nice** if, for every letter of the alphabet that `s` contains, it appears **both** in uppercase and lowercase. For example, `"abABB"` is nice because `'A'` and `'a'` appear, and `'B'` and `'b'` appear. However, `"abA"` is not because `'b'` appears, but `'B'` does not.

Given a string `s`, return _the longest**substring** of `s` that is **nice**. If there are multiple, return the substring of the **earliest** occurrence. If there are none, return an empty string_.

**Example 1:**
    
    
    **Input:** s = "YazaAay"
    **Output:** "aAa"
    **Explanation:** "aAa" is a nice string because 'A/a' is the only letter of the alphabet in s, and both 'A' and 'a' appear.
    "aAa" is the longest nice substring.
    

**Example 2:**
    
    
    **Input:** s = "Bb"
    **Output:** "Bb"
    **Explanation:** "Bb" is a nice string because both 'B' and 'b' appear. The whole string is a substring.
    

**Example 3:**
    
    
    **Input:** s = "c"
    **Output:** ""
    **Explanation:** There are no nice substrings.
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of uppercase and lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1763_LongestNiceSubstring.java`](./Solution1763_LongestNiceSubstring.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Idea:**
* Why this is a Divide & Conquer problem?
\t* If you\'ve solved a good variety of problems, your initial approach might be Sliding window technique, which won\'t work, at least not in its template form
\t* However when you go down that route, you\'ll see that a string can possbily become nice later but then some character gets into the string which will make it impossible for that sub-string to become nice because that char doesn\'t exist in the entire string. So we know there\'s no point in continuing any further.
\t* In fact this character (say z in the given example) will not let any substring become nice in the entire string, so the only way to find a nice substring is to exlude this char, which means you split the string at z, something like `[start...]z[...end]`
\t* Now you have two sub-problems with the left and right partitions which ask you to find the original LNS problem, which you can do recursively. This is the very definition of [Divide-and-Conquer technique](https://en.wikipedia.org/wiki/Divide-and-conquer_algorithm) - *A divide-and-conquer algorithm recursively breaks down a problem into two or more sub-problems of the same or related type, until these become simple enough to be solved directly. The solutions to the sub-problems are then combined to give a solution to the original problem.*
* As long as both upper and lower case chars exists in the string, keep moving, else take the erroneous character as a partition and check for its left and right parts to be nice strings.
* s is not a nice string if size(s) < 2
* Return the longer nice sub-string from the recursive method
* If you\'ll use `>` instead of `>=` then you\'ll get the nice substring which occurs last, but the question says that in case of a tie, return the earliest one, thus `prefix >= suffix`
* Space complexity:
    * Size of the set can at max be 52 because allowed characters in s are a-z and A-Z, so the space of set will be O(1)
    * Space is O(n) because the recursive call stack can be n levels deep

>**T/S:** O(n\xB2)/O(n), where n = size(s)

`getCharSet` method can be replaced with this 1 liner

_Explanation source: [original post](https://leetcode.com/problems/longest-nice-substring/solutions/1645774/)_

```java
import java.util.*;

public class Solution1763_LongestNiceSubstring {
    public String longestNiceSubstring(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1763_LongestNiceSubstringTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1763_longest_nice_substring/java/Solution1763_LongestNiceSubstringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
