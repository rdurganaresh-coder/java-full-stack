<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2800 — Shortest String That Contains Three Strings

### *Strings · String, Greedy, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2800** | 🟡 Medium | String, Greedy, Enumeration | [`Solution2800_ShortestStringThatContainsThreeStrings.java`](./Solution2800_ShortestStringThatContainsThreeStrings.java) | [Open Problem](https://leetcode.com/problems/shortest-string-that-contains-three-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given three strings `a`, `b`, and `c`, your task is to find a string that has the**minimum** length and contains all three strings as **substrings**. 

If there are multiple such strings, return the __**lexicographically __ smallest **one.

Return _a string denoting the answer to the problem._

**Notes**

  * A string `a` is **lexicographically smaller** than a string `b` (of the same length) if in the first position where `a` and `b` differ, string `a` has a letter that appears **earlier** in the alphabet than the corresponding letter in `b`.
  * A **substring** is a contiguous sequence of characters within a string.



**Example 1:**
    
    
    **Input:** a = "abc", b = "bca", c = "aaa"
    **Output:** "aaabca"
    **Explanation:**  We show that "aaabca" contains all the given strings: a = ans[2...4], b = ans[3..5], c = ans[0..2]. It can be shown that the length of the resulting string would be at least 6 and "aaabca" is the lexicographically smallest one.

**Example 2:**
    
    
    **Input:** a = "ab", b = "ba", c = "aba"
    **Output:** "aba"
    **Explanation:** We show that the string "aba" contains all the given strings: a = ans[0..1], b = ans[1..2], c = ans[0..2]. Since the length of c is 3, the length of the resulting string would be at least 3. It can be shown that "aba" is the lexicographically smallest one.
    

**Constraints:**

  * `1 <= a.length, b.length, c.length <= 100`
  * `a`, `b`, `c` consist only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2800_ShortestStringThatContainsThreeStrings.java`](./Solution2800_ShortestStringThatContainsThreeStrings.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**I have given detailed explanation of the problem in the video**

**If You like the video please upvote. It will motivate me to make more videos**

***I have made a video on "How to be consistent in leetcode". I can guarantee that this video will help you ***

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to try permuatations and try to build the string/

**Approach**

<!-- Describe your approach to solving the problem. -->
My approach was to merge the diffrent combinations of strings till I get the final result

_Explanation source: [original post](https://leetcode.com/problems/shortest-string-that-contains-three-strings/solutions/3836887/)_

```java
import java.util.*;

public class Solution2800_ShortestStringThatContainsThreeStrings {
    public String minimumString(String a, String b, String c) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2800_ShortestStringThatContainsThreeStringsTest.java`](../../../../../../test/java/leetcode/strings/lc_2800_shortest_string_that_contains_three_strings/java/Solution2800_ShortestStringThatContainsThreeStringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
