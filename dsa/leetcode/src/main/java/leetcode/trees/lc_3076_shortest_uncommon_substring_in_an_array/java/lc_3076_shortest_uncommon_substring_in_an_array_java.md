<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3076 — Shortest Uncommon Substring in an Array

### *Trees & Tries · Array, Hash Table, String, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3076** | 🟡 Medium | Array, Hash Table, String, Trie | [`Solution3076_ShortestUncommonSubstringInAnArray.java`](./Solution3076_ShortestUncommonSubstringInAnArray.java) | [Open Problem](https://leetcode.com/problems/shortest-uncommon-substring-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `arr` of size `n` consisting of **non-empty** strings.

Find a string array `answer` of size `n` such that:

  * `answer[i]` is the **shortest** substring of `arr[i]` that does **not** occur as a substring in any other string in `arr`. If multiple such substrings exist, `answer[i]` should be the lexicographically smallest. And if no such substring exists, `answer[i]` should be an empty string.



Return _the array_`answer`.

**Example 1:**
    
    
    **Input:** arr = ["cab","ad","bad","c"]
    **Output:** ["ab","","ba",""]
    **Explanation:** We have the following:
    - For the string "cab", the shortest substring that does not occur in any other string is either "ca" or "ab", we choose the lexicographically smaller substring, which is "ab".
    - For the string "ad", there is no substring that does not occur in any other string.
    - For the string "bad", the shortest substring that does not occur in any other string is "ba".
    - For the string "c", there is no substring that does not occur in any other string.
    

**Example 2:**
    
    
    **Input:** arr = ["abc","bcd","abcd"]
    **Output:** ["","","abcd"]
    **Explanation:** We have the following:
    - For the string "abc", there is no substring that does not occur in any other string.
    - For the string "bcd", there is no substring that does not occur in any other string.
    - For the string "abcd", the shortest substring that does not occur in any other string is "abcd".
    

**Constraints:**

  * `n == arr.length`
  * `2 <= n <= 100`
  * `1 <= arr[i].length <= 20`
  * `arr[i]` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3076_ShortestUncommonSubstringInAnArray.java`](./Solution3076_ShortestUncommonSubstringInAnArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Try to store all substrings in Map. Build and destroyAndRebuild the map.

***Easy Video Explanation***

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    Worst Case: O(10^5)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    O(10^5)

**If you like the solution Please Upvote and subscribe to my youtube channel**

***It Motivates me to record more videos***

*Thank you* \uD83D\uDE00

_Explanation source: [original post](https://leetcode.com/problems/shortest-uncommon-substring-in-an-array/solutions/4851133/)_

```java
import java.util.*;

public class Solution3076_ShortestUncommonSubstringInAnArray {
    public String[] shortestSubstrings(String[] arr) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3076_ShortestUncommonSubstringInAnArrayTest.java`](../../../../../../test/java/leetcode/trees/lc_3076_shortest_uncommon_substring_in_an_array/java/Solution3076_ShortestUncommonSubstringInAnArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
