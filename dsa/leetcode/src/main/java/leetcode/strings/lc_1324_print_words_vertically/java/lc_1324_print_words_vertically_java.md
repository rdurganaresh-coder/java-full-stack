<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1324 — Print Words Vertically

### *Strings · Array, String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1324** | 🟡 Medium | Array, String, Simulation | [`Solution1324_PrintWordsVertically.java`](./Solution1324_PrintWordsVertically.java) | [Open Problem](https://leetcode.com/problems/print-words-vertically/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`. Return all the words vertically in the same order in which they appear in `s`.  
Words are returned as a list of strings, complete with spaces when is necessary. (Trailing spaces are not allowed).  
Each word would be put on only one column and that in one column there will be only one word.

**Example 1:**
    
    
    **Input:** s = "HOW ARE YOU"
    **Output:** ["HAY","ORO","WEU"]
    **Explanation:** Each word is printed vertically. 
     "HAY"
     "ORO"
     "WEU"
    

**Example 2:**
    
    
    **Input:** s = "TO BE OR NOT TO BE"
    **Output:** ["TBONTB","OEROOE","   T"]
    **Explanation:** Trailing spaces is not allowed. 
    "TBONTB"
    "OEROOE"
    "   T"
    

**Example 3:**
    
    
    **Input:** s = "CONTEST IS COMING"
    **Output:** ["CIC","OSO","N M","T I","E N","S G","T"]
    

**Constraints:**

  * `1 <= s.length <= 200`
  * `s` contains only upper case English letters.
  * It's guaranteed that there is only one space between 2 words.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1324_PrintWordsVertically.java`](./Solution1324_PrintWordsVertically.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

- To vertically print the words in the given string, we need to iterate over each character position vertically.
-  We split the input string into words and find the maximum length among them to determine the number of columns.
- Then, we iterate over each character position vertically and construct each column by appending characters from the words.
- If a word is shorter than the current position, we append a space
- Finally, we add the resulting columns to the output list after stripping trailing spaces.

**Approach**

1. Split the input string into words.
2. Find the maximum length among the words.
3. Iterate over each character position vertically.
4. Construct each column by appending characters from the words.
5. If a word is shorter than the current position, append a space.
6. Add the resulting columns to the output list after stripping trailing spaces.
7.  StringTrailing method -It is used to remove trailing whitespace from the end of a string.

**Complexity**

- Time complexity: O(n),where n is the total number of characters in the input string.

- Space complexity: O(m),where \uD835\uDC5A is the number of words in the input string

_Explanation source: [original post](https://leetcode.com/problems/print-words-vertically/solutions/5085835/)_

```java
import java.util.*;

public class Solution1324_PrintWordsVertically {
    public List<String> printVertically(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1324_PrintWordsVerticallyTest.java`](../../../../../../test/java/leetcode/strings/lc_1324_print_words_vertically/java/Solution1324_PrintWordsVerticallyTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
