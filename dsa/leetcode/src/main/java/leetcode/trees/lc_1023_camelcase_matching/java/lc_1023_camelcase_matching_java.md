<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1023 — Camelcase Matching

### *Trees & Tries · Array, Two Pointers, String, Trie, String Matching*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1023** | 🟡 Medium | Array, Two Pointers, String, Trie, String Matching | [`Solution1023_CamelcaseMatching.java`](./Solution1023_CamelcaseMatching.java) | [Open Problem](https://leetcode.com/problems/camelcase-matching/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of strings `queries` and a string `pattern`, return a boolean array `answer` where `answer[i]` is `true` if `queries[i]` matches `pattern`, and `false` otherwise.

A query word `queries[i]` matches `pattern` if you can insert lowercase English letters into the pattern so that it equals the query. You may insert a character at any position in pattern or you may choose not to insert any characters **at all**.

**Example 1:**
    
    
    **Input:** queries = ["FooBar","FooBarTest","FootBall","FrameBuffer","ForceFeedBack"], pattern = "FB"
    **Output:** [true,false,true,true,false]
    **Explanation:** "FooBar" can be generated like this "F" + "oo" + "B" + "ar".
    "FootBall" can be generated like this "F" + "oot" + "B" + "all".
    "FrameBuffer" can be generated like this "F" + "rame" + "B" + "uffer".
    

**Example 2:**
    
    
    **Input:** queries = ["FooBar","FooBarTest","FootBall","FrameBuffer","ForceFeedBack"], pattern = "FoBa"
    **Output:** [true,false,true,false,false]
    **Explanation:** "FooBar" can be generated like this "Fo" + "o" + "Ba" + "r".
    "FootBall" can be generated like this "Fo" + "ot" + "Ba" + "ll".
    

**Example 3:**
    
    
    **Input:** queries = ["FooBar","FooBarTest","FootBall","FrameBuffer","ForceFeedBack"], pattern = "FoBaT"
    **Output:** [false,true,false,false,false]
    **Explanation:** "FooBarTest" can be generated like this "Fo" + "o" + "Ba" + "r" + "T" + "est".
    

**Constraints:**

  * `1 <= pattern.length, queries.length <= 100`
  * `1 <= queries[i].length <= 100`
  * `queries[i]` and `pattern` consist of English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1023_CamelcaseMatching.java`](./Solution1023_CamelcaseMatching.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

This problem is similar to [10. Regular Expression Matching](https://leetcode.com/problems/regular-expression-matching/) and [44. Wildcard Matching](https://leetcode.com/problems/wildcard-matching/discuss/270729/java-13ms-dp-solution-with-explanation). The previous two problems provide wildcard  for pattern string. In this problem, we don\'t have explicit wildcard, but implicit wildcard do exist and the method is similar to previous problems.
The baisc idea is using a two dimension array  to indicate whether the substring of query and pattern matches.
If , then .
If  and  is a lower case character, then . Here, we are actually processing implicit wildcards in pattern string which can match any lower case sequence.

_Explanation source: [original post](https://leetcode.com/problems/camelcase-matching/solutions/270742/)_

```java
import java.util.*;

public class Solution1023_CamelcaseMatching {
    public List<Boolean> camelMatch(String[] queries, String pattern) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1023_CamelcaseMatchingTest.java`](../../../../../../test/java/leetcode/trees/lc_1023_camelcase_matching/java/Solution1023_CamelcaseMatchingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
