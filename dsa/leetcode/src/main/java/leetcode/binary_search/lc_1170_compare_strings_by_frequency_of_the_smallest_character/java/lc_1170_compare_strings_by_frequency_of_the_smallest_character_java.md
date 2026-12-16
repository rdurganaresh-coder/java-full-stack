<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1170 — Compare Strings by Frequency of the Smallest Character

### *Binary Search · Array, Hash Table, String, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1170** | 🟡 Medium | Array, Hash Table, String, Binary Search, Sorting | [`Solution1170_CompareStringsByFrequencyOfTheSmallestCharacter.java`](./Solution1170_CompareStringsByFrequencyOfTheSmallestCharacter.java) | [Open Problem](https://leetcode.com/problems/compare-strings-by-frequency-of-the-smallest-character/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Let the function `f(s)` be the **frequency of the lexicographically smallest character** in a non-empty string `s`. For example, if `s = "dcce"` then `f(s) = 2` because the lexicographically smallest character is `'c'`, which has a frequency of 2.

You are given an array of strings `words` and another array of query strings `queries`. For each query `queries[i]`, count the **number of words** in `words` such that `f(queries[i])` < `f(W)` for each `W` in `words`.

Return _an integer array_`answer` _, where each_`answer[i]`_is the answer to the_`i^th` _query_.

**Example 1:**
    
    
    **Input:** queries = ["cbd"], words = ["zaaaz"]
    **Output:** [1]
    **Explanation:** On the first query we have f("cbd") = 1, f("zaaaz") = 3 so f("cbd") < f("zaaaz").
    

**Example 2:**
    
    
    **Input:** queries = ["bbb","cc"], words = ["a","aa","aaa","aaaa"]
    **Output:** [1,2]
    **Explanation:** On the first query only f("bbb") < f("aaaa"). On the second query both f("aaa") and f("aaaa") are both > f("cc").
    

**Constraints:**

  * `1 <= queries.length <= 2000`
  * `1 <= words.length <= 2000`
  * `1 <= queries[i].length, words[i].length <= 10`
  * `queries[i][j]`, `words[i][j]` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1170_CompareStringsByFrequencyOfTheSmallestCharacter.java`](./Solution1170_CompareStringsByFrequencyOfTheSmallestCharacter.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. For each word in words array find the fCount and increment the fCount array. The fCount array holds the number of words with current fCount.

2. For the fCount array find the running sum. This is the second for loop. At each index of running sum this is the number of words with fcount of [0, i].
3. Find the fCount for the word in queries. Since we want the number of fCount words that are greater than fCount of query the answer will be fCount[fCount.length -1] which is the number of all Fcounts - the number of all fCounts of queries of i.

_Explanation source: [original post](https://leetcode.com/problems/compare-strings-by-frequency-of-the-smallest-character/solutions/398951/)_

```java
import java.util.*;

public class Solution1170_CompareStringsByFrequencyOfTheSmallestCharacter {
    public int[] numSmallerByFrequency(String[] queries, String[] words) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1170_CompareStringsByFrequencyOfTheSmallestCharacterTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1170_compare_strings_by_frequency_of_the_smallest_character/java/Solution1170_CompareStringsByFrequencyOfTheSmallestCharacterTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
