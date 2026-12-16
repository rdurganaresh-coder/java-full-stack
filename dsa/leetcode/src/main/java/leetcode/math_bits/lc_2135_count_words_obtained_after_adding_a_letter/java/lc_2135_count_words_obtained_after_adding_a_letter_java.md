<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2135 — Count Words Obtained After Adding a Letter

### *Bit Manipulation & Math · Array, Hash Table, String, Bit Manipulation, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2135** | 🟡 Medium | Array, Hash Table, String, Bit Manipulation, Sorting | [`Solution2135_CountWordsObtainedAfterAddingALetter.java`](./Solution2135_CountWordsObtainedAfterAddingALetter.java) | [Open Problem](https://leetcode.com/problems/count-words-obtained-after-adding-a-letter/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** arrays of strings `startWords` and `targetWords`. Each string consists of **lowercase English letters** only.

For each string in `targetWords`, check if it is possible to choose a string from `startWords` and perform a **conversion operation** on it to be equal to that from `targetWords`.

The **conversion operation** is described in the following two steps:

  1. **Append** any lowercase letter that is **not present** in the string to its end. 
     * For example, if the string is `"abc"`, the letters `'d'`, `'e'`, or `'y'` can be added to it, but not `'a'`. If `'d'` is added, the resulting string will be `"abcd"`.
  2. **Rearrange** the letters of the new string in **any** arbitrary order. 
     * For example, `"abcd"` can be rearranged to `"acbd"`, `"bacd"`, `"cbda"`, and so on. Note that it can also be rearranged to `"abcd"` itself.



Return _the**number of strings** in _`targetWords` _that can be obtained by performing the operations on**any** string of _`startWords`.

**Note** that you will only be verifying if the string in `targetWords` can be obtained from a string in `startWords` by performing the operations. The strings in `startWords` **do not** actually change during this process.

**Example 1:**
    
    
    **Input:** startWords = ["ant","act","tack"], targetWords = ["tack","act","acti"]
    **Output:** 2
    **Explanation:**
    - In order to form targetWords[0] = "tack", we use startWords[1] = "act", append 'k' to it, and rearrange "actk" to "tack".
    - There is no string in startWords that can be used to obtain targetWords[1] = "act".
      Note that "act" does exist in startWords, but we **must** append one letter to the string before rearranging it.
    - In order to form targetWords[2] = "acti", we use startWords[1] = "act", append 'i' to it, and rearrange "acti" to "acti" itself.
    

**Example 2:**
    
    
    **Input:** startWords = ["ab","a"], targetWords = ["abc","abcd"]
    **Output:** 1
    **Explanation:**
    - In order to form targetWords[0] = "abc", we use startWords[0] = "ab", add 'c' to it, and rearrange it to "abc".
    - There is no string in startWords that can be used to obtain targetWords[1] = "abcd".
    

**Constraints:**

  * `1 <= startWords.length, targetWords.length <= 5 * 10^4`
  * `1 <= startWords[i].length, targetWords[j].length <= 26`
  * Each string of `startWords` and `targetWords` consists of lowercase English letters only.
  * No letter occurs more than once in any string of `startWords` or `targetWords`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2135_CountWordsObtainedAfterAddingALetter.java`](./Solution2135_CountWordsObtainedAfterAddingALetter.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. Use HashMap/dict to group the hashs of the anagrams in `startWords` by their lengths;
2. Traverse `targetWords`, for each word, compute its hashs after remove one character; Then check if we can find the hashs among the HashMap/dict corresponding to `startWord`; If yes, increase the counter `cnt` by `1`;

**Method 1: Use char[]/String as hash**

----

**Method 2: Use int as hash - bit manipulation**

**Analysis:**

Denote  `S = startWords.length` and `T = targetWords.length`. Let `m` and `n` be the average sizes of the words in `startWords` and `targetWords` respectively, then,

Time & space: `O(S * m + T * n)`.

_Explanation source: [original post](https://leetcode.com/problems/count-words-obtained-after-adding-a-letter/solutions/1676960/)_

```java
import java.util.*;

public class Solution2135_CountWordsObtainedAfterAddingALetter {
    public int wordCount(String[] startWords, String[] targetWords) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2135_CountWordsObtainedAfterAddingALetterTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2135_count_words_obtained_after_adding_a_letter/java/Solution2135_CountWordsObtainedAfterAddingALetterTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
