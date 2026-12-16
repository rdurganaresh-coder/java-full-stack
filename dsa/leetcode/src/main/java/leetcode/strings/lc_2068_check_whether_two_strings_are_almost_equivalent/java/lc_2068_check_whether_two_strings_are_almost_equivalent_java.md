<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2068 — Check Whether Two Strings are Almost Equivalent

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2068** | 🟢 Easy | Hash Table, String, Counting | [`Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent.java`](./Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent.java) | [Open Problem](https://leetcode.com/problems/check-whether-two-strings-are-almost-equivalent/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Two strings `word1` and `word2` are considered **almost equivalent** if the differences between the frequencies of each letter from `'a'` to `'z'` between `word1` and `word2` is **at most** `3`.

Given two strings `word1` and `word2`, each of length `n`, return `true` _if_`word1` _and_ `word2` _are**almost equivalent** , or_ `false` _otherwise_.

The **frequency** of a letter `x` is the number of times it occurs in the string.

**Example 1:**
    
    
    **Input:** word1 = "aaaa", word2 = "bccb"
    **Output:** false
    **Explanation:** There are 4 'a's in "aaaa" but 0 'a's in "bccb".
    The difference is 4, which is more than the allowed 3.
    

**Example 2:**
    
    
    **Input:** word1 = "abcdeef", word2 = "abaaacc"
    **Output:** true
    **Explanation:** The differences between the frequencies of each letter in word1 and word2 are at most 3:
    - 'a' appears 1 time in word1 and 4 times in word2. The difference is 3.
    - 'b' appears 1 time in word1 and 1 time in word2. The difference is 0.
    - 'c' appears 1 time in word1 and 2 times in word2. The difference is 1.
    - 'd' appears 1 time in word1 and 0 times in word2. The difference is 1.
    - 'e' appears 2 times in word1 and 0 times in word2. The difference is 2.
    - 'f' appears 1 time in word1 and 0 times in word2. The difference is 1.
    

**Example 3:**
    
    
    **Input:** word1 = "cccddabba", word2 = "babababab"
    **Output:** true
    **Explanation:** The differences between the frequencies of each letter in word1 and word2 are at most 3:
    - 'a' appears 2 times in word1 and 4 times in word2. The difference is 2.
    - 'b' appears 2 times in word1 and 5 times in word2. The difference is 3.
    - 'c' appears 3 times in word1 and 0 times in word2. The difference is 3.
    - 'd' appears 2 times in word1 and 0 times in word2. The difference is 2.
    

**Constraints:**

  * `n == word1.length == word2.length`
  * `1 <= n <= 100`
  * `word1` and `word2` consist only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent.java`](./Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

```
class Solution {
    public boolean checkAlmostEquivalent(String word1, String word2) {
        Map<Character,Integer> map = new HashMap();
        for (int i = 0; i < word1.length(); i++) {
            map.put(word1.charAt(i), map.getOrDefault(word1.charAt(i), 0) + 1);
            map.put(word2.charAt(i), map.getOrDefault(word2.charAt(i), 0) - 1);
        }
        for (int i : map.values()) { //get value set
            if (i > 3 || i < -3) {
                return false;
            }
        }
        return true;
    }
}

_Explanation source: [original post](https://leetcode.com/problems/check-whether-two-strings-are-almost-equivalent/solutions/1586119/)_

```java
import java.util.*;

public class Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent {
    public boolean checkAlmostEquivalent(String word1, String word2) {
        int[] cnt = new int[26];
        
        for (int i = 0; i < word1.length(); i++) {
            cnt[word1.charAt(i) - 'a']++;
            cnt[word2.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (Math.abs(cnt[i]) > 3) {
                return false;
            }
        }
        
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2068_CheckWhetherTwoStringsAreAlmostEquivalentTest.java`](../../../../../../test/java/leetcode/strings/lc_2068_check_whether_two_strings_are_almost_equivalent/java/Solution2068_CheckWhetherTwoStringsAreAlmostEquivalentTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
