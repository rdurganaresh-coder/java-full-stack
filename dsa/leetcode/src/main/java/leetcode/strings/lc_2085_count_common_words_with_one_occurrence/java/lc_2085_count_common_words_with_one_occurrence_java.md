<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2085 — Count Common Words With One Occurrence

### *Strings · Array, Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2085** | 🟢 Easy | Array, Hash Table, String, Counting | [`Solution2085_CountCommonWordsWithOneOccurrence.java`](./Solution2085_CountCommonWordsWithOneOccurrence.java) | [Open Problem](https://leetcode.com/problems/count-common-words-with-one-occurrence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two string arrays `words1` and `words2`, return _the number of strings that appear**exactly once** in **each** of the two arrays._

**Example 1:**
    
    
    **Input:** words1 = ["leetcode","is","amazing","as","is"], words2 = ["amazing","leetcode","is"]
    **Output:** 2
    **Explanation:**
    - "leetcode" appears exactly once in each of the two arrays. We count this string.
    - "amazing" appears exactly once in each of the two arrays. We count this string.
    - "is" appears in each of the two arrays, but there are 2 occurrences of it in words1. We do not count this string.
    - "as" appears once in words1, but does not appear in words2. We do not count this string.
    Thus, there are 2 strings that appear exactly once in each of the two arrays.
    

**Example 2:**
    
    
    **Input:** words1 = ["b","bb","bbb"], words2 = ["a","aa","aaa"]
    **Output:** 0
    **Explanation:** There are no strings that appear in each of the two arrays.
    

**Example 3:**
    
    
    **Input:** words1 = ["a","ab"], words2 = ["a","a","a","ab"]
    **Output:** 1
    **Explanation:** The only string that appears exactly once in each of the two arrays is "ab".
    

**Constraints:**

  * `1 <= words1.length, words2.length <= 1000`
  * `1 <= words1[i].length, words2[j].length <= 30`
  * `words1[i]` and `words2[j]` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2085_CountCommonWordsWithOneOccurrence.java`](./Solution2085_CountCommonWordsWithOneOccurrence.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

* Count frequency of words in each array in two separate hashmaps.
* Iterating over either of the array, check if the value is 1 in both the hashmaps.

_Explanation source: [original post](https://leetcode.com/problems/count-common-words-with-one-occurrence/solutions/1598877/)_

```java
import java.util.*;

public class Solution2085_CountCommonWordsWithOneOccurrence {
    public int countWords(String[] words1, String[] words2) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2085_CountCommonWordsWithOneOccurrenceTest.java`](../../../../../../test/java/leetcode/strings/lc_2085_count_common_words_with_one_occurrence/java/Solution2085_CountCommonWordsWithOneOccurrenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
