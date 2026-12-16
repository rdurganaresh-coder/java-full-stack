<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1657 — Determine if Two Strings Are Close

### *Strings · Hash Table, String, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1657** | 🟡 Medium | Hash Table, String, Sorting, Counting | [`Solution1657_DetermineIfTwoStringsAreClose.java`](./Solution1657_DetermineIfTwoStringsAreClose.java) | [Open Problem](https://leetcode.com/problems/determine-if-two-strings-are-close/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Two strings are considered **close** if you can attain one from the other using the following operations:

  * Operation 1: Swap any two **existing** characters. 
    * For example, `a _b_ cd _e_ -> a _e_ cd _b_`
  * Operation 2: Transform **every** occurrence of one **existing** character into another **existing** character, and do the same with the other character. 
    * For example, `_aa_ c _abb_ -> _bb_ c _baa_` (all `a`'s turn into `b`'s, and all `b`'s turn into `a`'s)



You can use the operations on either string as many times as necessary.

Given two strings, `word1` and `word2`, return `true` _if_`word1` _and_`word2` _are**close** , and _`false` _otherwise._

**Example 1:**
    
    
    **Input:** word1 = "abc", word2 = "bca"
    **Output:** true
    **Explanation:** You can attain word2 from word1 in 2 operations.
    Apply Operation 1: "a _bc_ " -> "a _cb_ "
    Apply Operation 1: "_a_ c _b_ " -> "_b_ c _a_ "
    

**Example 2:**
    
    
    **Input:** word1 = "a", word2 = "aa"
    **Output:** false
    **Explanation:** It is impossible to attain word2 from word1, or vice versa, in any number of operations.
    

**Example 3:**
    
    
    **Input:** word1 = "cabbba", word2 = "abbccc"
    **Output:** true
    **Explanation:** You can attain word2 from word1 in 3 operations.
    Apply Operation 1: "ca _b_ bb _a_ " -> "ca _a_ bb _b_ "
    Apply Operation 2: "_c_ aa _bbb_ " -> "_b_ aa _ccc_ "
    Apply Operation 2: "_baa_ ccc" -> "_abb_ ccc"
    

**Constraints:**

  * `1 <= word1.length, word2.length <= 10^5`
  * `word1` and `word2` contain only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1657_DetermineIfTwoStringsAreClose.java`](./Solution1657_DetermineIfTwoStringsAreClose.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**PLEASE UPVOTE IF IT HELPED**

---

---

**Approaches**

(Also explained in the code)

1. **Frequency Counting:**

    - Two vectors (`freq1` and `freq2`) are used to count the frequency of each letter in `word1` and `word2`.
    - `freq1[i]` stores the count of the i-th letter in the English alphabet in `word1`, and similarly for `freq2`.
1. **Checking Presence of Characters:**

    - Iterate over each character in the alphabet.
    - If a character is present in one word and not in the other (or vice versa), return `false`.
    - This ensures that both words contain the same set of characters.
1. **Sorting Frequencies:**

    - Sort the frequency vectors (`freq1` and `freq2`).
    - This step is necessary because the order of frequencies doesn\'t matter, only their values.
1. **Comparing Sorted Frequencies:**

    - Iterate through the sorted frequency vectors and compare corresponding elements.
    - If any corresponding elements are not equal, return `false`.
1. **Final Result:**

    - If all the checks pass, return `true`, indicating that the two words are "close" as per the problem definition.

**Complexity**

- Time complexity:
   $$O(n)$$
*(Sorting on a constant Array (n=26) does not affect the time complexity of the algorithm)*

- Space complexity:
   $$O(1)$$

**PLEASE UPVOTE IF IT HELPED**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/determine-if-two-strings-are-close/solutions/4561223/)_

```java
import java.util.*;

/*-------------------------------
  Time Complexity: O(n)
  Space Complexity: O(n)
-------------------------------*/

public class Solution1657_DetermineIfTwoStringsAreClose {
    public boolean closeStrings(String word1, String word2) {
        if (word1.length() != word2.length()) {
            return false;
        }

        Map<Character, Integer> freqMap1 = new HashMap<>();
        Map<Character, Integer> freqMap2 = new HashMap<>();
        for (char ch : word1.toCharArray()) {
            freqMap1.put(ch, freqMap1.getOrDefault(ch, 0) + 1);
        }
        for (char ch : word2.toCharArray()) {
            freqMap2.put(ch, freqMap2.getOrDefault(ch, 0) + 1);
        }
        if (!freqMap1.keySet().equals(freqMap2.keySet())) {
            return false;
        }

        Map<Integer, Integer> freqCount1 = new HashMap<>();
        Map<Integer, Integer> freqCount2 = new HashMap<>();
        for (int freq : freqMap1.values()) {
            freqCount1.put(freq, freqCount1.getOrDefault(freq, 0) + 1);
        }
        for (int freq : freqMap2.values()) {
            freqCount2.put(freq, freqCount2.getOrDefault(freq, 0) + 1);
        }

        return freqCount1.equals(freqCount2);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1657_DetermineIfTwoStringsAreCloseTest.java`](../../../../../../test/java/leetcode/strings/lc_1657_determine_if_two_strings_are_close/java/Solution1657_DetermineIfTwoStringsAreCloseTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
