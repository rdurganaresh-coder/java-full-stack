<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2063 — Vowels of All Substrings

### *Dynamic Programming · Math, String, Dynamic Programming, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2063** | 🟡 Medium | Math, String, Dynamic Programming, Combinatorics | [`Solution2063_VowelsOfAllSubstrings.java`](./Solution2063_VowelsOfAllSubstrings.java) | [Open Problem](https://leetcode.com/problems/vowels-of-all-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `word`, return _the**sum of the number of vowels** (_`'a'`, `'e'`_,_ `'i'`_,_ `'o'`_, and_ `'u'`_)_ _in every substring of_`word`.

A **substring** is a contiguous (non-empty) sequence of characters within a string.

**Note:** Due to the large constraints, the answer may not fit in a signed 32-bit integer. Please be careful during the calculations.

**Example 1:**
    
    
    **Input:** word = "aba"
    **Output:** 6
    **Explanation:** 
    All possible substrings are: "a", "ab", "aba", "b", "ba", and "a".
    - "b" has 0 vowels in it
    - "a", "ab", "ba", and "a" have 1 vowel each
    - "aba" has 2 vowels in it
    Hence, the total sum of vowels = 0 + 1 + 1 + 1 + 1 + 2 = 6. 
    

**Example 2:**
    
    
    **Input:** word = "abc"
    **Output:** 3
    **Explanation:** 
    All possible substrings are: "a", "ab", "abc", "b", "bc", and "c".
    - "a", "ab", and "abc" have 1 vowel each
    - "b", "bc", and "c" have 0 vowels each
    Hence, the total sum of vowels = 1 + 1 + 1 + 0 + 0 + 0 = 3.
    

**Example 3:**
    
    
    **Input:** word = "ltcd"
    **Output:** 0
    **Explanation:** There are no vowels in any substring of "ltcd".
    

**Constraints:**

  * `1 <= word.length <= 10^5`
  * `word` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2063_VowelsOfAllSubstrings.java`](./Solution2063_VowelsOfAllSubstrings.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<br>
Let us understand this problem with an example
<br>let word = "abei"

**All possible substrings:**

So for counting occurences of vowels in each substring, we can count the occurence of each vowel in each substring
In this example, count of vowels in substrings are

And you can observe that occurence of each vowel depends on it\'s position like below:
* a is at position 0 so it can be present only in the substrings starting at 0
* e is in the middle so it can be present in the substrings starting at it\'s position, substrings ending at it\'s position, and substrings containing it in middle
* i is at last so it can be present only in the substrings ending at that position
<br>

**Did you see any pattern ?** Yes !
<br>A character at position pos can be present in substrings starting at i and substrings ending at j, <br>where **0 <= i <= pos** (pos + 1 choices) and **pos <= j <= len** (len - pos choices) <br>so there are total **(len - pos) * (pos + 1)** substrings that contain the character word[pos]

(You can see from above example that e is at position 2 and it\'s present in substrings "abei", "bei", "ei", "abe", "be", "e"<br> (0 <= start <= pos and pos <= end <= len) and same will be true for each vowel.
<br>
**From this observation we can generalise the occurence of each vowel in the string as**

**So the generalised formula will be**

and we can keep summing the count of each vowel (don\'t forget to convert to long)
<br>

**C++ code:**

<br>

**Python Code:**

<br>

**Java Code:**

<br>

<br>

_Explanation source: [original post](https://leetcode.com/problems/vowels-of-all-substrings/solutions/1564075/)_

```java
import java.util.*;

public class Solution2063_VowelsOfAllSubstrings {
    public long countVowels(String word) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2063_VowelsOfAllSubstringsTest.java`](../../../../../../test/java/leetcode/dp/lc_2063_vowels_of_all_substrings/java/Solution2063_VowelsOfAllSubstringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
