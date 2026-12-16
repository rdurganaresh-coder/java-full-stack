<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #271 — Encode and Decode Strings

### *Design & Data Structures · Array, String, Design*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#271** | 🟡 Medium | Array, String, Design | [`Solution0271_EncodeAndDecodeStrings.java`](./Solution0271_EncodeAndDecodeStrings.java) | [Open Problem](https://leetcode.com/problems/encode-and-decode-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/encode-and-decode-strings/)._

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0271_EncodeAndDecodeStrings.java`](./Solution0271_EncodeAndDecodeStrings.java)

```java
import java.util.*;

public class Solution0271_EncodeAndDecodeStrings {

    public String encode(List<String> strs) {
        StringBuilder encodedString = new StringBuilder();
        for (String str : strs) {
            encodedString.append(str.length()).append("#").append(str);
        }
        return encodedString.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '#') j++;

            int length = Integer.valueOf(str.substring(i, j));
            i = j + 1 + length;
            list.add(str.substring(j + 1, i));
        }
        return list;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0271_EncodeAndDecodeStringsTest.java`](../../../../../../test/java/leetcode/design/lc_0271_encode_and_decode_strings/java/Solution0271_EncodeAndDecodeStringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
