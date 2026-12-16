<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1528 — Shuffle String

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1528** | 🟢 Easy | Array, String | [`Solution1528_ShuffleString.java`](./Solution1528_ShuffleString.java) | [Open Problem](https://leetcode.com/problems/shuffle-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and an integer array `indices` of the **same length**. The string `s` will be shuffled such that the character at the `i^th` position moves to `indices[i]` in the shuffled string.

Return _the shuffled string_.

**Example 1:**

![](./images/lc_1528_shuffle_string_img1.jpg)
    
    
    **Input:** s = "codeleet", indices = [4,5,6,7,0,2,1,3]
    **Output:** "leetcode"
    **Explanation:** As shown, "codeleet" becomes "leetcode" after shuffling.
    

**Example 2:**
    
    
    **Input:** s = "abc", indices = [0,1,2]
    **Output:** "abc"
    **Explanation:** After shuffling, each character remains in its position.
    

**Constraints:**

  * `s.length == indices.length == n`
  * `1 <= n <= 100`
  * `s` consists of only lowercase English letters.
  * `0 <= indices[i] < n`
  * All values of `indices` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1528_ShuffleString.java`](./Solution1528_ShuffleString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Declared **length** of int type to hold length of string
Declared and Indtilized **StringBuilder** to ""
Declared **Char Array** of size of String;

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/shuffle-string/solutions/3160204/)_

```java
import java.util.*;

public class Solution1528_ShuffleString {
    public String restoreString(String s, int[] indices) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1528_ShuffleStringTest.java`](../../../../../../test/java/leetcode/strings/lc_1528_shuffle_string/java/Solution1528_ShuffleStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
