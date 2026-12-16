<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2788 — Split Strings by Separator

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2788** | 🟢 Easy | Array, String | [`Solution2788_SplitStringsBySeparator.java`](./Solution2788_SplitStringsBySeparator.java) | [Open Problem](https://leetcode.com/problems/split-strings-by-separator/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of strings `words` and a character `separator`, **split** each string in `words` by `separator`.

Return _an array of strings containing the new strings formed after the splits,**excluding empty strings**._

**Notes**

  * `separator` is used to determine where the split should occur, but it is not included as part of the resulting strings.
  * A split may result in more than two strings.
  * The resulting strings must maintain the same order as they were initially given.



**Example 1:**
    
    
    **Input:** words = ["one.two.three","four.five","six"], separator = "."
    **Output:** ["one","two","three","four","five","six"]
    **Explanation:** In this example we split as follows:
    
    "one.two.three" splits into "one", "two", "three"
    "four.five" splits into "four", "five"
    "six" splits into "six" 
    
    Hence, the resulting array is ["one","two","three","four","five","six"].

**Example 2:**
    
    
    **Input:** words = ["$easy$","$problem$"], separator = "$"
    **Output:** ["easy","problem"]
    **Explanation:** In this example we split as follows: 
    
    "$easy$" splits into "easy" (excluding empty strings)
    "$problem$" splits into "problem" (excluding empty strings)
    
    Hence, the resulting array is ["easy","problem"].
    

**Example 3:**
    
    
    **Input:** words = ["|||"], separator = "|"
    **Output:** []
    **Explanation:** In this example the resulting split of "|||" will contain only empty strings, so we return an empty array []. 

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 20`
  * characters in `words[i]` are either lowercase English letters or characters from the string `".,|$#@"` (excluding the quotes)
  * `separator` is a character from the string `".,|$#@"` (excluding the quotes)

---

## ☕ Java Solutions

### 💡 Approach 1: 11MS || 💡CONCISE CODE✅ || 🌟JAVA || 🧑‍💻 BEGINNER FREINDLY — [`Solution2788_SplitStringsBySeparator.java`](./Solution2788_SplitStringsBySeparator.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity: $$O(n * k)$$ where k is length of each array index

- Space complexity: $$O(k)$$

_Explanation source: [original post](https://leetcode.com/problems/split-strings-by-separator/solutions/3803580/)_

```java
import java.util.*;

public class Solution2788_SplitStringsBySeparator {
    public List<String> splitWordsBySeparator(List<String> words, char separator) {
        List<String> result = new ArrayList<>();

        for (String word : words) {
            for (String part : word.split("\\" + separator)) { // Directly split by the separator
                if (!part.isEmpty()) {
                    result.add(part);
                }
            }
        }
        
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2788_SplitStringsBySeparatorTest.java`](../../../../../../test/java/leetcode/strings/lc_2788_split_strings_by_separator/java/Solution2788_SplitStringsBySeparatorTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
