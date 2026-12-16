<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2716 — Minimize String Length

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2716** | 🟢 Easy | Hash Table, String | [`Solution2716_MinimizeStringLength.java`](./Solution2716_MinimizeStringLength.java) | [Open Problem](https://leetcode.com/problems/minimize-string-length/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, you have two types of operation:

  1. Choose an index `i` in the string, and let `c` be the character in position `i`. **Delete** the **closest occurrence** of `c` to the **left** of `i` (if exists).
  2. Choose an index `i` in the string, and let `c` be the character in position `i`. **Delete** the **closest occurrence** of `c` to the **right** of `i` (if exists).



Your task is to **minimize** the length of `s` by performing the above operations zero or more times.

Return an integer denoting the length of the **minimized** string.

**Example 1:**

**Input:** s = "aaabc"

**Output:** 3

**Explanation:**

  1. Operation 2: we choose `i = 1` so `c` is 'a', then we remove `s[2]` as it is closest 'a' character to the right of `s[1]`.  
`s` becomes "aabc" after this.
  2. Operation 1: we choose `i = 1` so `c` is 'a', then we remove `s[0]` as it is closest 'a' character to the left of `s[1]`.  
`s` becomes "abc" after this.



**Example 2:**

**Input:** s = "cbbd"

**Output:** 3

**Explanation:**

  1. Operation 1: we choose `i = 2` so `c` is 'b', then we remove `s[1]` as it is closest 'b' character to the left of `s[1]`.  
`s` becomes "cbd" after this.



**Example 3:**

**Input:** s = "baadccab"

**Output:** 4

**Explanation:**

  1. Operation 1: we choose `i = 6` so `c` is 'a', then we remove `s[2]` as it is closest 'a' character to the left of `s[6]`.  
`s` becomes "badccab" after this.
  2. Operation 2: we choose `i = 0` so `c` is 'b', then we remove `s[6]` as it is closest 'b' character to the right of `s[0]`.  
`s` becomes "badcca" fter this.
  3. Operation 2: we choose `i = 3` so `c` is 'c', then we remove `s[4]` as it is closest 'c' character to the right of `s[3]`.  
`s` becomes "badca" after this.
  4. Operation 1: we choose `i = 4` so `c` is 'a', then we remove `s[1]` as it is closest 'a' character to the left of `s[4]`.  
`s` becomes "bdca" after this.



**Constraints:**

  * `1 <= s.length <= 100`
  * `s` contains only lowercase English letters

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2716_MinimizeStringLength.java`](./Solution2716_MinimizeStringLength.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Just count the number of distinct characters.

**Approach**

Just count the number of distinct characters.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/minimize-string-length/solutions/3595387/)_

```java
import java.util.*;

public class Solution2716_MinimizeStringLength {
    public int minimizedStringLength(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2716_MinimizeStringLengthTest.java`](../../../../../../test/java/leetcode/strings/lc_2716_minimize_string_length/java/Solution2716_MinimizeStringLengthTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
