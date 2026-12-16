<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2315 — Count Asterisks

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2315** | 🟢 Easy | String | [`Solution2315_CountAsterisks.java`](./Solution2315_CountAsterisks.java) | [Open Problem](https://leetcode.com/problems/count-asterisks/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`, where every **two** consecutive vertical bars `'|'` are grouped into a **pair**. In other words, the 1^st and 2^nd `'|'` make a pair, the 3^rd and 4^th `'|'` make a pair, and so forth.

Return _the number of_`'*'`_in_`s` _,**excluding** the _`'*'`_between each pair of_`'|'`.

**Note** that each `'|'` will belong to **exactly** one pair.

**Example 1:**
    
    
    **Input:** s = "l|*e*et|c**o|*de|"
    **Output:** 2
    **Explanation:** The considered characters are underlined: "_l_ |*e*et|_c**o_ |*de|".
    The characters between the first and second '|' are excluded from the answer.
    Also, the characters between the third and fourth '|' are excluded from the answer.
    There are 2 asterisks considered. Therefore, we return 2.

**Example 2:**
    
    
    **Input:** s = "iamprogrammer"
    **Output:** 0
    **Explanation:** In this example, there are no asterisks in s. Therefore, we return 0.
    

**Example 3:**
    
    
    **Input:** s = "yo|uar|e**|b|e***au|tifu|l"
    **Output:** 5
    **Explanation:** The considered characters are underlined: "_yo_ |uar|_e**_ |b|_e***au_ |tifu|_l_ ". There are 5 asterisks considered. Therefore, we return 5.

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists of lowercase English letters, vertical bars `'|'`, and asterisks `'*'`.
  * `s` contains an **even** number of vertical bars `'|'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2315_CountAsterisks.java`](./Solution2315_CountAsterisks.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

Parse the input, if currently met odd bars, we count `*`.
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**
Space O(n)

_Explanation source: [original post](https://leetcode.com/problems/count-asterisks/solutions/2196027/)_

```java
import java.util.*;

public class Solution2315_CountAsterisks {
    public int countAsterisks(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2315_CountAsterisksTest.java`](../../../../../../test/java/leetcode/strings/lc_2315_count_asterisks/java/Solution2315_CountAsterisksTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
