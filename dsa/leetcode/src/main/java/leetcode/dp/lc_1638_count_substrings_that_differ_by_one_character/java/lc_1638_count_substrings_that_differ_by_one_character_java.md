<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1638 — Count Substrings That Differ by One Character

### *Dynamic Programming · Hash Table, String, Dynamic Programming, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1638** | 🟡 Medium | Hash Table, String, Dynamic Programming, Enumeration | [`Solution1638_CountSubstringsThatDifferByOneCharacter.java`](./Solution1638_CountSubstringsThatDifferByOneCharacter.java) | [Open Problem](https://leetcode.com/problems/count-substrings-that-differ-by-one-character/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `s` and `t`, find the number of ways you can choose a non-empty substring of `s` and replace a **single character** by a different character such that the resulting substring is a substring of `t`. In other words, find the number of substrings in `s` that differ from some substring in `t` by **exactly** one character.

For example, the underlined substrings in `"_compute_ r"` and `"_computa_ tion"` only differ by the `'e'`/`'a'`, so this is a valid way.

Return _the number of substrings that satisfy the condition above._

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "aba", t = "baba"
    **Output:** 6
    **Explanation:** The following are the pairs of substrings from s and t that differ by exactly 1 character:
    ("_a_ ba", "_b_ aba")
    ("_a_ ba", "ba _b_ a")
    ("ab _a_ ", "_b_ aba")
    ("ab _a_ ", "ba _b_ a")
    ("a _b_ a", "b _a_ ba")
    ("a _b_ a", "bab _a_ ")
    The underlined portions are the substrings that are chosen from s and t.
    

​​**Example 2:**
    
    
    **Input:** s = "ab", t = "bb"
    **Output:** 3
    **Explanation:** The following are the pairs of substrings from s and t that differ by 1 character:
    ("_a_ b", "_b_ b")
    ("_a_ b", "b _b_ ")
    ("_ab_ ", "_bb_ ")
    ​​​​The underlined portions are the substrings that are chosen from s and t.
    

**Constraints:**

  * `1 <= s.length, t.length <= 100`
  * `s` and `t` consist of lowercase English letters only.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1638_CountSubstringsThatDifferByOneCharacter.java`](./Solution1638_CountSubstringsThatDifferByOneCharacter.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

This article aims to:
1. give a clear definition of entries of 2-Dimension DP-table
2. give a clear relationship between big problem and sub-problems
3. optimize the "naive" DP-Solution into a O(1)-space Solution

For some people (myself included), directly coming up with an O(1)-Space Solution is neither easy nor straightforward. So I believe it nice to start with the relatively simple solution first. Then optimize the solution by observing its structure. I believe this is a more of less natural process for the interviewer.

Of course for those who just want the "best" solution, feel free to just go to the very bottom of the article and check the **solution (version 4)**;

First of all, let\'s start with the "2-Dimensional" DP-table. Here it seems that it\'s 3-Dimensinoal. However, the third dimension consist just two states. What really matter the most are the index pair (i, j);

For each (i, j), we count the pairs of substrings (sub_s, sub_t) such that
1. the last digit of sub_s is s[i]
2. the last digit of sub_t is t[j]

Then define the entries in dp-table as:
* dp\\[i\\]\\[j\\]\\[0\\] : number of such pairs of (sub_s, sub_t) that differs by 0 char
* dp\\[i\\]\\[j\\]\\[1\\] : number of such pairs of (sub_s, sub_t) that differs by 1 char

Then relation of bigger problem and sub-problem is very straightforward:

The most basic DP-Solution is as follows:

Or we can rewrite the solution in this compact way:

Noticing that we only need the left-top entry to calculate current entry. Namely, to calculate dp\\[i+1\\]\\[j+1\\], we only need the values of dp\\[i\\]\\[j\\]. Optimizing the solution into O(min(M,N))-Space is straightforward:

Further more, we may reduce the Space Complexity to O(1).  To traverse the whole table, we only need to start traversing from the top and left boundary. Then for each starting point, we just traverse its right-bottom entry until we hit right/bottom boundary.

This Solution (version 4) is formulated from version 2:

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-that-differ-by-one-character/solutions/1182847/)_

```java
import java.util.*;

public class Solution1638_CountSubstringsThatDifferByOneCharacter {
    public int countSubstrings(String s, String t) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1638_CountSubstringsThatDifferByOneCharacterTest.java`](../../../../../../test/java/leetcode/dp/lc_1638_count_substrings_that_differ_by_one_character/java/Solution1638_CountSubstringsThatDifferByOneCharacterTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
