<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1410 — HTML Entity Parser

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1410** | 🟡 Medium | Hash Table, String | [`Solution1410_HtmlEntityParser.java`](./Solution1410_HtmlEntityParser.java) | [Open Problem](https://leetcode.com/problems/html-entity-parser/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

**HTML entity parser** is the parser that takes HTML code as input and replace all the entities of the special characters by the characters itself.

The special characters and their entities for HTML are:

  * **Quotation Mark:** the entity is `&quot;` and symbol character is `"`.
  * **Single Quote Mark:** the entity is `&apos;` and symbol character is `'`.
  * **Ampersand:** the entity is `&amp;` and symbol character is `&`.
  * **Greater Than Sign:** the entity is `&gt;` and symbol character is `>`.
  * **Less Than Sign:** the entity is `&lt;` and symbol character is `<`.
  * **Slash:** the entity is `&frasl;` and symbol character is `/`.



Given the input `text` string to the HTML parser, you have to implement the entity parser.

Return _the text after replacing the entities by the special characters_.

**Example 1:**
    
    
    **Input:** text = "&amp; is an HTML entity but &ambassador; is not."
    **Output:** "& is an HTML entity but &ambassador; is not."
    **Explanation:** The parser will replace the &amp; entity by &
    

**Example 2:**
    
    
    **Input:** text = "and I quote: &quot;...&quot;"
    **Output:** "and I quote: \"...\""
    

**Constraints:**

  * `1 <= text.length <= 10^5`
  * The string may contain any possible characters out of all the 256 ASCII characters.

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution :) — [`Solution1410_HtmlEntityParser.java`](./Solution1410_HtmlEntityParser.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: **O(N)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(N)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/html-entity-parser/solutions/3861966/)_

```java
import java.util.*;

public class Solution1410_HtmlEntityParser {
    public String entityParser(String text) {
        Map<String,String> map = new HashMap<>();
        map.put("&apos;","'");
        map.put("&quot;","\"");
        map.put("&gt;",">");
        map.put("&lt;","<");
        map.put("&frasl;","/");
        for(String key:map.keySet()){
            text = text.replaceAll(key,map.get(key));
        }
        text = text.replaceAll("&amp;","&");
        return text;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1410_HtmlEntityParserTest.java`](../../../../../../test/java/leetcode/strings/lc_1410_html_entity_parser/java/Solution1410_HtmlEntityParserTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
