<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #833 — Find And Replace in String

### *Strings · Array, Hash Table, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#833** | 🟡 Medium | Array, Hash Table, String, Sorting | [`Solution0833_FindAndReplaceInString.java`](./Solution0833_FindAndReplaceInString.java) | [Open Problem](https://leetcode.com/problems/find-and-replace-in-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `s` that you must perform `k` replacement operations on. The replacement operations are given as three **0-indexed** parallel arrays, `indices`, `sources`, and `targets`, all of length `k`.

To complete the `i^th` replacement operation:

  1. Check if the **substring** `sources[i]` occurs at index `indices[i]` in the **original string** `s`.
  2. If it does not occur, **do nothing**.
  3. Otherwise if it does occur, **replace** that substring with `targets[i]`.



For example, if `s = "_ab_ cd"`, `indices[i] = 0`, `sources[i] = "ab"`, and `targets[i] = "eee"`, then the result of this replacement will be `"_eee_ cd"`.

All replacement operations must occur **simultaneously** , meaning the replacement operations should not affect the indexing of each other. The testcases will be generated such that the replacements will **not overlap**.

  * For example, a testcase with `s = "abc"`, `indices = [0, 1]`, and `sources = ["ab","bc"]` will not be generated because the `"ab"` and `"bc"` replacements overlap.



Return _the**resulting string** after performing all replacement operations on _`s`.

A **substring** is a contiguous sequence of characters in a string.

**Example 1:**

![](./images/lc_0833_find_and_replace_in_string_img1.png)
    
    
    **Input:** s = "abcd", indices = [0, 2], sources = ["a", "cd"], targets = ["eee", "ffff"]
    **Output:** "eeebffff"
    **Explanation:**
    "a" occurs at index 0 in s, so we replace it with "eee".
    "cd" occurs at index 2 in s, so we replace it with "ffff".
    

**Example 2:**

![](./images/lc_0833_find_and_replace_in_string_img2.png)
    
    
    **Input:** s = "abcd", indices = [0, 2], sources = ["ab","ec"], targets = ["eee","ffff"]
    **Output:** "eeecd"
    **Explanation:**
    "ab" occurs at index 0 in s, so we replace it with "eee".
    "ec" does not occur at index 2 in s, so we do nothing.
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `k == indices.length == sources.length == targets.length`
  * `1 <= k <= 100`
  * `0 <= indexes[i] < s.length`
  * `1 <= sources[i].length, targets[i].length <= 50`
  * `s` consists of only lowercase English letters.
  * `sources[i]` and `targets[i]` consist of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0833_FindAndReplaceInString.java`](./Solution0833_FindAndReplaceInString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

class Solution {

\t   public String findReplaceString(String s, int[] indices, String[] sources, String[] targets) {
\t\t\tMap<Integer , Pair> replacements = new TreeMap<>();
\t\t\tStringBuilder res = new StringBuilder();

\t\t\tfor(int i = 0 ; i < indices.length ; i++)
\t\t\t\tif(s.substring(indices[i]).startsWith(sources[i]))
\t\t\t\t\treplacements.put(indices[i] , new Pair(targets[i] , sources[i].length()-1));

\t\t\tfor(int i = 0 ; i < s.length() ; i++){
\t\t\t\tif(replacements.containsKey(i)){
\t\t\t\t\tPair p = replacements.get(i);
\t\t\t\t\tres.append(p.getKey());
\t\t\t\t\ti += (int)p.getValue();
\t\t\t\t}
\t\t\t\telse
\t\t\t\t\tres.append(s.charAt(i));
\t\t\t}

\t\t\treturn res.toString();
\t\t}
}

_Explanation source: [original post](https://leetcode.com/problems/find-and-replace-in-string/solutions/1561430/)_

```java
import java.util.*;

public class Solution0833_FindAndReplaceInString {
    public String findReplaceString(String s, int[] indices, String[] sources, String[] targets) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0833_FindAndReplaceInStringTest.java`](../../../../../../test/java/leetcode/strings/lc_0833_find_and_replace_in_string/java/Solution0833_FindAndReplaceInStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
