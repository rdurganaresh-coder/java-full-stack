<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2781 — Length of the Longest Valid Substring

### *Sliding Window & Two Pointers · Array, Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2781** | 🔴 Hard | Array, Hash Table, String, Sliding Window | [`Solution2781_LengthOfTheLongestValidSubstring.java`](./Solution2781_LengthOfTheLongestValidSubstring.java) | [Open Problem](https://leetcode.com/problems/length-of-the-longest-valid-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `word` and an array of strings `forbidden`.

A string is called **valid** if none of its substrings are present in `forbidden`.

Return _the length of the**longest valid substring** of the string _`word`.

A **substring** is a contiguous sequence of characters in a string, possibly empty.

**Example 1:**
    
    
    **Input:** word = "cbaaaabc", forbidden = ["aaa","cb"]
    **Output:** 4
    **Explanation:** There are 11 valid substrings in word: "c", "b", "a", "ba", "aa", "bc", "baa", "aab", "ab", "abc" and "aabc". The length of the longest valid substring is 4. 
    It can be shown that all other substrings contain either "aaa" or "cb" as a substring. 

**Example 2:**
    
    
    **Input:** word = "leetcode", forbidden = ["de","le","e"]
    **Output:** 4
    **Explanation:** There are 11 valid substrings in word: "l", "t", "c", "o", "d", "tc", "co", "od", "tco", "cod", and "tcod". The length of the longest valid substring is 4.
    It can be shown that all other substrings contain either "de", "le", or "e" as a substring. 
    

**Constraints:**

  * `1 <= word.length <= 10^5`
  * `word` consists only of lowercase English letters.
  * `1 <= forbidden.length <= 10^5`
  * `1 <= forbidden[i].length <= 10`
  * `forbidden[i]` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2781_LengthOfTheLongestValidSubstring.java`](./Solution2781_LengthOfTheLongestValidSubstring.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

(1) Put all the forbidden strings in the hashmap.
(2) For each i from n - 1 to 0 (in reverse order).
(3) Check whether we have fobidden word by enumberating or the lengths from 1 to max_length_of_forbidden_word strting at i. Keep the valid right position.
The key point is if [i..x] is invalid then [(i - 1)..x] is invalid too.

**Complexity**

- Time complexity:
O(n * max_length_of_forbidden_words ^ 2) the square is because hashmap is not free. It needs O(length) to calculate the hash value and find.

- Space complexity:
O(sum of forbidden words length)

_Explanation source: [original post](https://leetcode.com/problems/length-of-the-longest-valid-substring/solutions/3771266/)_

```java
import java.util.*;

public class Solution2781_LengthOfTheLongestValidSubstring {
    public int longestValidSubstring(String word, List<String> forbidden) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2781_LengthOfTheLongestValidSubstringTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2781_length_of_the_longest_valid_substring/java/Solution2781_LengthOfTheLongestValidSubstringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
