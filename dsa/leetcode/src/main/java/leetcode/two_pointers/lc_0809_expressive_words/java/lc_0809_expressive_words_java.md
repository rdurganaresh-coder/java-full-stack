<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #809 — Expressive Words

### *Sliding Window & Two Pointers · Array, Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#809** | 🟡 Medium | Array, Two Pointers, String | [`Solution0809_ExpressiveWords.java`](./Solution0809_ExpressiveWords.java) | [Open Problem](https://leetcode.com/problems/expressive-words/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Sometimes people repeat letters to represent extra feeling. For example:

  * `"hello" -> "heeellooo"`
  * `"hi" -> "hiiii"`



In these strings like `"heeellooo"`, we have groups of adjacent letters that are all the same: `"h"`, `"eee"`, `"ll"`, `"ooo"`.

You are given a string `s` and an array of query strings `words`. A query word is **stretchy** if it can be made to be equal to `s` by any number of applications of the following extension operation: choose a group consisting of characters `c`, and add some number of characters `c` to the group so that the size of the group is **three or more**.

  * For example, starting with `"hello"`, we could do an extension on the group `"o"` to get `"hellooo"`, but we cannot get `"helloo"` since the group `"oo"` has a size less than three. Also, we could do another extension like `"ll" -> "lllll"` to get `"helllllooo"`. If `s = "helllllooo"`, then the query word `"hello"` would be **stretchy** because of these two extension operations: `query = "hello" -> "hellooo" -> "helllllooo" = s`.



Return _the number of query strings that are**stretchy**_.

**Example 1:**
    
    
    **Input:** s = "heeellooo", words = ["hello", "hi", "helo"]
    **Output:** 1
    **Explanation:** 
    We can extend "e" and "o" in the word "hello" to get "heeellooo".
    We can't extend "helo" to get "heeellooo" because the group "ll" is not size 3 or more.
    

**Example 2:**
    
    
    **Input:** s = "zzzzzyyyyy", words = ["zzyy","zy","zyy"]
    **Output:** 3
    

**Constraints:**

  * `1 <= s.length, words.length <= 100`
  * `1 <= words[i].length <= 100`
  * `s` and `words[i]` consist of lowercase letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0809_ExpressiveWords.java`](./Solution0809_ExpressiveWords.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

*(If the letter do not match, we can disacard the word right away, although this solution is intented for understanding the approach)*
**Let me know if you could further improve the code quality for technical interviews**

_Explanation source: [original post](https://leetcode.com/problems/expressive-words/solutions/1708608/)_

```java
import java.util.*;

public class Solution0809_ExpressiveWords {
    public int expressiveWords(String s, String[] words) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0809_ExpressiveWordsTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_0809_expressive_words/java/Solution0809_ExpressiveWordsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
